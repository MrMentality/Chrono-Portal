package com.mentality.mrportalchrono.client;

import com.mentality.mrportalchrono.network.ChronoPortalNetworking;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import java.util.UUID;

public final class ChronoClientNetworking {
	private ChronoClientNetworking() {
	}

	public static void register() {
		ClientPlayNetworking.registerGlobalReceiver(ChronoPortalNetworking.CHRONO_EFFECT_START, (client, handler, buffer, responseSender) -> {
			UUID sessionId = buffer.readUUID();
			boolean source = buffer.readBoolean();
			ResourceKey<Level> dimension = ResourceKey.create(Registries.DIMENSION, new ResourceLocation(buffer.readUtf(128)));
			Vec3 position = new Vec3(buffer.readDouble(), buffer.readDouble(), buffer.readDouble());
			float yaw = buffer.readFloat();
			int durationTicks = buffer.readVarInt();
			int teleportDelayTicks = buffer.readVarInt();
			client.execute(() -> ChronoClientEffectManager.addEffect(sessionId, source, dimension, position, yaw, durationTicks, teleportDelayTicks));
		});

		ClientPlayNetworking.registerGlobalReceiver(ChronoPortalNetworking.CHRONO_EFFECT_END, (client, handler, buffer, responseSender) -> {
			UUID sessionId = buffer.readUUID();
			client.execute(() -> ChronoClientEffectManager.closeSession(sessionId));
		});
	}
}
