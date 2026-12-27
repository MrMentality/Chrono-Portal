# Chrono Portal Addon Architecture

This file belongs to the Chrono addon notes board.

## Ownership

- Addon root: `Add-ons/Chrono/`
- Addon notes: `Add-ons/Chrono/Notes/`
- Reports and audits: `Add-ons/Chrono/Notes/REPORTS&AUDITS/`
- Board files: `Add-ons/Chrono/Notes/OBSIDIAN_BOARD/`
- Base MR-Portal root from Chrono: `../../MR-portal/`

## Identity

- Repository: `MrMentality/Chrono-Portal`
- Mod id: `chrono_portal`
- Package: `com.mentality.mrportalchrono`

## Dependency Direction

Chrono Portal is planned as a standalone Fabric addon that depends on the base MR-Portal mod.

- Chrono depends on `mr-portal`.
- The base MR-Portal mod must not depend on Chrono.
- The base MR-Portal mod must not check Chrono-specific mod ids.
- Chrono should use the base `MRPortalApi` once that API exists inside `mr-portal.jar`.
- Chrono controls addon-specific teleport execution style and visuals.
- Base MR-Portal keeps ownership of waypoint, item, cost, cooldown, and ownership rules.

## Notes Policy

Do not store Chrono architecture or design docs under `MR-portal/Notes/`. Keep base API docs under `MR-portal/Notes/` because the API is implemented in the base mod.
