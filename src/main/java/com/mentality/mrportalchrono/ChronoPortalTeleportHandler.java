package com.mentality.mrportalchrono;

import com.mentality.mrportal.api.MRPortalTeleportContext;
import com.mentality.mrportal.api.MRPortalTeleportHandler;
import com.mentality.mrportalchrono.session.ChronoTeleportSessionManager;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;

public final class ChronoPortalTeleportHandler implements MRPortalTeleportHandler {
	public static final ResourceLocation ID = new ResourceLocation(ChronoPortal.MOD_ID, "chrono_portal");

	@Override
	public ResourceLocation id() {
		return ID;
	}

	@Override
	public int priority() {
		return 100;
	}

	@Override
	public boolean canStartTeleport(MRPortalTeleportContext context) {
		if (context == null || context.player() == null || context.server() == null || context.waypoint() == null || context.sourcePos() == null) {
			return false;
		}
		if (!context.player().isAlive()) {
			return false;
		}
		ServerLevel destinationLevel = context.server().getLevel(context.waypoint().dimension());
		return destinationLevel != null;
	}

	@Override
	public boolean startTeleport(MRPortalTeleportContext context) {
		return ChronoTeleportSessionManager.get(context.server()).startSession(context);
	}

	@Override
	public boolean usesDefaultPreviewSpark() {
		return false;
	}
}
