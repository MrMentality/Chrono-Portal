# PHASE_MRP_CHRONO_04D_ADD_TELEPORT_PLAYER_OUTLINE_AURA

## Status
STATUS: PASS_PLAYER_AURA_BUILD_ONLY_MANUAL_PENDING

## Description
Add a visible player outline/aura effect during Chrono teleport wind-up/activation.

## Goals
- [x] Design a particle-based aura around the player body.
- [x] Implement the aura in `ChronoClientEffectManager`.
- [x] Ensure the aura follows visual phases (Wind-up, Activation, Fade).
- [x] Verify that the base mod remains untouched.

## Key Changes
- **Player Aura**: Implemented using three concentric rings (feet, waist, head) and a rising vertical spiral of particles.
- **Activation Pulse**: Added a player-centric burst of flash and spark particles at the moment of teleportation.
- **Phasing**: The aura intensifies during wind-up and tapers off during the fade phase.

## Links
- [Player Aura Report](../../REPORTS&AUDITS/PHASE_MRP_CHRONO_04D_ADD_TELEPORT_PLAYER_OUTLINE_AURA_REPORT.md)
