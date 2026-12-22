# Privacy Policy for pobvol My Checks

**Effective Date:** December 22, 2026

I built the app **pobvol My Checks** as a Free/Open Source Android application. This Privacy Policy
explains how the app handles your information.

## 1. Information Collection and Use

**The app is designed with privacy at its core.**

- **No Personal Data Collection & Zero Telemetry:** The app does not collect, transmit, store, or
  share any personal information, usage analytics, advertising IDs, or telemetry data.
- **Local Storage Only:** All checklists, questions, submissions, answers, optional user-triggered
  GPS coordinates, photos, text blocks, signatures, and user settings are stored exclusively on
  your device in a secure app-private database (`/data/data/com.pobvol.mychecks`) and local export
  directories (`Download/pobvolMyChecks` or a local folder you explicitly select via Android's
  Storage Access Framework).
- **No Cloud Data Transmission:** The app does not transmit your inspection data or location data to
  external cloud servers or third parties. Data transfers (such as database backups, SQL exports,
  settings JSON export/import, or PDF report and chart generation) occur strictly locally on your
  device.
- **Device ID:** A random unique UUID is generated locally upon initial database creation. This ID
  remains on your device and is not transmitted to external servers.
- **Deep Links:** Incoming deep links (`pobvolmychecks://fill?...` and `mychecks://fill?...`) are
  processed strictly locally on your device to pre-fill checklist forms and are never sent to
  external servers.

## 2. Network Activity & External Updates

The app operates 100% offline for all inspection workflows. The app does not perform any background
network requests.

- **External Web Links & QR Codes:** Tapping web links or scanned URL buttons opens the link in your
  device's default web browser at your explicit request.
- **External Map Apps (`Open in Map`):** When a GPS coordinate answer is present, tapping **Open in
  Map** passes the stored latitude and longitude via an Android `geo:` intent to a map
  application installed on your device solely at your explicit request. From that point on, the
  privacy policy of the chosen map application applies.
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
  coordinates are stored exclusively locally on your device as part of your checklist answer (and
  in any PDF/SQL exports you initiate).
- **CAMERA:** Used strictly on-device for scanning QR codes/barcodes and taking photo attachments
  for inspection answers. Photos are stored locally.
- **NFC:** Used strictly on-device for scanning NFC inspection tags.
- **STORAGE / MEDIA & SAF FOLDER ACCESS:** Used for saving generated PDF inspection reports, chart
  PDFs, photos, SQL backups, database copies, and settings JSON exports to your device's public
  `Download/pobvolMyChecks` folder (or a folder you explicitly grant via Android's Storage Access
  Framework).

## 4. Third-Party Services

The app contains **zero** third-party advertising networks, commercial tracking SDKs, or analytics
services (e.g., no Firebase Analytics, no Google Analytics, no Facebook SDK, no crash reporters).
GPS location retrieval also uses Android's built-in `LocationManager` directly without Google Play
Services or external location SDKs.

## 5. Changes to This Privacy Policy

I may update this Privacy Policy from time to time. You are advised to review this page periodically
for any changes.

## 6. Contact

If you have any questions or suggestions about this Privacy Policy, do not hesitate to contact me
at:

- **Developer:** Volker Pobloth, pobvol Software Services (poppi66292@gmail.com)
- **GitHub
  Repository:** [https://github.com/pobvolcom/pobvol_My_Checks_Android](https://github.com/pobvolcom/pobvol_My_Checks_Android)
