package com.mentality.mrportalchrono;

import com.mentality.mrportal.api.MRPortalTeleportContext;
import com.mentality.mrportal.api.MRPortalTeleportHandler;
import net.minecraft.resources.ResourceLocation;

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
		return true;
	}

	@Override
	public boolean startTeleport(MRPortalTeleportContext context) {
		ChronoPortal.LOGGER.warn("Chrono teleport execution is not implemented yet; registration should remain deferred");
		return false;
	}

	@Override
	public boolean usesDefaultPreviewSpark() {
		return false;
	}
}
