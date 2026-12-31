🌐
**Sprache:** [English](help_en.md) | [Deutsch](help_de.md) | [Español](help_es.md) | [Français](help_fr.md)

<img src="./images/pobvolMyChecksSocialMedia.jpg" width="100%" alt="pobvol My Checks Banner">

# ✅ pobvol My Checks - Benutzerhilfe

<img src="./images/pobvol_my_checks.png" width="100" alt="Logo"> Mit der Android-App **pobvol My
Checks** können Sie ganz einfach und schnell eigene Checklisten mit
Checkpunkten und Fragen erstellen und anschließend die Ergebnisse von Prüfungen und anderen
Aktivitäten festhalten und in PDF-Dokumenten ausgeben. Alle erfassten Daten werden
automatisch in SQL-Dateien gesichert. Datenstrukturen müssen nicht mit großem Aufwand in Datenbanken
programmiert werden. Deutsch, Englisch, Spanisch und Französisch werden unterstützt. 
Die App ist Freie Software und wird als Open Source über GitHub veröffentlicht und bereitgestellt.
Die App wurde mit Google Android Studio, Gemini und Antigravity entwickelt.

---

## ✨ Hauptfunktionen

* 📋 **[Dashboard](#dashboard)**
  * Startseite für den Zugriff auf Ihre Listen und Daten (Protokolle)
  * Balkendiagramme zeigen die Anzahl Ihrer Protokolle pro Status und Monat

* 📋 **[Meine Checklisten](#meine-checklisten)**
  * Erstellen Sie schnell und einfach eigene Listen (Kunden, Leitern, Maschinen, UVV-Prüfung, etc.)
  * Schnellzugriff auf Ihre Listen über die Kategorie (Stammdaten, UVV, Gesundheit, etc.)
  * Filtern Sie Ihre Listen nach Titel und Beschreibung

* 📋 **[Checkpunkte / Fragen](#checkpunkte--fragen)**
  * Gliedern Sie Ihre Liste mit Hilfe von Checkpunkten (thematische Abschnitte)
  * Fügen Sie Fragen (Felder) mit folgenden Eingabetypen hinzu: Freitext, Zahl, Datum, Datum &
    Uhrzeit, Ja-Nein-Checkbox, einfache und mehrfache Auswahl von frei definierbaren Optionen,
    NFC-Tags, QR-Codes, GPS-Koordinaten, einfache Berechnungen sowie Datenübernahme aus einer
    anderen Liste
  * Legen Sie fest, ob Eingaben erforderlich oder optional sind und ob diese in der Übersicht und in
    Diagrammen angezeigt werden sollen
  * Stellen Sie ein, wie die Übersichten sortiert werden sollen
  * Passen Sie die Reihenfolge der Checkpunkte und Fragen flexibel und einfach an

* 🔍 **[Prüfung durchführen](#prüfung-durchführen)**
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

* 🔍 **[Meine Protokolle](#meine-protokolle)**
  * Prüfen Sie die erfassten Daten in PDF-Dokumenten mit Bildern, angehängten PDF-Belegen und
    digitalen Prüfplaketten
  * Signieren Sie abgeschlossene Protokolle digital und werten Sie erfasste Zahlenwerte in
    Diagrammen aus
  * Filtern Sie die Übersichten nach Bearbeitungsstatus (in Bearbeitung, Abgeschlossen, Signiert)
  * Durchsuchen Sie die Übersichten nach Prüfer, Ort, Datum und markierten Fragen/Antworten
  * Ändern Sie die Sortierung der Übersichten – wenn erforderlich

* 🔗 **[Datenimport über Deeplinks](#deeplinks)**
  * Starten Sie die App per `pobvolmychecks://fill?...` (oder `mychecks://fill?...`)
  * Starten Sie damit direkt die Datenerfassung in einer ausgewählten Liste
  * Übergeben Sie Daten für Prüfer, Ort, Datum, Notizen und andere Fragen/Felder

* 📥 **[Datenimport aus CSV-Dateien](#import-aus-csv-dateien)**
  * Importieren Sie Stammdaten wie Kunden, Maschinen und Leitern in Ihre Listen, um diese in
    Prüflisten zu nutzen
  * Importieren Sie Prüfdaten und erstellen Sie damit Prüfprotokolle, in denen Sie nur noch die
    Prüfergebnisse eintragen müssen
  * Speichern Sie dazu CSV-Dateien in einem festgelegten Format im Importordner
    `Download/pobvolMyChecks/import/`
  * Starten Sie die App und damit den automatischen Import der Daten aus den CSV-Dateien

* 💾 **[Datenverwaltung](#datenverwaltung)**
  * Vollständige Offline-Funktionalität – keine Internetverbindung benötigt
  * Die App überträgt keine Daten an andere Server oder Dienstleister
  * Erstellen Sie lokale Sicherungskopien Ihrer SQLite-Datenbank und importieren Sie diese bei
    Bedarf
  * Nutzen Sie eine mitgelieferte Demodatenbank mit integrierten Beispieldaten, um die App
    kennenzulernen

* ⚙️ **[Einstellungen](#ihre-einstellungen)**
  * Klicken Sie im Dashboard auf das Menü-Symbol und wählen Sie im Menü den Eintrag "Einstellungen".
    Es öffnet sich das Einstellungsmenü. Von hier erreichen Sie alle Einstellungsmöglichkeiten.

---

## Dashboard

Das Dashboard ist Ihr Startpunkt.

<img src="./images/de/dashboard.png" alt="Dashboard">

Navigieren Sie über die Dashboard-Karten zu Ihren [Checklisten](#meine-checklisten) und
[Protokollen](#meine-protokolle):

- **Meine Checklisten**: Zeigt die Anzahl Ihrer Checklisten und öffnet die
  [Checklisten-Übersicht](#meine-checklisten).

- **Meine Protokolle nach Status**: Zeigt die Anzahl der erfassten Protokolle nach Status (**Alle**,
  **Signiert**, **Abgeschlossen**, **in Bearbeitung**) als Balkendiagramm mit dem jeweiligen Wert
  direkt über dem Balken. Ein Klick auf einen Balken öffnet direkt
  [Meine Protokolle](#meine-protokolle) vorgefiltert nach dem gewählten Status; ein Klick auf die
  Kartenüberschrift öffnet alle Protokolle.

- **Meine Protokolle nach Monat**: Zeigt die Anzahl der erfassten Protokolle pro Monat als
  Balkendiagramm (mit dem Wert direkt über jedem Balken) für die letzten 6 Monate mit Einträgen.
  Sind Werte für mehr als 6 Monate vorhanden, können Sie per Wischgeste oder über die Pfeiltasten
  nach links und rechts scrollen. Ein Klick auf einen Monatsbalken öffnet direkt
  [Meine Protokolle](#meine-protokolle) vorgefiltert nach dem gewählten Monat; ein Klick auf die
  Kartenüberschrift öffnet alle Protokolle.

Über das Menüsymbol oben links öffnen Sie ein Menü. Hier haben Sie Zugriff auf
- die Lizenzvereinbarung,
- die [Einstellungen](#ihre-einstellungen),
- die Benutzerhilfe (in der App können Sie über die Lupen-Symbole oben rechts die Schriftgröße
  anpassen und Screenshots per Klick im Vollbild vergrößern),
- und Sie können die App schließen.

[Nach oben ↑](#-pobvol-my-checks---benutzerhilfe)

---

## Meine Checklisten

Klicken Sie im Dashboard auf die Karte "Meine Checklisten" und öffnen Sie damit den entsprechenden
Bildschirm.

<img src="./images/de/my-checklists.png" alt="Meine Checklisten">

---

**Checkliste hinzufügen**: Neue Checklisten erstellen Sie recht schnell. Klicken Sie einfach auf den
**`+`** Button in der unteren rechten Ecke. Es öffnet sich der Dialog "Neue Checkliste".

<img src="./images/de/add-checklist.png" width="400" alt="add-checklist">

Tragen Sie im Feld Titel einen Namen für Ihre neue Checkliste ein,
ordnen Sie eine Kategorie zu und wenn Sie mögen, geben Sie eine kurze Beschreibung ein.

Optional können Sie unter *Fragen aus Checkliste kopieren* die Checkpunkte einer bestehenden
Checkliste als Vorlage übernehmen.

Mit dem Button "Hinzufügen" werden Ihre Eingaben gespeichert,
Ihre neue Checkliste wird erstellt und in der Übersicht angezeigt.

---

**Checklisten suchen**: Klicken Sie auf das Suchsymbol (🔍) in der oberen Leiste, um Checklisten nach
Titel, Beschreibung oder Kategorie zu finden.

---

**Checklisten nach Kategorie filtern**: Filtern Sie die Liste, indem Sie auf eine Kategorie klicken
(Health, UVV, usw.). Ein Klick auf **Alle** hebt den Filter wieder auf.

---

**Checkliste bearbeiten**: Klicken Sie in einer Checklistenkarte auf das Ändern-Symbol (✏️), öffnet
sich das Fenster "Checkliste bearbeiten". Hier können Sie den Titel, die Kategorie und die
Beschreibung anpassen.

<img src="./images/de/edit-checklist.png" width="400" alt="edit-checklist">

---

**Checkliste kopieren**: Klicken Sie in einer Checklistenkarte auf das Kopieren-Symbol (📄), öffnet
sich das Fenster "Checkliste duplizieren".

<img src="./images/de/copy-checklist.png" width="400" alt="copy-checklist">

Passen Sie den Titel an und wählen Sie **[Duplizieren]**.
Die neue Checkliste wird als Kopie der gewählten Checkliste erstellt und in der Übersicht angezeigt.

---

**Checkpunkte / Fragen**: Klicken Sie in einer Checklistenkarte auf das Frage-Symbol (💬), öffnet
sich der Bildschirm "Checkpunkte/Fragen". Hier verwalten Sie die Checkpunkte und Fragen für die
gewählte
Checkliste. Wie das geht, finden Sie etwas weiter unten im
Kapitel [Checkpunkte / Fragen](#checkpunkte--fragen).

---

**Checkliste löschen**: Klicken Sie in einer Checklistenkarte auf das Lösch-Symbol (🗑️), öffnet sich
ein Fenster, in welchem Sie die Löschung bestätigen müssen. Das Löschen einer Checkliste löscht
automatisch die zugehörigen Fragen. Bitte beachten Sie: Checklisten, zu denen bereits ein Protokoll
erfasst wurde, können nicht gelöscht werden.

---

**Protokolle anzeigen und Prüfung hinzufügen**: Klicken Sie auf eine Checkliste, öffnet sich
der Bildschirm "Meine Protokolle". Dieser listet die erfassten Protokolle für die gewählte
Checkliste. Klicken Sie auf den **`+`** Button in der unteren rechten Ecke, um ein Protokoll
hinzuzufügen. Weitere Informationen finden Sie im
Kapitel [Prüfung durchführen](#prüfung-durchführen).

---

**Chart(s) anzeigen**: Wurden zu einer Checkliste mindestens 3 Protokolle erfasst, wird das
Chart-Symbol (📈) angezeigt. Mit diesem Icon öffnen Sie den Chart-Bildschirm. Dieser zeigt in einem
ersten Chart, wie viele Prüfberichte pro Tag erfasst wurden. Über die Auswahlchips unterhalb der
Zeitraum-Filter (**Datenreihen auswählen**) können Sie flexibel festlegen, welche numerischen und
berechneten Fragen (Typ *Zahl* oder *Berechnung*) als Diagramme angezeigt werden sollen. Die
Vorauswahl entspricht der jeweiligen Fragen-Einstellung **In Diagrammen anzeigen**. Über die
Zeitraum-Filter (**Alle**, **1 Monat**, **6 Monate**) können Sie den angezeigten Zeitraum
eingrenzen, und über das PDF-Symbol lassen sich die ausgewählten Diagramme direkt als PDF
exportieren und teilen.

<img src="./images/de/charts.png" alt="Statistik-Diagramme">

[Nach oben ↑](#-pobvol-my-checks---benutzerhilfe)

---

## Checkpunkte / Fragen

Auf diesem Bildschirm verwalten Sie die Checkpunkte und Fragen einer Checkliste.

<img src="./images/de/checkpoints-questions.png" alt="Checkpunkte / Fragen">

---

Dazu werden folgende Antworttypen unterstützt: Abschnitt / Kontrollpunkt, Text, Zahl, Datum, Datum
& Uhrzeit, Kontrollkästchen, einfache Auswahlliste, Mehrfachauswahlliste, NFC, QR-Code,
GPS-Koordinaten, Berechnung und Andere Checkliste.

- **Abschnitt / Kontrollpunkt**: Dient als Überschrift zur optischen Gliederung längerer
  Checklisten in thematische Abschnitte (erfordert keine Eingabe beim Ausfüllen).

- **Text**: Flexible Texteingaben. Kurze Texteingaben werden im PDF rechtsbündig ausgegeben. Längere
  Texteingaben und Eingaben über mehrere Zeilen werden linksbündig ausgegeben.

- **Zahl**: Eingabe von numerischen Werten. Sie können einen Minimum- und einen Maximumwert
  sowie optional einen **Standardwert** zuordnen (dieser wird beim Ausfüllen einer neuen Checkliste
  automatisch vorbelegt und kann jederzeit geändert werden). Min-/Max-Werte dürfen bei der Eingabe
  nicht unter- bzw. überschritten werden. Über die Option **In Diagrammen anzeigen** legen Sie
  fest, ob dieser Zahlenwert standardmäßig in den Statistik-Diagrammen ausgewählt ist.

- **Datum**: Auswahl eines Datums über den Kalender-Dialog im sprachabhängigen Datumsformat.

- **Datum & Uhrzeit (Datum_Zeit)**: Auswahl von Datum und Uhrzeit über Kalender- und Uhrzeit-Dialog
  im sprachabhängigen Format. Über den Button **Jetzt** lassen sich das aktuelle Datum und die
  aktuelle Uhrzeit mit einem Klick eintragen und bei Bedarf anschließend anpassen.

- **Kontrollkästchen**: Ja/Nein-Umschalter.

- **Auswahlliste**: Mögliche Optionen müssen kommagetrennt erfasst werden. Eine Option wird dann
  beim Ausfüllen der Checkliste ausgewählt. Man kann auch Hintergrundfarben (grün, gelb oder rot)
  angeben, indem man Farbtags in Klammern einfügt, wie zum Beispiel
  `ohne erkennbare Mängel [grün], Reparatur erforderlich [rot]` oder `Mängel beseitigt [gelb]`. Im
  PDF-Export wird die ausgewählte Option mit einem farblich hervorgehobenen Hintergrundfeld
  gedruckt.

- **Mehrfachauswahl**: Mögliche Optionen müssen kommagetrennt erfasst werden. Eine oder mehrere
  Optionen werden dann beim Ausfüllen der Checkliste ausgewählt. Man kann auch Hintergrundfarben
  (grün, gelb oder rot) angeben, indem man Farbtags in Klammern einfügt, wie zum Beispiel
  `Option 1 [grün], Option 2 [rot]` oder `Option 3 [gelb]`. Im PDF-Export werden die ausgewählten
  Optionen mit einem farblich hervorgehobenen Hintergrundfeld gedruckt.

- **NFC**: Physische NFC-Tags auslesen und die Daten übernehmen.

- **QR-Code**: QR-Codes mit der Kamera scannen und den enthaltenen Wert in das Antwortfeld
  übernehmen.

- **GPS-Koordinaten**: Ermittelt die aktuelle Position direkt über die Android-Standortdienste (ohne
  Google Play Services) im Format `Breitengrad, Längengrad`. Die Koordinaten können jederzeit
  manuell angepasst und über **Auf Karte öffnen** in einer installierten Karten-App angezeigt
  werden.

- **Berechnung**: Berechnet automatisch schreibgeschützte Ergebnisse aus anderen Feldern derselben
  Checkliste – ohne Formelsyntax eingeben zu müssen. Unterstützt werden numerische Operationen
  (`A − B`, `A + B`, `A × B`, `A ÷ B` mit optionaler Einheit und Nachkommastellen, z. B.
  `Kilometerstand Zielort − Kilometerstand Startort` in `km`), Zeitdifferenzen zwischen zwei Datums-
  oder Datum-&-Uhrzeit-Feldern (z. B. `Ankunft − Abfahrt` als `1,25 Std (1 Std 15 Min)`,
  `1 Std 15 Min`, Dezimalstunden, Minuten oder Tage) sowie **Wert aus verknüpfter Checkliste**
  (liest ein beliebiges Feld aus dem gewählten Protokoll einer Frage vom Typ *Andere Checkliste*
  schreibgeschützt aus, z. B. `Kunde → KDNR` oder `Kunde → Stundensatz`). Berechnungen können auch
  auf andere Berechnungen zugreifen (z. B. Durchschnittsgeschwindigkeit `Strecke ÷ Fahrzeit` oder
  Weiterrechnen mit einem ausgelesenen Zahlenwert). Über **In Diagrammen anzeigen** legen Sie fest,
  ob das Ergebnis standardmäßig in den Statistik-Diagrammen erscheint.

- **Andere Checkliste**: Verknüpft eine **Quell-Checkliste** (z. B. eine eigene Stammdaten-Checkliste
  wie *Kunde*, *Maschinen*, *Standorte* oder *Prüfmittel*), sodass bereits erfasste Protokolle
  direkt als Textantwort ausgewählt werden können – ganz ohne erneutes Abtippen. Zur Auswahl steht
  exakt der zusammengesetzte Übersichts-String jedes Protokolls aus der Quell-Checkliste (alle
  Fragen mit aktivierter Option **In Protokollübersicht anzeigen**). Die Reihenfolge im Auswahlmenü
  richtet sich automatisch nach der Sortierung der Quell-Checkliste (Standard: Datum absteigend oder
  die über **In Protokollübersicht sortieren** festgelegte Frage). Enthält die aktuelle Checkliste
  weitere bearbeitbare Felder mit **demselben Fragentitel** wie in der Quell-Checkliste (z. B.
  `KDNR`, `Adresse` oder `Telefon`), werden diese beim Auswählen automatisch vorbelegt; für
  schreibgeschützte Stammdatenfelder steht alternativ die Berechnungsart **Wert aus verknüpfter
  Checkliste** zur Verfügung. Da die gewählten Werte direkt im Protokoll gespeichert werden, bleiben
  abgeschlossene Prüfprotokolle auch bei späteren Änderungen an den Stammdaten revisionssicher und
  funktionieren nahtlos in Protokollübersicht, Suche, PDF-Bericht und SQL-Export.

---

**Checkpunkt/Frage hinzufügen**: Klicken Sie einfach auf den **`+`** Button in der unteren rechten
Ecke. Es öffnet sich der Dialog "Checkpunkt/Frage hinzufügen". Tragen Sie im Feld Titel einen Namen
für Ihren neuen Checkpunkt / Ihre neue Frage ein und ordnen Sie einen Antworttyp zu. Abhängig vom
Antworttyp sind weitere Angaben erforderlich oder möglich. Wenn Sie mögen, geben Sie eine kurze
Beschreibung ein. Sie können auch die Sortiernummer eintragen, das macht die App aber für Sie
automatisch. Neue Checkpunkte/Fragen werden automatisch als erforderlich markiert. Ändern Sie diese
Einstellung, wenn die Frage nicht unbedingt beantwortet werden muss. Über die Option **In
Protokollübersicht anzeigen** (*Nein*, *Ja (nur Wert)*, *Ja (Titel: Wert)*, *Ja – neue Zeile (nur
Wert)* oder *Ja – neue Zeile (Titel: Wert)*) legen Sie fest, ob und ggf. ab einer neuen Zeile die
Antwort direkt auf den Protokollkarten angezeigt wird. Über **In Protokollübersicht sortieren**
(*Nein (Standard: Datum ↓)*, *Aufsteigend (↑)* oder *Absteigend (↓)*) können Sie die Frage
zusätzlich
als Standard-Sortierkriterium für die Protokollübersicht dieser Checkliste festlegen (pro Checkliste
ist maximal eine Frage als Standard-Sortierung aktiv; die gewählte Frage wird in der Fragenliste mit
dem Hinweis **Sortierung ↑** bzw. **Sortierung ↓** markiert). Mit dem Button "Speichern" werden Ihre
Eingaben gespeichert und in der Übersicht angezeigt.

---

**Reihenfolge anpassen**: Zu jedem Eintrag wird die Sortiernummer angezeigt (z. B. `#1`, `#2`).
Damit wird die Position in der Liste gesteuert. Verwenden Sie die Aufwärts- (↑) / Abwärts-Pfeile
(↓), um die Reihenfolge der Fragen anzupassen. Eine Änderung bewirkt, dass die Sortiernummern
anderer Einträge automatisch angepasst werden.

---

**Checkpunkt/Frage bearbeiten**: Klicken Sie bei einem Eintrag auf das Ändern-Symbol (✏️), öffnet
sich der Dialog "Checkpunkt/Frage bearbeiten". Hier können Sie den Titel, die Beschreibung, die
Sortiernummer, den Antworttyp, die Anzeige sowie die Standard-Sortierung in der Protokollübersicht
anpassen. Natürlich können Sie auch anpassen, ob der Eintrag erforderlich oder optional ist.

<img src="./images/de/edit-checkpoint-question.png" width="400" alt="Checkpunkt/Frage bearbeiten">

---

**Checkpunkt/Frage löschen**: Klicken Sie bei einem Eintrag auf das Lösch-Symbol (🗑️), öffnet sich
ein Fenster, in welchem Sie die Löschung bestätigen müssen.

[Nach oben ↑](#-pobvol-my-checks---benutzerhilfe)

---

## Prüfung durchführen

Klicken Sie im Dashboard auf die Karte "Meine Checklisten" und öffnen Sie damit den entsprechenden
Bildschirm. Mit einem Klick auf eine Checklistenkarte öffnen Sie dann den Bildschirm "Meine
Protokolle". Hier starten Sie die Erfassung einer Prüfung mit einem Klick auf das "+"-Zeichen unten
rechts.
Es öffnet sich das Formular "Eintrag hinzufügen".

<img src="./images/de/fill-out-checklist.png" alt="Eintrag hinzufügen">

---

- **Fortschrittsbalken im Kopfbereich**: Direkt unter Titel und Status der Checkliste zeigt ein
  Fortschrittsbalken live an, wie viele erforderliche Fragen bereits beantwortet wurden (z. B.
  `3 / 5 (60 %)`). Sobald alle Pflichtfragen ausgefüllt sind, wechselt die Anzeige auf Grün.

---

- **Allgemeine Daten (Prüfer, Prüfdatum, Prüfort, Notizen)**:
  - **Prüfer**: Der Prüfer wurde automatisch aus den Einstellungen ausgefüllt. Sie können diesen
    ändern.
  - **Prüfdatum**: Das Datum wurde mit dem aktuellen Datum vorbelegt. Sie können dieses ändern.
  - **Prüfort**: Der Ort wurde automatisch aus den Einstellungen ausgefüllt. Sie können diesen
    ändern.
  - **Notizen**: Wenn Sie mögen, können Sie zusätzliche Angaben zur Prüfung in den Notizen
    eintragen (bis zu 500 Zeichen, Zeichenzähler rechts unter dem Feld). Nutzen Sie diese
    Möglichkeit, da die Notizen in der Protokollübersicht angezeigt werden. Das erleichtert Ihnen
    das Auffinden einer Prüfung.

---

- **Checkpunkte/Fragen**: Beantworten Sie nun alle erforderlichen Checklistenfragen. Zahlenfelder
  mit konfiguriertem **Standardwert** werden bei einer neuen Prüfung automatisch vorbelegt und
  können jederzeit angepasst werden. Sie können die Bearbeitung jederzeit speichern und später
  weitermachen. Nutzen Sie dazu den Speichern-Button im Kopfbereich des Formulars. Zusätzlich
  finden Sie einen Speicherbutton auch am Ende der Liste. Sollten noch nicht alle erforderlichen
  Fragen beantwortet sein, wird der Status mit "In Bearbeitung" vorbelegt. Wenn alle erforderlichen
  Checkpunkte/Fragen beantwortet wurden, wird der Status beim Speichern automatisch auf
  "Abgeschlossen" geändert.

---

- **Antwortnotizen & Textbausteine**: Direkt unterhalb jedes Eingabefeldes befindet sich links eine
  kompakte Symbolleiste für Zusatzfunktionen (bei Textfeldern steht rechts daneben der
  Zeichenzähler `x / 500`). Über das Notiz-Symbol blenden Sie das Feld für optionale
  **Antwortnotizen** (bis zu 500 Zeichen) ein oder aus; diese werden auf Wunsch mit im PDF
  ausgegeben. Sowohl bei Textantworten als auch bei Antwortnotizen können Sie über das
  Textbaustein-Symbol rechts im Eingabefeld gespeicherte Standardtexte aus Ihren
  [Textbausteinen](#textbausteine) direkt einfügen.

---

- **Eingabe zurücksetzen**: Über das Zurücksetzen-Symbol (↺) in der Symbolleiste unterhalb einer
  Frage können Sie alle Eingaben zu dieser einzelnen Frage wieder auf leer (`NULL`) zurücksetzen –
  inklusive Antwortwert, Antwortnotiz, Foto (inkl. Bildgröße) und angehängtem PDF-Dokument.

---

- **Datum & Uhrzeit („Jetzt“)**: Bei Fragen vom Typ *Datum & Uhrzeit* können Sie über den Button
  **Jetzt** mit einem einzigen Klick das aktuelle Datum und die aktuelle Uhrzeit eintragen (ideal
  z. B. für Start- und Ankunftszeiten). Durch Anklicken des Feldes oder des Uhr-Symbols lässt sich
  der Wert jederzeit über den Kalender- und Uhrzeit-Dialog ändern.

---

- **GPS-Koordinaten**: Klicken Sie bei GPS-Fragen auf **GPS-Position ermitteln**, um Ihren aktuellen
  Standort direkt über die Android-Standortdienste (ohne Google Play Services) als
  `Breitengrad, Längengrad` zu erfassen. Die App benötigt dazu die Standortberechtigung und
  aktivierte Standortdienste auf Ihrem Gerät. Ein erneuter Klick während der Ortung bricht die Suche
  ab. Die Koordinaten können jederzeit manuell angepasst werden; sobald gültige Koordinaten
  eingetragen sind, öffnet der Button **Auf Karte öffnen** den Standort in einer auf Ihrem Gerät
  installierten Karten-App.

---

- **Berechnungen**: Felder vom Typ *Berechnung* werden beim Ausfüllen und beim späteren Bearbeiten
  eines Protokolls automatisch live berechnet, sobald die zugrunde liegenden Werte eingetragen
  wurden. Das berechnete Ergebnis wird beim Speichern übernommen und steht in der
  Protokollübersicht, im PDF-Bericht sowie in den Statistik-Diagrammen zur Verfügung.

---

- **Andere Checkliste (Stammdaten übernehmen)**: Bei Fragen vom Typ *Andere Checkliste* tippen Sie
  auf das Checklisten-Symbol rechts im Eingabefeld (analog zu den Textbausteinen). Es öffnet sich
  ein Auswahlmenü mit den vollständigen Übersichts-Strings aller Protokolle der verknüpften
  Quell-Checkliste (z. B. alle Einträge Ihrer Checkliste *Kunde*). Mit einem Tipp auf den
  gewünschten Eintrag wird der Text direkt übernommen (und ersetzt eine eventuell vorherige Auswahl)
  – gleichnamige bearbeitbare Felder derselben Checkliste (z. B. `KDNR`, `Telefon`) werden dabei
  automatisch mit ausgefüllt und passende **Berechnung (Wert aus verknüpfter Checkliste)**-Felder
  aktualisieren sich schreibgeschützt in Echtzeit. Das spart viel Tipparbeit bei wiederkehrenden
  Prüfungen (z. B. UVV), und bei Bedarf lassen sich bearbeitbare Felder noch manuell anpassen.

---

- **NFC Tags**: Für NFC-Fragen klicken Sie auf den NFC-Button und halten einen NFC-Tag an die
  Rückseite Ihres Geräts, damit dieser gescannt werden kann. Wenn alles geklappt hat, wurden die
  Daten in das Antwortfeld übernommen. Bitte beachten Sie, dass dazu auf Ihrem Gerät NFC
  eingeschaltet sein muss.

---

- **QR-Codes**: Für QR-Code-Fragen klicken Sie auf den Button "QR-Code scannen". Damit öffnet sich
  der Kamerascanner und Sie können den Code aufnehmen. Wenn alles geklappt hat, wurden die Daten in
  das Antwortfeld übernommen. Bitte beachten Sie, dass die App dazu Kamera-Berechtigungen benötigt.

---

- **Links im Browser öffnen**: Enthält eine Text-, NFC- oder QR-Code-Antwort eine Webadresse (URL),
  erscheint automatisch der Button **Link im Browser öffnen**, mit dem Sie die Zielseite direkt
  aufrufen können.

---

- **Bild hinzufügen**: Klicken Sie in der Symbolleiste unterhalb des Antwortfeldes auf das
  Kamera-Symbol (*Bild aufnehmen*) oder das Galerie-Symbol (*Bild hochladen*), um ein Foto zu einer
  Antwort hinzuzufügen. Bilder werden in dem Ordner (`/Download/pobvolMyChecks/pictures`)
  gespeichert. Legen Sie über die Auswahlchips "S", "M", "L" fest, in welcher Größe ein Bild im
  PDF-Dokument ausgegeben werden soll (Standard: S = 75px, M = 150px, L = 300px). Das können Sie pro
  Bild / Antwort individuell festlegen.

---

- **PDF-Dokument anhängen**: Über das PDF-Symbol in der Symbolleiste unterhalb des Antwortfeldes
  können Sie zu jeder Antwort zusätzlich ein optionales **PDF-Dokument** hochladen (z. B. Belege,
  Rechnungen oder Nachweise; mehrere Belege lassen sich vorab in einem gemeinsamen PDF bündeln). Ein
  angehängtes PDF lässt sich direkt über die Antwortkarte im PDF-Viewer öffnen, durch ein anderes
  PDF ersetzen oder wieder entfernen. Die Datei wird im Ordner `/Download/pobvolMyChecks/documents`
  gespeichert. Beim Erstellen des Protokoll-PDFs erscheint ein entsprechender Hinweis direkt unter
  der Antwort und alle Seiten des angehängten PDFs werden automatisch als Anhangsseiten am Ende des
  Prüfberichts eingebunden.

---

- **PDF- und SQL-Dateien**: PDF- und SQL-Dateien werden für vollständig ausgefüllte Checklisten
  automatisch erstellt, sobald alle erforderlichen Daten erfasst wurden. Der Status wird automatisch
  auf "Abgeschlossen" gesetzt. Eine PDF-Datei wird im Ordner `Download/pobvolMyChecks/pdf`
  gespeichert. Eine SQL-Datei wird im Ordner `Download/pobvolMyChecks/sql` gespeichert. Für jede
  SQL-Datei wird zusätzlich eine Datei mit der entsprechenden Checksumme im sql-Ordner gespeichert.
  Wurden Bilder oder PDF-Dokumente hinzugefügt, werden diese ebenfalls in den sql-Ordner kopiert.

[Nach oben ↑](#-pobvol-my-checks---benutzerhilfe)

---

## Meine Protokolle

Klicken Sie im Dashboard auf die Karten „Meine Protokolle nach Status“ (oder direkt auf einen
Status-Balken für eine vorgefilterte Ansicht) bzw. „Meine Protokolle nach Monat“ (oder direkt auf
einen Monatsbalken für den jeweiligen Monat), um den entsprechenden Bildschirm zu öffnen.

<img src="./images/de/my-logs.png" alt="Meine Protokolle">

---

Sehen Sie aufgezeichnete Protokolle an, filtern Sie die Liste, bearbeiten Sie Ihre
Antworten und erstellen Sie sofort Ihren DIN A4 PDF-Bericht.

---

**Einstellungen**: Klicken Sie auf das Zahnrad-Symbol (⚙), öffnet sich das
[Einstellungsmenü](#ihre-einstellungen). Von hier erreichen Sie unter anderem den
[PDF-Designer](#pdf-designer), um das Layout der PDF-Berichte (Kopfzeile, Fußzeile, Seitenumbrüche,
Datums- und Statusanzeige) sowie die Bildgrößen für S, M und L (Standard: 75px, 150px, 300px) an
Ihre Wünsche anzupassen.

---

**Protokoll hinzufügen**: Klicken Sie dazu einfach auf den **`+`** Button in der unteren rechten
Ecke. Weitere Informationen finden Sie im Kapitel [Prüfung durchführen](#prüfung-durchführen).

---

**Protokolle suchen**: Klicken Sie auf das Suchsymbol (🔍) in der oberen Leiste, um Protokolle nach
Datum, Checklisten-Titel, Prüfer, Notizen sowie allen Antworten zu durchsuchen, die für die Anzeige
in der Protokollübersicht aktiviert sind (bei der Option *Ja (Titel: Wert)* einschließlich des
Fragetitels).

---

**Protokolle nach Status filtern**: Filtern Sie die Liste, indem Sie auf einen Status klicken
(Signiert, Abgeschlossen, In Bearbeitung). Ein Klick auf Alle hebt den Filter wieder auf.

---

**Protokolle sortieren**: Standardmäßig werden Protokolle nach Datum absteigend sortiert – oder
nach der Frage, die für die jeweilige Checkliste unter [Checkpunkte / Fragen](#checkpunkte--fragen)
als Standard-Sortierkriterium hinterlegt wurde. Über den Chip **Sortierung** direkt unter den
Status-Filtern können Sie jederzeit spontan zwischen **Datum** und jeder beliebigen Frage/Antwort
wechseln sowie die Richtung festlegen. Mit dem Chip **Aufsteigend / Absteigend** kehren Sie die
Sortierrichtung mit einem Klick um; über **Standard** stellen Sie die ursprüngliche
Standard-Sortierung wieder her. Die Sortierung erfolgt automatisch typgerecht (Zahlen und Formeln
numerisch, Datum/Uhrzeit chronologisch, Text alphabetisch ohne Unterscheidung von Groß- und
Kleinschreibung); leere Antworten erscheinen immer am Ende und bei Gleichstand gilt weiterhin das
Datum absteigend. Wird nach einer Frage sortiert, die sonst nicht in der Übersicht eingeblendet ist,
wird ihr Antwortwert automatisch auf den Protokollkarten angezeigt.

---

**Eintrag bearbeiten**: Klicken Sie in einer Karte auf das Ändern-Symbol (✏️), öffnet sich das
Fenster "Eintrag bearbeiten" und Sie können Ihre Eingaben anpassen. Auch bereits signierte
Protokolle können bearbeitet werden: Beim erneuten Speichern ändert sich der Status wieder auf
**Abgeschlossen** (bzw. **In Bearbeitung**, falls Pflichtfelder leer sind). Nach erneuter Prüfung
kann das PDF anschließend wieder signiert werden.

---

**Protokoll löschen**: Klicken Sie in einer Karte auf das Lösch-Symbol (🗑️), öffnet sich ein
Fenster, in welchem Sie die Löschung bestätigen müssen. Das Löschen eines Protokolls löscht alle
zugehörigen
Antworten. Bitte beachten Sie: Im Status **Signiert** sind Protokolle vor direktem Löschen geschützt
(das Lösch-Symbol ist nicht aktiv). Möchten Sie ein signiertes Protokoll dennoch löschen, öffnen Sie
es zunächst über das Ändern-Symbol (✏️) und speichern es erneut – dadurch wechselt der Status auf
**Abgeschlossen** (bzw. **In Bearbeitung**) und das Protokoll kann anschließend gelöscht werden.

---

**PDF anzeigen**: Klicken Sie in einer Karte auf das PDF-Symbol, öffnet sich ein PDF-Viewer und
zeigt das erzeugte PDF (inkl. aller an Antworten angehängten PDF-Seiten am Dokumentende) an. Dieses
können
Sie dann drucken oder teilen. Sollten Sie eine neue Version des PDFs benötigen, klicken Sie in einer
Karte auf das Ändern-Symbol (✏️). In dem Fenster "Eintrag bearbeiten" speichern Sie das Protokoll
erneut. Wenn alle erforderlichen Fragen beantwortet wurden, wird damit eine neue PDF-Datei erstellt.
Warten Sie, bis die App-Nachricht nicht mehr sichtbar ist, bevor Sie auf das PDF-Icon klicken.

<img src="./images/de/pdf.png" alt="PDF-Bericht">

---

**PDF signieren**: Bei abgeschlossenen Protokollen erscheint das Signieren-Symbol (✍️). Klicken Sie
darauf, um das PDF-Protokoll mit Ihrer im [PDF-Designer](#pdf-designer) hinterlegten Unterschrift
zu versehen. Der Status ändert sich dadurch auf **Signiert** und die PDF-Datei wird automatisch neu
erstellt.

[Nach oben ↑](#-pobvol-my-checks---benutzerhilfe)

---

## Deeplinks

Über Deeplinks können Sie eine bestimmte Checkliste direkt von außen (z. B. aus einer
HTML-Aufgabenliste im Browser oder über einen QR-Code) starten und Felder automatisch vorbelegen.

**Aufbau:**

```text
pobvolmychecks://fill?checklist=UVV&prüfer=Max&prüfort=Halle%201&notizen=Leiter%2012
```

*(Alternativ wird auch das Schema `mychecks://fill?...` unterstützt. Werte mit Leer- oder
Sonderzeichen müssen URL-codiert werden.)*

- **Checkliste auswählen**: `checklist` (oder `checklistId`, `id`, `title`) – sucht nach ID oder
  Titelbestandteil.

- **Kopfdaten vorbelegen**: `prüfer` (`pruefer`, `inspector`), `prüfort` (`pruefort`, `standort`,
  `halle`, `location`), `datum` (`date`), `notizen` (`notes`, `bemerkung`, `hinweis`),
  `seriennummer` (`deviceId`, `device`, `snr`, `serial`).

- **Eigene Checkpunkte vorbelegen**: Jeder zusätzliche Parameter, dessen Name dem Titel eines
  Checkpunkts entspricht (oder darin enthalten ist), belegt dessen Antwortfeld automatisch vor.

- **Praxistipp**: Tabellenkalkulationen wie Excel oder Google Sheets blockieren benutzerdefinierte
  URL-Schemas aus Sicherheitsgründen. Nutzen Sie stattdessen HTML-Dateien im Browser oder QR-Codes
  (ein Beispiel mit Excel-Testplan und PowerShell-Skript befindet sich im GitHub-Repository unter
  `middleware/deep_link_test`).

[Nach oben ↑](#-pobvol-my-checks---benutzerhilfe)

---

## Import aus CSV-Dateien

Über den automatischen CSV-Import können Sie Protokolle (z. B. Kunden-, Anlagen- oder
Gerätestammdaten) gesammelt aus CSV-Dateien in bestehende Checklisten importieren.

* **Import-Ordner:** Legen Sie eine oder mehrere `.csv`-Dateien im Unterordner
  `Download/pobvolMyChecks/import/` ab.
* **Automatischer Start:** Nach dem Start der App (sowie direkt nach Bestätigung des Export-Ordners)
  werden alle vorhandenen `.csv`-Dateien automatisch verarbeitet. Während des Imports zeigt ein
  Dialog den aktuellen Fortschritt und nach Abschluss das Ergebnis (neu angelegt, überschrieben,
  Hinweise/Fehler) an.
* **Schutz vor Doppelimport:** Jede verarbeitete Datei `<name>.csv` wird im Anschluss automatisch in
  `<name>.csv.done` umbenannt und beim nächsten App-Start übersprungen.

**Aufbau einer CSV-Datei:**

```csv
header;checklist;Name / Firma;Adresse;Kontakt;Telefon;E-Mail;KDNR;**key**
data;Kunden;A001 Import;Strasse 1, D-12345 Ort;A. Name;0123-456;a@example.com;A001;KDNR
data;Kunden;A002 Import;Strasse 2, D-12345 Ort;B. Name;0123-789;b@example.com;A002;KDNR
```

* **Kopfzeile (`header`):** Die erste Spalte enthält das Schlüsselwort `header`, die zweite Spalte
  `checklist`. Alle weiteren Spaltenüberschriften geben die Titel der Fragen/Checkpunkte an, in
  welche die Antworten eingetragen werden sollen (Groß-/Kleinschreibung wird ignoriert).
* **Datenzeilen (`data`):** Die erste Spalte enthält das Schlüsselwort `data`, die zweite Spalte den
  Titel der Ziel-Checkliste (z. B. `Kunden`), gefolgt von den jeweiligen Antwortwerten.
* **Trennzeichen & Zeichensatz:** Trennzeichen (`;`, `,` oder Tabulator) sowie UTF-8 (mit/ohne BOM)
  und Windows-1252/ISO-8859-1 (z. B. Excel-Exporte mit Umlauten) werden automatisch erkannt.
* **Bestehende Protokolle überschreiben (`**key**`):** Enthält die Kopfzeile die optionale
  Steuerspalte `**key**`, kann in jeder `data`-Zeile der Titel einer Frage angegeben werden, die als
  eindeutiger Schlüssel dient (z. B. `KDNR`). Existiert in der Ziel-Checkliste bereits ein Protokoll
  mit demselben Schlüsselwert (z. B. `A001`), wird dieses Protokoll überschrieben; andernfalls wird
  ein neues Protokoll angelegt.
* **Protokoll-Header optional übergeben:** Über die optionalen Steuerspalten `**inspector**`
  (Prüfer), `**location**` (Prüfort), `**date**` (Datum, z. B. `27.12.2026` oder `2026-12-27`),
  `**notes**` (Notizen) und `**status**` (`IN_PROGRESS` / `in Bearbeitung`, `COMPLETED` /
  `Abgeschlossen` oder `SIGNED` / `Signiert`) lassen sich die Allgemeinen Daten pro Zeile gezielt
  setzen. Fehlen Spalten oder sind Zellen leer, greifen die Standardwerte der App (Einstellungen,
  heutiges Datum, automatischer Status anhand der Pflichtfragen).
* **CSV-Import-Log:** Jeder Import-Vorgang (verarbeitete Dateien, neu angelegte/überschriebene
  Protokolle, Warnungen bei nicht gefundenen Checklisten oder Spalten sowie Fehler) wird lokal im
  Importverzeichnis unter `Download/pobvolMyChecks/import/CSV-Import-Log.log` protokolliert. Sie
  können das Log direkt über den Button **CSV-Import-Log anzeigen** im Abschlussdialog oder
  jederzeit unter **Einstellungen → CSV-Import-Log** einsehen (inkl. **Zeilenumbruch** und
  **Schriftgröße per Lupe kleiner/größer**) und bei Bedarf leeren.

[Nach oben ↑](#-pobvol-my-checks---benutzerhilfe)

---

## Datenverwaltung

* **100 % lokale Speicherung:** Daten werden nur auf Ihrem Gerät gespeichert. Die App selbst
  überträgt keine Daten in die Cloud oder auf fremde Server.
* **Keine Datenweitergabe:** Es werden keinerlei Daten an externe Server, Cloud-Dienste oder Dritte
  übertragen. Sie behalten jederzeit die volle Kontrolle über Ihre Prüfdaten.

**Persönliche Einstellungen:** Ihre persönlichen Einstellungen liegen in einem abgesicherten Bereich
der App (`/data/data/com.pobvol.mychecks/shared_prefs`).

**SQLite Datenbank:** Checklisten, Protokolle und Textbausteine werden in einer lokalen Android
SQLite-Datenbank gespeichert. Auch diese liegt im abgesicherten Bereich der App
(`/data/data/com.pobvol.mychecks/databases`).
Das folgende Bild visualisiert genau die Beziehungen und Struktur der SQLite-Datenbank – von
Checklisten über Checkpunkte / Fragen, Protokollen, Antworten, Fotos bis hin zu Textbausteinen und
Nachschlagetabellen.

<img src="./images/sqlite-db-schema-pobvol-my-checks.jpg" alt="DB Schema">

**PDF-Dateien:** erstellt die App automatisch, sobald eine Prüfung abgeschlossen und das Protokoll
gespeichert wird. Die PDF-Dateien finden Sie in Ihrem **Download**-Ordner, Unterordner
`pobvolMyChecks/pdf`. PDFs, die Sie nicht mehr benötigen, können Sie aus diesem Ordner löschen.
Bitte beachten Sie, dass PDFs neu erstellt werden, sobald Sie das Protokoll noch einmal speichern.

**Bilder**, die Sie Ihren Antworten hinzufügen, finden Sie in Ihrem **Download**-Ordner, Unterordner
`pobvolMyChecks/pictures`. Die App nutzt diese, wenn ein PDF neu erstellt werden soll. Bilder, die
Sie nicht mehr benötigen, können Sie aus diesem Ordner löschen. Bitte beachten Sie, dass gelöschte
Bilder nicht in neu erstellten PDFs ausgegeben werden!

**PDF-Dokumente (Anhänge)**, die Sie einzelnen Antworten hinzufügen, finden Sie in Ihrem
**Download**-Ordner, Unterordner `pobvolMyChecks/documents`. Die App bindet deren Seiten beim
Erstellen eines Protokoll-PDFs automatisch als Anhang ein. Bitte beachten Sie, dass gelöschte
Dokumente bei einer Neuerstellung des Protokoll-PDFs nicht mehr angehängt werden können.

**SQL-Dateien** erstellt die App automatisch, sobald eine Prüfung abgeschlossen und das Protokoll
gespeichert wird. Die SQL-Dateien finden Sie in Ihrem **Download**-Ordner, Unterordner
`pobvolMyChecks/sql`. In diesem Ordner finden Sie für jede SQL-Datei eine Datei mit der
entsprechenden Checksumme. Zusätzlich werden Kopien der genutzten Bilder und PDF-Dokumente in diesem
Ordner abgelegt. Bitte beachten Sie, dass SQL-Dateien neu erstellt werden, sobald Sie ein
abgeschlossenes Protokoll noch einmal speichern.

Daten, die in Ihrem Download-Ordner liegen, können Sie mit einer anderen App (bspw. Autosync) auf
einen PC oder in die Cloud übertragen. **Die App pobvol My Checks überträgt keine Daten.**

[Nach oben ↑](#-pobvol-my-checks---benutzerhilfe)

---

## Ihre Einstellungen

Klicken Sie im Dashboard auf das Menü-Symbol und wählen Sie im Menü den Eintrag "Einstellungen".
Es öffnet sich das Einstellungsmenü. Von hier erreichen Sie alle Einstellungsmöglichkeiten.

<img src="./images/de/settings.png" width="400" alt="Einstellungsmenü">

---

### Anzeigemodus

Wählen Sie den Anzeigemodus, der zu Ihnen passt – System / Hell / Dunkel oder benutzerdefiniert.

<img src="./images/de/settings-display-mode.png" width="400" alt="Anzeigemodus">

---

### Anzeige / Farben

Passen Sie das Erscheinungsbild an Ihre Bedürfnisse an: Farben sowie das Schriftbild
(Titel-/Textfarbe, Schriftgröße und Fettdruck) lassen sich getrennt nach **Anzeigemodus** (*Hell*,
*Dunkel*, *Benutzerdefiniert*) und **Kartenart** (*Checkliste*, *Protokolle*, *Andere*) konfigurieren.

<img src="./images/de/settings-design-and-colors.png" width="400" alt="Anzeige und Farben">

---

### CSV-Import-Log

Prüfen Sie das Protokoll der durchgeführten CSV-Importe inkl. Hinweisen und Fehlermeldungen. Im
Log-Dialog können Sie über die Option **Zeilenumbruch** lange Zeilen umbrechen, die Schriftgröße
über die Lupen-Symbole (**kleiner / größer**) anpassen und das Log bei Bedarf leeren.

<img src="./images/de/settings-csv-import-log.png" width="400" alt="CSV-Import-Log">

---

### Datenbank

Verwalten Sie die lokale SQLite-Datenbank (Export, Import, Demodaten, Reset und App-Cache).

<img src="./images/de/database.png" width="400" alt="Datenbank">

- **Datenbank-Kopie erstellen**: Speichern Sie eine Kopie der Datenbank im Ordner
  `/Download/pobvolMyChecks/dbbackup` mit dem Namen `yyyy-mm-dd-time-mychecks-dbbackup.sqlite3`.
- **Datenbank importieren**: Importieren Sie eine Kopie der Datenbank aus dem Ordner
  `/Download/pobvolMyChecks/dbbackup`. Achtung! Sie überschreiben Ihre Daten. Wenn Sie Ihre Daten
  noch benötigen, erstellen Sie vorher eine Datenbank-Kopie.
- **Demo-Daten laden**: Zum Ausprobieren der App können Sie eine integrierte Demodatenbank mit
  Beispieldaten laden. Achtung! Sie überschreiben Ihre Daten. Wenn Sie Ihre Daten noch benötigen,
  erstellen Sie vorher eine Datenbank-Kopie.
- **Datenbank zurücksetzen**: Setzen Sie die Datenbank auf den Auslieferungsstand zurück. Achtung!
  Sie überschreiben Ihre Daten. Wenn Sie Ihre Daten noch benötigen, erstellen Sie vorher eine
  Datenbank-Kopie.
- **App-Cache leeren**: Löschen Sie den App-Cache. Sie löschen damit keine Einstellungen oder
  relevante Daten.

---

### Einstellungen exportieren

Sichern Sie Ihre persönlichen Einstellungen in einer Datei.

<img src="./images/de/settings-export-settings.png" width="400" alt="Einstellungen exportieren">

---

### Einstellungen importieren

Importieren Sie gesicherte Einstellungen bei Bedarf wieder in die App.

<img src="./images/de/settings-import-settings.png" width="400" alt="Einstellungen importieren">

---

### Export-Ordner

Legen Sie den gewünschten Export-Ordner fest.

<img src="./images/de/settings-export-folder.png" width="400" alt="Export-Ordner">

---

### Kategorien verwalten

Passen Sie die Checklisten-Kategorien (Titel, Symbol und Farbe) an Ihre Bedürfnisse an.

<img src="./images/de/settings-categories.png" width="400" alt="Kategorien verwalten">

---

### PDF-Designer

Passen Sie das Layout und die Inhalte Ihrer PDF-Dokumente an.

<img src="./images/de/pdf-designer.png" width="400" alt="PDF-Designer">

- **Kopfzeilen-Design**: Legen Sie den PDF-Kopfzeilentitel sowie Ihren **Standard-Prüfort** fest
  (dieser wird beim Ausfüllen neuer Checklisten automatisch vorbelegt). Über Schalter steuern Sie,
  ob Checklisten-Titel, Beschreibung, Status und Protokoll-Notizen (optional fett gedruckt) im PDF
  erscheinen.
- **Antworten-Design**: Bestimmen Sie über Schalter, ob unbeantwortete Fragen, Fragentitel,
  Fragenbeschreibungen, Antwortwerte, Antwortnotizen und Antwortbilder im PDF-Bericht ausgegeben
  werden.
- **Bildgröße im PDF**: Passen Sie die Pixelgrößen für die Stufen **S**, **M** und **L** nach Ihren
  Wünschen an (Standard: S = 75px, M = 150px, L = 300px).
- **Fußzeilen-Design**: Hinterlegen Sie einen Fußzeilentext / Haftungsausschluss und wählen Sie,
  ob Zeitstempel, Seitenzahlen, Prüfdatum und Prüfername gedruckt werden.

---

### Prüfer und Unterschrift

Tragen Sie Ihren Namen in das Feld Prüfer ein. Ihr Name wird damit in die Protokolle übernommen und
im PDF ausgegeben. Hinterlegen Sie Ihre Unterschrift, um abgeschlossene PDF-Berichte signieren zu
können.

<img src="./images/de/settings-inspector.png" width="400" alt="Prüfer und Unterschrift">

---

### Sprachausgabe

Wenn Sie mögen, schalten Sie die Sprachausgabe (TTS) ein. App-Nachrichten werden Ihnen dann
vorgelesen.

<img src="./images/de/settings-tts-on-off.png" width="400" alt="Sprachausgabe">

---

### Sprache

Wählen Sie die gewünschte App-Sprache (Englisch, Deutsch, Spanisch, Französisch).

<img src="./images/de/settings-language.png" width="400" alt="Sprache">

---

### Textbausteine

Hinterlegen Sie Textbausteine, um wiederverwendbare Standardtexte zu erstellen und beim Ausfüllen
von Checklisten schnell einzufügen.

<img src="./images/de/text-blocks.png" width="400" alt="Textbausteine">

- **Textbaustein hinzufügen**: Klicken Sie einfach auf den **`+`** Button in der unteren rechten
  Ecke. Es öffnet sich der Dialog "Textbaustein hinzufügen". Tragen Sie im Feld den Text ein. Mit
  dem Button "Speichern" wird Ihr Textbaustein gespeichert und in der Übersicht angezeigt.
- **Reihenfolge anpassen**: Zu jedem Eintrag wird die Sortiernummer angezeigt (z. B. `#1`, `#2`).
  Damit wird die Position in der Liste gesteuert. Verwenden Sie die Aufwärts- (↑) / Abwärts-Pfeile
  (↓), um die Reihenfolge der Texte anzupassen. Eine Änderung bewirkt, dass die Sortiernummern
  anderer Einträge automatisch angepasst werden.
- **Textbaustein bearbeiten**: Klicken Sie bei einem Eintrag auf das Ändern-Symbol (✏️), öffnet
  sich der Dialog "Textbaustein bearbeiten". Hier können Sie den Text anpassen.
- **Textbaustein löschen**: Klicken Sie bei einem Eintrag auf das Lösch-Symbol (🗑️), öffnet sich
  ein Fenster, in welchem Sie die Löschung bestätigen müssen.

[Nach oben ↑](#-pobvol-my-checks---benutzerhilfe)

---

## Technik / Architektur

- **Entwicklungssprache**: Kotlin

- **UI Framework**: Jetpack Compose & Material 3 (mit Edge-to-Edge-Unterstützung)

- **Datenbank**: Room Persistence Library (SQLite mit automatischen Schema-Migrationen & Cascade
  Deletes)

- **Dokumentenerstellung**: Android `PdfDocument` & `PdfRenderer` API (A4-Vektor-Rendering inkl.
  automatischer Einbindung angehängter PDF-Seiten)

- **Bildverarbeitung**: Coil Compose

- **Berechtigungen & Hardware**: Camera Contracts, NFC Foreground Dispatch, native
  Android-Standortdienste (`LocationManager`) und Scoped Storage MediaStore APIs

- **Unterstützte Geräte**: Android Smartphones, Tablets und Android-Desktop-/ChromeOS-Geräte

- **Unterstützte Sprachen**: Deutsch, Englisch, Spanisch und Französisch

**Mindestanforderungen:**

- **Betriebssystem**: Android 7.0 (Nougat, API-Level 24) oder neuer (optimiert bis Android
  API-Level 37)

- **Speicherplatz**: ca. 20–30 MB für die App sowie zusätzlicher freier Speicherplatz für lokale
  Datenbanken, Fotos, PDF-Protokolle und Datensicherungen (abhängig von der Nutzung)

- **Internetverbindung**: Nicht erforderlich (100 % offline nutzbar; die App benötigt keine
  Internet-Berechtigung)

- **Optionale Hardware & Berechtigungen**:
  - **Kamera**: Optional – nur erforderlich für Fotos in Protokollen und den QR-Code-Scanner
  - **NFC**: Optional – nur erforderlich zum Auslesen von NFC-Tags
  - **GPS / Standort**: Optional – nur erforderlich zum Erfassen von GPS-Koordinaten
  - **Sprachausgabe (TTS)**: Optional – nutzt die im System installierte Text-to-Speech-Engine

[Nach oben ↑](#-pobvol-my-checks---benutzerhilfe)

---

## Lizenz und Copyright

Die App **pobvol My Checks** ist [Freie Software](https://de.wikipedia.org/wiki/Freie_Software)☯ und
wird quelloffen ausgeliefert. Entwickelt mit Google Android Studio, Gemini und Antigravity. Der
Sourcecode wird
über [GitHub](https://github.com/pobvolcom/pobvol_My_Checks_Android)☯ veröffentlicht.

## ⚖️ Lizenz

![GPLv3 oder neuer](./images/gplv3-or-later.png)

Sie können die App unter den Bedingungen
der [GNU General Public License v3](https://www.gnu.org/licenses/gpl-3.0)☯ herunterladen,
installieren, betreiben, modifizieren und weiterverteilen.

## ⚠️ Haftungsausschluss

Die App wird in der Hoffnung, dass sie nützlich sein wird, aber OHNE JEGLICHE GEWÄHRLEISTUNG
bereitgestellt; sogar ohne die implizite Gewährleistung der MARKTFÄHIGKEIT oder EIGNUNG FÜR EINEN
BESTIMMTEN ZWECK. Der Entwickler haftet nicht für Datenverluste oder fehlerhafte Protokolle.

## ✅ Zustimmung

Durch Klicken auf [Akzeptieren & Zustimmen] haben Sie beim ersten Start bestätigt, dass Sie diese
Bedingungen gelesen, verstanden und akzeptiert haben.

## 🔗 Externe Links

Für die Inhalte verlinkter Seiten ist stets der jeweilige Anbieter oder Betreiber der Seiten
verantwortlich. Externe Links sind mit diesem Symbol gekennzeichnet: ☯

## ©️ Urheberrecht

Copyright © 2026 Volker Pobloth, pobvol Software Services. Alle Rechte vorbehalten.

[Nach oben ↑](#-pobvol-my-checks---benutzerhilfe)
