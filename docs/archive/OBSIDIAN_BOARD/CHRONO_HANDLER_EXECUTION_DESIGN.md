# Chrono Handler Execution Design

## Phase

PHASE_MRP_CHRONO_02_IMPLEMENT_CHRONO_HANDLER_EXECUTION_DESIGN

## Decision

Chrono handler registration stays deferred.

The current public MR-Portal API is enough to identify, prioritize, and inspect a teleport request, but it is not enough to safely start the existing base portal/session flow from Chrono. Base commits payment before `MRPortalTeleportHandler.startTeleport(context)`, so Chrono must only be registered once `startTeleport` can always either start a valid Chrono execution path and return `true`, or reject earlier in `canStartTeleport` before payment.

## Option Evaluation

### Option A - Independent Chrono execution flow

Chosen as the next Chrono-side implementation direction.

Pros:
- No base source edit is required.
- Chrono owns its visual style and can keep `usesDefaultPreviewSpark()` false.
- The handler can return `true` only after creating its own tracked execution/session.

Cons:
- Chrono must implement server-side session tracking, networking, teleport timing, and cleanup.
- It must avoid duplicating base payment, cooldown, staff, scroll, and waypoint ownership rules.

### Option B - Public default execution helper in base

Useful fallback direction, but not available now.

Example missing API:
- `MRPortalApi.startDefaultPortalTeleport(MRPortalTeleportContext context)`

This would let Chrono wrap the default base session when needed, but it requires a base API phase.

### Option C - Public lower-level session API in base

Potential future base API if addon visuals should share base session mechanics.

Example missing API:
- `MRPortalApi.startPortalSession(MRPortalTeleportContext context, MRPortalVisualStyle visualStyle)`
- or `MRPortalTeleportExecutor.startPortalSession(context, sourcePos, yaw, destinationVisualOptions)`

This couples addon visuals to base session concepts and should be designed deliberately.

### Option D - Registration deferred

Chosen for this phase.

Pros:
- Current addon remains safe when installed.
- No paid teleport can be intercepted by a placeholder that returns `false`.

Cons:
- No Chrono runtime behavior yet.

### Option E - Dev/test-only registration

Not chosen for now.

It could help test handler selection later, but it adds config complexity and still must not ship enabled by default.

## Required Execution Model

- Handler id: `chrono_portal:chrono_portal`.
- Handler priority: `100`, higher than base default priority `0`.
- `usesDefaultPreviewSpark()`: `false`, because Chrono owns preview and execution visuals.
- `canStartTeleport(context)`: only lightweight checks that can reject before payment. It must not consume resources.
- `startTeleport(context)`: must create and track a real Chrono teleport session, send required packets, schedule the teleport moment, and return `true` only after that setup succeeds.
- After base commits payment, `startTeleport(context)` must not return `false` for normal recoverable conditions. Those checks belong in `canStartTeleport`.
- Chrono must not consume pearls, scrolls, cooldowns, or mutate base waypoint storage.

## Minimal Safe Chrono MVP

Server side:
- Add a Chrono session manager keyed by player UUID and session UUID.
- On `startTeleport(context)`, create a session containing source dimension, `context.sourcePos()`, `context.sourceYaw()`, destination dimension, waypoint coordinates, creation tick, and close tick.
- Return `true` only after the session is stored and create packets are sent.
- Tick sessions from a Fabric server tick event registered by Chrono.
- Teleport the owner at the configured Chrono moment if the player is valid and still eligible for the already-started session.
- Clean up sessions on player disconnect, death, dimension mismatch before activation, completion, or timeout.

Client side:
- Add Chrono-owned packets for session create/update/close.
- Add a Chrono client effect manager and client initializer.
- Render source and destination effects using Chrono visuals, not base preview spark.
- Remove/close effects when the session completes or expires.

Timing:
- Use a short source wind-up.
- Spawn source effect first.
- Spawn destination effect early enough for remote clients in that dimension.
- Teleport at the session activation tick.
- Keep effects alive for a close window after teleport.

GUI and quick favorite:
- GUI requests call `startTeleport(context)` directly after base validation/payment.
- Quick favorite requests use base preview selection first; because Chrono returns `usesDefaultPreviewSpark() == false`, Chrono must provide its own preview/effect path before registration is enabled.
- `context.quickTeleport()`, `context.useScroll()`, and `context.activator()` should affect visual/audio flavor only. Base owns validation and payment.

## Missing Base API

Chrono cannot safely call base default execution through public API today.

Missing optional fallback API:
- Public method to start the base default paid portal execution from `MRPortalTeleportContext`.
- Public method or exported type that converts `MRPortalWaypointView` into a base executable session without exposing mutable waypoint internals.

These are not required if Chrono implements the independent MVP above, but they would reduce duplication and provide a safe fallback.
