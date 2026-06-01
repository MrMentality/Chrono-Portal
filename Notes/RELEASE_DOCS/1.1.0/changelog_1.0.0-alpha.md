# Chrono Portal 1.0.0-alpha Changelog

## Summary
First working alpha/MVP release of Chrono Portal.

## Added
- Fabric addon scaffold.
- Dependency on Mentalitys | MR Portal.
- Chrono Portal mod metadata.
- MR-Portal teleport handler implementation.
- High-priority handler registration.
- Chrono-owned server teleport sessions.
- Session manager with server tick processing.
- Delayed teleport timing (30 ticks).
- Chrono networking packets:
  - `chrono_portal:chrono_effect_start`
  - `chrono_portal:chrono_effect_end`
- Client networking receiver.
- Client placeholder effect manager.
- Minimal particle/sound feedback.
- Cleanup on completion, timeout, invalid player/world, or server stopping.
- Support for GUI teleport path.
- Support for quick favorite path through MR-Portal routing.

## Preserved from MR-Portal
- Base payment/cooldown/resource validation.
- Scroll consumption.
- Ender pearl payment.
- Same-dimension restrictions.
- Waypoint ownership.
- Quick favorite base validation.

## Known limitations
- Visuals are placeholder and not final.
- Effect broadcasting/tracking for nearby players is limited.
- Timing and animation style are basic.
- Broader runtime testing is still needed.

## Compatibility
- Minecraft 1.20.1
- Fabric
- Requires MR-Portal 2.3.0+

## Notes
- This alpha is not the final Chrono visual design.
- Future versions will refine visuals, timing, and player tracking.
