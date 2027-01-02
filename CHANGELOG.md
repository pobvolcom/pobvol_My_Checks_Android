# Changelog

All notable changes to **pobvol My Checks** are documented in this file.

## [Unreleased]

### Security

- **Manual-only CSV import (`MainActivity`, `MainViewModel`, `AppStorageManager`,
  `SettingsMenuScreen`, `CsvImportProgressDialog`)**: disabled automatic CSV import on app launch
  so files placed in `Download/pobvolMyChecks/import/` are never processed without explicit user
  action; renamed the Settings menu entry *CSV Import Log* to **CSV Import** (*CSV-Import* /
  *Importación CSV* / *Import CSV*), which opens the import dialog listing pending `.csv` filenames
  (without reading file contents), lets the user start the import via **Start Import**, and keeps
  direct access to **Open CSV Import Log**.
- **Hardened SQLite database import (`SqlExporter`, `MainViewModel`)**: routed both local backup
  and URI database imports through staged validation (`importDatabaseFromStream`) that copies the
  input to a temporary cache file, verifies the SQLite 3 magic header and `PRAGMA quick_check`,
  checks required core tables, and strictly rejects embedded SQLite `TRIGGER` and `VIEW` objects
  before touching the live database.
- **Hardened SQL export escaping & filenames (`SqlExporter`)**: escaped all ID columns in addition
  to string values, stripped NUL bytes and comment-breaking newlines from SQL headers, formatted
  non-finite `Double` values (`NaN`/`Infinity`) as `NULL`, and sanitized generated export, photo,
  and PDF attachment filenames against path traversal.
- **Disabled Android cloud auto-backups (`AndroidManifest.xml`, `data_extraction_rules.xml`,
  `backup_rules.xml`)**: set `android:allowBackup="false"` and explicitly excluded all app storage
  domains from `<cloud-backup>` / `<full-backup-content>` to enforce 100% local-only storage at the
  OS level.

### Added

- **Security unit tests (`SqlExporterSecurityTest`)**: added 7 unit tests covering SQL literal/ID
  escaping, comment header sanitization, non-finite number formatting, path-safe filename
  sanitization, SQLite 3 header checks, and schema validation (trigger/view rejection and core table
  checks).

### Changed

- **Unified `###` heading structure & updated technical specs in user help (`help_de.md`,
  `help_en.md`, `help_es.md`, `help_fr.md`)**: standardized `###` subheadings across all four
  languages without duplicate anchor slugs, updated *Technology / Architecture* (DataStore,
  Multiplatform Markdown Renderer, CameraX & on-device ML Kit Barcode Scanning, SAF/`DocumentFile`,
  realistic 40–70 MB / ~60 MB APK storage requirements), and aligned license subsections and
  copyright lines.
- **Updated READMEs, `SECURITY.md`, and `PRIVACY_POLICY.md`**: replaced *Minimum Requirements* in
  `README.md`, `README.de.md`, `README.es.md`, and `README.fr.md` with the synced
  *Technology / Architecture* section (including *Minimum Requirements*), updated `SECURITY.md`
  (version policy, SQL/DB import protections, disabled cloud backup), and refreshed
  `PRIVACY_POLICY.md` (PDF attachments, CSV imports/logs, `FileProvider`, on-device ML Kit, and
  disabled cloud backup).

## [27.0101.2] - 2027-01-01

### Added

- **Long-press drag-and-drop reordering for Checkpoints/Questions & Text Blocks** (`DragDropReorder`,
  `ChecklistQuestionsScreen`, `TextBlocksScreen`, `MainViewModel`, `TextBlockDAO`,
  `TextBlockRepository`, localized in `EN`, `DE`, `ES`, `FR`): long-press and hold any card to
  visually mark it (primary border, elevated shadow, subtle scale, haptic feedback) and drag it to
  a new position with smooth neighbor animations, live `#sortno` preview, edge auto-scrolling, and
  a single batch Room update on drop, while keeping the up/down arrow buttons available.
- **Unit tests (`DragDropReorderTest`)**: added unit tests covering list moves, midpoint swap
  thresholds, variable-height offset adjustments, boundary checks, and oscillation prevention.

### Changed

- **Restructured localized user help (`help_de.md`, `help_en.md`, `help_es.md`, `help_fr.md`)**:
  consolidated all answer-type usage details directly under *Checkpoints / Questions*, streamlined
  *Perform Inspection* without duplicates, added `add-checkpoint-question.png` screenshots across
  all four languages (including refreshed German question dialog screenshots), standardized folder
  path formatting, and documented long-press drag-and-drop reordering for both Checkpoints/Questions
  and Text Blocks.
- **Language-scoped sequential text-block reordering (`MainViewModel`, `TextBlockDAO`)**: updated
  `moveTextBlockUp` and `moveTextBlockDown` to filter by the active text block language and persist
  sequential `1..N` `sortno` values atomically via batch `updateTextBlocks`.
- **Updated demo database (`app/src/main/assets/demo_db.sqlite3`)**: refreshed bundled sample data
  to match the latest terminology.

## [27.0101.1] - 2027-01-01

### Changed

- **Unified terminology across UI, documentation, and landing pages (`EN`, `DE`, `ES`, `FR`)**:
  standardized all strings (`values/strings.xml`, `values-de/strings.xml`, `values-es/strings.xml`,
  `values-fr/strings.xml`), localized user help files (`help_de.md`, `help_en.md`, `help_es.md`,
  `help_fr.md`), READMEs (`README.md`, `README.de.md`, `README.es.md`, `README.fr.md`), and GitHub
  Pages landing pages (`docs/index.html`, `docs/de.html`, `docs/es.html`, `docs/fr.html`) around
  consistent terms:
  - **DE**: *Meine Listen / Liste*, *Meine Einträge / Eintrag*, *PDF-Protokolle / PDF-Protokoll*,
    and *CSV-Import-Log*.
  - **EN**: *My Lists / List*, *My Entries / Entry*, *PDF logs / PDF log*, and *CSV Import Log*.
  - **ES**: *Mis listas / Lista*, *Mis entradas / Entrada*, *Informes PDF / Informe PDF*, and
    *Registro de importación CSV*.
  - **FR**: *Mes listes / Liste*, *Mes entrées / Entrée*, *Rapports PDF / Rapport PDF*, and
    *Journal d'importation CSV*.
- **Updated localized screenshots (`DE`, `EN`, `ES`, `FR`)**: refreshed screenshots across
  `help/images/{de,en,es,fr}/` to match the new terminology and removed obsolete
  `help/images/es/pdf-report-es.png`.
- **Updated PDF screenshot links on GitHub Pages (`docs/es.html`, `docs/fr.html`)**: replaced
  outdated `pdf-report-es.png` / `pdf-report-fr.png` references with the current `pdf.png`
  screenshots to match `docs/index.html`, `docs/de.html`, and all help/README files.
- **Streamlined source file copyright headers**: updated the copyright notice across 86 Kotlin,
  Gradle, Android resource, manifest, properties, and testplan HTML files to match the simplified
  Android Studio copyright profile, and removed HTML/XML comment headers from `docs/*.html` and
  `docs/sitemap.xml`.

## [26.3112.1] - 2026-12-31

### Changed

- **Localized user help & screenshots (`DE`, `EN`, `ES`, `FR`)**: updated `help_de.md`,
  `help_en.md`, `help_es.md`, and `help_fr.md`, added dedicated settings dialog screenshots across
  all four languages, refreshed existing PNG screenshots, and removed obsolete legacy `.jpg` images.
- **README layout & screenshot alignment**: restructured feature tables, aligned screenshots with
  descriptions, and separated logs and PDF screenshots across `README.md`, `README.de.md`,
  `README.es.md`, and `README.fr.md`.

### Fixed

- **Social preview banner (`help/images/pobvolMyChecksSocialMedia.jpg`)**: updated the banner image
  and fixed text typos (`sql`, `GPS Location`, `Notes & Text Blocks`).

## [26.2812.2] - 2026-12-28

### Added

- **Per-display-mode & per-card-type typography customization** (`SettingsRepository`,
  `SettingsRepositoryImpl`, `SettingsExporter`, `DisplaySettingsScreen`, `Theme`, `ChecklistItem`,
  `SubmissionItem`, `StartScreen`, `SubmissionsOverviewScreen`, `FillChecklistScreen`,
  `ChecklistQuestionsScreen`, localized in `EN`, `DE`, `ES`, `FR`): configure independent title/text
  colors, font scales, and bold styles for **Light**, **Dark**, and **Custom** modes across
  **Checklist**, **Logs**, and **Other** card types, with full settings export/import support.
- **Per-question reset action (`FillChecklistScreen`, `SubmissionDetailScreen`)**: added a reset
  icon (`RestartAlt`) to editable question cards to clear the answer value, answer notes, photo
  attachment (resetting `pictureSize` to `medium`), and PDF attachment back to empty/null (localized
  in `EN`, `DE`, `ES`, `FR`).
- **CSV Import Log viewer controls (`SettingsMenuScreen`)**: added a **Line wrap** toggle and
  persisted **Zoom Out / Zoom In** text size controls (`55%–205%`) to the CSV Import Log dialog,
  together with a larger default font size for better legibility.
- **Multilingual GitHub Pages landing site**: added localized landing pages with `sitemap.xml`,
  `robots.txt`, and Google Search Console verification.
- **Unit tests**: added `CardTypographySettingsTest` and `AppLogManagerTest` covering per-card-type
  typography settings and CSV Import Log storage/management.

### Changed

- **CSV Import Log file name & location (`AppLogManager`, `AppStorageManager`)**: renamed the log
  file to `CSV-Import-Log.log` and stored it directly in the import folder
  (`Download/pobvolMyChecks/import/CSV-Import-Log.log` via SAF/Downloads with internal fallback),
  updating all localized user help files (`help_de.md`, `help_en.md`, `help_es.md`, `help_fr.md`).
- **Question & notes field layout (`FillChecklistScreen`, `SubmissionDetailScreen`)**: moved
  question action icons to the left and the `x / 500` character counter to the right with tighter
  vertical spacing beneath inputs, and right-aligned the `x / 500` counter below all notes fields.
- **Unified entry & header labels (`EN`, `DE`, `ES`, `FR` & localized user help)**: renamed *Fill
  Out Checklist* → **Add Entry** (*Eintrag hinzufügen*), *Edit Log / Edit Submission* → **Edit
  Entry** (*Eintrag bearbeiten*), *Submission Details* → **General Data** (*Allgemeine Daten*), and
  *Select log from checklist* → **Select entry** (*Eintrag wählen*).
- **Updated SQLite database schema diagram (`help/images/sqlite-db-schema-pobvol-my-checks.jpg`)**:
  regenerated the `1920×1080` ER diagram for Room Schema **v15** covering all 10 tables (including
  localized `categories` with `UNIQUE (category, language)`), all 4 cascading foreign keys, and a
  dedicated reference panel documenting stored option values (`displayInOverview` including CR/LF
  modes, `sortInOverview`, type-specific `options`, answer value formats, and `pictureSize`).

## [26.2812.1] - 2026-12-28

### Added

- **Required-questions progress bar (`FillChecklistScreen`, `SubmissionDetailScreen`)**: added a
  live, animated progress bar (`RequiredQuestionsProgressSection`) directly inside the checklist
  title header card (below the title and status) showing how many required questions have already
  been answered (`answered / total (percent%)`, localized in `EN`, `DE`, `ES`, `FR`). Switches to
  green with a check icon once all required questions are answered and hides automatically if a
  checklist has no required questions.
- **Unit tests**: added `RequiredQuestionsProgressTest` covering required-question progress
  calculation (ignoring section headers and optional questions, full completion, and zero-required
  edge cases).

### Changed

- **Clarified CSV Import Log labels (`EN`, `DE`)**: renamed the *App Log* settings entry, dialog
  title, button, and messages to **CSV Import Log** / **CSV-Import-Log**.
- **Updated documentation & banner**: restructured and aligned the *Key Features* overview across
  all localized help files (`help_de.md`, `help_en.md`, `help_es.md`, `help_fr.md`) and READMEs
  (`README.md`, `README.de.md`, `README.es.md`, `README.fr.md`), and updated the social preview
  banner image to `help/images/pobvolMyChecksSocialMedia.jpg`.

## [26.2712.2] - 2026-12-27

### Added

- **Lookup from linked checklist (`FormulaOperation.LOOKUP`)**: added a new calculation mode for
  `formula` questions (`FormulaUtil`, `AddEditQuestionDialog`, `ChecklistQuestionsScreen`,
  `FillChecklistScreen`, `SubmissionDetailScreen`, localized in `EN`, `DE`, `ES`, `FR`):
  - Select a question of type **Other checklist** (e.g., `Kunde`) and any field from its linked
    source checklist (e.g., `KDNR`, `Adresse`, `Stundensatz`) to display that value automatically as
    a read-only calculated field (`Kunde → KDNR`).
  - Automatically updates or clears when the linked selection changes, supports chaining numeric
    lookup results into arithmetic formulas, and preserves the external source field reference when
    copying checklists.
- **Automatic sibling prefill for *Other checklist* selections (`OverviewSummaryUtil`)**: selecting
  a protocol in an *Other checklist* field now automatically fills other editable questions in the
  current checklist that share an identical question title (case-insensitive, including fields not
  shown in the source overview) in both `FillChecklistScreen` and `SubmissionDetailScreen`, updating
  or clearing stale auto-filled values on re-selection while preserving manually entered text.
- **Line breaks in submission overview summaries** (`OverviewSummaryUtil`, `AddEditQuestionDialog`,
  `MainViewModel`, `SqlExporter`): added **Yes – new line (Value only)** (`NEWLINE_VALUE`) and
  **Yes – new line (Title: Value)** (`NEWLINE_TITLE_VALUE`) directly to the **Display in submission
  overview** dropdown (no database schema migration required) so groups of answers (e.g., customer
  data and equipment data) start on separate lines, with full search and SQL backup/restore support.
- **Optional submission header control columns in CSV import (`CsvSubmissionImporter`)**: added
  support for `**inspector**`, `**location**`, `**date**` (ISO and localized date formats),
  `**notes**`, and `**status**` (`IN_PROGRESS`, `COMPLETED`, `SIGNED` and localized aliases) in CSV
  files, falling back to app defaults when omitted or blank and logging warnings on unrecognized
  date/status values.
- **Unit tests & sample CSV data**: added unit tests for sibling auto-fill and overview line breaks
  (`OverviewSummaryUtilTest`), `LOOKUP` formulas (`FormulaUtilTest`), and CSV header control columns
  (`CsvSubmissionImporterTest`), plus updated sample CSV files in `middleware/import_test/`
  (`tstKunden.csv`, `tstLeitern.csv`, `tstUVV-Leitern.csv`).

### Changed

- **Unlimited lines for submission overview summaries**: removed the 2-line truncation on submission
  overview cards (`SubmissionsOverviewScreen`) and in the *Other checklist* picker dialog
  (`FillChecklistScreen`) so the full concatenated overview string is always displayed.
- **Localized user help (`help_de.md`, `help_en.md`, `help_es.md`, `help_fr.md`)**: documented the
  `LOOKUP` formula option, automatic sibling prefill, unlimited/multi-line overview summaries, and
  optional CSV submission header columns (`**inspector**`, `**location**`, `**date**`, `**notes**`,
  `**status**`).

## [26.2712.1] - 2026-12-27

### Added

- **Unified Settings Menu (`SettingsMenuScreen`)**: replaced the legacy General Settings screen with
  an alphanumerically sorted (locale-aware) settings hub and dedicated dialogs for **Manage
  Database**, **Display Mode**, **Language**, **Inspector & Signature**, **Audio Feedback**,
  **Export Folder**, **Export Settings**, **Import Settings**, **Manage Categories**, **Display &
  Colors**, **PDF Report Designer**, **Text Blocks**, and **App Log** (fully localized in `EN`,
  `DE`, `ES`, `FR`).
- **Automatic CSV submission import** (`CsvSubmissionImporter`, `AppStorageManager`):
  - Automatically scans `Download/pobvolMyChecks/import/` on app startup (and after confirming the
    export folder) for pending `*.csv` files using `header` / `data` row markers and the `checklist`
    target column, with automatic delimiter detection (`;`, `,`, Tab) and UTF-8 / Windows-1252
    encoding fallback.
  - Supports optional `**key**`-based upserts: when a `**key**` column specifies a question title
    (e.g., `KDNR`), existing submissions for that checklist with the same key value are overwritten
    in place; otherwise new submissions are created.
  - Renames processed `<name>.csv` files to `<name>.csv.done` and logs full details to the App Log.
  - Added a live **CSV Import** progress and completion dialog (`CsvImportProgressDialog`) showing
    the current file and step, final counts (created, overwritten, answers, skipped, warnings,
    errors), and a direct **Open App Log** button.
- **Persistent local App Log (`AppLogManager`)**: records CSV import activity and warnings/errors to
  internal storage (`mychecks_app.log`), viewable and clearable via the **App Log** entry in the
  Settings Menu.
- **Startup Inspector check**: automatically opens the **Inspector** dialog on app start if no
  inspector name is set yet.
- Added unit tests for CSV parsing, character encoding fallback, and `**key**`-based overwrite logic
  (`CsvSubmissionImporterTest`).

### Changed

- **Navigation & Settings access**: streamlined the Dashboard menu and wired the top-bar Settings
  gear icon in both **My Checklists** (`ChecklistListScreen`) and **Submissions Overview**
  (`SubmissionsOverviewScreen`) directly to the unified **Settings Menu**.
- **PDF Report Designer (`PdfSettingsScreen`)**: removed the redundant **Signature** section now
  that inspector name and signature are managed together in Settings.
- **Settings dialogs button styling**: aligned active/inactive button emphasis across the **App
  Log**, **Preferred Display Mode**, and **Export Folder** dialogs (highlighting **Confirm Export
  Folder** only while unconfirmed, and **Close** once confirmed).
- **Single-choice (`combobox`) checkpoints**: removed automatic pre-selection of the first option in
  `FillChecklistScreen` and `SubmissionDetailScreen` so questions remain unanswered until explicitly
  selected by the user.

### Fixed

- **Submissions Overview search input (`SubmissionsOverviewScreen`)**: replaced live per-keystroke
  `StateFlow` binding with synchronous local input state and explicit search execution via the
  **Search** button or **Enter** key (IME Search and hardware Enter/NumPadEnter), eliminating cursor
  jumps and Backspace stutter while typing.

## [26.2512.1] - 2026-12-25

### Added

- **Configurable PDF table column headers** in the **PDF Report Designer**: users can now view and
  customize all three table header texts (**Pos**, **Checkpoint/Question**, **Result**) with a live
  preview of the blue PDF table header bar, automatic fallback to localized defaults when left
  blank, full JSON settings export/import (`mychecks_settings.json`), and rendering on both page 1
  and continuation pages (localized in `EN`, `DE`, `ES`, `FR`).
- **Language-dependent checklist categories** (Room database schema v15 with `Migration(14, 15)`):
  categories now use stable keys with localized titles across `EN`, `DE`, `ES`, and `FR`, including
  built-in **Master Data** (`MASTER_DATA`) and **Tasks** (`TASKS`) categories.

### Changed

- **Submissions Overview cards**:
  - Hid the redundant checklist title inside each submission card when opened from a specific
    checklist (already displayed in the screen header).
  - Rendered the overview answer summary string in the same clean plain-text style as protocol
    notes.
- **Large-screen & Desktop performance**:
  - Cached the multi-pass sky & clouds gradient in `CloudsBackground` into a size- and theme-keyed
    `ImageBitmap` (capped at `720px` longest edge) to avoid expensive per-frame shader redraws.
  - Hoisted `BoxWithConstraints` above the `LazyColumn` in `SubmissionsOverviewScreen` to eliminate
    per-item subcomposition while scrolling.
- Automatically pre-filled empty **Date** checkpoints with today's date when creating or editing a
  protocol.
- Hardened the PowerShell SQL import middleware (`middleware/import-sql-files/pss-import-sql-files.ps1`)
  with strict fail-fast error handling (`-bail`, explicit exit-code verification, and atomic dump
  generation).

### Fixed

- **SQL export completeness** (`SqlExporter`): added the missing `pos` and `timestamp` columns to
  exported `checklist_questions` statements and `location` to `checklist_submissions` so all table
  columns are included, and updated imported-database patching for Room schema v15.

## [26.2412.1] - 2026-12-24

### Added

- **User-defined Custom Theme** (`Custom`) alongside **System**, **Light**, and **Dark** modes
  across all theme selectors and Display & Colors settings, with real-time **Live Preview** and full
  JSON export/import support (`mychecks_settings.json`).
- Full-spectrum color presets plus an interactive **Choose Custom Color** dialog (Hue, Saturation,
  Brightness sliders and `#RRGGBB` hex input) in Custom Theme mode to configure:
  - Background and text colors for **Checklist Cards**, **Submission / Log Cards**, and **All Other
    Cards**.
  - Background and text colors for **Active Buttons & Selected Options** and **Inactive Buttons &
    Unselected Options**.
  - Background and text colors for **Input Fields** (editable text fields, checkboxes, and radio
    buttons).
  - Independent **Title** and **Text** colors, sizes (Small / Normal / Large / Extra Large), and
    weights (Normal / Bold).
- Full 4-language localization (`EN`, `DE`, `ES`, `FR`) for all new Custom Theme and color picker
  labels.

### Changed

- Wrapped the header filter and sort buttons on **My Checklists** and **Submissions Overview** in
  Material 3 cards matching the list cards below.

### Fixed

- Prevented long color-picker row labels in **Display & Colors** from squishing the trailing
  `Default` / hex indicator vertically on narrow screens.

## [26.2212.3] - 2026-12-23

### Added
- Direct action icons (**Answer Notes**, **Take Picture**, **Upload Picture**, **Upload PDF**) with Material 3 tooltips on the `x / 500` row for every checkpoint when filling or editing logs, showing only active/attached extras underneath.
- Searchable selection dialog with a live multi-word text filter at the top when picking **Text Blocks** or **Other checklist** entries.
- Character counter (`x / 500`) on the general protocol **Notes** field when creating or editing logs.
- Social preview banner (`help/images/social-preview.png`) at the top of all four user help files (`EN`, `DE`, `ES`, `FR`), rendered both on GitHub and offline inside the app.

### Changed
- Reduced the maximum text input limit for text responses, answer notes, and general protocol notes from 1,000 to **500 characters** (existing entries longer than 500 characters can still be shortened and exported cleanly).
- Updated the SQLite database schema diagram (`help/images/sqlite-db-schema-pobvol-my-checks.jpg`) to Room schema v14 (all 10 tables and cascading foreign keys).

## [26.2212.2] - 2026-12-22

### Added
- New **Other checklist** (`other_checklist`) checkpoint answer type so users can reuse overview summary strings from logs of another checklist (e.g., customers, machines, sites) with a single tap—respecting the source checklist's configured sort order and replacing the field value directly.
- GitHub issue templates, community health files (`CONTRIBUTING.md`, `CODE_OF_CONDUCT.md`, `SECURITY.md`, PR template), social preview banner, and `CHANGELOG.md`.

### Changed
- Renamed `gpl-3.0.txt` to `LICENSE` so GitHub detects GPL-3.0 automatically.
- Updated multilingual READMEs (`EN`, `DE`, `ES`, `FR`) with corrected APK filename (`pobvol-my-checks.apk`), fixed Obtainium setup instructions, complete localized screenshots, minimum requirements, and build-from-source instructions.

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
