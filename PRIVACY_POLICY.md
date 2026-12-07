# Privacy Policy for pobvol My Checks

**Effective Date:** December 6, 2026

I built the app **pobvol My Checks** as a Free/Open Source Android application. This Privacy Policy
explains how the app handles your information.

## 1. Information Collection and Use

**The app is designed with privacy at its core.**

- **No Personal Data Collection & Zero Telemetry:** The app does not collect, transmit, store, or
  share any personal information, usage analytics, advertising IDs, or telemetry data.
- **Local Storage Only:** All checklists, questions, submissions, answers, photos, text blocks,
  signatures, and user settings are stored exclusively on your device in a secure app-private
  database (`/data/data/com.pobvol.mychecks`) and local export directories
  (`Download/pobvolMyChecks`).
- **No Cloud Data Transmission:** The app does not transmit your inspection data to external cloud
  servers or third parties. Data transfers (such as database backups, SQL exports, or PDF report
  generation) occur strictly locally on your device.
- **Device ID:** A random unique UUID is generated locally upon initial database creation. This ID
  remains on your device and is not transmitted to external servers.

## 2. Network Activity & App Updates

The app operates 100% offline for all inspection workflows. Network access is restricted to the
following user-initiated actions:

- **Optional In-App GitHub Update Checks:** When you choose to check for updates, the app connects
  via secure HTTPS to the official GitHub API
  (`https://api.github.com/repos/pobvolcom/pobvol_My_Checks_Android/releases/latest`) to check if a
  newer version tag exists. If you choose to download an update, the release APK file is downloaded
  directly from GitHub's servers to your device's local cache. No user or device data is transmitted
  during update checks.
- **External Web Links & QR Codes:** Tapping web links or scanned URL buttons opens the link in your
  device's default web browser at your explicit request.

## 3. Permissions

The app requests certain device permissions solely to provide core functionality:

- **INTERNET:** Used strictly for user-initiated GitHub update checks and downloading release APKs.
- **REQUEST_INSTALL_PACKAGES:** Used strictly to trigger the Android system package installer when
  you choose to install an app update.
- **CAMERA:** Used strictly on-device for scanning QR codes/barcodes and taking photo attachments
  for inspection answers. Photos are stored locally.
- **NFC:** Used strictly on-device for scanning NFC inspection tags.
- **STORAGE / MEDIA:** Used for saving generated PDF inspection reports, SQL backups, and exports to
  your device's public `Download/pobvolMyChecks` folder.

## 4. Third-Party Services

The app contains **zero** third-party advertising networks, commercial tracking SDKs, or analytics
services (e.g., no Firebase Analytics, no Google Analytics, no Facebook SDK, no crash reporters).

## 5. Changes to This Privacy Policy

I may update this Privacy Policy from time to time. You are advised to review this page periodically
for any changes.

## 6. Contact

If you have any questions or suggestions about this Privacy Policy, do not hesitate to contact me
at:

- **Developer:** Volker Pobloth, pobvol Software Services (poppi66292@gmail.com)
- **GitHub
  Repository:** [https://github.com/pobvolcom/pobvol_My_Checks_Android](https://github.com/pobvolcom/pobvol_My_Checks_Android)
