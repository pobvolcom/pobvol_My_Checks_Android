🌐 [English](#security-policy) | [Deutsch](#sicherheitsrichtlinie)

---

# Security Policy

## Supported Versions

Only the latest published release of **pobvol My Checks** on [GitHub Releases](https://github.com/pobvolcom/pobvol_My_Checks_Android/releases/latest) receives security updates.

| Version | Supported |
| ------- | --------- |
| Latest release | ✅ Yes |
| Older releases | ❌ No |

## Security & Privacy Architecture

- **100% Offline:** The app does not request any Android `INTERNET` permission and never sends inspection data, photos, locations, or telemetry to external servers.
- **Local Storage & No Cloud Backup:** Databases and preferences are stored in Android's app-private storage with Android cloud auto-backups explicitly disabled (`allowBackup="false"` and `<cloud-backup>` exclusions); user-initiated exports and local files (PDFs, attached PDF documents, SQL backups, database copies, settings JSON, photos, CSV imports & import logs) are stored only in the local export folder via Android's Storage Access Framework (SAF) or MediaStore.
- **SQL Injection Protection & Export Hardening:** All database reads and writes (including deep link parameters and CSV imports) use parameterized Room/SQLite queries; SQL exports escape all string values and IDs, strip NUL bytes and comment-breaking newlines, and sanitize generated filenames against path traversal.
- **Manual-Only CSV Import:** Pending `.csv` files in the import folder are never imported automatically on app launch; the user must explicitly open **Settings → CSV Import**, inspect the listed pending filenames, and confirm **Start Import** before any CSV content is read or written to the database.
- **Hardened Database Import:** Imported `.sqlite3` database files are first copied to a staging file and validated (SQLite 3 header, `PRAGMA quick_check`, required core tables, and strict rejection of embedded SQLite `TRIGGER`/`VIEW` objects) before replacing the active database.
- **Optional Permissions:** Camera, NFC, and Location permissions are optional and used strictly on-device on user demand.

## Reporting a Vulnerability

If you discover a security vulnerability (for example, related to deep link handling, intent/FileProvider exposure, CSV import, SQL export/import, or local data handling):
Please open a GitHub issue and include a clear description of the vulnerability, steps to reproduce,
and affected app/Android versions.

---

# Sicherheitsrichtlinie

## Unterstützte Versionen

Nur das jeweils neueste veröffentlichte Release von **pobvol My Checks** auf [GitHub Releases](https://github.com/pobvolcom/pobvol_My_Checks_Android/releases/latest) erhält Sicherheitsupdates.

| Version | Unterstützt |
| ------- | ----------- |
| Neuestes Release | ✅ Ja |
| Ältere Releases | ❌ Nein |

## Sicherheits- & Datenschutzarchitektur

- **100 % Offline:** Die App fordert keine Android-`INTERNET`-Berechtigung an und überträgt weder Prüfdaten noch Fotos, Standorte oder Telemetrie an externe Server.
- **Lokale Speicherung & kein Cloud-Backup:** Datenbanken und Einstellungen liegen im geschützten App-Speicher von Android, wobei Android-Cloud-Backups explizit deaktiviert sind (`allowBackup="false"` sowie `<cloud-backup>`-Ausschlüsse); benutzergesteuerte Exporte und lokale Dateien (PDFs, angehängte PDF-Dokumente, SQL-Backups, Datenbankkopien, Einstellungs-JSON, Fotos, CSV-Importdateien & Import-Logs) werden ausschließlich lokal über das Storage Access Framework (SAF) oder MediaStore im Export-Ordner gespeichert.
- **SQL-Injection-Schutz & gehärteter SQL-Export:** Alle Datenbankzugriffe (inkl. Deeplink-Parametern und CSV-Import) verwenden parametrisierte Room/SQLite-Abfragen; beim SQL-Export werden alle Werte und IDs escaped, NUL-Bytes sowie Zeilenumbrüche in Kommentar-Headern bereinigt und Dateinamen gegen Path-Traversal abgesichert.
- **Ausschließlich manueller CSV-Import:** Im Import-Ordner liegende `.csv`-Dateien werden niemals automatisch beim App-Start eingelesen; der Nutzer muss **Einstellungen → CSV-Import** gezielt öffnen, die angezeigten Dateinamen prüfen und **Import starten** ausdrücklich auslösen, bevor CSV-Inhalte gelesen oder in die Datenbank geschrieben werden.
- **Gehärteter Datenbank-Import:** Importierte `.sqlite3`-Dateien werden zunächst in einer Staging-Datei validiert (SQLite-3-Header, `PRAGMA quick_check`, Vorhandensein der Kerntabellen sowie strikte Ablehnung eingebetteter SQLite-`TRIGGER`/`VIEW`-Objekte), bevor die aktive Datenbank ersetzt wird.
- **Optionale Berechtigungen:** Kamera-, NFC- und Standort-Berechtigungen sind optional und werden ausschließlich lokal auf dem Gerät und auf ausdrückliche Anforderung des Nutzers verwendet.

## Sicherheitslücke melden

Wenn Sie eine Sicherheitslücke entdecken (z. B. im Zusammenhang mit Deeplinks, Intent-/FileProvider-Freigaben, CSV-Import, SQL-Export/-Import oder lokaler Datenverarbeitung):
Bitte erstellen Sie ein GitHub-Issue und beschreiben Sie die Schwachstelle, die Schritte zur
Reproduktion sowie die betroffenen App- und Android-Versionen möglichst genau.

