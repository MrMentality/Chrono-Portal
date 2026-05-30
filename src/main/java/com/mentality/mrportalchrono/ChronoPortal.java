package com.mentality.mrportalchrono;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class ChronoPortal implements ModInitializer {
	public static final String MOD_ID = "chrono_portal";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		// Registration intentionally deferred until Chrono execution is implemented.
		LOGGER.info("Chrono Portal initialized with teleport handler registration deferred");
	}
}
