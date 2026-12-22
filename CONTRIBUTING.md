🌐 [English](#contributing-to-pobvol-my-checks) | [Deutsch](#mitwirken-an-pobvol-my-checks)

---

# Contributing to pobvol My Checks

Thank you for your interest in contributing to **pobvol My Checks**! Whether you want to report a bug, suggest a feature, improve translations, or submit code changes, your help is welcome.

Please note that this project follows our [Code of Conduct](CODE_OF_CONDUCT.md). By participating, you agree to uphold it.

## Ways to Contribute

### 1. Report a Bug
Before opening a new bug report, please search existing [Issues](https://github.com/pobvolcom/pobvol_My_Checks_Android/issues) to avoid duplicates. When filing a new report, use the **Bug report** template and include:
- App version (e.g., `26.2212.2`)
- Android version and device model
- Clear steps to reproduce and expected vs. actual behavior
- Screenshots if applicable

### 2. Suggest a Feature or Improvement
Open a new issue using the **Feature request** template describing the use case and how it helps checklist or inspection workflows.

### 3. Improve Translations & Help Documentation
The app and its user help support **English (`en`)**, **German (`de`)**, **Spanish (`es`)**, and **French (`fr`)**:
- UI strings: `app/src/main/res/values*/strings.xml`
- In-app & GitHub User Help: `help/help_*.md`
- Repository READMEs: `README*.md`

### 4. Submit Code Changes (Pull Requests)

#### Prerequisites
- Android Studio (latest stable) or JDK 11+ with Android SDK (API 37)
- Git

#### Local Setup
```bash
git clone https://github.com/pobvolcom/pobvol_My_Checks_Android.git
cd pobvol_My_Checks_Android
./gradlew :app:assembleDebug
```

#### Guidelines
- Follow idiomatic Kotlin, Jetpack Compose, and Material 3 conventions consistent with the existing codebase.
- Preserve the app's **100% offline & local-only privacy** principle: do not introduce internet permissions, analytics SDKs, or cloud dependencies.
- Keep all four languages (`en`, `de`, `es`, `fr`) in sync when adding or changing user-visible strings.
- Test your changes in both **Light Mode** and **Dark Mode** and verify `./gradlew :app:assembleDebug` succeeds cleanly.
- Keep pull requests focused on a single bug fix or feature and fill out the [Pull Request template](.github/PULL_REQUEST_TEMPLATE.md).

## Licensing

By submitting a contribution to this repository, you agree that your contributions will be licensed under the **GNU General Public License v3.0 (GPL-3.0)** — see [LICENSE](LICENSE) for full details.

---

# Mitwirken an pobvol My Checks

Vielen Dank für Ihr Interesse an der Mitarbeit bei **pobvol My Checks**! Ob Sie einen Fehler melden, eine Funktion vorschlagen, Übersetzungen verbessern oder Code-Änderungen einreichen möchten – jede Unterstützung ist willkommen.

Bitte beachten Sie unseren [Verhaltenskodex (Code of Conduct)](CODE_OF_CONDUCT.md). Mit Ihrer Teilnahme erklären Sie sich einverstanden, diesen einzuhalten.

## Möglichkeiten zur Mitarbeit

### 1. Fehler melden
Bitte durchsuchen Sie vor dem Erstellen einer neuen Fehlermeldung die bestehenden [Issues](https://github.com/pobvolcom/pobvol_My_Checks_Android/issues), um Duplikate zu vermeiden. Nutzen Sie die Vorlage **Bug report** und geben Sie nach Möglichkeit an:
- App-Version (z. B. `26.2212.2`)
- Android-Version und Gerätemodell
- Klare Schritte zum Nachstellen sowie erwartetes und tatsächliches Verhalten
- Screenshots, falls hilfreich

### 2. Funktion oder Verbesserung vorschlagen
Öffnen Sie ein neues Issue mit der Vorlage **Feature request** und beschreiben Sie den Anwendungsfall sowie den Nutzen für Checklisten- oder Prüfprozesse.

### 3. Übersetzungen & Benutzerhilfe verbessern
Die App und die Benutzerhilfe unterstützen **Deutsch (`de`)**, **Englisch (`en`)**, **Spanisch (`es`)** und **Französisch (`fr`)**:
- UI-Texte: `app/src/main/res/values*/strings.xml`
- In-App- & GitHub-Benutzerhilfe: `help/help_*.md`
- Repository-READMEs: `README*.md`

### 4. Code-Änderungen einreichen (Pull Requests)

#### Voraussetzungen
- Android Studio (aktuell stabil) oder JDK 11+ mit Android SDK (API 37)
- Git

#### Lokale Einrichtung
```bash
git clone https://github.com/pobvolcom/pobvol_My_Checks_Android.git
cd pobvol_My_Checks_Android
./gradlew :app:assembleDebug
```

#### Richtlinien
- Schreiben Sie idiomatischen Kotlin-, Jetpack-Compose- und Material-3-Code passend zum bestehenden Projektstil.
- Bewahren Sie das Prinzip der **100 % Offline- und lokalen Datenspeicherung**: Fügen Sie keine Internet-Berechtigungen, Analyse-SDKs oder Cloud-Abhängigkeiten hinzu.
- Halten Sie alle vier Sprachen (`de`, `en`, `es`, `fr`) synchron, wenn sichtbare Texte hinzugefügt oder geändert werden.
- Testen Sie Änderungen sowohl im **Hell-Modus** als auch im **Dunkel-Modus** und prüfen Sie, dass `./gradlew :app:assembleDebug` fehlerfrei durchläuft.
- Beschränken Sie Pull Requests auf einen einzelnen Bugfix oder ein einzelnes Feature und füllen Sie die [Pull-Request-Vorlage](.github/PULL_REQUEST_TEMPLATE.md) aus.

## Lizenzierung

Mit dem Einreichen eines Beitrags in diesem Repository erklären Sie sich damit einverstanden, dass Ihr Beitrag unter der **GNU General Public License v3.0 (GPL-3.0)** lizenziert wird – siehe [LICENSE](LICENSE) für vollständige Details.
