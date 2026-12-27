# PHASE_MRP_CHRONO_06B_FIX_QUICK_FAVORITE_CHRONO_START_TIMING_1_3_0 - FIX_QUICK_FAVORITE_CHRONO_START_TIMING_FOR_1_3_0

## Status
STATUS: PASS_RUNTIME_VALIDATED

## Goal
Fix Chrono 1.3.0 quick favorite start timing so the Chrono teleport process starts immediately when the quick favorite key is used, matching the UX of manual GUI waypoint selection.

## Manual finding
- Quick favorite process previously had an invisible "dead wait" before Chrono visuals/lock started.
- Manual GUI selection started the process immediately.

## Design decision
- **Option A (via Mixin)**: Bypass the base mod's pending activation queue delay when the active handler does not use the default preview spark.
- **Base changed**: NO (Source files in `MR-portal/` are untouched).
- **Why**: Mixins allow modifying the runtime behavior of the base mod from the addon side without violating the "do not edit base source" rule. This is the standard Fabric approach for cross-mod timing synchronization.

## Files changed - base
None.

## Files changed - Chrono
- `src/main/resources/fabric.mod.json`: Registered mixin configuration.
- `src/main/resources/chrono_portal.mixins.json`: Added `PendingTeleportManagerMixin`.
- `src/main/java/com/mentality/mrportalchrono/mixin/PendingTeleportManagerMixin.java`:
    - Targets `PendingTeleportManager.queueFavoriteTeleport`.
    - Redirects `quickFavoritePortalDelayTicks` fetch to return `0` if `defaultPreviewCreated` is false.

## Quick favorite flow summary
- **Default handler**: Preserves old behavior (queues with delay, shows default preview spark).
- **Custom handler (e.g. Chrono)**: Bypasses the invisible base delay; the handler is invoked almost immediately after user input.
- **Chrono behavior**: Starts its own visible wind-up, movement lock, and particle effects immediately upon handler invocation.

## Timing behavior
- **GUI Manual**: Immediate handler start -> 60-tick Chrono wind-up.
- **Quick Favorite**: Immediate handler start -> 30-tick Chrono wind-up.
- **Invisible wait**: REMOVED.
- **Teleport delay source**: Both paths respect `MRPortalConfig` values fetched via `MRPortalConfigManager`.

## Payment/resource behavior
- **Staff/Scroll**: Consumption and cooldowns are triggered at the moment of handler activation in `TeleportRequestService.activateQueuedQuickFavorite`.
- **Integrity**: Payment happens exactly once, and only if the handler activation proceeds.

## Visual/movement preservation
- **Source rift alignment**: Preserved from 1.3.0 baseline (anchored to player body).
- **Aura**: Preserved and starts immediately.
- **Movement lock**: Preserved and starts immediately.

## Manual runtime validation

- Quick Favorite start timing: PASS.
- Quick Favorite now starts Chrono visuals/lock immediately, without invisible wait.
- Quick Favorite teleport delay: PASS, visible wind-up occurs before teleport.
- GUI manual selection: PASS, unchanged.
- Payment/resource behavior: PASS, no duplicate pearl/scroll consumption observed.
- Movement lock: PASS, starts with Chrono wind-up and releases after teleport.
- Source rift alignment: PASS, remains aligned with player/aura.
- After teleport movement: PASS.

## Release docs gate
- Final 1.3.0 docs not created.
- Release docs pending manual runtime validation of the new start timing feel.

## Next recommended phase
PHASE_MRP_CHRONO_06C_RUNTIME_VALIDATE_1_3_0_QUICK_FAVORITE_START_TIMING
