package com.mentality.mrportalchrono.mixin;

import com.mentality.mrportal.config.MRPortalConfigManager;
import com.mentality.mrportal.network.MRPortalNetworking;
import com.mentality.mrportal.portal.PendingTeleportManager;
import com.mentality.mrportal.portal.TeleportRequestService;
import com.mentality.mrportal.util.ModTranslation;
import com.mentality.mrportal.waypoint.WaypointData;
import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = PendingTeleportManager.class, remap = false)
public abstract class PendingTeleportManagerMixin {

	@Shadow public abstract boolean hasActiveSession(ServerPlayer player);
	@Shadow public abstract boolean hasPendingFavoriteActivation(ServerPlayer player);

	/**
	 * Bypasses the queue for handlers that do not use the default preview spark,
	 * triggering the teleport activation immediately.
	 */
	@Inject(method = "queueFavoriteTeleport", at = @At("HEAD"), cancellable = true)
	private void chrono$bypassQueue(ServerPlayer player, WaypointData destination, boolean infinite, boolean useScroll, boolean defaultPreviewCreated, CallbackInfoReturnable<Boolean> cir) {
		if (this.hasActiveSession(player) || this.hasPendingFavoriteActivation(player)) {
			player.displayClientMessage(ModTranslation.get("message.mr_portal.portal_active"), true);
			cir.setReturnValue(false);
			return;
		}

		if (!defaultPreviewCreated) {
			TeleportRequestService.activateQueuedQuickFavorite(
				player.server,
				player,
				destination,
				infinite,
				useScroll,
				PendingTeleportManager.calculateSourcePortalCenter(player, MRPortalConfigManager.get()),
				player.getYRot()
			);
			cir.setReturnValue(true);
		}
	}
}
