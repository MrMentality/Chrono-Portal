# Chrono Portal 1.3.0 Changelog

## Summary
Stable release with finalized visual alignment and timing logic.

## Added
- **Source Rift Alignment**: Rift visuals are now anchored to the player body for better visual integration.
- **Movement Lock Polish**: Adjusted lock threshold for smoother behavior.
- **Quick Favorite Timing Fix**: Bypassed queue delay for custom handlers, resulting in immediate, consistent teleport start times.

## Preserved from 1.2.0
- Phased teleportation visuals (Windup, Activation, Fade).
- Dynamic timing synchronization with MR-Portal config.
- Player aura implementation.
- MR-Portal owned payment, cooldown, and resource logic.

## Known Limitations
- **Source Rift Placement**: The Chrono rift appears centered in front of the player's camera path.
- **Nearby Player Tracking**: Visual effects are primarily optimized for the teleporting player's perspective.

## Compatibility
- Minecraft 1.20.1
- Fabric
- Requires MR-Portal 2.3.0+
