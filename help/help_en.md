🌐
**Language:** [English](help_en.md) | [Deutsch](help_de.md) | [Español](help_es.md) | [Français](help_fr.md)

# My Checks - User Help

<img src="./images/pobvol_my_checks.png" width="100" alt="pobvol My Checks">

With the Android app **pobvol My Checks**, you can easily and quickly create custom checklists with
checkpoints and questions, and then record and output the results of inspections and other
activities in PDF reports. All captured data is automatically backed up in SQL files. Data
structures do not need to be programmed in databases with great effort. German, English, Spanish,
and French are supported.

## Contents

- 🔗 [Dashboard & Navigation](#dashboard--navigation)
- 🔗 [Settings](#settings)
- 🔗 [My Checklists](#my-checklists)
- 🔗 [Checkpoints / Questions](#checkpoints--questions)
- 🔗 [My Logs & PDF and SQL Export](#my-logs)
- 🔗 [Performing Inspections & Recording Results](#performing-inspections--recording-results)
- 🔗 [Deep Links](#deep-links)
- 🔗 [Privacy, Data Security & Export](#privacy-data-security--export)
- 🔗 [Technology / Architecture](#technology--architecture)
- 🔗 [Copyright](#copyright)

---

## Dashboard & Navigation

![Dashboard Screen](./images/en/dashboard.png)

The dashboard is your starting point.

Use the cards to navigate to your checklists and protocols.

Use the menu icon at the top left to open a menu. Here you have access to the license agreement,
database management, your settings, the PDF designer, your text modules, and user help. You can also
close the app here.

**Tip – Demo Database:** To try out the app, you can load a built-in demo database with sample
checklists and logs via the top-left menu under **Manage database** → **Load Demo Data**. Please
note that this overwrites existing data—create a backup first if needed.

[Top ↑](#my-checks---user-help)

---

## Settings

Click the menu icon in the dashboard and select "Settings" from the menu. The "General Settings"
dialog will open.

Customize the appearance, preferred language, and categories to suit your needs.

Enter your name in the Inspector field. Your name will then be included in the logs and output in
the PDF.

If you like, turn on Narrator (TTS). App messages will then be read to you.

[Top ↑](#my-checks---user-help)

---

## My Checklists

![My Checklists](./images/en/my-checklists.png)

Tap the "My Checklists" card on the dashboard to open this screen.

**Add Checklist**: Create new checklists quickly. Tap the **`+`** button in the bottom right corner
to open the "Add Checklist" dialog. Enter a title, assign a category, and optionally provide a short
description. Tap "Add" to save your new checklist, creating it and displaying it in the overview.

**Search Checklists**: Tap the search icon (🔍) in the top bar to find checklists by title,
description, or category.

**Filter by Category**: Filter the list by tapping a category (Health, UVV, etc.). Tap All to clear
the filter.

**Edit Checklist**: Tap the edit icon (✏️) on a checklist card to open "Edit Checklist". Here you
can adjust title, category, and description.

**Copy Checklist**: In a checklist card, tap the copy icon (📄) to open the "Copy Checklist" dialog.
Adjust the title and select **[Duplicate]**. The new checklist is created as a copy of the selected
checklist and displayed in the overview.

**Checkpoints / Questions**: Tap the question icon (💬) on a checklist card to open the
"Checkpoints/Questions" screen. Here you manage checkpoints and questions for the selected
checklist. Find more details in chapter [Checkpoints / Questions](#checkpoints--questions).

**Delete Checklist**: Tap the delete icon (🗑️) to open a confirmation window. Deleting a checklist
automatically deletes its questions. Please note: Checklists with recorded logs cannot be deleted.

![Charts](./images/en/charts.png)

**Show Chart**: If at least 3 logs have been recorded for a checklist, the chart symbol (📋) is
displayed. With this icon you open the chart screen. This shows in a first chart how many test
reports were recorded per day. If the checklist contains a number question, a second chart shows the
curve for the first number value. If the checklist contains two number questions, a third chart
shows the curves for the first two number values.

**View and Add Exam Logs**: Tap on a checklist card to open the "My Logs" screen. This lists the
recorded logs for the selected checklist. You can also add logs here.

[Top ↑](#my-checks---user-help)

---

## Checkpoints / Questions

![Checkpoints / Questions](./images/en/checkpoints-questions.png)

On this screen, you manage the checkpoints/questions of a checklist. The app supports the following
response types: text, number, date, date & time (date_time), checkbox, simple picklist, multiple
selection list, NFC, and QR code.

- **Text**: Flexible text input.
- **Number**: Input of numeric values. You can set a minimum and a maximum value. These must not be
  under- or exceeded when entering.
- **Date**: Select a date via the calendar picker in the language-specific date format.
- **Date & Time (date_time)**: Select both date and time via the calendar and time picker in the
  language-specific format.
- **Checkbox**: Yes/No toggle.
- **Selection list**: Possible options must be entered separated by commas. An option is then
  selected when filling out the checklist. You can also choose background colors (green, yellow, or
  red) by inserting color tags in brackets, such as
  `without recognizable defects [green], repair required [red]` or `defects eliminated [yellow]`. In
  the PDF export, the selected option will be printed with a highlighted background box.
- **Multiple selection**: Possible options must be entered separated by commas. One or more options
  are then selected when filling out the checklist. You can also specify background colors (green,
  yellow, or red) by adding color tags in brackets, such as `option 1 [green], option 2 [red]` or
  `option 3 [yellow]`. In the PDF export, the selected options are printed with a highlighted
  background box.
- **NFC**: Read physical NFC tags and transfer the data.
- **QR code**: Scan QR codes with the camera and transfer the contained value to the answer field.

**Add checkpoint/question**: Tap the **`+`** button in the lower right corner. The dialog "Add
checkpoint/question" opens. In the Title field, enter a name for your new checkpoint/question and
choose a response type. Depending on the type of answer, further information is required or
possible. If you like, enter a short description. You can also enter the sort number, or let the app
assign it automatically. New checkpoints/questions are automatically marked as required. Change this
setting if the question does not need to be answered. With the "Save" button, your entries are saved
and displayed in the overview.

**Adjust order**: The sort number is displayed for each entry (e.g., `#1`, `#2`). This controls the
position in the list. Use the Up (↑) / Down (↓) arrows to adjust the order of the questions. A
change automatically updates the sort numbers of other entries.

**Edit checkpoint/question**: Tap the edit icon (✏️) to open the "Edit Checkpoint/Question" dialog.
Here you can adjust the title, description, sort number, response type, and whether the entry is
required or optional.

**Delete checkpoint/question**: Tap the delete icon (🗑️) to open a confirmation dialog.

[Top ↑](#my-checks---user-help)

---

## My Logs

![My Logs](./images/en/my-logs.png)

Tap the "My Logs" card on the dashboard to open the corresponding screen. View recorded logs, filter
the list, edit your answers, and create your A4 PDF report immediately.

**Settings**: Tap the gear icon (⚙) to open the "PDF Report Designer". Customize the layout of the
PDF reports (header, footer, page breaks, date, and status display). For images, you can adjust your
values for S, M, L to your liking. By default, 100px is used for S, 200px for M, and 300px for L.

**Add logs**: Tap the **`+`** button in the bottom right corner. For more information, see the
chapter [Performing Inspections & Recording Results](#performing-inspections--recording-results).

**Find logs**: Tap the search icon (🔍) in the top bar to find logs by date, title, or notes.

**Filter logs by status**: Filter the list by tapping a status (Completed, In Progress). Tapping All
removes the filter.

**Edit log**: On a card, tap the edit icon (✏️) to open the "Edit Log" window and adjust your
entries.

**Delete log**: Tap the delete icon (🗑️) on a card to open a confirmation dialog. Deleting a log
deletes all related answers.

![PDF Report](./images/en/pdf.png)

**View PDF**: Tap the PDF icon to open a PDF viewer and display the generated PDF. You can print or
share it. If you need a new version of the PDF, tap the edit icon (✏️) on a card and save the log
again. When all required questions have been answered, a new PDF file is created. Wait until the app
message is no longer visible before tapping the PDF icon.

[Top ↑](#my-checks---user-help)

---

## Performing Inspections & Recording Results

Tap the "My Checklists" card on the dashboard and select a checklist card to start recording an
inspection. The "Fill out checklist" form opens.

- **Reviewer**: The reviewer name is automatically filled in from the settings. You can change it.
- **Inspection date**: Preset with the current date. You can change this.
- **Status**: Preset to "In Progress" and automatically updated to "Completed" when all required
  questions are answered.
- **Notes**: Add additional information about the inspection. Notes are displayed in the log
  overview, making it easier to find an inspection.

![Fill checklist](./images/en/fill-out-checklist.png)

- **Checkpoints/Questions**: Answer all required checklist questions. You can save your progress at
  any time and continue later using the Save button in the header or at the bottom of the list. If
  not all required questions are answered, the status remains "In Progress". Once all required
  checkpoints/questions are answered, the status is automatically changed to "Completed" when
  saving.
- **NFC Tags**: For NFC questions, tap the NFC button and hold an NFC tag against the back of your
  device so that it can be scanned. Please note that NFC must be enabled on your device.
- **QR Codes**: For QR code questions, tap the "Scan QR code" button to open the camera scanner and
  capture the code. Camera permissions are required.
- **Add Image**: Tap the "Take Photo" or "Upload Image" icon to add a photo to an answer. Images are
  stored in the secure app folder (`/data/data/com.pobvol.mychecks`). Use "S", "M", "L" to specify
  the image width in the PDF document (default: S = 100px, M = 200px, L = 300px), individually per
  answer.
- **PDF and SQL Files**: PDF and SQL files are automatically created for fully completed checklists
  as soon as all required data is saved. PDF files are saved in `Download/pobvolMyChecks/pdf` and
  SQL files (along with checksum files and copied images) in `Download/pobvolMyChecks/sql`.

[Top ↑](#my-checks---user-help)

---

## Deep Links

With **Deep Links**, you can launch a specific checklist directly from outside the app (for example,
from an HTML task list opened in a browser or via a QR code) and automatically pre-fill fields.

**Format:**

```text
pobvolmychecks://fill?checklist=UVV&inspector=Max&location=Hall%201&notes=Ladder%2012
```

*(The scheme `mychecks://fill?...` is also supported. Values containing spaces or special characters
must be URL-encoded.)*

- **Select checklist**: `checklist` (or `checklistId`, `id`, `title`) – matches by ID or part of the
  title.
- **Pre-fill header fields**: `inspector`, `location`, `date`, `notes`, `deviceId` (`device`, `snr`,
  `serial`).
- **Pre-fill custom checkpoints/questions**: Any additional query parameter whose name matches (or
  is contained in) a question's title automatically pre-fills that answer field.
- **Practical tip**: Spreadsheet apps like Excel or Google Sheets block custom URL schemes for
  security reasons. Opening generated HTML files in a browser or scanning QR codes works best (a
  sample Excel test plan and PowerShell generator are included in the GitHub repository under
  `middleware/deep_link_test`).

[Top ↑](#my-checks---user-help)

---

## Privacy, Data Security & Export

**Data is only stored on your device. The app itself does not transfer any data to the cloud or to
third-party servers.**

Your **personal settings** are located in a secure area of the app
(`/data/data/com.pobvol.mychecks/shared_prefs`).

**Checklists, logs, and text blocks** are stored in a local Android SQLite database in the secure
area of the app (`/data/data/com.pobvol.mychecks/databases`). A small demo database is included. You
can create a backup copy of the database at any time via the start screen (menu item "Manage
database") and import it again, load the demo database, or reset the database to its original state.
Please note that your data will be overwritten by import/demo/reset actions—always create a backup
first. Database copies are saved in `Download/pobvolMyChecks/dbbackup`.

The app automatically creates **PDF files** as soon as an inspection is completed and saved. PDF
files are stored in `Download/pobvolMyChecks/pdf`. You can delete PDFs you no longer need; they will
be recreated if you save the log again.

**Pictures** added to your answers are stored in `Download/pobvolMyChecks/pictures` and used when
creating PDFs. Deleting images from this folder means they will not appear in newly generated PDFs.

**SQL files** are automatically created as soon as a completed log is saved and stored in
`Download/pobvolMyChecks/sql`, together with checksum files and copies of attached images.

Data in your Download folder can be synced to a PC or cloud using a separate app (e.g., Autosync).
**The app pobvol My Checks does not transmit any data.**

[Top ↑](#my-checks---user-help)

---

## Technology / Architecture

- **Language**: Kotlin
- **UI Framework**: Jetpack Compose & Material 3 (with Edge-to-Edge support)
- **Database**: Room Persistence Library (SQLite)
- **Document Generation**: Android `PdfDocument` API (A4 vector rendering)
- **Image Processing**: Coil Compose
- **Permissions & Hardware**: Camera contracts, NFC foreground dispatch, and Scoped Storage
  MediaStore APIs
- **Supported Devices**: Android Smartphones and Tablets
- **Supported Languages**: German, English, Spanish, and French

[Top ↑](#my-checks---user-help)

---

## Copyright

The app **pobvol My Checks** is [Free Software](https://en.wikipedia.org/wiki/Free_software)☯,
delivered as open source. The app was developed with Google Android Studio and Gemini 3.5 Flash Lite
and Gemini 3.6 Flash. The source code is published
at [GitHub](https://github.com/pobvolcom/pobvol_My_Checks_Android)☯.

**LICENSE GRANT**

![GPLv3 or later](./images/gplv3-or-later.png)

You can download, install, operate, modify, and redistribute this software under the terms of
the [GNU General Public License v3](https://www.gnu.org/licenses/gpl-3.0)☯.

**DISCLAIMER**

The App is provided in the hope that it will be useful, but WITHOUT WARRANTY OF ANY KIND; even
without the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. The Developer
is not liable for any loss of data or erroneous logs.

**CONSENT**

By clicking [Accept & Agree] at the first start, you confirmed that you have read, understood and
accepted these Terms.

**EXTERNAL LINKS**

The content of linked sites is always the responsibility of the respective provider or operator of
the sites. External links are marked with this symbol: ☯

**COPYRIGHT**

Copyright © 2026 Volker Pobloth, pobvol Software Services

[Top ↑](#my-checks---user-help)
