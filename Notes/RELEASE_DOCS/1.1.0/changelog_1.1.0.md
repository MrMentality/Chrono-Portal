# Chrono Portal 1.1.0 Changelog

## Summary
Refinement of visuals and timing.

## Added
- New visual phases: Wind-up, Activation, and Fade.
- Structured spiral/ring particle effects.
- Distinct particle types for source and destination.
- Activation pulse effect (flash and burst).
- Refined sound triggers (Amethyst and Chorus triggers).
- Enhanced networking to synchronize teleport timing with the client.

## Improved
- Particle radius now dynamic (shrinks during wind-up, expands during fade).
- Swirl speed and particle density optimized for better "chrono-rift" feeling.
- Server-side timing constants exposed for easier refinement.

## Preserved from MR-Portal
- Base payment/cooldown/resource validation.
- Scroll consumption and ender pearl payment.
- Same-dimension restrictions and waypoint ownership.

## Known limitations
- Nearby-player tracking is still limited (mainly focused on the teleporting player).
- Final custom renderer/config planned for future releases.

## Compatibility
- Minecraft 1.20.1
- Fabric
- Requires MR-Portal 2.3.0+
