🌐 [English](#security-policy) | [Deutsch](#sicherheitsrichtlinie)

---

# Security Policy

## Supported Versions

Only the latest published release of **pobvol My Checks** on [GitHub Releases](https://github.com/pobvolcom/pobvol_My_Checks_Android/releases/latest) receives security updates.

| Version | Supported |
| ------- | --------- |
| Latest release (`26.x`) | ✅ Yes |
| Older releases | ❌ No |

## Security & Privacy Architecture

- **100% Offline:** The app does not request any Android `INTERNET` permission and never sends inspection data, photos, locations, or telemetry to external servers.
- **Local Storage:** Databases and preferences are stored in Android's app-private storage; user-initiated exports (PDFs, SQL backups, database copies, settings JSON, photos) are written only to the local export folder via Android's Storage Access Framework (SAF) or MediaStore.
- **Optional Permissions:** Camera, NFC, and Location permissions are optional and used strictly on-device on user demand.

## Reporting a Vulnerability

If you discover a security vulnerability (for example, related to deep link handling, intent/FileProvider exposure, SQL export/import, or local data handling):

1. **Please do not open a public GitHub issue.**
2. Report the issue privately via email to **poppi66292@gmail.com** (or via GitHub's private vulnerability reporting if enabled on the repository).
3. Include a clear description of the vulnerability, steps to reproduce, and affected app/Android versions.

You can expect an initial acknowledgment within a few days, followed by coordination on a fix and disclosure timeline.

---

# Sicherheitsrichtlinie

## Unterstützte Versionen

Nur das jeweils neueste veröffentlichte Release von **pobvol My Checks** auf [GitHub Releases](https://github.com/pobvolcom/pobvol_My_Checks_Android/releases/latest) erhält Sicherheitsupdates.

| Version | Unterstützt |
| ------- | ----------- |
| Neuestes Release (`26.x`) | ✅ Ja |
| Ältere Releases | ❌ Nein |

## Sicherheits- & Datenschutzarchitektur

- **100 % Offline:** Die App fordert keine Android-`INTERNET`-Berechtigung an und überträgt weder Prüfdaten noch Fotos, Standorte oder Telemetrie an externe Server.
- **Lokale Speicherung:** Datenbanken und Einstellungen liegen im geschützten App-Speicher von Android; benutzergesteuerte Exporte (PDFs, SQL-Backups, Datenbankkopien, Einstellungs-JSON, Fotos) werden ausschließlich lokal über das Storage Access Framework (SAF) oder MediaStore in den Export-Ordner geschrieben.
- **Optionale Berechtigungen:** Kamera-, NFC- und Standort-Berechtigungen sind optional und werden ausschließlich lokal auf dem Gerät und auf ausdrückliche Anforderung des Nutzers verwendet.

## Sicherheitslücke melden

Wenn Sie eine Sicherheitslücke entdecken (z. B. im Zusammenhang mit Deeplinks, Intent-/FileProvider-Freigaben, SQL-Export/-Import oder lokaler Datenverarbeitung):

1. **Bitte erstellen Sie kein öffentliches GitHub-Issue.**
2. Melden Sie das Problem vertraulich per E-Mail an **poppi66292@gmail.com** (oder über die private Schwachstellenmeldung auf GitHub, sofern im Repository aktiviert).
3. Beschreiben Sie die Schwachstelle, die Schritte zur Reproduktion sowie die betroffenen App- und Android-Versionen möglichst genau.

Sie erhalten innerhalb weniger Tage eine erste Rückmeldung, gefolgt von der Abstimmung zur Behebung und Veröffentlichung.
