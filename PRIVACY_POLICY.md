# Privacy Policy for pobvol My Checks

**Effective Date:** January 2, 2027

I built the app **pobvol My Checks** as a Free/Open Source Android application. This Privacy Policy
explains how the app handles your information.

## 1. Information Collection and Use

**The app is designed with privacy at its core.**

- **No Personal Data Collection & Zero Telemetry:** The app does not collect, transmit, store, or
  share any personal information, usage analytics, advertising IDs, or telemetry data.
- **Local Storage Only:** All lists, questions, entries, answers, optional user-triggered GPS
  coordinates, photos, attached PDF documents, text blocks, signatures, CSV import files/logs, and
  user settings are stored exclusively on your device in secure app-private storage
  (`/data/data/com.pobvol.mychecks` — SQLite/Room database, DataStore, and SharedPreferences) and
  local export directories (`Download/pobvolMyChecks` or a local folder you explicitly select via
  Android's Storage Access Framework).
- **No Cloud Data Transmission or Cloud Auto Backup:** The app does not transmit your inspection
  data or location data to external cloud servers or third parties, and Android cloud backups
  (`allowBackup` / `<cloud-backup>`) are explicitly disabled. Data operations (such as database
  backups, SQL exports, CSV imports, settings JSON export/import, or PDF log and chart generation)
  occur strictly locally on your device.
- **Device ID:** A random unique UUID is generated locally upon initial database creation. This ID
  remains on your device and is not transmitted to external servers.
- **Deep Links:** Incoming deep links (`pobvolmychecks://fill?...` and `mychecks://fill?...`) are
  processed strictly locally on your device to pre-fill list entry forms and are never sent to
  external servers.

## 2. Network Activity & External Apps

The app operates 100% offline for all workflows and does not declare the Android `INTERNET`
permission. The app does not perform any background network requests.

- **External Web Links & QR Codes:** Tapping web links or scanned URL buttons opens the link in your
  device's default web browser at your explicit request.
- **External Map Apps (`Open in Map`):** When a GPS coordinate answer is present, tapping **Open in
  Map** passes the stored latitude and longitude via an Android `geo:` intent to a map
  application installed on your device solely at your explicit request. From that point on, the
  privacy policy of the chosen map application applies.
- **External PDF Viewers & Sharing:** When you open or share a generated PDF log, chart PDF, or
  attached PDF document, the app grants temporary read access via Android's `FileProvider` to the
  PDF viewer or sharing app you choose.
- **App Updates via Obtainium / GitHub:** App updates are managed externally by the user via
  open-source tools like [Obtainium](https://github.com/ImranR98/Obtainium) or by downloading
  releases directly
  from [GitHub](https://github.com/pobvolcom/pobvol_My_Checks_Android/releases/latest).

## 3. Permissions

The app requests certain device permissions solely to provide core functionality:

- **LOCATION (`ACCESS_FINE_LOCATION`, `ACCESS_COARSE_LOCATION`):** Optional and used strictly
  on-demand when you explicitly tap **Get GPS Position** in a *GPS Coordinates* question. Location
  is retrieved via Android's native `LocationManager` without Google Play Services. The app never
  tracks your location in the background (`ACCESS_BACKGROUND_LOCATION` is not requested). Captured
  coordinates are stored exclusively locally on your device as part of your entry answer (and in
  any PDF/SQL exports you initiate).
- **CAMERA:** Optional and used strictly on-device for scanning QR codes/barcodes and taking photo
  attachments for answers. Photos are stored locally.
- **NFC:** Optional and used strictly on-device for scanning NFC tags.
- **STORAGE / MEDIA & SAF FOLDER ACCESS:** Used for saving and reading generated PDF logs, chart
  PDFs, photos, attached PDF documents, SQL backups, database copies, CSV import files & logs, and
  settings JSON exports in your device's local `Download/pobvolMyChecks` folder (or a folder you
  explicitly grant via Android's Storage Access Framework).

## 4. Third-Party Services

The app contains **zero** third-party advertising networks, commercial tracking SDKs, or analytics
services (e.g., no Firebase Analytics, no Google Analytics, no Facebook SDK, no crash reporters).
GPS location retrieval uses Android's built-in `LocationManager` directly without Google Play
Services or external location SDKs. QR code scanning uses the bundled on-device ML Kit Barcode
Scanning model completely offline (the app has no `INTERNET` permission and cannot send any data to
Google or any other third party).

## 5. Changes to This Privacy Policy

I may update this Privacy Policy from time to time. You are advised to review this page periodically
for any changes.

## 6. Contact

If you have any questions or suggestions about this Privacy Policy, do not hesitate to contact me
at:

- **Developer:** Volker Pobloth, pobvol Software Services (poppi66292@gmail.com)
- **GitHub
  Repository:** [https://github.com/pobvolcom/pobvol_My_Checks_Android](https://github.com/pobvolcom/pobvol_My_Checks_Android)
