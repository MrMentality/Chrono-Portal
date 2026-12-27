# PHASE_MRP_CHRONO_06_AUDIT_AND_IMPLEMENT_1_3_0_FIXES - AUDIT_AND_IMPLEMENT_1_3_0_FIXES

## Status
STATUS: PASS_1_3_0_FIXES_BUILD_ONLY_MANUAL_VALIDATION_REQUIRED

## Goal
Start Chrono Portal 1.3.0 with targeted fixes after the stable 1.2.0 release.

## Baseline
- previous stable version 1.2.0
- new target version 1.3.0
- base requirement MR-Portal 2.3.0+

## Implementation plan
- **Fix A: Source rift alignment**: Adjust client-side visual anchor for source effects to follow the player body instead of staying at a fixed offset in front. This ensures the portal "wraps" the player.
- **Fix B: Movement lock polish**: Increase the teleport-back threshold from 0.001D to 0.01D to reduce potential jitter during the wind-up phase.
- **Deferred Fixes**: Nearby player visibility (tracking) is deferred to ensure 1.3.0 remains a safe targeted fix release.

## Version audit
- **Chrono version**: 1.3.0
- **Base version**: 2.3.0

## Files changed - base
None.

## Files changed - Chrono
- `gradle.properties`: Updated version to 1.3.0.
- `src/main/java/com/mentality/mrportalchrono/session/ChronoTeleportSessionManager.java`: Increased movement lock threshold to 0.01D.
- `src/client/java/com/mentality/mrportalchrono/client/ChronoClientEffectManager.java`: Implemented rift/player alignment in `spawnParticles`.

## Source rift alignment summary
- **Previous behavior**: The source rift rings appeared in front of the player (at the `sourcePos` calculated by the base mod).
- **New behavior**: If the effect is a `source` effect and the local player is valid, the visual anchor for rift particles (spirals, rings, smoke) is set to the player's current body coordinates.
- **Server change**: NONE. The server still stores the original `sourcePos` for teleport logic.
- **Client change**: Visual-only anchor adjustment in `ChronoClientEffectManager`.

## Movement lock summary
- **Polished**: Threshold increased to 0.01D.
- **Behavior**: Continues to zero delta movement and reset fall distance during wind-up.
- **Unlock**: Automatic after teleport or session closure.

## Timing behavior preservation
- **GUI delay**: Synchronized with base `portalOpenDelay`.
- **Quick favorite delay**: Synchronized with base `quickFavoritePortalDelayTicks`.
- **Packet sync**: Exact delay continues to be communicated to the client for animation scaling.

## Teleport behavior preservation
- **Payment**: Unchanged (MR-Portal owned).
- **Cooldown**: Unchanged (MR-Portal owned).
- **Scroll consumption**: Unchanged (MR-Portal owned).
- **Handler registration**: Unchanged (Priority 100).
- **Visuals/Aura**: 1.1.0/1.2.0 visual logic is preserved and enhanced by the alignment fix.

## Validation
- **Base build**: PASS.
- **Chrono build**: PASS.
- **Grep checks**: 1.3.0 version and alignment logic confirmed.
- **Base untouched**: PASS.
- **Manual validation**: REQUIRED.

## Release docs gate
- Final 1.3.0 docs not created.
- Release docs pending manual runtime validation of the new alignment feel.

## Remaining risks
- Visual overlap: The source rift and player aura now perfectly overlap. This should be checked for "clutter" in-game.

## Next recommended phase
PHASE_MRP_CHRONO_06B_RUNTIME_VALIDATE_1_3_0_FIXES
