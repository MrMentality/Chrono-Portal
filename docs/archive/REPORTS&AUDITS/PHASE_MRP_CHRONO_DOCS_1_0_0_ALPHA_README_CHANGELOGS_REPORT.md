# PHASE_MRP_CHRONO_DOCS_1_0_0_ALPHA_README_CHANGELOGS - CREATE_1_0_0_ALPHA_README_AND_CHANGELOGS

## Status
STATUS: PASS_DOCS_CREATED

## Goal
Create/update user-facing documentation for Chrono Portal 1.0.0-alpha.

## Version audit
- current gradle.properties version: `1.1.0`
- fabric.mod.json version mode: uses `${version}` from gradle.
- whether metadata changed: No changes made. Current working tree version `1.1.0` is kept, while documentation describes the `1.0.0-alpha` MVP release state.

## Files created/updated
- `readme.md` (New)
- `readme_ru.md` (New)
- `changelog_1.0.0-alpha.md` (New)
- `changelog_ru_1.0.0-alpha.md` (New)

## README summary
English and Russian README files detailing the addon's purpose, status (1.0.0-alpha), requirements, installation steps, and changes to the MR-Portal teleport flow.

## Changelog summary
English and Russian changelog files for the first alpha release, listing added features (session manager, networking, placeholder effects) and limitations.

## Validation
- `grep` checks: PASS. Files correctly mention 1.0.0-alpha, MVP status, and placeholder visuals.
- `build` result: PASS. Metadata integrity is preserved.

## Known wording decisions
- Alpha/MVP: Explicitly stated that this is an early release.
- Visuals not final: Clearly warned that current effects are placeholders.
- MR-Portal base still owns payment/validation: Documented the responsibility split between the base mod and the addon.

## Next recommended phase
PHASE_MRP_CHRONO_04_REFINE_CHRONO_VISUALS_AND_TIMING
