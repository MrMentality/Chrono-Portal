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

	public static void addEffect(UUID sessionId, boolean source, ResourceKey<Level> dimension, Vec3 position, float yaw, int durationTicks) {
		EFFECTS.computeIfAbsent(sessionId, ignored -> new ArrayList<>()).add(new ChronoEffect(source, dimension, position, yaw, durationTicks));
		Minecraft minecraft = Minecraft.getInstance();
		if (minecraft.level != null && minecraft.level.dimension().equals(dimension)) {
			minecraft.level.playLocalSound(position.x, position.y, position.z, SoundEvents.AMETHYST_BLOCK_CHIME, SoundSource.PLAYERS, 0.65F, source ? 0.7F : 1.25F, false);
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
					spawnParticles(client, effect);
				}
				return effect.age >= effect.durationTicks;
			});
			if (entry.getValue().isEmpty()) {
				iterator.remove();
			}
		}
	}

	private static void spawnParticles(Minecraft client, ChronoEffect effect) {
		if (client.level == null) {
			return;
		}
		double swirl = effect.age * 0.32D + (effect.source ? 0.0D : Math.PI);
		for (int index = 0; index < 5; index++) {
			double angle = swirl + index * (Math.PI * 2.0D / 5.0D);
			double radius = 0.45D + Math.min(effect.age, 30) * 0.012D;
			double xOffset = Math.cos(angle) * radius;
			double zOffset = Math.sin(angle) * radius;
			double yOffset = Math.sin(effect.age * 0.18D + index) * 0.25D;
			client.level.addParticle(
				effect.source ? ParticleTypes.ELECTRIC_SPARK : ParticleTypes.END_ROD,
				effect.position.x + xOffset,
				effect.position.y + 0.8D + yOffset,
				effect.position.z + zOffset,
				-xOffset * 0.025D,
				0.015D,
				-zOffset * 0.025D
			);
		}
		if (effect.age % 4 == 0) {
			client.level.addParticle(ParticleTypes.REVERSE_PORTAL, effect.position.x, effect.position.y + 1.0D, effect.position.z, 0.0D, 0.05D, 0.0D);
		}
	}

	private static final class ChronoEffect {
		private final boolean source;
		private final ResourceKey<Level> dimension;
		private final Vec3 position;
		@SuppressWarnings("unused")
		private final float yaw;
		private final int durationTicks;
		private int age;

		private ChronoEffect(boolean source, ResourceKey<Level> dimension, Vec3 position, float yaw, int durationTicks) {
			this.source = source;
			this.dimension = dimension;
			this.position = position;
			this.yaw = yaw;
			this.durationTicks = Math.max(1, durationTicks);
		}
	}
}
