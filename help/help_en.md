🌐
**Language:** [English](help_en.md) | [Deutsch](help_de.md) | [Español](help_es.md) | [Français](help_fr.md)

<img src="./images/pobvolMyChecksSocialMedia.jpg" width="100%" alt="pobvol My Checks Banner">

# ✅ pobvol My Checks - User Help

<img src="./images/pobvol_my_checks.png" width="100" alt="Logo"> With the Android app **pobvol My
Checks**, you can easily and quickly create custom checklists with
checkpoints and questions, and then record the results of inspections and other activities and
output them as PDF reports. All captured data is automatically backed up in SQL files. Data
structures do not need to be programmed in databases with great effort. German, English, Spanish,
and French are supported.
The app is Free Software and is published and provided as open source via GitHub.
The app was developed with Google Android Studio, Gemini, and Antigravity.

---

## ✨ Key Features

* 📋 **[Dashboard](#dashboard)**
  * Start screen for accessing your lists and data (logs)
  * Bar charts show the number of your logs by status and by month

* 📋 **[My Checklists](#my-checklists)**
  * Quickly and easily create your own lists (customers, ladders, machines, UVV inspections, etc.)
  * Quick access to your lists by category (Master Data, UVV, Health, etc.)
  * Filter your lists by title and description

* 📋 **[Checkpoints / Questions](#checkpoints--questions)**
  * Structure your list using checkpoints (thematic sections)
  * Add questions (fields) with the following input types: free text, number, date, date & time,
    yes/no checkbox, single and multiple choice from freely definable options, NFC tags, QR codes,
    GPS coordinates, simple calculations, and reusing data from another list
  * Define whether inputs are required or optional and whether they should be displayed in the
    overview and in charts
  * Configure how the overviews should be sorted
  * Flexibly and easily adjust the order of checkpoints and questions

* 🔍 **[Perform Inspection](#perform-inspection)**
  * Record the results of inspections and other activities (adding and updating master data, etc.)
  * A progress bar in the header area shows at any time how many required questions have already
    been answered
  * Add notes per question/field, insert predefined text blocks, or attach a PDF document (e.g.
    receipts)
  * Take a photo per question/field or upload an image from your gallery
  * Scan QR codes and NFC tags or capture GPS coordinates
  * Once data has been entered for all required questions/fields, the app automatically creates a
    PDF document and backs up the data in an SQL file

* 🔍 **[My Logs](#my-logs)**
  * Review captured data in PDF documents with images, attached PDF receipts, and digital inspection
    badges
  * Digitally sign completed logs and evaluate recorded numeric values in charts
  * Filter the overviews by processing status (In process, Completed, Signed)
  * Search the overviews by inspector, location, date, and highlighted questions/answers
  * Change the sorting of the overviews – whenever needed

* 🔗 **[Data Import via Deep Links](#deep-links)**
  * Launch the app via `pobvolmychecks://fill?...` (or `mychecks://fill?...`)
  * Start data capture directly in a selected list
  * Pass data for inspector, location, date, notes, and other questions/fields

* 📥 **[Data Import from CSV Files](#import-from-csv-files)**
  * Import master data such as customers, machines, and ladders into your lists so you can reuse
    them in inspection checklists
  * Import inspection data to pre-create inspection logs where you only need to fill in the
    inspection results
  * Save CSV files in a defined format in the import folder `Download/pobvolMyChecks/import/`
  * Start the app to trigger automatic import of the data from the CSV files

* 💾 **[Data Management](#data-management)**
  * Full offline functionality – no internet connection required
  * The app does not transmit any data to external servers or service providers
  * Create local backup copies of your SQLite database and import them whenever needed
  * Use the included demo database with built-in sample data to get to know the app

* ⚙️ **[Settings](#your-settings)**
  * Tap the menu icon on the dashboard and select "Settings" from the menu. The Settings Menu opens,
    giving you access to all configuration options.

---

## Dashboard

The dashboard is your starting point.

<img src="./images/en/dashboard.png" alt="Dashboard">

Use the dashboard cards to navigate to your [Checklists](#my-checklists) and [Logs](#my-logs):

- **My Checklists**: Shows the number of checklists and opens the [My Checklists](#my-checklists)
  screen.

- **My Logs by Status**: Displays the number of submissions per status (**All**, **Signed**,
  **Completed**, **In process**) as a bar chart with each count shown directly above its bar.
  Tapping a bar opens [My Logs](#my-logs) pre-filtered by the selected status; tapping the card
  header opens all logs.

- **My Logs by Month**: Displays the number of submissions per month as a bar chart (with each
  count shown directly above its bar) for the last 6 months with values. If values exist for more
  than 6 months, you can scroll left and right by swiping or using the arrow buttons. Tapping a
  month bar opens [My Logs](#my-logs) pre-filtered to the selected month; tapping the card header
  opens all logs.

Tap the menu icon at the top left to open a menu. Here you have access to
- the license agreement,
- your [Settings](#your-settings),
- this user help (in the app, use the zoom icons in the top right to adjust the font size and tap
  any screenshot to open and zoom it full-screen),
- and you can close the app.

[Top ↑](#-pobvol-my-checks---user-help)

---

## My Checklists

Tap the "My Checklists" card on the dashboard to open this screen.

<img src="./images/en/my-checklists.png" alt="My Checklists">

---

**Add Checklist**: Create new checklists quickly. Simply tap the **`+`** button in the lower right
corner to open the "Add Checklist" dialog.

<img src="./images/en/add-checklist.png" width="400" alt="Add Checklist">

Enter a title for your new checklist, assign a category, and optionally add a short description.

Optionally, under *Copy questions from checklist*, you can directly adopt the checkpoints of an
existing checklist as a template.

Tap "Add" to save your entries, create your new checklist, and display it in the overview.

---

**Search Checklists**: Tap the search icon (🔍) in the top bar to find checklists by title,
description, or category.

---

**Filter Checklists by Category**: Filter the list by tapping a category (Health, UVV, etc.).
Tapping **All** clears the filter.

---

**Edit Checklist**: Tap the edit icon (✏️) on a checklist card to open the "Edit Checklist" window.
Here you can adjust the title, category, and description.

<img src="./images/en/edit-checklist.png" width="400" alt="Edit Checklist">

---

**Copy Checklist**: Tap the copy icon (📄) on a checklist card to open the "Duplicate Checklist"
window.

<img src="./images/en/copy-checklist.png" width="400" alt="Duplicate Checklist">

Adjust the title and select **[Duplicate]**.
The new checklist is created as a copy of the selected checklist and displayed in the overview.

---

**Checkpoints / Questions**: Tap the question icon (💬) on a checklist card to open the
"Checkpoints/Questions" screen. Here you manage the checkpoints and questions for the selected
checklist. Find more details below in the
chapter [Checkpoints / Questions](#checkpoints--questions).

---

**Delete Checklist**: Tap the delete icon (🗑️) on a checklist card to open a confirmation window.
Deleting a checklist automatically deletes its associated questions. Please note: Checklists for
which a log has already been recorded cannot be deleted.

---

**View Logs and Add Inspection**: Tap a checklist card to open the "My Logs" screen, which lists the
recorded logs for the selected checklist. Tap the **`+`** button in the lower right corner to add a
log. For more details, see the chapter [Perform Inspection](#perform-inspection).

---

**Show Chart(s)**: Once at least 3 logs have been recorded for a checklist, the chart icon (📈) is
displayed. Tap it to open the chart screen. The first chart shows how many inspection reports were
recorded per day. Using the selection chips below the time filters (**Select chart series**), you
can flexibly choose which numeric and calculated questions (*Number* or *Calculation* type) are
displayed as charts. The initial selection reflects each question's **Show in charts** setting. You
can narrow the displayed period using the time filters (**All**, **1 month**, **6 months**) and
directly export and share the selected charts as a PDF via the PDF icon.

<img src="./images/en/charts.png" alt="Charts">

[Top ↑](#-pobvol-my-checks---user-help)

---

## Checkpoints / Questions

On this screen, you manage the checkpoints and questions of a checklist.

<img src="./images/en/checkpoints-questions.png" alt="Checkpoints / Questions">

---

The following response types are supported: Section Header / Checkpoint, Text, Number, Date, Date &
Time, Checkbox, Combobox (single-select), Multi-select, NFC, QR Code, GPS Coordinates, Calculation,
and Other checklist.

- **Section Header / Checkpoint**: Serves as a heading to visually organize longer checklists into
  thematic sections (requires no input when filling out).

- **Text**: Flexible text input. Short text entries are right-aligned in the PDF. Longer text
  entries and multi-line inputs are left-aligned.

- **Number**: Input of numeric values. You can assign a minimum value, a maximum value, and an
  optional **Default Value** (automatically pre-filled when starting a new checklist and editable
  at any time). Minimum and maximum limits must not be undercut or exceeded during entry. Use **Show
  in charts** to control whether this numeric value is selected by default on the charts screen.

- **Date**: Select a date via the calendar dialog in the language-specific date format.

- **Date & Time (date_time)**: Select date and time via the calendar and time picker in the
  language-specific format. Use the **Now** button to fill in the current date and time with a
  single tap and adjust it afterwards if needed.

- **Checkbox**: Yes/No toggle.

- **Combobox (Selection list)**: Possible options must be entered separated by commas. One option is
  then selected when filling out the checklist. You can also specify background colors (green,
  yellow, or red) by adding color tags in brackets, such as
  `without recognizable defects [green], repair required [red]` or `defects eliminated [yellow]`. In
  the PDF export, the selected option is printed with a color-highlighted background box.

- **Multi-select**: Possible options must be entered separated by commas. One or more options are
  then selected when filling out the checklist. You can also specify background colors (green,
  yellow, or red) by adding color tags in brackets, such as `Option 1 [green], Option 2 [red]` or
  `Option 3 [yellow]`. In the PDF export, the selected options are printed with a color-highlighted
  background box.

- **NFC**: Read physical NFC tags and transfer the data.

- **QR Code**: Scan QR codes with the camera and transfer the contained value into the answer field.

- **GPS Coordinates**: Determines the current position directly via native Android location services
  (without Google Play Services) in `latitude, longitude` format. Coordinates can be edited manually
  at any time and opened in any installed map app via **Open in Map**.

- **Calculation**: Automatically calculates read-only results from other fields in the same
  checklist without having to type formula syntax. Supports numeric operations (`A − B`, `A + B`,
  `A × B`, `A ÷ B` with optional unit and decimal places, e.g., `Destination Odometer − Start
  Odometer` in `km`), time differences between two Date or Date & Time fields (e.g., `Arrival −
  Departure` as `1.25 h (1 h 15 min)`, `1 h 15 min`, decimal hours, minutes, or days), and **Lookup
  from linked checklist** (automatically pulls any field from the protocol chosen in an *Other
  checklist* field as a read-only value, e.g., `Customer → Customer No.` or `Customer → Hourly
  Rate`). Calculations can also reference other calculations (e.g., average speed `Distance ÷ Drive
  Time` or using a looked-up numeric rate in another formula). Use **Show in charts** to control
  whether the calculated value is selected by default on the charts screen.

- **Other checklist**: Links a **source checklist** (for example, a dedicated *Customers*,
  *Machines*, *Locations*, or *Test Equipment* master-data checklist) so you can pick any of its
  recorded logs as a text answer without retyping. The selectable entries use the exact same
  concatenated summary string shown in the source checklist's log overview (all fields configured
  with **Display in submission overview**). The list automatically follows the source checklist's
  configured sort order (default: date descending, or the question configured via **Sort submission
  overview by this question**). If the current checklist contains other editable fields with the
  **same question title** as in the source checklist (e.g., `Customer No.`, `Address`, or `Phone`),
  they are prefilled automatically upon selection; for read-only master-data fields, use a
  **Calculation** question with **Lookup from linked checklist** instead. Because the selected
  values are stored directly in the log, completed inspections remain audit-safe even if master data
  is later changed or deleted, and work seamlessly in log overviews, search, PDF reports, and SQL
  exports.

---

**Add Checkpoint/Question**: Simply tap the **`+`** button in the lower right corner. The "Add
Checkpoint/Question" dialog opens. Enter a name for your new checkpoint/question in the Title field
and select an answer type. Depending on the answer type, additional details are required or
optional. You may also enter a short description and a sort number, although the app assigns the
sort number automatically. New checkpoints/questions are automatically marked as required; change
this setting if answering is optional. Use **Display in submission overview** (*No*, *Yes (Value
only)*, *Yes (Title: Value)*, *Yes – new line (Value only)*, or *Yes – new line (Title: Value)*) to
choose whether the answer is shown directly on the log cards and whether it should start on a new
line. Use **Sort submission overview by this question** (*No (Default: Date ↓)*, *Ascending (↑)*, or
*Descending (↓)*) to configure the question as the default sort criterion for this checklist's log
overview (at most one question per checklist can be the default sort criterion; the configured
question displays a **Sort ↑** or **Sort ↓** badge in the question list). Tap "Save" to store your
entries and display them in the overview.

---

**Adjust Order**: A sort number is displayed for each entry (e.g., `#1`, `#2`). This controls the
position in the list. Use the Up (↑) / Down (↓) arrows to adjust the order of the questions. A
change automatically updates the sort numbers of the other entries.

---

**Edit Checkpoint/Question**: Tap the edit icon (✏️) on an entry to open the "Edit Question" dialog.
Here you can adjust the title, description, sort number, answer type, display and default sorting in
the submission overview, and whether the entry is required or optional.

<img src="./images/en/edit-checkpoint-question.png" width="400" alt="Edit Question">

---

**Delete Checkpoint/Question**: Tap the delete icon (🗑️) on an entry to open a confirmation window.

[Top ↑](#-pobvol-my-checks---user-help)

---

## Perform Inspection

Tap the "My Checklists" card on the dashboard to open the checklists screen, then tap a checklist
card to open "My Logs". Start recording an inspection by tapping the "+" button in the bottom right
corner. The "Add Entry" form opens.

<img src="./images/en/fill-out-checklist.png" alt="Add Entry">

---

- **Header Progress Bar**: Directly below the checklist title and status, a live progress bar shows
  how many required questions have already been answered (e.g. `3 / 5 (60%)`). Once all required
  questions are filled in, the indicator switches to green.

---

- **General Data (Inspector, Inspection Date, Inspection Location, Notes)**:
  - **Inspector**: Automatically pre-filled from your settings; you can change it.
  - **Inspection Date**: Pre-filled with the current date; you can change it.
  - **Inspection Location**: Automatically pre-filled from your PDF Designer settings; you can
    change it.
  - **Notes**: Optionally add extra information about the inspection (up to 500 characters, with the
    character counter right-aligned below the field). Notes are shown in the log overview, making it
    easier to find specific inspections later.

---

- **Checkpoints/Questions**: Answer all required checklist questions. Numeric fields with a
  configured **Default Value** are pre-filled automatically when starting a new inspection and can
  be adjusted at any time. You can save your progress at any time and continue later using the Save
  button in the header or at the bottom of the list. If not all required questions are answered yet,
  the status is set to "In process". Once all required checkpoints/questions are answered, saving
  automatically changes the status to "Completed".

---

- **Answer Notes & Text Blocks**: Directly below each input field on the left is a compact action
  icon bar for extra functions (for text fields, the `x / 500` character counter is shown on the
  right). Tap the notes icon to toggle the optional **Answer Notes** field (up to 500 characters),
  which can be printed in the PDF if enabled. For both text answers and answer notes, tap the
  text-block icon on the right side of the input field to insert saved standard texts from your
  [Text Blocks](#text-blocks) directly.

---

- **Reset Input**: Tap the reset icon (↺) in the action bar below a question to clear all inputs for
  that single question back to empty (`NULL`) — including the answer value, answer notes, attached
  photo (resetting picture size), and attached PDF document.

---

- **Date & Time ("Now")**: For *Date & Time* questions, tap the **Now** button to insert the
  current date and time with a single tap (ideal for departure and arrival times, for example). Tap
  the field or clock icon at any time to adjust the value via the calendar and time picker.

---

- **GPS Coordinates**: For GPS questions, tap **Get GPS Position** to capture your current location
  directly via native Android location services (without Google Play Services) in
  `latitude, longitude` format. Location permission and enabled device location services are
  required. Tapping the button again while searching cancels the request. Coordinates can be edited
  manually at any time; once valid coordinates are entered, **Open in Map** launches them in any
  installed map app on your device.

---

- **Calculations**: *Calculation* fields are evaluated automatically in real time both while filling
  out a checklist and when editing a saved log later, as soon as the referenced input values are
  entered. The calculated result is saved with the log and is available in the log overview, PDF
  reports, and statistical charts.

---

- **Other checklist (Reusable Master Data)**: For *Other checklist* questions, tap the checklist
  icon on the right side of the input field (similar to Text Blocks) to open a dropdown menu listing
  the overview summary strings of all logs recorded in the linked source checklist (e.g., all
  entries from your *Customers* checklist). Tapping an entry replaces the field text with that
  summary string, automatically prefills editable sibling fields with matching titles (e.g.,
  `Customer No.`, `Phone`), and updates any **Calculation (Lookup from linked checklist)** fields in
  real time as read-only values — saving repetitive typing during recurring inspections while still
  letting you adjust editable fields manually if needed.

---

- **NFC Tags**: For NFC questions, tap the NFC button and hold an NFC tag against the back of your
  device to scan it. Once scanned, the data is inserted into the answer field. Please ensure NFC is
  enabled on your device.

---

- **QR Codes**: For QR code questions, tap the "Scan QR Code" button to open the camera scanner and
  capture the code. Once scanned, the value is inserted into the answer field. Camera permission is
  required.

---

- **Open Link in Browser**: If a text, NFC, or QR code answer contains a web address (URL), an
  **Open Link in Browser** button appears automatically so you can launch the page directly.

---

- **Add Picture**: Tap the camera icon (*Take Picture*) or gallery icon (*Upload Picture*) in the
  action bar below the answer field to attach a photo to an answer. Pictures are saved in
  `/Download/pobvolMyChecks/pictures`. Use the "S", "M", and "L" chips to choose the image size in
  the PDF document (default: S = 75px, M = 150px, L = 300px) individually for each image/answer.

---

- **Attach PDF Document**: Tap the PDF icon in the action bar below the answer field to attach an
  optional **PDF document** to any answer (for example, receipts, invoices, or supporting records;
  multiple documents can be combined into a single PDF beforehand). An attached PDF can be opened
  directly in a PDF viewer, replaced with another PDF, or removed right from the answer card. The
  file is saved in `/Download/pobvolMyChecks/documents`. When the protocol PDF is generated, an
  attachment note is shown below the answer and all pages of attached PDFs are automatically
  appended as attachment pages at the end of the PDF report.

---

- **PDF and SQL Files**: PDF and SQL files are automatically generated for completed checklists as
  soon as all required data is saved. The status is automatically set to "Completed". The PDF file
  is saved in `Download/pobvolMyChecks/pdf` and the SQL file in `Download/pobvolMyChecks/sql`. For
  each SQL file, a corresponding checksum file is also saved in the `sql` folder, and any attached
  images and PDF documents are copied there as well.

[Top ↑](#-pobvol-my-checks---user-help)

---

## My Logs

Tap the "My Logs by Status" card (or tap a specific status bar for a pre-filtered view) or the
"My Logs by Month" card (or tap a specific month bar to filter by that month) on the dashboard to
open this screen.

<img src="./images/en/my-logs.png" alt="My Logs">

---

View recorded logs, filter the list, edit your answers, and immediately generate your A4 PDF report.

---

**Settings**: Tap the gear icon (⚙) to open the [Settings Menu](#your-settings). From there you can
open the [PDF Designer](#pdf-designer) to customize the layout of your PDF reports (header, footer,
page breaks, date, and status display) as well as the S, M, and L image sizes (default: 75px, 150px,
300px).

---

**Add Log**: Simply tap the **`+`** button in the lower right corner. For more information, see the
chapter [Perform Inspection](#perform-inspection).

---

**Search Logs**: Tap the search icon (🔍) in the top bar to find logs by date, checklist title,
inspector, notes, as well as any answers enabled for display in the submission overview (including
the question title when set to *Yes (Title: Value)*).

---

**Filter Logs by Status**: Filter the list by tapping a status (Signed, Completed, In process).
Tapping **All** clears the filter.

---

**Sort Logs**: By default, logs are sorted by date descending — or by the question configured as the
default sort criterion for that checklist under [Checkpoints / Questions](#checkpoints--questions).
Tap the **Sort** chip right below the status filters at any time to switch between **Date** and any
question/answer and pick the sort direction. Tap the **Ascending / Descending** chip to flip the
direction with a single tap, or tap **Default** to restore the default sort order. Sorting is
automatically type-aware (numbers and formulas numerically, dates/times chronologically, text
alphabetically case-insensitively); empty answers are always placed at the bottom, with date
descending used as the tie-breaker. When sorting by a question that is not otherwise shown in the
overview, its answer value is automatically displayed on the log cards so the sort order is easy to
verify.

---

**Edit Entry**: Tap the edit icon (✏️) on a card to open the "Edit Entry" window and adjust your
entries. Logs that have already been signed can also be edited: saving them again resets the status
to **Completed** (or **In process** if required fields are empty). After reviewing the changes, the
PDF can be signed again.

---

**Delete Log**: Tap the delete icon (🗑️) on a card to open a confirmation window. Deleting a log
removes all associated answers. Please note: While in **Signed** status, logs are protected from
direct deletion. If you still want to delete a signed log, open it via the edit icon (✏️) and save
it again—this changes the status back to **Completed** (or **In process**), allowing the log to be
deleted afterwards.

---

**View PDF**: Tap the PDF icon on a card to open a PDF viewer displaying the generated PDF
(including any attached answer PDF pages appended at the end), which you can print or share. If you
need a new version of the PDF, tap the edit icon (✏️) on a card and save the log again. When all
required questions are answered, a new PDF file is created. Wait until the app message disappears
before tapping the PDF icon.

<img src="./images/en/pdf.png" alt="PDF Report">

---

**Sign PDF**: For completed logs, the sign icon (✍️) is shown. Tap it to sign the PDF report with
the signature saved in the [PDF Designer](#pdf-designer). The status changes to **Signed** and the
PDF file is automatically regenerated.

[Top ↑](#-pobvol-my-checks---user-help)

---

## Deep Links

With Deep Links, you can launch a specific checklist directly from outside the app (e.g., from an
HTML task list in a browser or via a QR code) and automatically pre-fill fields.

**Format:**

```text
pobvolmychecks://fill?checklist=UVV&inspector=Max&location=Hall%201&notes=Ladder%2012
```

*(The scheme `mychecks://fill?...` is also supported. Values containing spaces or special characters
must be URL-encoded.)*

- **Select checklist**: `checklist` (or `checklistId`, `id`, `title`) – searches by ID or part of
  the title.

- **Pre-fill header data**: `inspector`, `location`, `date`, `notes`, `deviceId` (`device`, `snr`,
  `serial`).

- **Pre-fill custom checkpoints**: Any additional parameter whose name matches (or is contained in)
  a checkpoint's title automatically pre-fills its answer field.

- **Practical tip**: Spreadsheets like Excel or Google Sheets block custom URL schemes for security
  reasons. Use HTML files opened in a browser or QR codes instead (an example with an Excel test
  plan and PowerShell script is included in the GitHub repository under
  `middleware/deep_link_test`).

[Top ↑](#-pobvol-my-checks---user-help)

---

## Import from CSV Files

With automatic CSV import, you can bulk-import logs (such as customer, asset, or equipment master
data) from CSV files directly into existing checklists.

* **Import folder:** Place one or more `.csv` files in the subfolder
  `Download/pobvolMyChecks/import/`.
* **Automatic execution:** On app startup (and right after confirming the export folder), all
  pending `.csv` files are processed automatically. A progress dialog shows the current file and
  step, followed by a completion summary (created, updated, warnings/errors).
* **Duplicate protection:** After processing, each `<name>.csv` file is automatically renamed to
  `<name>.csv.done` so it will not be imported again on subsequent launches.

**CSV file format:**

```csv
header;checklist;Name / Company;Address;Contact;Phone;E-Mail;CustomerID;**key**
data;Customers;A001 Import;Main St 1, 12345 City;A. Name;0123-456;a@example.com;A001;CustomerID
data;Customers;A002 Import;Main St 2, 12345 City;B. Name;0123-789;b@example.com;A002;CustomerID
```

* **Header row (`header`):** Column 1 contains the marker `header`, column 2 contains `checklist`.
  All subsequent column headers match the titles of the checklist's questions/checkpoints
  (case-insensitive).
* **Data rows (`data`):** Column 1 contains the marker `data`, column 2 contains the target
  checklist title (e.g. `Customers`), followed by the corresponding answer values.
* **Delimiters & encoding:** Delimiters (`;`, `,`, or Tab) as well as UTF-8 (with or without BOM)
  and Windows-1252/ISO-8859-1 (e.g., Excel exports) are detected automatically.
* **Overwriting existing logs (`**key**`):** If the header includes the optional control column
  `**key**`, each `data` row may specify the title of a question to act as a unique key (e.g.
  `CustomerID`). If a log for that checklist already exists with the same key value (e.g. `A001`),
  that log is overwritten in place; otherwise a new log is created.
* **Optional log header columns:** You can also pass General Data per row using the optional control
  columns `**inspector**`, `**location**`, `**date**` (e.g. `2026-12-27` or `12/27/2026`),
  `**notes**`, and `**status**` (`IN_PROGRESS`, `COMPLETED`, or `SIGNED`). If omitted or left blank,
  the app falls back to its defaults (saved settings, today's date, and automatic status based on
  required questions).
* **CSV Import Log:** Every import run (processed files, created/updated logs, warnings for
  unmatched checklists or columns, and errors) is recorded locally in the import directory at
  `Download/pobvolMyChecks/import/CSV-Import-Log.log`. You can open the log directly via **Open CSV
  Import Log** in the completion dialog or anytime under **Settings → CSV Import Log** (with **Line
  wrap** and **Zoom Out / Zoom In** text size controls), and clear it whenever needed.

[Top ↑](#-pobvol-my-checks---user-help)

---

## Data Management

* **100% local storage:** Data is stored only on your device. The app itself does not transfer any
  data to the cloud or to third-party servers.
* **No data sharing:** No data whatsoever is transmitted to external servers, cloud services, or
  third parties. You retain full control over your inspection data at all times.

**Personal Settings:** Your personal settings are stored in a protected area of the app
(`/data/data/com.pobvol.mychecks/shared_prefs`).

**SQLite Database:** Checklists, logs, and text blocks are stored in a local Android SQLite
database. This is also located in the protected area of the app
(`/data/data/com.pobvol.mychecks/databases`).
The following diagram visualizes the exact relationships and structure of the SQLite database – from
checklists and checkpoints/questions to logs, answers, photos, text blocks, and lookup tables.

<img src="./images/sqlite-db-schema-pobvol-my-checks.jpg" alt="DB Schema">

**PDF files:** are created automatically by the app as soon as an inspection is completed and the
log is saved. You can find them in your **Download** folder, subfolder `pobvolMyChecks/pdf`. You
can delete PDFs you no longer need; they are recreated whenever you save the log again.

**Pictures** attached to your answers are stored in your **Download** folder, subfolder
`pobvolMyChecks/pictures`. The app uses them when regenerating a PDF. You can delete pictures you no
longer need, but deleted pictures will no longer appear in newly generated PDFs.

**PDF documents (attachments)** uploaded for individual answers are stored in your **Download**
folder, subfolder `pobvolMyChecks/documents`. The app automatically appends their pages when
generating a protocol PDF. Please note that deleted documents can no longer be appended when a
protocol PDF is regenerated.

**SQL files** are created automatically by the app as soon as an inspection is completed and saved.
They are stored in your **Download** folder, subfolder `pobvolMyChecks/sql`, together with a
checksum file for each SQL file and copies of the used pictures and PDF documents. SQL files are
recreated whenever you save a completed log again.

Data stored in your Download folder can be synced to a PC or the cloud using another app (such as
Autosync). **The app pobvol My Checks does not transmit any data.**

[Top ↑](#-pobvol-my-checks---user-help)

---

## Your Settings

Tap the menu icon on the dashboard and select "Settings" from the menu.
The Settings Menu opens. From here you can access all configuration options.

<img src="./images/en/settings.png" width="400" alt="Settings Menu">

---

### Display Mode

Choose the display mode that suits you – System / Light / Dark or Custom Theme.

<img src="./images/en/settings-display-mode.png" width="400" alt="Display Mode">

---

### Display & Colors

Customize the appearance to suit your needs: colors as well as typography (title/text colors, font
sizes, and bold styles) can be configured independently per **Display Mode** (*Light Mode*, *Dark
Mode*, *Custom Theme*) and **Card Type** (*Checklist*, *Logs*, *Other*).

<img src="./images/en/settings-design-and-colors.png" width="400" alt="Display & Colors">

---

### CSV Import Log

Review the log of completed CSV imports including warnings and error messages. In the log dialog,
you can toggle **Line wrap**, adjust the font size using the zoom icons (**Decrease / Increase text
size**), and clear the log whenever needed.

<img src="./images/en/settings-csv-import-log.png" width="400" alt="CSV Import Log">

---

### Manage Database

Manage the local SQLite database (export, import, demo data, reset, and app cache).

<img src="./images/en/database.png" width="400" alt="Manage Database">

- **Create Database Copy**: Save a copy of the database in `/Download/pobvolMyChecks/dbbackup` with
  the name `yyyy-mm-dd-time-mychecks-dbbackup.sqlite3`.
- **Import Database**: Import a copy of the database from `/Download/pobvolMyChecks/dbbackup`.
  Warning! This overwrites your data. If you still need your current data, create a database copy
  first.
- **Load Demo Data**: To try out the app, you can load a built-in demo database with sample
  checklists and logs. Warning! This overwrites your data. If you still need your current data,
  create a database copy first.
- **Reset Database**: Reset the database to its default factory state. Warning! This overwrites your
  data. If you still need your current data, create a database copy first.
- **Clear App Cache**: Clear the app cache. This does not delete any settings or relevant data.

---

### Export Settings

Back up your personal settings to a file.

<img src="./images/en/settings-export-settings.png" width="400" alt="Export Settings">

---

### Import Settings

Import previously backed-up settings back into the app whenever needed.

<img src="./images/en/settings-import-settings.png" width="400" alt="Import Settings">

---

### Export Folder

Choose your preferred export folder.

<img src="./images/en/settings-export-folder.png" width="400" alt="Export Folder">

---

### Manage Categories

Adapt checklist categories (title, icon, and color) to your needs.

<img src="./images/en/settings-categories.png" width="400" alt="Manage Categories">

---

### PDF Designer

Customize the layout and contents of your PDF documents.

<img src="./images/en/pdf-designer.png" width="400" alt="PDF Designer">

- **Header Design**: Set the PDF header title and your **Default Inspection Location** (this is
  automatically pre-filled when filling out new checklists). Use the switches to control whether the
  checklist title, description, status, and submission notes (optionally printed in bold) appear in
  the PDF.
- **Answer Design**: Use the switches to decide whether unanswered questions, question titles,
  question descriptions, answer values, answer notes, and answer pictures are included in the PDF
  report.
- **Picture Size in PDF**: Adjust the pixel widths for sizes **S**, **M**, and **L** to your
  preferences (default: S = 75px, M = 150px, L = 300px).
- **Footer Design**: Enter custom footer text / disclaimer and choose whether timestamp, page
  numbers, inspection date, and inspector name are printed.

---

### Inspector & Signature

Enter your name in the Inspector field. Your name will then be pre-filled in your logs and output in
the PDF. Capture your signature so you can sign completed PDF reports.

<img src="./images/en/settings-inspector.png" width="400" alt="Inspector & Signature">

---

### Voice Feedback

If you like, enable Voice Feedback (TTS). App messages will then be read aloud to you.

<img src="./images/en/settings-tts-on-off.png" width="400" alt="Voice Feedback">

---

### Language

Choose your preferred app language (English, German, Spanish, French).

<img src="./images/en/settings-language.png" width="400" alt="Language">

---

### Text Blocks

Store reusable standard texts so you can quickly insert them when filling out checklists.

<img src="./images/en/text-blocks.png" width="400" alt="Text Blocks">

- **Add Text Block**: Simply tap the **`+`** button in the lower right corner. The "Add Text Block"
  dialog opens. Enter the text in the field and tap "Save" to store your text block and display it
  in the overview.
- **Adjust Order**: A sort number is displayed for each entry (e.g., `#1`, `#2`). This controls the
  position in the list. Use the Up (↑) / Down (↓) arrows to change the order of the texts. Any
  change automatically adjusts the sort numbers of the other entries.
- **Edit Text Block**: Tap the edit icon (✏️) on an entry to open the "Edit Text Block" dialog and
  modify the text.
- **Delete Text Block**: Tap the delete icon (🗑️) on an entry to open a confirmation window.

[Top ↑](#-pobvol-my-checks---user-help)

---

## Technology / Architecture

- **Programming Language**: Kotlin

- **UI Framework**: Jetpack Compose & Material 3 (with Edge-to-Edge support)

- **Database**: Room Persistence Library (SQLite with automatic schema migrations & cascade deletes)

- **Document Generation**: Android `PdfDocument` & `PdfRenderer` API (A4 vector rendering
  including automatic appending of attached PDF pages)

- **Image Processing**: Coil Compose

- **Permissions & Hardware**: Camera Contracts, NFC Foreground Dispatch, native Android location
  services (`LocationManager`), and Scoped Storage MediaStore APIs

- **Supported Devices**: Android smartphones, tablets, and Android desktop / ChromeOS devices

- **Supported Languages**: German, English, Spanish, and French

**Minimum Requirements:**

- **Operating System**: Android 7.0 (Nougat, API level 24) or higher (targeted up to Android
  API level 37)

- **Storage**: Approx. 20–30 MB for the app, plus additional free storage for local databases,
  photos, PDF reports, and backups (depending on usage)

- **Internet Connection**: Not required (100% offline-capable; the app does not request any
  internet permission)

- **Optional Hardware & Permissions**:
  - **Camera**: Optional – only required for taking photos in reports and scanning QR codes
  - **NFC**: Optional – only required for reading NFC tags
  - **GPS / Location**: Optional – only required for recording GPS coordinates
  - **Text-to-Speech (TTS)**: Optional – uses the system's installed Text-to-Speech engine

[Top ↑](#-pobvol-my-checks---user-help)

---

## License and Copyright

The app **pobvol My Checks** is [Free Software](https://en.wikipedia.org/wiki/Free_software)☯ and is
delivered as open source. Developed with Google Android Studio, Gemini and Antigravity. The source
code is published
on [GitHub](https://github.com/pobvolcom/pobvol_My_Checks_Android)☯.

## ⚖️ License

![GPLv3 or later](./images/gplv3-or-later.png)

You can download, install, operate, modify, and redistribute the app under the terms of
the [GNU General Public License v3](https://www.gnu.org/licenses/gpl-3.0)☯.

## ⚠️ Disclaimer

The app is provided in the hope that it will be useful, but WITHOUT ANY WARRANTY; without even the
implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. The developer is not liable
for data loss or erroneous logs.

## ✅ Consent

By clicking [Accept & Agree] on first launch, you confirmed that you have read, understood, and
accepted these terms.

## 🔗 External Links

The respective provider or operator of linked pages is always responsible for their content.
External links are marked with this symbol: ☯

## ©️ Copyright

Copyright © 2026 Volker Pobloth, pobvol Software Services. All rights reserved.

[Top ↑](#-pobvol-my-checks---user-help)
