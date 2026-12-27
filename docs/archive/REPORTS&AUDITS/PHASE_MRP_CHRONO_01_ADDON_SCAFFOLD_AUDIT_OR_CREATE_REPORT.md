# PHASE_MRP_CHRONO_01_ADDON_SCAFFOLD_AUDIT_OR_CREATE - ADDON_SCAFFOLD_AUDIT_OR_CREATE

## Status

STATUS: PASS_SCAFFOLD_COMPILES

## Goal

Audit the current Chrono addon workspace and create or repair the minimal Fabric addon scaffold so it can compile against the MR-Portal 2.3 base API.

## Roots

- Chrono root: `/home/mentality/scripts/java_minecraft_mod_prortal_from_mr/Add-ons/Chrono/`
- Base root: `/home/mentality/scripts/java_minecraft_mod_prortal_from_mr/MR-portal/`
- Relative base path: `../../MR-portal/`

## Audit findings

- Existing Chrono structure: repository existed on branch `main` with expected remote `sqwiziiy/Chrono-Portal`, but no source scaffold, Gradle files, or initial commit HEAD were present.
- Existing Chrono files were notes only under `Notes/`.
- Base API availability: all expected public API files were present under `../../MR-portal/src/main/java/com/mentality/mrportal/api/`.
- Base mod id: base `fabric.mod.json` uses `mr-portal`; base Java `MRPortal.MOD_ID` currently uses `mr_portal`.
- Build strategy chosen: local built jar dependency from `../../MR-portal/build/libs/mr-portal-*.jar`, excluding sources and dev jars.
- Base was modified: no. Base git status remained clean after validation.

## Files inspected

- Chrono `settings.gradle`, `build.gradle`, `gradle.properties`, `src/main/resources/fabric.mod.json`: missing before scaffold.
- Chrono `src/`: missing before scaffold.
- Base API: `MRPortalApi.java`, `MRPortalTeleportHandler.java`, `MRPortalTeleportContext.java`, `MRPortalTeleportActivator.java`, `MRPortalWaypointView.java`.
- Base metadata: `settings.gradle`, `build.gradle`, `gradle.properties`, `src/main/resources/fabric.mod.json`.
- Base handler/routing context: `MRPortal.java`, `DefaultPortalTeleportHandler.java`, `TeleportRequestService.java`.

## Files changed

- `settings.gradle`
- `build.gradle`
- `gradle.properties`
- `.gitignore`
- `gradlew`
- `gradlew.bat`
- `gradle/wrapper/gradle-wrapper.jar`
- `gradle/wrapper/gradle-wrapper.properties`
- `src/main/resources/fabric.mod.json`
- `src/main/java/com/mentality/mrportalchrono/ChronoPortal.java`
- `src/main/java/com/mentality/mrportalchrono/ChronoPortalTeleportHandler.java`
- `Notes/REPORTS&AUDITS/PHASE_MRP_CHRONO_01_ADDON_SCAFFOLD_AUDIT_OR_CREATE_REPORT.md`
- `Notes/OBSIDIAN_BOARD/PHASES/PHASE_MRP_CHRONO_01_ADDON_SCAFFOLD_AUDIT_OR_CREATE.md`
- `Notes/OBSIDIAN_BOARD/API_DESIGN.md`
- `Notes/OBSIDIAN_BOARD/chronoboard.canvas`

## Scaffold summary

- Gradle setup: Fabric Loom scaffold matching base Minecraft `1.20.1`, Fabric Loader `0.18.4`, Fabric API `0.92.7+1.20.1`, Java 17 target, Java 21-compatible Gradle wrapper.
- `fabric.mod.json`: `chrono_portal` id, `Chrono Portal` name, main entrypoint, and dependency on `mr-portal`.
- Entrypoint: `com.mentality.mrportalchrono.ChronoPortal`.
- Handler skeleton: `com.mentality.mrportalchrono.ChronoPortalTeleportHandler`.
- Registration enabled or deferred: deferred.
- Why: current base routing selects the highest-priority handler, commits payment, and fails the request if `startTeleport` returns `false`. Registering a placeholder high-priority Chrono handler would break teleport requests when the addon is installed.

## Validation

- Base build: `JAVA_HOME=/usr/lib/jvm/java-21-openjdk ./gradlew build` passed in `../../MR-portal/`.
- Chrono compileJava: `JAVA_HOME=/usr/lib/jvm/java-21-openjdk ./gradlew compileJava` passed.
- Chrono build: `JAVA_HOME=/usr/lib/jvm/java-21-openjdk ./gradlew build` passed.
- Grep checks: API imports only in Chrono handler; no copied base API classes; no `registerTeleportHandler` call in Chrono source; `usesDefaultPreviewSpark` present; `chrono_portal` identity present.
- Jar path: `build/libs/chrono-portal-0.1.0.jar`.

## Risks

- Addon handler is not active yet because registration is deferred.
- Real Chrono teleport visuals are not implemented yet.
- Runtime validation in Minecraft is pending.
- Base metadata has a Fabric id / Java `MOD_ID` mismatch (`mr-portal` vs `mr_portal`) that was only documented, not changed.

## Next recommended phase

PHASE_MRP_CHRONO_02_IMPLEMENT_CHRONO_HANDLER_EXECUTION_DESIGN
