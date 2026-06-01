# PHASE_MRP_CHRONO_05_BALANCE_DELAY_GUI_VS_QUICK_FAVORITE_1_2_0

## Status
STATUS: PASS_1_2_0_DELAY_BALANCE_BUILD_ONLY_MANUAL_PENDING

## Description
Start Chrono Portal 1.2.0 by fixing teleport timing balance between normal GUI teleports and quick favorite teleports.

## Goals
- [x] Update mod version to 1.2.0.
- [x] Implement split teleport delays (60t GUI, 30t Quick Favorite).
- [x] Ensure visuals and aura adapt to dynamic delays.
- [x] Verify no regressions in payment or resource consumption.

## Key Changes
- **ChronoTeleportSessionManager**: Separate constants for GUI and Quick Favorite delays.
- **Timing Helper**: Added logic to determine delay from context.
- **Phased Visuals**: Preserved and verified to scale with new durations.

## Links
- [Timing Balance Report](../../REPORTS&AUDITS/PHASE_MRP_CHRONO_05_BALANCE_DELAY_GUI_VS_QUICK_FAVORITE_1_2_0_REPORT.md)
