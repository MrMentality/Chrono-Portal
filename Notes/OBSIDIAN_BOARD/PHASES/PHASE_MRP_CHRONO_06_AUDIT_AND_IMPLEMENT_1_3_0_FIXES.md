# PHASE_MRP_CHRONO_06_AUDIT_AND_IMPLEMENT_1_3_0_FIXES

## Status
STATUS: PASS_1_3_0_FIXES_BUILD_ONLY_MANUAL_VALIDATION_REQUIRED

## Description
Start Chrono Portal 1.3.0 with targeted fixes, focusing on source rift alignment and movement lock polish.

## Goals
- [x] Audit 1.2.0 stable baseline.
- [x] Align source rift visuals with the player body.
- [x] Polish movement lock threshold to reduce jitter.
- [x] Update version to 1.3.0.

## Key Changes
- **Rift Alignment**: Shifted rift particle anchors to the player body for source-side effects.
- **Lock Polish**: Increased position reset threshold to 0.01D.
- **Version**: Bumped to 1.3.0 in `gradle.properties`.

## Links
- [1.3.0 Fixes Report](../../REPORTS&AUDITS/PHASE_MRP_CHRONO_06_AUDIT_AND_IMPLEMENT_1_3_0_FIXES_REPORT.md)
