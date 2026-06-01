package com.mentality.mrportalchrono.session;

import com.mentality.mrportal.api.MRPortalTeleportActivator;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import java.util.UUID;

public record ChronoTeleportSession(
	UUID sessionId,
	UUID playerId,
	ResourceKey<Level> sourceDimension,
	ResourceKey<Level> destinationDimension,
	Vec3 sourcePos,
	float sourceYaw,
	Vec3 destinationPos,
	long createdTick,
	long teleportTick,
	long cleanupTick,
	boolean quickTeleport,
	boolean useScroll,
	MRPortalTeleportActivator activator,
	boolean teleported,
	Vec3 lockPos
	) {
	public ChronoTeleportSession markTeleported() {
		return new ChronoTeleportSession(
			this.sessionId,
			this.playerId,
			this.sourceDimension,
			this.destinationDimension,
			this.sourcePos,
			this.sourceYaw,
			this.destinationPos,
			this.createdTick,
			this.teleportTick,
			this.cleanupTick,
			this.quickTeleport,
			this.useScroll,
			this.activator,
			true,
			this.lockPos
		);
	}


	public int remainingLifetime(long currentTick) {
		return (int) Math.max(1L, this.cleanupTick - currentTick);
	}
}
