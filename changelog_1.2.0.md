# Chrono Portal 1.2.0 Changelog

## Summary
Stable release with balanced timing, movement locking, and finalized 1.1.x visuals.

## Added
- **Movement Lock**: Players are now anchored to their position during the wind-up phase.
- **Dynamic Timing Synchronization**: The addon now reads `portalOpenDelay` and `quickFavoritePortalDelayTicks` directly from the base MR-Portal configuration.
- **Movement Enforcement**: Prevents jumping or drifting during the teleport preparation.
- **Player Aura**: Structured particle rings and spirals follow the teleporting player (from 1.1.x).

## Fixed
- **Quick Favorite Timing**: Fixed the "almost instant" teleport behavior by aligning with base mod timing expectations.
- **Field Consistency**: Fixed internal session property naming for better stability.

## Known Limitations
- **Source Rift Placement**: The Chrono rift appears centered in front of the player's camera path rather than at a fixed offset.
- **Nearby Player Tracking**: Visual effects are primarily optimized for the teleporting player's perspective.

## Compatibility
- Minecraft 1.20.1
- Fabric
- Requires MR-Portal 2.3.0+
