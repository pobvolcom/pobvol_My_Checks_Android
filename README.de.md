🌐 **README-Sprache:** [English](README.md) | [Deutsch](README.de.md) | [Español](README.es.md) | [Français](README.fr.md)  
📖 **Benutzerhilfe:** [Deutsch](help/help_de.md) | [English](help/help_en.md) | [Español](help/help_es.md) | [Français](help/help_fr.md)  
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

<img src="help/images/pobvol_my_checks.png" width="100" alt="Logo"> **pobvol My Checks** ist eine mobile Anwendung zum Erstellen und Verwalten digitaler Checklisten, mit denen Sie die Ergebnisse von Inspektionen und Prüfungen (wie z. B. UVV-Prüfungen, Blutdruck, Wartungen usw.) erfassen, in Diagrammen auswerten und als PDF-Bericht ausgeben können. Die App ist Freie Software und wird als Open Source über GitHub veröffentlicht und bereitgestellt. Entwickelt mit Google Android Studio, Gemini und Antigravity.

---

## 📸 Screenshots

<img src="help/images/de/dashboard.png" width="40%" alt="Dashboard"> <img src="help/images/de/my-checklists.png" width="40%" alt="Checklisten">

<img src="help/images/de/fill-out-checklist.png" width="40%" alt="Prüfung durchführen"> <img src="help/images/de/my-logs.png" width="40%" alt="Meine Protokolle">

<img src="help/images/de/pdf.png" width="40%" alt="PDF-Bericht"> <img src="help/images/de/charts.png" width="40%" alt="Diagramme">

---

## ✨ Hauptfunktionen

* 📋 **Checklisten-Verwaltung (*Meine Checklisten*):**
    * Eigene Checklisten erstellen, bearbeiten, duplizieren und nach Kategorien (z. B. UVV, Gesundheit, Privat) filtern.
    * Flexible Checkpunkt-/Eingabetypen: Überschrift, Freitext, Zahl (mit optionalen Min-/Max-Grenzen), Datum, Datum & Uhrzeit, Checkbox, Auswahlliste (Combobox), Mehrfachauswahl, NFC-Tags, QR-Codes, GPS-Koordinaten auf Abruf, berechnete **Formel**-Felder sowie **Andere Checkliste** (Protokoll-Auswahl).
    * Pflicht- oder optionale Felder konfigurieren, benutzerdefinierte Sortierreihenfolgen mit automatischer Re-Indexierung festlegen sowie Optionen für **„In Protokollübersicht anzeigen“** (*Nein*, *Ja (nur Wert)*, *Ja (Titel: Wert)*), Übersichtssortierung und Diagramm-Anzeige einstellen.
* 🔍 **Prüfungsdurchführung & Protokolle (*Meine Protokolle*):**
    * Prüfprotokolle nach Status (*Alle*, *Unterschrieben*, *Abgeschlossen*, *In Bearbeitung*), Vorlage, Monat, Kunde oder hervorgehobenen Antwortfeldern filtern, sortieren und durchsuchen.
    * Prüfdaten, Notizen zu Kunde und Gerät, GPS-Positionen, NFC-/QR-Scans, Fotos, angehängte PDF-Dateien sowie digitale Unterschriften direkt vor Ort erfassen.
    * Hervorgehobene Zusammenfassungen direkt auf den Protokollkarten anzeigen (bis zu 2 Zeilen verkettet).
* 📄 **PDF-Bericht-Designer:**
    * Versandfertige **A4-PDF-Prüfberichte** mit anpassbarer Kopf-/Fußzeile, wählbaren Abschnitten, digitalen Prüfplaketten, erfasster Unterschrift, konfigurierbaren Fotogrößen (*Klein*, *Mittel*, *Groß*) und automatischer Einbindung angehängter PDF-Seiten generieren.
* 📊 **Dashboard & Diagramme:**
    * Interaktives Dashboard mit Protokoll-Auswertungen nach Status und nach Monat.
    * Verlaufsdiagramme für Protokolle sowie Zahlen- und Formelfelder mit Zeitraumfilter (*Alle*, *1M*, *6M*), Serienauswahl und **PDF-Diagramm-Export**.
* 📝 **Textbausteine (*Textbausteine*):**
    * Wiederverwendbare Standardtexte für wiederkehrende Mängel oder Bestätigungen mängelfreier Prüfungen nahtlos ohne Tastaturunterbrechung erstellen, organisieren und einfügen.
* 🔗 **Stammdaten checklistenübergreifend wiederverwenden (*Andere Checkliste*):**
    * Erfassen Sie wiederkehrende Stammdaten – z. B. **Kunden, Maschinen, Standorte oder Prüfmittel** – nur einmal in einer eigenen Checkliste und übernehmen Sie den zusammengesetzten Übersichts-String eines Protokolls per Tipp als Antwort in einer anderen Checkliste (z. B. Kunden bei einer UVV-Prüfung zuordnen, ganz ohne erneutes Abtippen).
    * Übernimmt automatisch die Sortierung der Quell-Checkliste (Standard: Datum absteigend oder das dort konfigurierte Sortierfeld) und speichert den Text revisionssicher direkt im Protokoll – sofort nutzbar in Übersicht, Suche sowie PDF- und SQL-Export.
* ⚙️ **Darstellung, Farben & Lokalisierung:**
    * Mehrsprachige Benutzeroberfläche (Deutsch, Englisch, Spanisch, Französisch) und Design-Unterstützung (System, Hell, Dunkel).
    * Individuelle Karten- & Schaltflächenfarben, Textgröße und Fettdruck mit **Export/Import der Einstellungen als JSON**.
    * Konfigurierbarer Standard-Prüfername, Sprachausgabe (TTS) und eigene Kategorien.
* 💾 **Datenbank, Backup & Middleware:**
    * 100 % Offline-Speicherung mit Room/SQLite, frei wählbarem Export-Ordner per Storage Access Framework (SAF), lokalem Datenbank-Backup/Import, Datenbank-Reset, integrierten Demodaten sowie SQL-Export mit SHA-256-Prüfsumme.
    * Hilfsskripte für den SQL-Import und Deeplink-Testpläne im Ordner [`middleware/`](middleware/).
* 🔗 **Deeplinks:**
    * Checklisten direkt per `pobvolmychecks://fill?...` (oder `mychecks://fill?...`) öffnen und Prüfer, Prüfort, Datum, Notizen sowie passende Checkpunkte automatisch vorbelegen.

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
