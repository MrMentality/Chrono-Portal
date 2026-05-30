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
