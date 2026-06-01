package com.mentality.mrportalchrono.session;

import com.mentality.mrportal.api.MRPortalTeleportContext;
import com.mentality.mrportal.config.MRPortalConfig;
import com.mentality.mrportal.config.MRPortalConfigManager;
import com.mentality.mrportalchrono.ChronoPortal;
import com.mentality.mrportalchrono.network.ChronoPortalNetworking;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;

public final class ChronoTeleportSessionManager {
	private static final Map<MinecraftServer, ChronoTeleportSessionManager> INSTANCES = new WeakHashMap<>();
	public static final int CLEANUP_DELAY_TICKS = 80;

	private final Map<UUID, ChronoTeleportSession> sessionsByPlayer = new HashMap<>();

	private ChronoTeleportSessionManager() {
	}

	public static void register() {
		ServerTickEvents.END_SERVER_TICK.register(server -> get(server).tick(server));
		ServerLifecycleEvents.SERVER_STOPPING.register(server -> get(server).sessionsByPlayer.clear());
	}

	public static ChronoTeleportSessionManager get(MinecraftServer server) {
		return INSTANCES.computeIfAbsent(server, ignored -> new ChronoTeleportSessionManager());
	}

	public boolean startSession(MRPortalTeleportContext context) {
		ServerPlayer player = context.player();
		if (player == null || !player.isAlive()) {
			return false;
		}
		if (this.sessionsByPlayer.containsKey(player.getUUID())) {
			ChronoPortal.LOGGER.warn("Chrono session already active for {}", player.getGameProfile().getName());
			return false;
		}

		ServerLevel destinationLevel = context.server().getLevel(context.waypoint().dimension());
		if (destinationLevel == null) {
			ChronoPortal.LOGGER.warn("Chrono destination level missing for waypoint {}", context.waypoint().id());
			return false;
		}

		int delay = teleportDelayTicks(context);
		long now = context.server().getTickCount();
		ChronoTeleportSession session = new ChronoTeleportSession(
			UUID.randomUUID(),
			player.getUUID(),
			player.serverLevel().dimension(),
			context.waypoint().dimension(),
			context.sourcePos(),
			context.sourceYaw(),
			new Vec3(context.waypoint().x(), context.waypoint().y(), context.waypoint().z()),
			now,
			now + delay,
			now + delay + CLEANUP_DELAY_TICKS,
			context.quickTeleport(),
			context.useScroll(),
			context.activator(),
			false,
			player.position() // Lock position
		);

		this.sessionsByPlayer.put(player.getUUID(), session);
		ChronoPortalNetworking.sendEffectStart(player, session);
		ChronoPortal.LOGGER.info(
			"Started Chrono teleport session {} for {} via {} quick={} scroll={} delay={}",
			session.sessionId(),
			player.getGameProfile().getName(),
			session.activator(),
			session.quickTeleport(),
			session.useScroll(),
			delay
		);
		return true;
	}

	private static int teleportDelayTicks(MRPortalTeleportContext context) {
		MRPortalConfig config = MRPortalConfigManager.get();
		return context.quickTeleport() ? config.quickFavoritePortalDelayTicks : config.portalOpenDelay;
	}

	private void tick(MinecraftServer server) {
		long now = server.getTickCount();
		for (ChronoTeleportSession session : new ArrayList<>(this.sessionsByPlayer.values())) {
			ServerPlayer player = server.getPlayerList().getPlayer(session.playerId());
			if (player == null || !player.isAlive()) {
				this.sessionsByPlayer.remove(session.playerId());
				continue;
			}

			if (!session.teleported()) {
				enforceMovementLock(player, session);
			}

			ServerLevel destinationLevel = server.getLevel(session.destinationDimension());
			if (destinationLevel == null) {
				closeSession(player, session);
				this.sessionsByPlayer.remove(session.playerId());
				continue;
			}
			if (!session.teleported() && now >= session.teleportTick()) {
				teleportPlayer(player, destinationLevel, session);
				this.sessionsByPlayer.put(session.playerId(), session.markTeleported());
				continue;
			}
			if (now >= session.cleanupTick()) {
				closeSession(player, session);
				this.sessionsByPlayer.remove(session.playerId());
			}
		}
	}

	private static void enforceMovementLock(ServerPlayer player, ChronoTeleportSession session) {
		if (!player.serverLevel().dimension().equals(session.sourceDimension())) {
			return;
		}
		player.setDeltaMovement(Vec3.ZERO);
		player.fallDistance = 0.0F;
		player.hurtMarked = true; // Forces delta movement sync to client
		
		Vec3 lockPos = session.lockPos();
		if (player.position().distanceToSqr(lockPos) > 0.001D) {
			player.teleportTo(player.serverLevel(), lockPos.x, lockPos.y, lockPos.z, player.getYRot(), player.getXRot());
		}
	}

	private static void teleportPlayer(ServerPlayer player, ServerLevel destinationLevel, ChronoTeleportSession session) {
		Vec3 destination = session.destinationPos();
		player.serverLevel().playSound(null, session.sourcePos().x, session.sourcePos().y, session.sourcePos().z, SoundEvents.AMETHYST_BLOCK_CHIME, SoundSource.PLAYERS, 0.8F, 0.75F);
		player.teleportTo(destinationLevel, destination.x, destination.y, destination.z, session.sourceYaw(), player.getXRot());
		destinationLevel.playSound(null, destination.x, destination.y, destination.z, SoundEvents.CHORUS_FRUIT_TELEPORT, SoundSource.PLAYERS, 0.9F, 1.15F);
	}

	private static void closeSession(ServerPlayer player, ChronoTeleportSession session) {
		ChronoPortalNetworking.sendEffectEnd(player, session.sessionId());
	}
}
