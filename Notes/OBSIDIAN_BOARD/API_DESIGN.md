# MR-Portal API Design

Placeholder for the future MR-Portal public API design.

This file belongs in `MR-portal/Notes/OBSIDIAN_BOARD/` because the API is implemented inside the base MR-Portal jar.

Current intended direction:

- The API will live inside `mr-portal.jar`.
- Addons will register teleport handlers through `MRPortalApi`.
- The base mod must not check specific addon mod ids.
- The base mod must not depend on addon jars.
- The base mod keeps ownership of waypoint, item, cost, and cooldown rules.
- Addons control teleport execution style and visuals.
- Base MR-Portal API notes live under `MR-portal/Notes/`.
- Chrono addon design, addon architecture, and addon reports live under `Add-ons/Chrono/Notes/`.
- From the `MR-portal/` root, Chrono notes are at `../Add-ons/Chrono/Notes/`.
- Do not store addon design/report files in `MR-portal/Notes/`.
- Root-level `Notes/` is not used.
- No API is implemented in `PHASE_MRP_WORKSPACE_02_FIX_NOTES_LAYOUT`.

## Chrono Scaffold Phase

- `PHASE_MRP_CHRONO_01_ADDON_SCAFFOLD_AUDIT_OR_CREATE` created a separate Chrono Fabric addon scaffold.
- Chrono compiles against the built base jar from `../../MR-portal/build/libs/`.
- Chrono imports the public base API classes from `mr-portal.jar`; it does not copy them.
- The Fabric dependency id in Chrono metadata is `mr-portal`, matching the base `fabric.mod.json`.
- Chrono handler registration is deferred until Chrono execution is implemented, because a high-priority placeholder handler that returns `false` would intercept paid teleport requests and fail them.

## Chrono Execution MVP

- `PHASE_MRP_CHRONO_03_IMPLEMENT_CHRONO_EXECUTION_MVP` enables Chrono handler registration after adding a Chrono-owned execution path.
- Base MR-Portal still owns validation, payment, cooldowns, staff/scroll detection, and waypoint ownership before calling the handler.
- Chrono now owns a minimal server session manager, S2C effect packets, a client particle effect manager, delayed teleport timing, and cleanup.
- `ChronoPortalTeleportHandler.startTeleport(context)` returns `true` only after a Chrono session is stored and effect packets are sent.
- `usesDefaultPreviewSpark()` remains `false`, so Chrono is responsible for preview/execution visuals when active.

## Chrono Runtime Validation

- `PHASE_MRP_CHRONO_03B_EXECUTION_MVP_RUNTIME_VALIDATION` confirms the technical readiness of the Chrono MVP.
- Build success confirms that the Chrono addon correctly links against the base `mr-portal.jar`.
- Static audit verifies that Chrono's handler priority (100) correctly overrides the base handler (0).
- Networking and session management follow standard Fabric patterns to ensure stability and thread safety.
- Handlers are verified to have no side effects on base payment/cooldown logic.

## Chrono Documentation

- `PHASE_MRP_CHRONO_DOCS_1_0_0_ALPHA_README_CHANGELOGS` provides user-facing documentation for the 1.0.0-alpha release.
- English and Russian READMEs explain the integration with MR-Portal and the installation requirements.
- Changelogs document the initial MVP feature set while maintaining honest expectations regarding placeholder visuals.
- Build stability is verified against the documentation changes.

## Chrono 1.1.0 Visual/Timing Refinement

- `PHASE_MRP_CHRONO_04_REFINE_CHRONO_VISUALS_AND_TIMING` implements a structured visual flow.
- The teleport execution is split into three phases: **Windup**, **Activation**, and **Fade**.
- The server communicates the exact teleport delay to the client for precise synchronization of the activation pulse.
- Visuals are improved while maintaining the original handler-based architecture and base-owned resource validation.

- Session cleanup and resource consumption are confirmed to be regression-free.

## Chrono 1.1.0 Player Aura

- `PHASE_MRP_CHRONO_04D_ADD_TELEPORT_PLAYER_OUTLINE_AURA` adds a player-centric visual layer to the teleport animation.
- A particle-based aura is attached to the teleporting player, consisting of height-specific rings and a vertical spiral.
- The aura is purely decorative and does not interact with vanilla status effects or scoreboard teams.
- Activation triggers a secondary particle burst around the player's body to signal the moment of dimension shift.


