package com.mentality.mrportalchrono.client;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public final class ChronoClientEffectManager {
	private static final Map<UUID, List<ChronoEffect>> EFFECTS = new HashMap<>();

	private ChronoClientEffectManager() {
	}

	public static void register() {
		ClientTickEvents.END_CLIENT_TICK.register(ChronoClientEffectManager::tick);
	}

	public static void addEffect(UUID sessionId, boolean source, ResourceKey<Level> dimension, Vec3 position, float yaw, int durationTicks, int teleportDelayTicks) {
		EFFECTS.computeIfAbsent(sessionId, ignored -> new ArrayList<>()).add(new ChronoEffect(source, dimension, position, yaw, durationTicks, teleportDelayTicks));
		Minecraft minecraft = Minecraft.getInstance();
		if (minecraft.level != null && minecraft.level.dimension().equals(dimension)) {
			minecraft.level.playLocalSound(position.x, position.y, position.z, SoundEvents.AMETHYST_BLOCK_CHIME, SoundSource.PLAYERS, 0.75F, source ? 0.6F : 1.1F, false);
		}
	}

	public static void closeSession(UUID sessionId) {
		EFFECTS.remove(sessionId);
	}

	private static void tick(Minecraft client) {
		if (client.level == null) {
			EFFECTS.clear();
			return;
		}

		Iterator<Map.Entry<UUID, List<ChronoEffect>>> iterator = EFFECTS.entrySet().iterator();
		while (iterator.hasNext()) {
			Map.Entry<UUID, List<ChronoEffect>> entry = iterator.next();
			entry.getValue().removeIf(effect -> {
				effect.age++;
				if (client.level.dimension().equals(effect.dimension)) {
					if (effect.age == effect.teleportDelayTicks) {
						onActivation(client, effect);
					}
					spawnParticles(client, effect);
					if (effect.source && client.player != null) {
						spawnPlayerAura(client, effect);
					}
				}
				return effect.age >= effect.durationTicks;
			});
			if (entry.getValue().isEmpty()) {
				iterator.remove();
			}
		}
	}

	private static void spawnPlayerAura(Minecraft client, ChronoEffect effect) {
		if (client.player == null || client.level == null) return;
		
		boolean isWindup = effect.age < effect.teleportDelayTicks;
		if (!isWindup && effect.age > effect.teleportDelayTicks + 20) return; // Disappear shortly after teleport

		// Aura rings
		double radius = 0.55D + 0.1D * Math.sin(effect.age * 0.1D);
		double swirl = effect.age * 0.25D;
		
		// Three rings: feet, waist, head area
		double[] heights = {0.1D, 1.0D, 1.8D};
		for (double h : heights) {
			for (int i = 0; i < 2; i++) {
				double angle = swirl + i * Math.PI;
				double x = Math.cos(angle) * radius;
				double z = Math.sin(angle) * radius;
				client.level.addParticle(
					isWindup ? ParticleTypes.ELECTRIC_SPARK : ParticleTypes.ENCHANT,
					client.player.getX() + x,
					client.player.getY() + h,
					client.player.getZ() + z,
					0, 0, 0
				);
			}
		}

		// Vertical rising spiral
		if (isWindup) {
			double spiralAngle = effect.age * 0.6D;
			double spiralY = (effect.age * 0.1D) % 2.0D;
			client.level.addParticle(
				ParticleTypes.REVERSE_PORTAL,
				client.player.getX() + Math.cos(spiralAngle) * 0.4D,
				client.player.getY() + spiralY,
				client.player.getZ() + Math.sin(spiralAngle) * 0.4D,
				0, 0.02, 0
			);
		}
	}

	private static void onActivation(Minecraft client, ChronoEffect effect) {
		if (client.level == null) return;
		client.level.playLocalSound(effect.position.x, effect.position.y, effect.position.z, SoundEvents.AMETHYST_CLUSTER_BREAK, SoundSource.PLAYERS, 1.0F, effect.source ? 0.5F : 1.5F, false);
		
		// Ground burst
		for (int i = 0; i < 20; i++) {
			client.level.addParticle(ParticleTypes.FLASH, effect.position.x, effect.position.y + 1.0D, effect.position.z, 0.0D, 0.0D, 0.0D);
			client.level.addParticle(ParticleTypes.REVERSE_PORTAL, 
				effect.position.x + (client.level.random.nextDouble() - 0.5D), 
				effect.position.y + 1.0D + (client.level.random.nextDouble() - 0.5D), 
				effect.position.z + (client.level.random.nextDouble() - 0.5D), 
				0.0D, 0.0D, 0.0D);
		}

		// Player body burst
		if (effect.source && client.player != null) {
			for (int i = 0; i < 15; i++) {
				client.level.addParticle(ParticleTypes.FLASH, 
					client.player.getX(), client.player.getY() + 1.0D, client.player.getZ(), 
					0, 0, 0);
				client.level.addParticle(ParticleTypes.ELECTRIC_SPARK,
					client.player.getX() + (client.level.random.nextDouble() - 0.5D),
					client.player.getY() + client.level.random.nextDouble() * 2.0D,
					client.player.getZ() + (client.level.random.nextDouble() - 0.5D),
					0, 0.1, 0);
			}
		}
	}

	private static void spawnParticles(Minecraft client, ChronoEffect effect) {
		if (client.level == null) {
			return;
		}

		double progress;
		double radius;
		boolean isWindup = effect.age < effect.teleportDelayTicks;

		if (isWindup) {
			progress = (double) effect.age / effect.teleportDelayTicks;
			radius = 1.2D * (1.0D - progress) + 0.2D;
		} else {
			progress = (double) (effect.age - effect.teleportDelayTicks) / (effect.durationTicks - effect.teleportDelayTicks);
			radius = 0.2D + 1.8D * progress;
		}

		double swirl = effect.age * 0.4D + (effect.source ? 0.0D : Math.PI);
		int particleCount = isWindup ? 4 : 2;

		for (int index = 0; index < particleCount; index++) {
			double angle = swirl + index * (Math.PI * 2.0D / particleCount);
			double xOffset = Math.cos(angle) * radius;
			double zOffset = Math.sin(angle) * radius;
			double yOffset = Math.sin(effect.age * 0.2D + index) * 0.3D + 0.8D;

			double anchorX = effect.position.x;
			double anchorY = effect.position.y;
			double anchorZ = effect.position.z;

			// Align source rift with local player body if possible
			if (effect.source && client.player != null) {
				anchorX = client.player.getX();
				anchorY = client.player.getY();
				anchorZ = client.player.getZ();
			}

			if (isWindup) {
				client.level.addParticle(
					effect.source ? ParticleTypes.ELECTRIC_SPARK : ParticleTypes.PORTAL,
					anchorX + xOffset,
					anchorY + yOffset,
					anchorZ + zOffset,
					-xOffset * 0.05D, 0.02D, -zOffset * 0.05D
				);
			} else {
				client.level.addParticle(
					effect.source ? ParticleTypes.ENCHANT : ParticleTypes.END_ROD,
					anchorX + xOffset,
					anchorY + yOffset,
					anchorZ + zOffset,
					0.0D, 0.01D, 0.0D
				);
			}
		}

		double anchorX = effect.position.x;
		double anchorY = effect.position.y;
		double anchorZ = effect.position.z;
		if (effect.source && client.player != null) {
			anchorX = client.player.getX();
			anchorY = client.player.getY();
			anchorZ = client.player.getZ();
		}

		if (effect.age % 5 == 0) {
			client.level.addParticle(ParticleTypes.SMOKE, anchorX, anchorY + 0.1D, anchorZ, 0.0D, 0.02D, 0.0D);
		}
	}

	private static final class ChronoEffect {
		private final boolean source;
		private final ResourceKey<Level> dimension;
		private final Vec3 position;
		@SuppressWarnings("unused")
		private final float yaw;
		private final int durationTicks;
		private final int teleportDelayTicks;
		private int age;

		private ChronoEffect(boolean source, ResourceKey<Level> dimension, Vec3 position, float yaw, int durationTicks, int teleportDelayTicks) {
			this.source = source;
			this.dimension = dimension;
			this.position = position;
			this.yaw = yaw;
			this.durationTicks = Math.max(1, durationTicks);
			this.teleportDelayTicks = Math.max(1, teleportDelayTicks);
		}
	}
}
