# PHASE_MRP_WORKSPACE_03_SPLIT_BASE_AND_ADDON_NOTES

## Short name
SPLIT_BASE_AND_ADDON_NOTES

## Goal
Split base MR-Portal notes from Chrono/addon notes after the previous workspace layout correction placed active addon architecture under `MR-portal/Notes/`.

## Ownership rule

- Base MR-Portal notes live under `MR-portal/Notes/`.
- Chrono Portal addon notes live under `Add-ons/Chrono/Notes/`.
- Future addon notes live under `Add-ons/<AddonName>/Notes/`.
- Root-level `Notes/` is forbidden for active project tracking.

## Chrono identifiers

- Repository: `MrMentality/Chrono-Portal`
- Mod id: `chrono_portal`
- Package: `com.mentality.mrportalchrono`
- Relative path from Chrono to base MR-Portal: `../../MR-portal/`

## Report path
`Add-ons/Chrono/Notes/REPORTS&AUDITS/PHASE_MRP_WORKSPACE_03_SPLIT_BASE_AND_ADDON_NOTES_REPORT.md`

## Next phase recommendation
PHASE_MRP_API_01_AUDIT_TELEPORT_FLOW
