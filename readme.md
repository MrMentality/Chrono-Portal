# Chrono Portal

Chrono Portal is a Fabric 1.20.1 addon for Mentalitys | MR Portal. It replaces the default MR-Portal teleport execution with a Chrono-style delayed teleport session and placeholder alpha effects.

## Status
- Current documented release: 1.1.0
- Refined visual/timing behavior over 1.0.0-alpha
- Teleport execution works
- Visuals include distinct Wind-up, Activation, and Fade phases
- Runtime behavior has been checked by the developer, but broader testing is recommended

## Requirements
- Minecraft 1.20.1
- Fabric Loader
- Fabric API
- Mentalitys | MR Portal 2.3.0+
- Java 17
- Cloth Config / ModMenu (if required by MR-Portal base)

## Installation
1. Install MR-Portal base jar.
2. Install Chrono Portal jar.
3. Put both in the `mods/` folder.
4. **Note:** Chrono Portal cannot be used without MR-Portal.

## What it changes
- Registers a high-priority MR-Portal teleport handler.
- Disables MR-Portal default preview spark through `usesDefaultPreviewSpark=false`.
- Uses Chrono-owned server session tracking.
- Sends Chrono start/end effect packets.
- Performs delayed teleport after a short wind-up (30 ticks).
- Uses placeholder client particle/sound effects.

## What MR-Portal still owns
- Waypoint ownership.
- GUI validation.
- Same-dimension rules.
- Item/staff/scroll detection.
- Ender pearl payment.
- Scroll consumption.
- Staff cooldown.
- Quick favorite activation path.

## Current MVP limitations
- Visuals are not final.
- Effects are simple placeholder particles/sounds.
- Effects are currently sent mainly to the teleporting player.
- Source/destination tracking for nearby players is future work.
- Timing/animation style will be refined later.

## Usage
- Use MR-Portal normally.
- Create/select waypoint in MR-Portal GUI.
- Use Portal Staff / Teleport Scroll / Infinite Staff.
- Chrono takes over the teleport execution when installed.
- Quick favorite should also use Chrono execution.

## Build
To build the project:
```bash
JAVA_HOME=/usr/lib/jvm/java-21-openjdk ./gradlew build
```
Note: Target compatibility is Java 17, but Java 21 is used for the build environment in this workspace.

## Source
https://github.com/sqwiziiy/Chrono-Portal
