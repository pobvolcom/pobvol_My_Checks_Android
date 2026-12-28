🌐 **Langue du README :** [English](README.md) | [Deutsch](README.de.md) | [Español](README.es.md) | [Français](README.fr.md)  
📖 **Aide utilisateur :** [Français](help/help_fr.md) | [English](help/help_en.md) | [Deutsch](help/help_de.md) | [Español](help/help_es.md)  
📋 **Journal des modifications :** [CHANGELOG.md](CHANGELOG.md)

---

<p align="center">
  <img src="help/images/pobvolMyChecksSocialMedia.jpg" width="100%" alt="pobvol My Checks Banner">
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

* 📋 **[Tableau de bord](help/help_fr.md#tableau-de-bord)**
  * Page d'accueil pour accéder à vos listes et données (journaux)
  * Des graphiques en barres indiquent le nombre de vos journaux par statut et par mois

* 📋 **[Mes listes de contrôle](help/help_fr.md#mes-listes-de-contrôle)**
  * Créez rapidement et facilement vos propres listes (clients, échelles, machines, contrôles UVV,
    etc.)
  * Accès rapide à vos listes par catégorie (Données de référence, UVV, Santé, etc.)
  * Filtrez vos listes par titre et description

* 📋 **[Points de contrôle / Questions](help/help_fr.md#points-de-contrôle--questions)**
  * Structurez votre liste à l'aide de points de contrôle (sections thématiques)
  * Ajoutez des questions (champs) avec les types de saisie suivants : texte libre, nombre, date,
    date et heure, case Oui/Non, sélection unique et multiple parmi des options librement
    définissables, balises NFC, codes QR, coordonnées GPS, calculs simples et reprise de données
    depuis une autre liste
  * Définissez si les saisies sont obligatoires ou facultatives et si elles doivent apparaître dans
    l'aperçu et dans les graphiques
  * Configurez le mode de tri des aperçus
  * Ajustez l'ordre des points de contrôle et des questions de manière simple et flexible

* 🔍 **[Effectuer une inspection](help/help_fr.md#effectuer-une-inspection)**
  * Saisissez les résultats d'inspections et d'autres activités (ajout et mise à jour de données de
    référence, etc.)
  * Une barre de progression dans l'en-tête indique à tout moment combien de questions obligatoires
    ont déjà été remplies
  * Ajoutez des remarques par question/champ, insérez des blocs de texte prédéfinis ou joignez un
    document PDF (p. ex. justificatifs)
  * Prenez une photo par question/champ ou importez une image depuis votre galerie
  * Scannez des codes QR et des balises NFC ou capturez des coordonnées GPS
  * Dès que toutes les questions/champs obligatoires sont remplis, l'application génère
    automatiquement un document PDF et sauvegarde les données dans un fichier SQL

* 🔍 **[Mes journaux](help/help_fr.md#mes-journaux)**
  * Consultez les données saisies dans des documents PDF avec images, justificatifs PDF joints et
    vignettes de contrôle numériques
  * Signez numériquement les journaux terminés et analysez les valeurs numériques enregistrées sous
    forme de graphiques
  * Filtrez les aperçus par statut de traitement (En cours, Terminé, Signé)
  * Recherchez dans les aperçus par inspecteur, lieu, date et questions/réponses mises en évidence
  * Modifiez le tri des aperçus – selon vos besoins

* 🔗 **[Import de données via Deep Links](help/help_fr.md#deep-links)**
  * Lancez l'application via `pobvolmychecks://fill?...` (ou `mychecks://fill?...`)
  * Démarrez directement la saisie dans une liste sélectionnée
  * Transmettez les données d'inspecteur, de lieu, de date, de remarques et d'autres
    questions/champs

* 📥 **[Import de données depuis des fichiers CSV](help/help_fr.md#import-depuis-des-fichiers-csv)**
  * Importez des données de référence telles que clients, machines et échelles dans vos listes afin
    de les réutiliser dans des listes d'inspection
  * Importez des données d'inspection pour pré-créer des rapports dans lesquels il ne vous reste
    plus qu'à saisir les résultats de contrôle
  * Enregistrez vos fichiers CSV dans un format défini dans le dossier d'import
    `Download/pobvolMyChecks/import/`
  * Lancez l'application pour déclencher l'import automatique des données depuis les fichiers CSV

* 💾 **[Gestion des données](help/help_fr.md#gestion-des-données)**
  * Fonctionnement 100 % hors ligne – aucune connexion Internet requise
  * L'application ne transmet aucune donnée à des serveurs externes ou à des prestataires tiers
  * Créez des copies de sauvegarde locales de votre base de données SQLite et importez-les au besoin
  * Utilisez la base de données de démonstration incluse avec des exemples intégrés pour découvrir
    l'application
  * Scripts utilitaires pour l'import SQL, l'import CSV et les plans de test de Deep Links dans [
    `middleware/`](middleware/)

* ⚙️ **[Paramètres](help/help_fr.md#vos-paramètres)**
  * Mode d'affichage : Choisissez le mode d'affichage qui vous convient – Système / Clair / Sombre
    ou personnalisé
  * Affichage / Couleurs : Personnalisez l'affichage – vos couleurs et tailles de police
  * Journal d'import CSV : Consultez le journal des imports CSV effectués, y compris les
    avertissements et erreurs
  * Base de données : Gérez la base de données (export, import, données de démonstration,
    réinitialisation)
  * Exporter/importer les paramètres : Sauvegardez vos paramètres personnels et importez-les au
    besoin
  * Dossier d'export/import : Définissez le dossier d'export/import souhaité
  * Gérer les catégories : Adaptez les catégories de listes de contrôle à vos besoins
  * Concepteur PDF : Personnalisez vos documents PDF dans
    le [Concepteur PDF](help/help_fr.md#concepteur-pdf)
  * Inspecteur et signature : Enregistrez votre nom et votre signature afin de signer vos documents
    PDF
  * Synthèse vocale : Activez ou désactivez la synthèse vocale (TTS)
  * Langue : Choisissez la langue souhaitée (anglais, allemand, espagnol, français)
  * Blocs de texte : Enregistrez des [Blocs de texte](help/help_fr.md#blocs-de-texte) pour créer et
    réutiliser des textes standards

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
