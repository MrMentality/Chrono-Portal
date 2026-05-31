package com.mentality.mrportalchrono;

import com.mentality.mrportal.api.MRPortalApi;
import com.mentality.mrportalchrono.session.ChronoTeleportSessionManager;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class ChronoPortal implements ModInitializer {
	public static final String MOD_ID = "chrono_portal";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ChronoTeleportSessionManager.register();
		MRPortalApi.registerTeleportHandler(new ChronoPortalTeleportHandler());
		LOGGER.info("Chrono Portal initialized with teleport handler registration enabled");
	}
}
