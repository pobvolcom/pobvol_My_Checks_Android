🌐 **Langue du README :** [English](README.md) | [Deutsch](README.de.md) | [Español](README.es.md) | [Français](README.fr.md)  
📖 **Aide utilisateur :** [Français](help/help_fr.md) | [English](help/help_en.md) | [Deutsch](help/help_de.md) | [Español](help/help_es.md)  
📋 **Journal des modifications :** [CHANGELOG.md](CHANGELOG.md)

---

<p align="center">
  <img src=".github/social-preview.png" width="100%" alt="pobvol My Checks Banner">
</p>

# ✅ pobvol My Checks

[![License: GPL v3](https://img.shields.io/badge/License-GPLv3-blue.svg)](LICENSE)
![Platform: Android 7.0+](https://img.shields.io/badge/Android-7.0%2B%20(API%2024%2B)-3DDC84?logo=android&logoColor=white)
![Privacy: 100% Offline](https://img.shields.io/badge/Privacy-100%25%20Local%20%26%20Offline-success)
[![Latest Release](https://img.shields.io/github/v/release/pobvolcom/pobvol_My_Checks_Android?label=Release)](https://github.com/pobvolcom/pobvol_My_Checks_Android/releases/latest)

<img src="help/images/pobvol_my_checks.png" width="100" alt="Logo"> **pobvol My Checks** est une application mobile permettant de créer, gérer et exécuter des listes de contrôle numériques, des inspections de sécurité et des vérifications d'équipements (telles que les contrôles UVV, le suivi de santé, la maintenance, etc.), avec génération automatique de rapports PDF et de graphiques d'analyse. L'application est un logiciel libre, publié et distribué en open source via GitHub. Développée avec Google Android Studio, Gemini et Antigravity.

---

## 📸 Captures d'écran

<img src="help/images/fr/dashboard.png" width="40%" alt="Tableau de bord"> <img src="help/images/fr/my-checklists.png" width="40%" alt="Mes listes de contrôle">

<img src="help/images/fr/fill-out-checklist.png" width="40%" alt="Exécution de l'inspection"> <img src="help/images/fr/my-logs.png" width="40%" alt="Mes protocoles">

<img src="help/images/fr/pdf-report-fr.png" width="40%" alt="Rapport PDF"> <img src="help/images/fr/charts.png" width="40%" alt="Graphiques">

---

## ✨ Fonctionnalités principales

* 📋 **Gestion des listes de contrôle (*Mes listes de contrôle*) :**
    * Créez, modifiez, dupliquez et filtrez des modèles d'inspection personnalisés par catégorie (par ex. UVV, Santé, Personnel).
    * Types de saisie flexibles par point de contrôle : en-tête de section, texte libre, valeur numérique (avec limites min/max optionnelles), date, date et heure, case à cocher, liste déroulante (combobox), sélection multiple, lecture de tags NFC et de codes QR, coordonnées GPS à la demande, champs de **formule** calculés et **autre liste** (sélection de protocoles).
    * Configurez des champs obligatoires ou facultatifs, un ordre de tri personnalisé avec réindexation séquentielle automatique, les options **« Afficher dans l'aperçu des protocoles »** (*Non*, *Oui (valeur seule)*, *Oui (Titre : Valeur)*), le tri dans l'aperçu et la visibilité dans les graphiques.
* 🔍 **Exécution des inspections et journaux (*Mes protocoles*) :**
    * Filtrez, triez et recherchez les journaux d'inspection par statut (*Tous*, *Signé*, *Terminé*, *En cours*), modèle, mois, client ou réponses clés.
    * Enregistrez sur place les informations de l'inspecteur, les notes client/équipement, les positions GPS, les scans NFC/QR, les photos, les pièces jointes PDF et les signatures numériques.
    * Affichez les résumés clés directement sur les cartes de protocole (jusqu'à 2 lignes concaténées).
* 📄 **Concepteur de rapports PDF :**
    * Générez des **rapports d'inspection PDF A4** prêts à être partagés avec en-tête/pied de page personnalisables, sections sélectionnables, vignettes de contrôle numériques, signature capturée, tailles de photo configurables (*Petite*, *Moyenne*, *Grande*) et ajout automatique des pages PDF jointes.
* 📊 **Tableau de bord et graphiques :**
    * Tableau de bord interactif avec résumés des protocoles par statut et par mois.
    * Graphiques d'évolution pour les protocoles et les champs numériques/formules avec filtres de période (*Tous*, *1M*, *6M*), sélection des séries et **exportation des graphiques en PDF**.
* 📝 **Blocs de texte (*Blocs de texte*) :**
    * Créez, organisez et insérez des textes standard réutilisables pour les défauts récurrents ou les validations sans anomalie de manière fluide et sans interruption du clavier.
* 🔗 **Données de référence réutilisables entre listes (*Autre liste*) :**
    * Saisissez une seule fois vos données récurrentes — telles que **clients, équipements, sites ou appareils de mesure** — dans une liste dédiée, puis sélectionnez d'un simple geste la chaîne de résumé d'un protocole comme réponse dans une autre liste (par ex. associer un client à un contrôle UVV sans tout ressaisir).
    * Respecte l'ordre de tri configuré dans la liste source (date décroissante par défaut ou question de tri configurée) et enregistre le texte directement dans le protocole pour des recherches et exports PDF/SQL fiables.
* ⚙️ **Affichage, couleurs et localisation :**
    * Interface multilingue (français, anglais, allemand, espagnol) et prise en charge des thèmes (Système, Clair, Sombre).
    * Personnalisez les couleurs des cartes et boutons, la taille du texte et le gras, avec **exportation/importation des paramètres en JSON**.
    * Nom de l'inspecteur par défaut configurable, synthèse vocale (TTS) et catégories personnalisées.
* 💾 **Base de données, sauvegarde et middleware :**
    * Stockage 100 % hors ligne avec Room/SQLite, sélection du dossier d'exportation via Storage Access Framework (SAF), sauvegarde/importation locale de la base de données, réinitialisation, données de démonstration intégrées et exportation SQL avec somme de contrôle SHA-256.
    * Scripts utilitaires pour l'importation SQL et les plans de test de Deep Links dans [`middleware/`](middleware/).
* 🔗 **Deep Links :**
    * Ouvrez directement une liste de contrôle via `pobvolmychecks://fill?...` (ou `mychecks://fill?...`) avec l'inspecteur, le lieu, la date, les notes et les réponses correspondantes pré-remplies.

---

## 📱 Configuration minimale requise

* **Système d'exploitation :** Android 7.0 (Nougat, niveau d'API 24) ou supérieur (optimisé jusqu'au niveau d'API 37 d'Android)
* **Appareils :** Smartphones, tablettes et appareils Android de bureau / ChromeOS
* **Espace de stockage :** Env. 20 à 30 Mo pour l'application, plus de l'espace libre supplémentaire pour les bases de données locales, photos, rapports PDF et sauvegardes
* **Connexion Internet :** Non requise (100 % utilisable hors ligne ; l'application ne demande aucune autorisation Internet)
* **Matériel et autorisations optionnels :**
    * **Appareil photo :** Optionnel – uniquement requis pour les photos dans les rapports et le scanner de codes QR
    * **NFC :** Optionnel – uniquement requis pour la lecture de tags NFC
    * **GPS / Localisation :** Optionnel – uniquement requis pour l'enregistrement des coordonnées GPS
    * **Synthèse vocale (TTS) :** Optionnelle – utilise le moteur Text-to-Speech installé sur le système

---

## 📲 Installation (Android)

Comme **pobvol My Checks** est développé en tant que logiciel libre et open source sans dépendance à Google Play, vous pouvez installer l'application directement depuis GitHub sur votre smartphone ou tablette Android.

### Option 1 : Installation directe via APK (Rapide et simple)

1. Sur votre appareil Android, ouvrez la **[page des versions (Releases) sur GitHub](https://github.com/pobvolcom/pobvol_My_Checks_Android/releases/latest)**.
2. Faites défiler jusqu'à la section **Assets** et appuyez sur **`pobvol-my-checks.apk`** pour télécharger le fichier d'installation.
3. Ouvrez le fichier téléchargé depuis le volet de notifications ou votre application **Fichiers / Téléchargements**.
4. **Autoriser l'installation (si demandé) :** Par mesure de sécurité, Android bloque par défaut les installations provenant d'autres sources que le Play Store. Appuyez sur **Paramètres** dans la fenêtre d'avertissement et activez **« Autoriser à partir de cette source »** pour votre navigateur ou gestionnaire de fichiers.
5. Appuyez ensuite sur **Installer**.

> **Remarque concernant Google Play Protect :** Si un avertissement de Play Protect s'affiche lors de l'installation (*« Application non reconnue »*), appuyez sur **Plus de détails** et sélectionnez **Installer quand même**. L'application est 100 % open source (GPL-3.0) et enregistre toutes les données exclusivement en local sur votre appareil.

### Option 2 : Mises à jour automatiques avec Obtainium (Recommandé)

Si vous souhaitez recevoir les futures mises à jour automatiquement directement depuis GitHub, vous pouvez utiliser l'application gratuite et open source **[Obtainium](https://github.com/ImranR98/Obtainium)** :

1. Installez **Obtainium** sur votre appareil Android.
2. Ouvrez Obtainium, appuyez sur **Ajouter une application** et collez l'URL suivante :
   ```text
   https://github.com/pobvolcom/pobvol_My_Checks_Android
   ```
3. Appuyez sur **Ajouter**, puis sur **Installer**. Obtainium vous informera automatiquement dès qu'une nouvelle version sera publiée.

---

## 🛠️ Compiler depuis le code source

* **Prérequis :** Android Studio (dernière version stable) ou JDK 11+ avec Android SDK (API 37)
* Cloner et compiler l'APK de débogage :
  ```bash
  git clone https://github.com/pobvolcom/pobvol_My_Checks_Android.git
  cd pobvol_My_Checks_Android
  ./gradlew :app:assembleDebug
  ```

---

## 💾 Schéma de base de données

<img src="help/images/sqlite-db-schema-pobvol-my-checks.jpg" alt="DB Schema">

L'image visualise les relations et la structure de la base de données SQLite – des listes de contrôle aux points de contrôle/questions, en passant par les journaux, les réponses, les photos, les blocs de texte et les tables de référence.

---

## 🔒 Confidentialité

* **Stockage 100 % local :** Toutes les listes de contrôle, journaux d'inspection, photos, blocs de texte et paramètres sont stockés exclusivement en local sur votre appareil.
* **Aucun partage de données :** Aucune donnée n'est transmise à des serveurs externes, des services cloud ou des tiers. Vous conservez à tout moment le contrôle total de vos données d'inspection.
* [Politique de confidentialité (Privacy Policy)](PRIVACY_POLICY.md)

---

## ⚖️ Licence

Vous pouvez télécharger, installer, utiliser, modifier et redistribuer l'application selon les termes de la [licence publique générale GNU v3](LICENSE) ([https://www.gnu.org/licenses/gpl-3.0](https://www.gnu.org/licenses/gpl-3.0)).

---

## ⚠️ Clause de non-responsabilité

L'Application est fournie dans l'espoir qu'elle sera utile, mais SANS AUCUNE GARANTIE ; sans même la garantie implicite de QUALITÉ MARCHANDE ou D'ADÉQUATION À UN USAGE PARTICULIER. Le Développeur ne saurait être tenu responsable de toute perte de données ou de journaux erronés.

---

## ©️ Droits d'auteur

Copyright © 2026 Volker Pobloth, pobvol Software Services
