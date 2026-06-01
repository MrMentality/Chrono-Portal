# PHASE_MRP_CHRONO_05_BALANCE_DELAY_GUI_VS_QUICK_FAVORITE_1_2_0 - BALANCE_CHRONO_DELAY_GUI_VS_QUICK_FAVORITE_FOR_1_2_0

## Status
STATUS: PASS_1_2_0_DELAY_BALANCE_BUILD_ONLY_MANUAL_PENDING

## Goal
Start Chrono Portal 1.2.0 by fixing teleport timing balance between normal GUI teleports and quick favorite teleports.

## Version audit
- **Previous version**: 1.1.0
- **New version**: 1.2.0
- **Jar path**: `build/libs/chrono-portal-1.2.0.jar`

## Timing audit
- **Base portalOpenDelay**: 60 ticks
- **Base quickFavoritePortalDelayTicks**: 30 ticks
- **Previous Chrono delay**: 30 ticks (all paths)
- **New GUI delay**: 60 ticks (matches base)
- **New Quick Favorite delay**: 30 ticks

## Files changed
- `gradle.properties`: Updated version to 1.2.0.
- `src/main/java/com/mentality/mrportalchrono/session/ChronoTeleportSessionManager.java`:
    - Added `GUI_TELEPORT_DELAY_TICKS` (60) and `QUICK_FAVORITE_TELEPORT_DELAY_TICKS` (30).
    - Implemented `teleportDelayTicks(MRPortalTeleportContext context)` helper.
    - Updated `startSession` to use the dynamic delay.

## Implementation summary
- **Constants**: Explicitly defined separate delays for GUI and Quick Favorite paths.
- **Session tick calculation**: The teleport moment (`teleportTick`) and cleanup moment (`cleanupTick`) are now derived from the context-specific delay.
- **Packet/Client delay sync**: The server continues to send the calculated `teleportDelayTicks` to the client.
- **Visual/aura adaptation**: Client-side visuals (particle radius, swirl speed, aura phases) automatically scale with the provided delay, ensuring smooth animations regardless of whether it's a 30-tick or 60-tick wind-up.

## Teleport behavior preservation
- **Payment**: Unchanged (MR-Portal owned).
- **Cooldown**: Unchanged (MR-Portal owned).
- **Scroll consumption**: Unchanged (MR-Portal owned).
- **Handler registration**: Priority 100 registration maintained.
- **Player aura**: 1.1.0 player aura correctly scales with the new timings.

## Release docs gate
- No final 1.2.0 README/changelog finalized in this phase.
- Release documentation is currently pending runtime validation of the new timing feel.

## Validation
- `compileJava`: PASS
- `compileClientJava`: PASS
- `build`: PASS
- Jar path: `build/libs/chrono-portal-1.2.0.jar`
- `grep checks`: PASS (Split delays and versioning verified).
- `base untouched`: PASS (Clean git status).

## Remaining risks
- **Total perceived delay**: Quick favorite uses a 30-tick Chrono delay on top of the base mod's own 30-tick queue delay. This results in a total 60-tick (3 second) delay for quick favorite, which should be evaluated for "feel" during runtime testing.
- **Manual timing feel**: Pending in-game testing.

## Next recommended phase
PHASE_MRP_CHRONO_05B_1_2_0_DELAY_BALANCE_RUNTIME_VALIDATION
