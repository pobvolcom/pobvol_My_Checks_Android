🌐 **README Language:** [English](README.md) | [Deutsch](README.de.md) | [Español](README.es.md) | [Français](README.fr.md)  
📖 **User Help:** [English](help/help_en.md) | [Deutsch](help/help_de.md) | [Español](help/help_es.md) | [Français](help/help_fr.md)  
📋 **Changelog:** [CHANGELOG.md](CHANGELOG.md)

---

<p align="center">
  <img src=".github/social-preview.png" width="100%" alt="pobvol My Checks Banner">
</p>

# ✅ pobvol My Checks

[![License: GPL v3](https://img.shields.io/badge/License-GPLv3-blue.svg)](LICENSE)
![Platform: Android 7.0+](https://img.shields.io/badge/Android-7.0%2B%20(API%2024%2B)-3DDC84?logo=android&logoColor=white)
![Privacy: 100% Offline](https://img.shields.io/badge/Privacy-100%25%20Local%20%26%20Offline-success)
[![Latest Release](https://img.shields.io/github/v/release/pobvolcom/pobvol_My_Checks_Android?label=Release)](https://github.com/pobvolcom/pobvol_My_Checks_Android/releases/latest)

<img src="help/images/pobvol_my_checks.png" width="100" alt="Logo"> **pobvol My Checks** is a mobile application for creating, managing, and executing digital checklists, safety inspections, and equipment checks (such as UVV inspections, health logs, maintenance checks, and more), complete with automated PDF report generation and analytics charts. The app is Free Software, published and delivered as open source via GitHub. Developed with Google Android Studio, Gemini, and Antigravity.

---

## 📸 Screenshots

<img src="help/images/en/dashboard.png" width="40%" alt="Dashboard"> <img src="help/images/en/my-checklists.png" width="40%" alt="Checklists">

<img src="help/images/en/fill-out-checklist.png" width="40%" alt="Inspection Execution"> <img src="help/images/en/my-logs.png" width="40%" alt="My Logs">

<img src="help/images/en/pdf.png" width="40%" alt="PDF Report"> <img src="help/images/en/charts.png" width="40%" alt="Charts">

---

## ✨ Key Features

* 📋 **Checklist Management (*My Checklists*):**
    * Create, edit, duplicate, and filter checklists by category (e.g., UVV, Health, Personal).
    * Flexible checkpoint / input types: section header, free text, numeric value (with optional min/max limits), date, date & time, checkbox, combobox, multi-select, NFC tag scanning, QR code scanning, on-demand GPS coordinates, calculated **formula** fields, and **other checklist** lookups.
    * Configure required or optional fields, custom sort orders with automatic sequential re-indexing, overview display options (*No*, *Yes (Value only)*, *Yes (Title: Value)*), overview sorting, and chart visibility.
* 🔍 **Inspection Execution & Logs (*My Logs*):**
    * Filter, sort, and search inspection logs by status (*All*, *Signed*, *Completed*, *In progress*), checklist template, month, customer, or highlighted answers.
    * Record inspector details, customer/device notes, GPS positions, NFC/QR scans, photos, external PDF attachments, and digital signatures on-site.
    * View highlighted 2-line summary responses directly on log cards.
* 📄 **PDF Report Designer:**
    * Generate ready-to-share **A4 PDF inspection reports** with customizable header/footer, selectable sections, digital inspection badges, captured signature, configurable photo sizes (*Small*, *Medium*, *Large*), and automatic appending of attached PDF pages.
* 📊 **Dashboard & Charts:**
    * Interactive dashboard with log summaries by status and by month.
    * Trend charts for submissions and numeric/formula checkpoints with time-range filters (*All*, *1M*, *6M*), series selection, and **PDF chart export**.
* 📝 **Text Blocks (*Text Blocks*):**
    * Create, organize, and insert reusable standard texts for recurring defects or pass confirmations without UI interruption.
* 🔗 **Reusable Master Data Across Checklists (*Other Checklist*):**
    * Capture recurring master data—such as **customers, machines, sites, or test equipment**—once in a dedicated checklist, then select any log's overview summary string with a single tap as an answer in another checklist (e.g., assigning a customer to a UVV inspection without retyping).
    * Follows the source checklist's configured sort order (date descending by default, or its configured sort question) and stores the selected text directly in the log for audit-safe PDF/SQL exports and search.
* ⚙️ **Display, Colors & Localization:**
    * Multi-language interface (English, German, Spanish, French) and theme support (System, Light, Dark).
    * Customize card & button colors, text scale, and bold typography, with **Settings JSON export/import**.
    * Configurable default inspector name, Text-to-Speech (TTS) voice feedback, and custom categories.
* 💾 **Database, Backup & Middleware:**
    * 100% offline Room/SQLite storage with Storage Access Framework (SAF) export folder selection, local database backup/import, database reset, built-in demo data, and SQL export with SHA-256 checksums.
    * Helper scripts for importing SQL exports and generating deep-link test plans in [`middleware/`](middleware/).
* 🔗 **Deep Links:**
    * Launch specific checklists directly via `pobvolmychecks://fill?...` (or `mychecks://fill?...`) with pre-filled inspector, location, date, notes, and matching checkpoint answers.

---

## 📱 Minimum Requirements

* **Operating System:** Android 7.0 (Nougat, API level 24) or higher (targeted up to Android API level 37)
* **Devices:** Android smartphones, tablets, and Android desktop / ChromeOS devices
* **Storage:** Approx. 20–30 MB for the app, plus additional free storage for local databases, photos, PDF reports, and backups
* **Internet Connection:** Not required (100% offline-capable; the app does not request any internet permission)
* **Optional Hardware & Permissions:**
    * **Camera:** Optional – only required for taking photos in reports and scanning QR codes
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

The image visualizes the relationships and structure of the SQLite database – from checklists and checkpoints/questions to logs, answers, photos, text blocks, and lookup tables.

---

## 🔒 Privacy

* **100% Local Storage:** All checklists, inspection logs, photos, text blocks, and settings are stored exclusively locally on your device.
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

Copyright © 2026 Volker Pobloth, pobvol Software Services
