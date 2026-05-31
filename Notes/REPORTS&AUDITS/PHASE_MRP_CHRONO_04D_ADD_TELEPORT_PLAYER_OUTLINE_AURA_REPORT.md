# PHASE_MRP_CHRONO_04D_ADD_TELEPORT_PLAYER_OUTLINE_AURA - ADD_PLAYER_OUTLINE_AURA_TO_1_1_0_VISUALS

## Status
STATUS: PASS_PLAYER_AURA_BUILD_ONLY_MANUAL_PENDING

## Goal
Add a visible player outline/aura effect during Chrono teleport wind-up/activation.

## Version audit
- Current `gradle.properties`: `mod_version=1.1.0`
- `fabric.mod.json`: uses `${version}`

## Design decision
- **Design**: Particle-based body aura (Option A).
- **Reason**: Safest and most lightweight implementation that provides a high-quality visual "charge up" feeling without the complexity or potential instability of entity shaders or custom render layers in the 1.20.1 environment.

## Files changed
- `src/client/java/com/mentality/mrportalchrono/client/ChronoClientEffectManager.java`:
    - Added `spawnPlayerAura` method.
    - Integrated aura spawning into the client tick loop.
    - Added a player-centric particle burst in `onActivation`.

## Player outline/aura summary
- **Visibility**: Active during **Wind-up** (30 ticks) and briefly during **Fade** (20 ticks post-activation).
- **Shapes**: 
    - Three horizontal rings of particles at feet, waist, and head heights.
    - A rising vertical spiral around the player body.
- **Particles**:
    - Wind-up: `ELECTRIC_SPARK` and `REVERSE_PORTAL`.
    - Activation/Fade: `ENCHANT` and `FLASH`.
- **Cleanup**: Aura logic is tied to the `ChronoEffect` lifecycle; it disappears automatically when the session is closed.
- **Perspective**: Visible in both first-person and third-person (third-person recommended for full effect).

## Teleport behavior preservation
- **Payment**: Unchanged (handled by MR-Portal).
- **Cooldown**: Unchanged (handled by MR-Portal).
- **Scroll Consumption**: Unchanged (handled by MR-Portal).
- **Timing**: preserved at 30-tick wind-up.
- **Handler**: Priority 100 registration maintained.

## Validation
- `compileJava`: PASS
- `compileClientJava`: PASS
- `build`: PASS
- `grep checks`: PASS (No 1.2.0 references, no illegal vanilla effect usage).
- `base untouched`: PASS (Git status clean).

## Remaining risks
- Visual "clutter" if many players teleport simultaneously (not an issue for MVP target).
- Manual in-game check pending to confirm aesthetic "feel".

## Next recommended phase
PHASE_MRP_CHRONO_04E_PLAYER_AURA_RUNTIME_VALIDATION
