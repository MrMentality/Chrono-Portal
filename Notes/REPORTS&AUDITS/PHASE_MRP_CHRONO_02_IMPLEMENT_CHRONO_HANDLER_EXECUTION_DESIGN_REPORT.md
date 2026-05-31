# PHASE_MRP_CHRONO_02_IMPLEMENT_CHRONO_HANDLER_EXECUTION_DESIGN - IMPLEMENT_CHRONO_HANDLER_EXECUTION_DESIGN

## Status

STATUS: PASS_DESIGN_AND_SCAFFOLD_COMPILES

## Goal

Design the Chrono Portal handler execution path before enabling handler registration.

## Audit findings

- Current handler registration status: deferred. Chrono source has no `registerTeleportHandler` call.
- Base API sufficiency: sufficient for handler registration, selection, request context inspection, and preview-spark opt out; insufficient for Chrono to safely invoke base default portal execution through public API.
- Base mod id / namespace note: Fabric dependency id is `mr-portal`; base Java/API namespace uses `mr_portal`; Chrono handler namespace remains `chrono_portal`.
- Build strategy: Chrono compiles against the local built base jar from `../../MR-portal/build/libs/mr-portal-*.jar`.

## Design decision

Registration remains deferred.

The selected implementation direction is independent Chrono execution, with a documented optional base API fallback if duplication becomes too risky. Chrono cannot safely use the base default execution path from public API today because default execution depends on internal `WaypointDataView`, `WaypointData`, and `PendingTeleportManager` details. Registering the current placeholder handler would be unsafe because base commits payment before `startTeleport(context)`.

## Required execution model

- Handler priority: `100`, higher than base default priority `0`.
- `usesDefaultPreviewSpark()`: `false`; Chrono owns preview and teleport visuals.
- `canStartTeleport(context)`: perform only lightweight, pre-payment checks. Do not consume pearls, scrolls, cooldowns, or mutate state.
- `startTeleport(context)`: create and store a real Chrono server session, send create packets, schedule the teleport/effect path, and return `true` only after startup succeeds.
- Success/failure contract: once payment has been committed by base, normal recoverable failures must already have been rejected by `canStartTeleport`. Active `startTeleport` must not return `false` after payment except for unrecoverable startup failure.
- Payment timing: base owns payment, cooldown, staff/scroll detection, same-dimension rules, and waypoint ownership before handler execution.

## Missing base API, if any

Chrono can proceed with an independent MVP without base edits.

Optional missing base APIs for a safer fallback/wrapper model:
- `MRPortalApi.startDefaultPortalTeleport(MRPortalTeleportContext context)`
- A public executor/session helper that can start a paid portal session from `MRPortalTeleportContext` without exposing mutable base waypoint internals.
- A public visual/session extension point if base-owned sessions should support addon visual styles.

## Proposed Chrono MVP

- Source effect: Chrono-owned source wind-up at `context.sourcePos()` and `context.sourceYaw()`.
- Destination effect: Chrono-owned destination portal/effect at `context.waypoint()` coordinates.
- Delay/timing: short wind-up, teleport at activation tick, close effects after completion/timeout.
- Server packet/session tracking: Chrono session manager keyed by player UUID/session UUID, registered on Fabric server tick.
- Client render manager: Chrono client initializer and effect manager that receives create/close packets and renders Chrono visuals.
- Teleport moment: server validates player/session state, teleports to destination level/waypoint coordinates, then closes or transitions effects.
- Cleanup: expire sessions on completion, timeout, death, disconnect, invalid player, invalid destination level, or dimension mismatch before activation.
- GUI/quick favorite compatibility: GUI can use the same session start path. Quick favorite requires Chrono-owned preview behavior because `usesDefaultPreviewSpark()` is false.

## Files inspected

- `settings.gradle`
- `build.gradle`
- `gradle.properties`
- `src/main/resources/fabric.mod.json`
- `src/main/java/com/mentality/mrportalchrono/ChronoPortal.java`
- `src/main/java/com/mentality/mrportalchrono/ChronoPortalTeleportHandler.java`
- `../../MR-portal/src/main/java/com/mentality/mrportal/api/MRPortalApi.java`
- `../../MR-portal/src/main/java/com/mentality/mrportal/api/MRPortalTeleportHandler.java`
- `../../MR-portal/src/main/java/com/mentality/mrportal/api/MRPortalTeleportContext.java`
- `../../MR-portal/src/main/java/com/mentality/mrportal/api/MRPortalTeleportActivator.java`
- `../../MR-portal/src/main/java/com/mentality/mrportal/api/MRPortalWaypointView.java`
- `../../MR-portal/src/main/java/com/mentality/mrportal/portal/DefaultPortalTeleportHandler.java`
- `../../MR-portal/src/main/java/com/mentality/mrportal/portal/TeleportRequestService.java`
- `../../MR-portal/src/main/java/com/mentality/mrportal/portal/PendingTeleportManager.java`
- `../../MR-portal/src/main/java/com/mentality/mrportal/portal/PortalSession.java`
- `../../MR-portal/src/client/java/com/mentality/mrportal/client/render/ClientPortalEffectManager.java`

## Files changed

- `src/main/java/com/mentality/mrportalchrono/ChronoPortal.java`
- `src/main/java/com/mentality/mrportalchrono/ChronoPortalTeleportHandler.java`
- `Notes/OBSIDIAN_BOARD/CHRONO_HANDLER_EXECUTION_DESIGN.md`
- `Notes/REPORTS&AUDITS/PHASE_MRP_CHRONO_02_IMPLEMENT_CHRONO_HANDLER_EXECUTION_DESIGN_REPORT.md`

## Validation

- Chrono compileJava: passed.
- Chrono build: passed.
- Grep checks: handler registration remains absent from Chrono source; `usesDefaultPreviewSpark` remains present; `return false` appears in the unregistered placeholder `startTeleport` and in `usesDefaultPreviewSpark`.
- Base untouched check: base git status remained clean.

## Risks

- Handler registration is still deferred, so Chrono has no runtime teleport behavior yet.
- Independent execution duplicates session/networking responsibilities unless a future base API helper is added.
- Runtime validation is pending.
