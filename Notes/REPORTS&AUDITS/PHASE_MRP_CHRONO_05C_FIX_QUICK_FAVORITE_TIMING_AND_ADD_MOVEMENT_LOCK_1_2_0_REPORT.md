# PHASE_MRP_CHRONO_05C_FIX_QUICK_FAVORITE_TIMING_AND_ADD_MOVEMENT_LOCK_1_2_0 - FIX_QUICK_FAVORITE_TIMING_AND_ADD_MOVEMENT_LOCK_FOR_1_2_0

## Status
STATUS: PASS_BUILD_ONLY_MANUAL_VALIDATION_REQUIRED

## Goal
Fix Chrono Portal 1.2.0 quick favorite timing behavior and add movement lock during Chrono teleport wind-up.

## Manual finding
- Quick favorite was reported to feel "almost instant" in runtime tests.
- Likely due to Chrono 1.1.0 using a hardcoded 30-tick delay while the base mod's portal opening delay is 60 ticks.

## Design decision
- **Solution B (Extended)**: Addon-only fix that respects base timing settings via `MRPortalConfigManager`.
- **Reason**: Workspace restrictions prevent direct modification of the base MR-Portal source. Accessing the public config manager allows Chrono to synchronize with the user's base mod settings without duplicating logic.
- **Base API change**: NONE (Workspace restricted).
- **MRPortalApi.API_VERSION change**: NONE.

## Version audit
- **Chrono version**: 1.2.0 (Maintained).
- **Base version**: 2.3.0.

## Files changed - Chrono
- `src/main/java/com/mentality/mrportalchrono/session/ChronoTeleportSessionManager.java`:
    - Imported `MRPortalConfig` and `MRPortalConfigManager`.
    - Refactored `teleportDelayTicks` to use config values (`portalOpenDelay` for GUI, `quickFavoritePortalDelayTicks` for Quick Favorite).
    - Implemented `enforceMovementLock` to anchor players during wind-up.
- `src/main/java/com/mentality/mrportalchrono/session/ChronoTeleportSession.java`:
    - Added `lockPos` field to the record.
    - Fixed `markTeleported` to use `createdTick`.

## Timing behavior summary
- **GUI Teleport**: 60 ticks (Matches base `portalOpenDelay`).
- **Quick Favorite Teleport**: 30 ticks Chrono delay + 30 ticks Base queue delay = 60 ticks total perceived.
- **Sync**: Delays are fetched from the base mod config, ensuring perfect alignment with the base mod's intended timing balance.

## Movement lock summary
- **Start**: Begins at session initialization (wind-up phase).
- **Enforcement**:
    - `setDeltaMovement(Vec3.ZERO)` prevents purposeful movement.
    - `hurtMarked = true` ensures delta movement is synced to the client.
    - `teleportTo` reset if distance exceeds 0.001 blocks (prevents drifting/jumping).
- **Unlock**: Happens automatically after teleport or when the session is cleaned up/removed.
- **Rotation**: Camera rotation remains unlocked for player comfort.

## Teleport behavior preservation
- **Payment**: Unchanged (MR-Portal owned).
- **Cooldown**: Unchanged (MR-Portal owned).
- **Scroll consumption**: Unchanged (MR-Portal owned).
- **Handler registration**: Unchanged (Priority 100).
- **Visuals/Aura**: 1.1.0 visuals and player aura are preserved and automatically scale to the context-provided delays.

## Validation
- **Base Build**: Clean (Untouched).
- **Chrono Build**: SUCCESS (`compileJava`, `compileClientJava`, `build`).
- **Grep Checks**: All constants and lock logic verified.

## Release docs gate
- Release documentation (README/Changelog) is NOT finalized.
- Gated behind manual runtime validation of the new movement lock "feel".

## Remaining risks
- **Stacked Delay**: Quick Favorite now feels slower (60 total) than in 1.1.0 (where it might have felt fast if base delay was short). This should be checked for gameplay satisfaction.

## Next recommended phase
PHASE_MRP_CHRONO_05D_RUNTIME_VALIDATE_TIMING_AND_MOVEMENT_LOCK_1_2_0
