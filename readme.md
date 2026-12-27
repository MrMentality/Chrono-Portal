<div align="center">

<img src="docs/assets/chrono-portal.webp" alt="Chrono Portal" width="96" />

# Chrono Portal

**A ring of sparks, a moment held still, then your next waypoint.**

![Minecraft](https://img.shields.io/badge/Minecraft-1.20.1-558B2F?style=flat-square)
![Fabric](https://img.shields.io/badge/Loader-Fabric-DBB68B?style=flat-square)
[![GitHub Releases](https://img.shields.io/badge/GitHub-Releases-24292F?style=flat-square&logo=github)](https://github.com/MrMentality/Chrono-Portal/releases)
[![Modrinth](https://img.shields.io/badge/Modrinth-Project-1BD96A?style=flat-square&logo=modrinth)](https://modrinth.com/mod/mentalitys-chrono-portal)

[Русский](docs/README.ru.md) · [Changelog](docs/releases/1.3.0.md) · [Build from source](docs/BUILD.md)

</div>

Chrono Portal is a Fabric addon for [MR Portal](https://github.com/MrMentality/MR-Portal). Select a waypoint in the usual menu or use **Quick Favorite**. Chrono changes the journey, not the destination: MR Portal still handles waypoint ownership, dimension restrictions, costs and staff cooldowns.

## How a jump feels

1. **Wind-up.** Rings form around your feet, waist and head while a spiral rises. You stay in place until the jump.
2. **Jump.** The rift flashes, an amethyst chime sounds at the source, and a chorus-fruit sound marks your arrival.
3. **Fade.** The particles disperse. The departure effect is anchored to your body, so it can fill the centre of your view. The particle sequence is sent to the travelling player, not broadcast to everyone nearby.

The menu uses MR Portal’s `portalOpenDelay`; Quick Favorite uses `quickFavoritePortalDelayTicks`. Both are in ticks. **Quick Favorite starts the wind-up immediately**, not the teleport itself. There is no separate Chrono delay to set.

## Installation

1. Use Minecraft **1.20.1**, Java **17+**, Fabric Loader **0.18.4+** and [Fabric API](https://modrinth.com/mod/fabric-api).
2. Install [MR Portal 2.3.0](https://modrinth.com/mod/mr-portal/version/bpZ5E5zH) or a compatible later release. Chrono is not a standalone waypoint mod.
3. Put `chrono-portal-1.3.0.jar` from [Modrinth](https://modrinth.com/mod/mentalitys-chrono-portal) or [GitHub Releases](https://github.com/MrMentality/Chrono-Portal/releases/tag/1.3) in `mods/` beside the base mod. For multiplayer, install on the server and on each client. Do not install the `-sources.jar`.

[Documentation](docs/README.md) · [Report an issue](https://github.com/MrMentality/Chrono-Portal/issues) · [License: GPL-3.0-only](LICENSE)
