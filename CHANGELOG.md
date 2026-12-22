# Changelog

All notable changes to **pobvol My Checks** are documented in this file.

## [Unreleased]

- Added new **Other checklist** (`other_checklist`) checkpoint answer type so users can reuse overview summary strings from logs of another checklist (e.g., customers, machines, sites) with a single tap—respecting the source checklist's configured sort order and replacing the field value directly.
- Renamed `gpl-3.0.txt` to `LICENSE` so GitHub detects GPL-3.0 automatically.
- Updated multilingual READMEs (`EN`, `DE`, `ES`, `FR`) with corrected APK filename (`pobvol-my-checks.apk`), fixed Obtainium setup instructions, complete localized screenshots, minimum requirements, and build-from-source instructions.
- Added GitHub issue templates, community health files (`CONTRIBUTING.md`, `CODE_OF_CONDUCT.md`, `SECURITY.md`, PR template), social preview banner, and `CHANGELOG.md`.

## [26.2212.1] - 2026-12-22

### Added
- Dark blue color presets for Dark Mode in Display & Colors settings.
- Minimum system requirements section in all four user help files (`DE`, `EN`, `ES`, `FR`).

### Changed
- Replaced the bitmap clouds background (`clouds.jpg`) with a pure Compose GPU-rendered sky gradient (0 MB bitmap RAM, Light & Dark theme adaptive).
- Significantly sped up saving logs and loading PDF icons in the submissions overview by querying Storage Access Framework (SAF) folders with a single `DocumentsContract` query and folder ID cache.
- Increased padding on header filter/sort chips across screens for better legibility.

### Fixed
- Prevented duplicate protocol creation when tapping Save multiple times by disabling the Save button with a progress indicator and guarding saves in `MainViewModel`.

## [26.2112.1] - 2026-12-21

### Added
- Persistent export folder selection via Android's Storage Access Framework (SAF) for PDFs, SQL exports, images, database backups, and settings.
- Settings JSON export and import (`mychecks_settings.json`).

### Changed
- Updated default Display & Colors theme settings and unified inactive/cancel button styling across dialogs.
- Reset status filter automatically when leaving the submissions overview screen.

## [26.1912.2] - 2026-12-19

### Changed
- Optimized Light and Dark mode readability and styling across screens and dialogs.

### Fixed
- Fixed data loss when editing checklist questions.

## [26.1712.1] - 2026-12-17

### Added
- New **GPS Coordinates** checkpoint type using Android's native `LocationManager` (no Google Play Services, strictly on-demand).
- New **Formula** checkpoint type for automated calculations between numeric/date fields.

## [26.1612.2] - 2026-12-16

### Changed
- Replaced the single *My Logs* dashboard card with **My Logs by Status** and **My Logs by Month** summary cards.

## [26.1312.1] - 2026-12-13

### Changed
- Migrated in-app user help from HTML to Markdown so the exact same help files render both inside the app and on GitHub.
