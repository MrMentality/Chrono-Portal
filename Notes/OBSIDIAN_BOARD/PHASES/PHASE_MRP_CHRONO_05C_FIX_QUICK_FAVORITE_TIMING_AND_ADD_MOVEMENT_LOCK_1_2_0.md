# PHASE_MRP_CHRONO_05C_FIX_QUICK_FAVORITE_TIMING_AND_ADD_MOVEMENT_LOCK_1_2_0

## Status
STATUS: PASS_BUILD_ONLY_MANUAL_VALIDATION_REQUIRED

## Description
Fix Chrono Portal 1.2.0 quick favorite timing behavior and add movement lock during Chrono teleport wind-up.

## Goals
- [x] Integrate `MRPortalConfigManager` to synchronize timing with base mod.
- [x] Fix Quick Favorite "almost instant" behavior by respecting config delays.
- [x] Implement movement lock (position anchoring) during teleport wind-up.
- [x] Ensure visuals and player aura scale correctly with new timings.

## Key Changes
- **Timing Fix**: GUI now uses 60 ticks, Quick Favorite uses 30 ticks (Chrono side), aligning with MR-Portal expectations.
- **Movement Lock**: Players are anchored to their start position using `setDeltaMovement` and `teleportTo` reset if they drift.

## Links
- [Timing Fix & Lock Report](../../REPORTS&AUDITS/PHASE_MRP_CHRONO_05C_FIX_QUICK_FAVORITE_TIMING_AND_ADD_MOVEMENT_LOCK_1_2_0_REPORT.md)
