package com.mentality.mrportalchrono.network;

import com.mentality.mrportalchrono.ChronoPortal;
import com.mentality.mrportalchrono.session.ChronoTeleportSession;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import java.util.UUID;

public final class ChronoPortalNetworking {
	public static final ResourceLocation CHRONO_EFFECT_START = id("chrono_effect_start");
	public static final ResourceLocation CHRONO_EFFECT_END = id("chrono_effect_end");

	private ChronoPortalNetworking() {
	}

	public static void sendEffectStart(ServerPlayer player, ChronoTeleportSession session) {
		int teleportDelay = (int) (session.teleportTick() - player.server.getTickCount());
		sendEffect(player, session.sessionId(), true, session.sourceDimension(), session.sourcePos(), session.sourceYaw(), session.remainingLifetime(player.server.getTickCount()), teleportDelay);
		sendEffect(player, session.sessionId(), false, session.destinationDimension(), session.destinationPos(), session.sourceYaw(), session.remainingLifetime(player.server.getTickCount()), teleportDelay);
	}

	public static void sendEffectEnd(ServerPlayer player, UUID sessionId) {
		FriendlyByteBuf buffer = PacketByteBufs.create();
		buffer.writeUUID(sessionId);
		ServerPlayNetworking.send(player, CHRONO_EFFECT_END, buffer);
	}

	private static void sendEffect(ServerPlayer player, UUID sessionId, boolean source, ResourceKey<Level> dimension, Vec3 position, float yaw, int durationTicks, int teleportDelayTicks) {
		FriendlyByteBuf buffer = PacketByteBufs.create();
		buffer.writeUUID(sessionId);
		buffer.writeBoolean(source);
		buffer.writeUtf(dimension.location().toString(), 128);
		buffer.writeDouble(position.x);
		buffer.writeDouble(position.y);
		buffer.writeDouble(position.z);
		buffer.writeFloat(yaw);
		buffer.writeVarInt(Math.max(1, durationTicks));
		buffer.writeVarInt(Math.max(0, teleportDelayTicks));
		ServerPlayNetworking.send(player, CHRONO_EFFECT_START, buffer);
	}

	private static ResourceLocation id(String path) {
		return new ResourceLocation(ChronoPortal.MOD_ID, path);
	}
}
