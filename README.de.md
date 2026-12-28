🌐 **README-Sprache:** [English](README.md) | [Deutsch](README.de.md) | [Español](README.es.md) | [Français](README.fr.md)  
📖 **Benutzerhilfe:** [Deutsch](help/help_de.md) | [English](help/help_en.md) | [Español](help/help_es.md) | [Français](help/help_fr.md)  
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

<img src="help/images/pobvol_my_checks.png" width="100" alt="Logo"> **pobvol My Checks** ist eine mobile Anwendung zum Erstellen und Verwalten digitaler Checklisten, mit denen Sie die Ergebnisse von Inspektionen und Prüfungen (wie z. B. UVV-Prüfungen, Blutdruck, Wartungen usw.) erfassen, in Diagrammen auswerten und als PDF-Bericht ausgeben können. Die App ist Freie Software und wird als Open Source über GitHub veröffentlicht und bereitgestellt. Entwickelt mit Google Android Studio, Gemini und Antigravity.

---

## 📸 Screenshots

<img src="help/images/de/dashboard.png" width="40%" alt="Dashboard"> <img src="help/images/de/my-checklists.png" width="40%" alt="Checklisten">

<img src="help/images/de/fill-out-checklist.png" width="40%" alt="Prüfung durchführen"> <img src="help/images/de/my-logs.png" width="40%" alt="Meine Protokolle">

<img src="help/images/de/pdf.png" width="40%" alt="PDF-Bericht"> <img src="help/images/de/charts.png" width="40%" alt="Diagramme">

---

## ✨ Hauptfunktionen

* 📋 **[Dashboard](help/help_de.md#dashboard)**
  * Startseite für den Zugriff auf Ihre Listen und Daten (Protokolle)
  * Balkendiagramme zeigen die Anzahl Ihrer Protokolle pro Status und Monat

* 📋 **[Meine Checklisten](help/help_de.md#meine-checklisten)**
  * Erstellen Sie schnell und einfach eigene Listen (Kunden, Leitern, Maschinen, UVV-Prüfung, etc.)
  * Schnellzugriff auf Ihre Listen über die Kategorie (Stammdaten, UVV, Gesundheit, etc.)
  * Filtern Sie Ihre Listen nach Titel und Beschreibung

* 📋 **[Checkpunkte / Fragen](help/help_de.md#checkpunkte--fragen)**
  * Gliedern Sie Ihre Liste mit Hilfe von Checkpunkten (thematische Abschnitte)
  * Fügen Sie Fragen (Felder) mit folgenden Eingabetypen hinzu: Freitext, Zahl, Datum, Datum &
    Uhrzeit, Ja-Nein-Checkbox, einfache und mehrfache Auswahl von frei definierbaren Optionen,
    NFC-Tags, QR-Codes, GPS-Koordinaten, einfache Berechnungen sowie Datenübernahme aus einer
    anderen Liste
  * Legen Sie fest, ob Eingaben erforderlich oder optional sind und ob diese in der Übersicht und in
    Diagrammen angezeigt werden sollen
  * Stellen Sie ein, wie die Übersichten sortiert werden sollen
  * Passen Sie die Reihenfolge der Checkpunkte und Fragen flexibel und einfach an

* 🔍 **[Prüfung durchführen](help/help_de.md#prüfung-durchführen)**
  * Erfassen Sie die Ergebnisse von Prüfungen und anderen Aktivitäten (Stammdaten hinzufügen und
    anpassen, etc.)
  * Ein Fortschrittsbalken im Kopfbereich zeigt jederzeit an, wie viele erforderliche Fragen bereits
    beantwortet wurden
  * Erfassen Sie pro Frage/Feld Notizen, laden Sie vorgefertigte Textbausteine hinzu oder laden Sie
    ein PDF-Dokument (z. B. Belege) hoch
  * Nehmen Sie pro Frage/Feld ein Foto auf oder laden Sie ein Bild aus Ihrer Galerie hoch
  * Scannen Sie QR-Codes und NFC-Tags oder erfassen Sie GPS-Koordinaten
  * Wenn Daten für alle erforderlichen Fragen/Felder erfasst wurden, erstellt die App automatisch
    ein PDF-Dokument und sichert die Daten in einer SQL-Datei

* 🔍 **[Meine Protokolle](help/help_de.md#meine-protokolle)**
  * Prüfen Sie die erfassten Daten in PDF-Dokumenten mit Bildern, angehängten PDF-Belegen und
    digitalen Prüfplaketten
  * Signieren Sie abgeschlossene Protokolle digital und werten Sie erfasste Zahlenwerte in
    Diagrammen aus
  * Filtern Sie die Übersichten nach Bearbeitungsstatus (in Bearbeitung, Abgeschlossen, Signiert)
  * Durchsuchen Sie die Übersichten nach Prüfer, Ort, Datum und markierten Fragen/Antworten
  * Ändern Sie die Sortierung der Übersichten – wenn erforderlich

* 🔗 **[Datenimport über Deeplinks](help/help_de.md#deeplinks)**
  * Starten Sie die App per `pobvolmychecks://fill?...` (oder `mychecks://fill?...`)
  * Starten Sie damit direkt die Datenerfassung in einer ausgewählten Liste
  * Übergeben Sie Daten für Prüfer, Ort, Datum, Notizen und andere Fragen/Felder

* 📥 **[Datenimport aus CSV-Dateien](help/help_de.md#import-aus-csv-dateien)**
  * Importieren Sie Stammdaten wie Kunden, Maschinen und Leitern in Ihre Listen, um diese in
    Prüflisten zu nutzen
  * Importieren Sie Prüfdaten und erstellen Sie damit Prüfprotokolle, in denen Sie nur noch die
    Prüfergebnisse eintragen müssen
  * Speichern Sie dazu CSV-Dateien in einem festgelegten Format im Importordner
    `Download/pobvolMyChecks/import/`
  * Starten Sie die App und damit den automatischen Import der Daten aus den CSV-Dateien

* 💾 **[Datenverwaltung](help/help_de.md#datenverwaltung)**
  * Vollständige Offline-Funktionalität – keine Internetverbindung benötigt
  * Die App überträgt keine Daten an andere Server oder Dienstleister
  * Erstellen Sie lokale Sicherungskopien Ihrer SQLite-Datenbank und importieren Sie diese bei
    Bedarf
  * Nutzen Sie eine mitgelieferte Demodatenbank mit integrierten Beispieldaten, um die App
    kennenzulernen
  * Hilfsskripte für SQL-Import, CSV-Import und Deeplink-Testpläne im Ordner [
    `middleware/`](middleware/)

* ⚙️ **[Einstellungen](help/help_de.md#ihre-einstellungen)**
  * Anzeigemodus: Nutzen Sie den Anzeigemodus, der zu Ihnen passt – System / Hell / Dunkel oder
    benutzerdefiniert
  * Anzeige / Farben: Passen Sie die Anzeige an – Ihre Farben und Schriftgrößen
  * CSV-Import-Log: Prüfen Sie das Protokoll der durchgeführten CSV-Importe inkl. Hinweisen und
    Fehlermeldungen
  * Datenbank: Verwalten Sie die Datenbank (Export, Import, Demodaten, Reset)
  * Einstellungen exportieren/importieren: Sichern Sie Ihre persönlichen Einstellungen und
    importieren Sie diese bei Bedarf
  * Export/Import-Ordner: Legen Sie den gewünschten Export/Import-Ordner fest
  * Kategorien verwalten: Passen Sie die Checklisten-Kategorien an Ihre Bedürfnisse an
  * PDF-Designer: Passen Sie Ihre PDF-Dokumente im [PDF-Designer](help/help_de.md#pdf-designer) an
  * Prüfer und Unterschrift: Hinterlegen Sie Ihren Namen und Ihre Unterschrift, damit Sie Ihre
    PDF-Dokumente signieren können
  * Sprachausgabe: Schalten Sie die Sprachausgabe (TTS) ein oder aus
  * Sprache: Wählen Sie die gewünschte Sprache (Englisch, Deutsch, Spanisch, Französisch)
  * Textbausteine: Hinterlegen Sie [Textbausteine](help/help_de.md#textbausteine), um
    wiederverwendbare Standardtexte zu erstellen und zu nutzen

---

## 📱 Mindestanforderungen

* **Betriebssystem:** Android 7.0 (Nougat, API-Level 24) oder neuer (optimiert bis Android API-Level 37)
* **Geräte:** Android Smartphones, Tablets und Android-Desktop-/ChromeOS-Geräte
* **Speicherplatz:** ca. 20–30 MB für die App sowie zusätzlicher freier Speicherplatz für lokale Datenbanken, Fotos, PDF-Protokolle und Datensicherungen
* **Internetverbindung:** Nicht erforderlich (100 % offline nutzbar; die App benötigt keine Internet-Berechtigung)
* **Optionale Hardware & Berechtigungen:**
    * **Kamera:** Optional – nur erforderlich für Fotos in Protokollen und den QR-Code-Scanner
    * **NFC:** Optional – nur erforderlich zum Auslesen von NFC-Tags
    * **GPS / Standort:** Optional – nur erforderlich zum Erfassen von GPS-Koordinaten
    * **Sprachausgabe (TTS):** Optional – nutzt die im System installierte Text-to-Speech-Engine

---

## 📲 Installation (Android)

Da **pobvol My Checks** als freie Open-Source-Software ohne Google-Play-Zwang entwickelt wird, können Sie die App direkt über GitHub auf Ihrem Android-Smartphone oder -Tablet installieren.

### Option 1: Direkte Installation per APK (Schnell & Einfach)

1. Öffnen Sie auf Ihrem Android-Gerät die **[GitHub Releases-Seite](https://github.com/pobvolcom/pobvol_My_Checks_Android/releases/latest)**.
2. Scrollen Sie zum Bereich **Assets** und tippen Sie auf **`pobvol-my-checks.apk`**, um die Installationsdatei herunterzuladen.
3. Öffnen Sie die heruntergeladene Datei über die Benachrichtigungsleiste oder Ihre **Dateien / Downloads**-App.
4. **Berechtigung erteilen (falls gefragt):** Android blockiert aus Sicherheitsgründen standardmäßig Apps außerhalb des Play Stores. Tippen Sie im Hinweis-Fenster auf **Einstellungen** und aktivieren Sie **„Aus dieser Quelle zulassen“** für Ihren Browser bzw. Dateimanager.
5. Tippen Sie anschließend auf **Installieren**.

> **Hinweis zu Google Play Protect:** Falls beim Installieren eine Warnung von Play Protect erscheint (*„Unbekannte App“*), tippen Sie auf **Weitere Details** und wählen Sie **Trotzdem installieren**. Die App ist vollständig Open Source (GPL-3.0) und speichert alle Daten ausschließlich lokal auf Ihrem Gerät.

### Option 2: Automatische Updates mit Obtainium (Empfohlen)

Wenn Sie zukünftige Updates bequem und automatisch direkt von GitHub erhalten möchten, empfiehlt sich die kostenlose Open-Source-App **[Obtainium](https://github.com/ImranR98/Obtainium)**:

1. Installieren Sie **Obtainium** auf Ihrem Gerät.
2. Öffnen Sie Obtainium, tippen Sie auf **App hinzufügen** und fügen Sie folgende URL ein:
   ```text
   https://github.com/pobvolcom/pobvol_My_Checks_Android
   ```
3. Tippen Sie auf **Hinzufügen** und anschließend auf **Installieren**. Obtainium informiert Sie ab sofort automatisch über neue Versionen.

---

## 🛠️ Aus dem Quellcode bauen

* **Voraussetzungen:** Android Studio (aktuell stabil) oder JDK 11+ mit Android SDK (API 37)
* Repository klonen und Debug-APK erstellen:
  ```bash
  git clone https://github.com/pobvolcom/pobvol_My_Checks_Android.git
  cd pobvol_My_Checks_Android
  ./gradlew :app:assembleDebug
  ```

---

## 💾 Datenbankdiagramm

<img src="help/images/sqlite-db-schema-pobvol-my-checks.jpg" alt="DB Schema">

Das Bild visualisiert die Beziehungen und Struktur der SQLite-Datenbank – von Checklisten über Checkpunkte / Fragen, Protokolle, Antworten und Fotos bis hin zu Textbausteinen und Nachschlagetabellen.

---

## 🔒 Datenschutz

* **100 % lokale Speicherung:** Alle Checklisten, Prüfprotokolle, Fotos, Textbausteine und Einstellungen werden ausschließlich lokal auf Ihrem Gerät gespeichert.
* **Keine Datenweitergabe:** Es werden keinerlei Daten an externe Server, Cloud-Dienste oder Dritte übertragen. Sie behalten jederzeit die volle Kontrolle über Ihre Prüfdaten.
* [Datenschutzerklärung (Privacy Policy)](PRIVACY_POLICY.md)

---

## ⚖️ Lizenz

Sie können die App unter den Bedingungen der [GNU General Public License v3](LICENSE) ([https://www.gnu.org/licenses/gpl-3.0](https://www.gnu.org/licenses/gpl-3.0)) herunterladen, installieren, betreiben, modifizieren und weiterverbreiten.

---

## ⚠️ Haftungsausschluss

Die App wird in der Hoffnung bereitgestellt, dass sie nützlich sein wird, jedoch OHNE JEGLICHE GEWÄHRLEISTUNG; auch ohne die implizite Gewährleistung der MARKTGÄNGIGKEIT oder EIGNUNG FÜR EINEN BESTIMMTEN ZWECK. Der Entwickler haftet nicht für Datenverluste oder fehlerhafte Protokolle.

---

## ©️ Urheberrecht

Copyright © 2026 Volker Pobloth, pobvol Software Services
