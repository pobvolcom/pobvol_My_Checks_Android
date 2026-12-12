So, jetzt noch einmal eine Zusammenfassung zu dem Thema „Testplan / Taskliste mit Deeplinks für My
Checks“.

 

Ich habe eine Excel mit 3 Testfällen erstellt à testplan_v1.xlsx

 

In dieser Datei sind Daten zu

Spalte C: Kunde

Spalte E: Kundenort

Spalte G: Prüfobjekt (Leiter)

Spalte I: Checkliste

Spalte K: Prüfer

 

Die Daten werden mit dem Excel-Befehl URLCODIEREN () für die Übergabe mittels deeplink aufbereitet.

Beispiel: Formel für die Kundendaten: =WENN (C6<>"";D$5&"="&URLCODIEREN (C6);"")

Für die oben genannten Daten wurden Spalten hinzugefügt, in welchen die Daten aufbereitet werden.

Spalte D: Kunde aufbereitet übergeben mit Parameter &kunde

Spalte F: Kundenort aufbereitet übergeben mit Parameter &prüfort

Spalte H: Prüfobjekt aufbereitet übergeben mit Parameter &leiter

Spalte J: Checkliste aufbereitet übergeben mit Parameter checklist

Spalte L: Prüfer aufbereitet übergeben mit Parameter &prüfer

Spalte M: Kunden und Prüfobjekt/Leiter zusammen aufbereitet übergeben mit Parameter &notizen

 

In Spalte N wird der deeplink-Text erstellt à ="pobvolmychecks://fill?" &J6 &L6 & F6 & M6.

In Spalte O wird dieser deeplink-Text dann in einen Link konvertiert à =HYPERLINK (N6;"Erfassung
starten").

In dem Beispiel werden nicht alle aufbereiteten  Daten in den deeplink übernommen. Das liegt daran,
dass Excel und GSheet nur maimal 255 Zeichen unterstützen. Danach zeigt der HYPERLINK einen Fehler.

 

Welche App kann man jetzt auf Android mit der Excel-Datei nutzen? Eigentlich keine ☹

Microsoft Excel und Google Sheets rufen keine Deeplinks / Custom URLs auf.

Also, alles was nicht mit http, https oder mailto anfängt, wird aus Sicherheitsgründen ignoriert 😉

Den Linktext in einen Google Kalendereintrag kopieren wird auf Android auch ignoriert.

Browser unterstützen die Aufrufe wohl noch am besten.

 

Da Browser deeplinks am besten unterstützen und ich das durch meine Tests bestätigen kann, brauchen
wir also html-Dateien.

Und die Brwoser kennen keine deeplink-Begrenzung bei 255 Zeichen. Da werden in der Regel wohl 2000
und mehr Zeichen unterstützt.

 

Die Powershell-Datei „generate_html_files_for_testplan_v1.ps1“ liest die Excel und erstellt für
jeden Testfall im Unterordner .\testplan-html eine html-Datei.

Der Dateiname der html-Datei kommt aus der Excel-Datei, Spalte A (Test-ID).

Der Powershell-Code ist recht kurz und verständlich. Anpassungen an eigene Bedürfnisse sollten
klappen.

Im Unterordner .\testplan-html gibt es noch die zwei Unterordner „Erledigt“ und „Uebersprungen“.
Tester/Prüfer schieben die html-Dateien einfach in diese beiden Unterordner und somit ist klar, was
offen, erledigt und übersprungen wurde.

 

