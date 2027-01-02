🌐 **README Language:** [English](README.md) | [Deutsch](README.de.md) | [Español](README.es.md) | [Français](README.fr.md)  
📖 **User Help:** [English](help/help_en.md) | [Deutsch](help/help_de.md) | [Español](help/help_es.md) | [Français](help/help_fr.md)  
📋 **Changelog:** [CHANGELOG.md](CHANGELOG.md)

---

<p align="center">
  <img src="help/images/pobvolMyChecksSocialMedia.jpg" width="100%" alt="pobvol My Checks Banner">
</p>

# ✅ pobvol My Checks

[![License: GPL v3](https://img.shields.io/badge/License-GPLv3-blue.svg)](LICENSE)
![Platform: Android 7.0+](https://img.shields.io/badge/Android-7.0%2B%20(API%2024%2B)-3DDC84?logo=android&logoColor=white)
![Privacy: 100% Offline](https://img.shields.io/badge/Privacy-100%25%20Local%20%26%20Offline-success)
[![Latest Release](https://img.shields.io/github/v/release/pobvolcom/pobvol_My_Checks_Android?label=Release)](https://github.com/pobvolcom/pobvol_My_Checks_Android/releases/latest)

<img src="help/images/pobvol_my_checks.png" width="100" alt="Logo"> **pobvol My Checks** is a mobile application for creating, managing, and using digital lists for safety inspections, equipment checks, and data recording (such as UVV inspections, health tracking, maintenance checks, and more), complete with automated PDF log generation and analytics charts. The app is Free Software, published and delivered as open source via GitHub. Developed with Google Android Studio, Gemini, and Antigravity.

---

## ✨ Key Features

### 📋 [Dashboard](help/help_en.md#dashboard)

* Start screen for accessing your lists, entries, and PDF logs
* Bar charts show the number of your entries by status and by month<br><br>
  <img src="help/images/en/dashboard.png" width="40%" alt="Dashboard">

### 📋 [My Lists](help/help_en.md#my-lists)

* Quickly and easily create your own lists (customers, ladders, machines, UVV inspections, etc.)
* Quick access to your lists by category (Master Data, UVV, Health, etc.)
* Filter your lists by title and description<br><br>
  <img src="help/images/en/my-checklists.png" width="40%" alt="My Lists">

### 📋 [Checkpoints / Questions](help/help_en.md#checkpoints--questions)

* Structure your list using checkpoints (thematic sections)
* Add questions (fields) with the following input types: free text, number, date, date & time,
  yes/no checkbox, single and multiple choice from freely definable options, NFC tags, QR codes,
  GPS coordinates, simple calculations, and reusing data from another list
* Define whether inputs are required or optional and whether they should be displayed in the
  overview and in charts
* Configure how the overviews should be sorted
* Flexibly and easily adjust the order of checkpoints and questions

### 🔍 [Add Entry / Perform Inspection](help/help_en.md#perform-inspection)

* Record the results of inspections and other activities (adding and updating master data, etc.)
* A progress bar in the header area shows at any time how many required questions have already
  been answered
* Add notes per question/field, insert predefined text blocks, or attach a PDF document (e.g.
  receipts)
* Take a photo per question/field or upload an image from your gallery
* Scan QR codes and NFC tags or capture GPS coordinates
* Once data has been entered for all required questions/fields, the app automatically creates a
  PDF log and backs up the data in an SQL file<br><br>
  <img src="help/images/en/fill-out-checklist.png" width="40%" alt="Perform Inspection">

### 🔍 [My Entries / PDF Logs](help/help_en.md#my-entries--pdf-logs)

* Filter the overviews by processing status (In process, Completed, Signed)
* Search the overviews by inspector, location, date, and highlighted questions/answers
* Change the sorting of the overviews – whenever needed<br><br>
  <img src="help/images/en/my-logs.png" width="40%" alt="My Entries">
* Review captured data in the PDF logs with images, attached PDF receipts, and digital
  inspection badges
* Digitally sign completed PDF logs<br><br>
  <img src="help/images/en/pdf.png" width="40%" alt="PDF Log">

### 🔗 [Data Import via Deep Links](help/help_en.md#deep-links)

* Launch the app via `pobvolmychecks://fill?...` (or `mychecks://fill?...`)
* Start data capture directly in a selected list
* Pass data for inspector, location, date, notes, and other questions/fields

### 📥 [Data Import from CSV Files](help/help_en.md#import-from-csv-files)

* Import master data such as customers, machines, and ladders into your lists so you can reuse
  them in inspection lists
* Import inspection data to pre-create entries where you only need to fill in the
  inspection results
* Save CSV files in a defined format in the import folder `Download/pobvolMyChecks/import/`
* Start the import manually under **Settings → CSV Import** (no automatic import on app launch)

### 💾 [Data Management](help/help_en.md#data-management)

* Full offline functionality – no internet connection required
* The app does not transmit any data to external servers or service providers
* Create local backup copies of your SQLite database and import them whenever needed
* Use the included demo database with built-in sample data to get to know the app
* Helper scripts for SQL import, CSV import, and deep-link test plans in
  [`middleware/`](middleware/)

### ⚙️ [Settings](help/help_en.md#your-settings)

* Display mode: Choose the display mode that suits you – System / Light / Dark or custom
* Display / Colors: Customize the appearance – your colors and font sizes
* CSV Import: Inspect pending CSV files in the import folder, start the import manually, and review
  the CSV Import Log including warnings and error messages
* Database: Manage the database (export, import, demo data, reset)
* Export/import settings: Back up your personal settings and import them whenever needed
* Export/import folder: Choose your preferred export/import folder
* Manage categories: Adapt list categories to your needs
* PDF Designer: Customize your PDF logs in the [PDF Designer](help/help_en.md#pdf-designer)
* Inspector and signature: Store your name and signature so you can sign your PDF logs
* Voice feedback: Turn Text-to-Speech (TTS) on or off
* Language: Choose your preferred language (English, German, Spanish, French)
* Text blocks: Store [Text Blocks](help/help_en.md#text-blocks) to create and reuse standard texts

---

## 🏗️ Technology / Architecture

* **Programming Language:** Kotlin
* **UI Framework:** Jetpack Compose & Material 3 (with Edge-to-Edge support)
* **Database & Settings:** Room Persistence Library (SQLite with automatic schema migrations & cascade deletes), Jetpack DataStore Preferences & SharedPreferences
* **Document Generation:** Android `PdfDocument` & `PdfRenderer` API (A4 vector rendering including automatic appending of attached PDF pages)
* **Image Processing & Help:** Coil Compose and Multiplatform Markdown Renderer for the built-in user help
* **Permissions & Hardware:** Camera Contracts, CameraX & ML Kit Barcode Scanning (on-device), NFC Foreground Dispatch, native Android location services (`LocationManager`), and Storage Access Framework (SAF / `DocumentFile`) & Scoped Storage MediaStore APIs
* **Supported Devices:** Android smartphones, tablets, and Android desktop / ChromeOS devices
* **Supported Languages:** German, English, Spanish, and French

### 📱 Minimum Requirements

* **Operating System:** Android 7.0 (Nougat, API level 24) or higher (targeted up to Android API level 37)
* **Storage:** Approx. 40–70 MB for the app (depending on device/installation method; universal APK approx. 60 MB), plus additional free storage for local databases, photos, PDF logs, and backups (depending on usage)
* **Internet Connection:** Not required (100% offline-capable; the app does not request any internet permission)
* **Optional Hardware & Permissions:**
    * **Camera:** Optional – only required for taking photos in entries/PDF logs and scanning QR codes
    * **NFC:** Optional – only required for reading NFC tags
    * **GPS / Location:** Optional – only required for recording GPS coordinates
    * **Text-to-Speech (TTS):** Optional – uses the system's installed Text-to-Speech engine

---

## 📲 Installation (Android)

Since **pobvol My Checks** is developed as free, open-source software without Google Play dependencies, you can install it directly from GitHub on your Android smartphone or tablet.

### Option 1: Direct APK Installation (Quick & Easy)

1. On your Android device, open the **[GitHub Releases page](https://github.com/pobvolcom/pobvol_My_Checks_Android/releases/latest)**.
2. Scroll down to the **Assets** section and tap **`pobvol-my-checks.apk`** to download the installer.
3. Open the downloaded file from your notification shade or your **Files / Downloads** app.
4. **Allow installation (if prompted):** By default, Android blocks installations from outside the Play Store. Tap **Settings** in the prompt and enable **"Allow from this source"** for your browser or file manager.
5. Tap **Install**.

> **Note on Google Play Protect:** If Play Protect displays a warning (*"Unrecognized app"*), tap **More details** and select **Install anyway**. The app is 100% open source (GPL-3.0) and stores all data strictly locally on your device.

### Option 2: Automatic Updates via Obtainium (Recommended)

To receive future updates automatically directly from GitHub, you can use the free open-source app **[Obtainium](https://github.com/ImranR98/Obtainium)**:

1. Install **Obtainium** on your Android device.
2. Open Obtainium, tap **Add App**, and paste the following repository URL:
   ```text
   https://github.com/pobvolcom/pobvol_My_Checks_Android
   ```
3. Tap **Add** and then **Install**. Obtainium will automatically notify you whenever a new release is published.

---

## 🛠️ Build from Source

* **Requirements:** Android Studio (latest stable) or JDK 11+ with Android SDK (API 37)
* Clone and build a debug APK:
  ```bash
  git clone https://github.com/pobvolcom/pobvol_My_Checks_Android.git
  cd pobvol_My_Checks_Android
  ./gradlew :app:assembleDebug
  ```

---

## 💾 Database Schema

<img src="help/images/sqlite-db-schema-pobvol-my-checks.jpg" alt="DB Schema">

The image visualizes the relationships and structure of the SQLite database – from lists and checkpoints/questions to entries, answers, photos, text blocks, and lookup tables.

---

## 🔒 Privacy

* **100% Local Storage:** All lists, entries, PDF logs, photos, text blocks, and settings are stored exclusively locally on your device.
* **No Data Sharing:** No data is transmitted to external servers, cloud services, or third parties. You retain full control over your inspection data at all times.
* [Privacy Policy](PRIVACY_POLICY.md)

---

## ⚖️ License

You can download, install, operate, modify, and redistribute the app under the terms of the [GNU General Public License v3](LICENSE) ([https://www.gnu.org/licenses/gpl-3.0](https://www.gnu.org/licenses/gpl-3.0)).

---

## ⚠️ Disclaimer

The App is provided in the hope that it will be useful, but WITHOUT WARRANTY OF ANY KIND; even without the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. The Developer is not liable for any loss of data or erroneous logs.

---

## ©️ Copyright

Copyright © Volker Pobloth, pobvol Software Services
