package com.mentality.mrportalchrono;

import com.mentality.mrportalchrono.client.ChronoClientEffectManager;
import com.mentality.mrportalchrono.client.ChronoClientNetworking;
import net.fabricmc.api.ClientModInitializer;

public final class ChronoPortalClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		ChronoClientEffectManager.register();
		ChronoClientNetworking.register();
	}
}
