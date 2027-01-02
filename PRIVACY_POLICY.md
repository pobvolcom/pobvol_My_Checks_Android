🌐 [English](#privacy-policy-for-pobvol-my-checks) | [Deutsch](#datenschutzerklärung-für-pobvol-my-checks)

---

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

---

# Datenschutzerklärung für pobvol My Checks

**Stand:** 2. Januar 2027

Die App **pobvol My Checks** wird als freie Open-Source-Anwendung für Android entwickelt. Diese
Datenschutzerklärung erläutert, wie die App mit Ihren Daten umgeht.

## 1. Datenerhebung und -verwendung

**Datenschutz ist ein zentrales Grundprinzip dieser App.**

- **Keine Erhebung personenbezogener Daten & keine Telemetrie:** Die App erhebt, überträgt,
  speichert oder teilt keinerlei personenbezogene Daten, Nutzungsanalysen, Werbe-IDs oder
  Telemetriedaten.
- **Ausschließlich lokale Speicherung:** Alle Listen, Fragen, Einträge, Antworten, optional vom
  Nutzer ausgelöste GPS-Koordinaten, Fotos, angehängte PDF-Dokumente, Textbausteine, Unterschriften,
  CSV-Importdateien/-Logs und persönlichen Einstellungen werden ausschließlich lokal auf Ihrem Gerät
  im geschützten App-Speicher (`/data/data/com.pobvol.mychecks` – SQLite-/Room-Datenbank, DataStore
  und SharedPreferences) sowie in lokalen Export-Ordnern (`Download/pobvolMyChecks` oder einem von
  Ihnen ausdrücklich über das Android Storage Access Framework gewählten lokalen Ordner)
  gespeichert.
- **Keine Cloud-Übertragung & kein Cloud-Auto-Backup:** Die App überträgt weder Prüfdaten noch
  Standortdaten an externe Cloud-Server oder Dritte, und Android-Cloud-Backups (`allowBackup` /
  `<cloud-backup>`) sind explizit deaktiviert. Sämtliche Datenvorgänge (z. B. Datenbanksicherungen,
  SQL-Exporte, CSV-Importe, Einstellungs-JSON-Export/-Import sowie PDF-Protokoll- und
  Diagramm-Erstellung) erfolgen ausschließlich lokal auf Ihrem Gerät.
- **Geräte-ID:** Beim erstmaligen Erstellen der Datenbank wird lokal eine zufällige eindeutige UUID
  erzeugt. Diese ID verbleibt auf Ihrem Gerät und wird nicht an externe Server übertragen.
- **Deeplinks:** Eingehende Deeplinks (`pobvolmychecks://fill?...` und `mychecks://fill?...`)
  werden ausschließlich lokal auf Ihrem Gerät verarbeitet, um Formulare vorzubelegen, und niemals an
  externe Server gesendet.

## 2. Netzwerkaktivität & externe Apps

Die App arbeitet für alle Abläufe zu 100 % offline und fordert keine Android-`INTERNET`-Berechtigung
an. Es finden keinerlei Hintergrund-Netzwerkanfragen statt.

- **Externe Weblinks & QR-Codes:** Beim Antippen von Weblinks oder gescannten URL-Buttons wird der
  Link ausschließlich auf Ihren ausdrücklichen Wunsch im Standard-Webbrowser Ihres Geräts geöffnet.
- **Externe Karten-Apps (`Auf Karte öffnen`):** Wenn eine GPS-Koordinaten-Antwort vorhanden ist,
  übergibt ein Tipp auf **Auf Karte öffnen** den gespeicherten Breiten- und Längengrad per
  Android-`geo:`-Intent ausschließlich auf Ihren ausdrücklichen Wunsch an eine auf Ihrem Gerät
  installierte Karten-App. Ab diesem Zeitpunkt gilt die Datenschutzerklärung der gewählten
  Karten-App.
- **Externe PDF-Viewer & Teilen:** Beim Öffnen oder Teilen eines erzeugten PDF-Protokolls,
  Diagramm-PDFs oder angehängten PDF-Dokuments gewährt die App der von Ihnen gewählten PDF-Viewer-
  oder Teilen-App temporären Lesezugriff über den Android `FileProvider`.
- **App-Updates über Obtainium / GitHub:** App-Updates werden extern vom Nutzer über Open-Source-Tools
  wie [Obtainium](https://github.com/ImranR98/Obtainium) oder durch direkten Download der Releases
  von [GitHub](https://github.com/pobvolcom/pobvol_My_Checks_Android/releases/latest) verwaltet.

## 3. Berechtigungen

Die App fordert bestimmte Geräteberechtigungen ausschließlich für ihre Kernfunktionen an:

- **STANDORT (`ACCESS_FINE_LOCATION`, `ACCESS_COARSE_LOCATION`):** Optional und ausschließlich auf
  Anforderung, wenn Sie in einer *GPS-Koordinaten*-Frage ausdrücklich auf **GPS-Position ermitteln**
  tippen. Der Standort wird direkt über den nativen Android-`LocationManager` ohne Google Play
  Services ermittelt. Die App erfasst Ihren Standort niemals im Hintergrund
  (`ACCESS_BACKGROUND_LOCATION` wird nicht angefordert). Erfasste Koordinaten werden ausschließlich
  lokal auf Ihrem Gerät als Teil Ihrer Antwort (sowie in von Ihnen ausgelösten PDF-/SQL-Exporten)
  gespeichert.
- **KAMERA:** Optional und ausschließlich lokal auf dem Gerät zum Scannen von QR-Codes/Barcodes
  sowie zum Aufnehmen von Fotoanhängen für Antworten. Fotos werden lokal gespeichert.
- **NFC:** Optional und ausschließlich lokal auf dem Gerät zum Auslesen von NFC-Tags.
- **SPEICHER / MEDIEN & SAF-ORDNERZUGRIFF:** Dient dem lokalen Speichern und Lesen von erzeugten
  PDF-Protokollen, Diagramm-PDFs, Fotos, angehängten PDF-Dokumenten, SQL-Backups, Datenbankkopien,
  CSV-Importdateien/-Logs und Einstellungs-JSON-Exporten im lokalen Ordner
  `Download/pobvolMyChecks` (oder einem ausdrücklich über das Android Storage Access Framework
  freigegebenen Ordner).

## 4. Dienste von Drittanbietern

Die App enthält **keinerlei** Werbenetzwerke, kommerzielle Tracking-SDKs oder Analysedienste von
Drittanbietern (z. B. kein Firebase Analytics, kein Google Analytics, kein Facebook SDK, keine
Crash-Reporter). Die GPS-Standortermittlung nutzt direkt den integrierten Android-`LocationManager`
ohne Google Play Services oder externe Standort-SDKs. Das Scannen von QR-Codes verwendet das
eingebettete On-Device-Modell von ML Kit Barcode Scanning vollständig offline (die App besitzt keine
`INTERNET`-Berechtigung und kann keine Daten an Google oder Dritte senden).

## 5. Änderungen dieser Datenschutzerklärung

Diese Datenschutzerklärung kann gelegentlich aktualisiert werden. Es wird empfohlen, diese Seite
regelmäßig auf Änderungen zu prüfen.

## 6. Kontakt

Bei Fragen oder Hinweisen zu dieser Datenschutzerklärung wenden Sie sich bitte an:

- **Entwickler:** Volker Pobloth, pobvol Software Services (poppi66292@gmail.com)
- **GitHub-Repository:** [https://github.com/pobvolcom/pobvol_My_Checks_Android](https://github.com/pobvolcom/pobvol_My_Checks_Android)
