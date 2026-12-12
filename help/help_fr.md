🌐
**Langue :** [English](help_en.md) | [Deutsch](help_de.md) | [Español](help_es.md) | [Français](help_fr.md)

# My Checks - Aide utilisateur

<img src="./images/pobvol_my_checks.png" width="100" alt="pobvol My Checks">

Avec l'application Android **pobvol My Checks**, vous pouvez facilement et rapidement créer des
listes de contrôle personnalisées avec des points de contrôle et des questions, et ensuite
enregistrer, et exporter les résultats des inspections dans des rapports PDF. Toutes les
données sont sauvegardées automatiquement dans des fichiers SQL. Langues prises en charge :
allemand, anglais, espagnol et français.

## Sommaire

- 🔗 [Tableau de bord & Navigation](#tableau-de-bord--navigation)
- 🔗 [Paramètres](#paramètres)
- 🔗 [Mes Listes de Contrôle](#mes-listes-de-contrôle)
- 🔗 [Points de contrôle / Questions](#points-de-contrôle--questions)
- 🔗 [Mes Journaux](#mes-journaux)
- 🔗 [Effectuer des Inspections](#effectuer-des-inspections)
- 🔗 [Deep Links](#deep-links)
- 🔗 [Sécurité des données & Export](#sécurité-des-données--export)
- 🔗 [Technologie / Architecture](#technologie--architecture)
- 🔗 [Copyright](#copyright)

---

## Tableau de bord & Navigation

![Tableau de bord](./images/fr/dashboard.png)

Le tableau de bord est votre point de départ. Utilisez les cartes pour accéder à vos listes de
contrôle et journaux, et accédez aux paramètres et à l'aide depuis la barre du haut.

Via l'icône du menu en haut à gauche, vous pouvez consulter le contrat de licence, gérer vos propres
blocs de texte, gérer la base de données et quitter l'application.

**Astuce – Base de données de démonstration :** Pour découvrir l'application, vous pouvez charger
une base de données de démonstration intégrée contenant des listes de contrôle et des journaux
d'exemple via le menu en haut à gauche sous **Gérer la base de données** → **Charger les données de
démo**. Veuillez noter que cela écrase les données existantes : créez d'abord une sauvegarde si
nécessaire.

[Haut ↑](#my-checks---aide-utilisateur)

---

## Paramètres

Cliquez sur l'icône du menu dans le tableau de bord et sélectionnez « Paramètres » dans le menu. La
boîte de dialogue « Paramètres généraux » s'ouvrira.

Personnalisez l'apparence, la langue préférée et les catégories selon vos besoins.

Entrez votre nom dans le champ Inspecteur. Votre nom sera ensuite inclus dans les journaux et publié
dans le PDF.

Si vous le souhaitez, activez la synthèse vocale (TTS). Les messages de l'application vous seront
alors lus à voix haute.

[Haut ↑](#my-checks---aide-utilisateur)

---

## Mes Listes de Contrôle

![Mes Listes de Contrôle](./images/fr/my-checklists.png)

Cliquez sur la carte « Mes listes de contrôle » dans le tableau de bord pour ouvrir l'écran
correspondant.

**Ajouter une liste de contrôle** : Vous pouvez créer de nouvelles listes rapidement. Cliquez sur le
bouton **`+`** en bas à droite. La boîte de dialogue « Ajouter une liste de contrôle » s'ouvre. Dans
le champ Titre, saisissez un nom pour votre nouvelle liste, attribuez une catégorie et, si vous le
souhaitez, entrez une courte description. Le bouton « Ajouter » enregistre vos entrées et affiche
votre nouvelle liste dans la vue d'ensemble.

**Trouver des listes de contrôle** : Appuyez sur l'icône de recherche (🔍) dans la barre supérieure
pour trouver des listes de contrôle par titre, description ou catégorie.

**Filtrer les listes de contrôle par catégorie** : Filtrez la liste en cliquant sur une catégorie
(Santé, UVV, etc.). Cliquer sur Tous supprime le filtre.

**Modifier une liste de contrôle** : Dans une carte de liste de contrôle, appuyez sur l'icône
Modifier (✏️) pour ouvrir la fenêtre « Modifier la liste de contrôle » et personnaliser le titre, la
catégorie et la description.

**Copier la liste de contrôle** : Dans une carte, appuyez sur l'icône de copie (📄) pour ouvrir la
boîte de dialogue « Copier la liste de contrôle ». Ajustez le titre et sélectionnez **[Dupliquer]**.
La nouvelle liste de contrôle est créée comme copie de la liste sélectionnée et affichée dans
l'aperçu.

**Points de contrôle / Questions** : Dans une carte, appuyez sur l'icône question (💬) pour ouvrir
l'écran « Points de contrôle / Questions ». Vous y gérez les points de contrôle et questions de la
liste sélectionnée. Voir le
chapitre [Points de contrôle / Questions](#points-de-contrôle--questions).

**Supprimer une liste de contrôle** : Dans une carte, appuyez sur l'icône supprimer (🗑️) et
confirmez la suppression. Supprimer une liste de contrôle supprime automatiquement les questions
associées. Remarque : les listes de contrôle qui possèdent déjà des journaux enregistrés ne peuvent
pas être supprimées.

![Graphiques](./images/fr/charts.png)

**Afficher le graphique** : Si au moins 3 journaux ont été enregistrés pour une liste de contrôle,
le symbole du graphique (📋) s'affiche. Un premier graphique montre le nombre de rapports enregistrés
par jour. Si la liste contient une question numérique, un second graphique montre la courbe pour la
première valeur numérique. Si elle contient deux questions numériques, un troisième graphique montre
les courbes des deux premières valeurs numériques.

**Consulter et ajouter des journaux d'examen** : Touchez une carte de liste de contrôle pour ouvrir
l'écran « Mes journaux », qui liste les rapports enregistrés pour cette liste et permet d'en ajouter
de nouveaux.

[Haut ↑](#my-checks---aide-utilisateur)

---

## Points de contrôle / Questions

![Points de contrôle / Questions](./images/fr/checkpoints-questions.png)

Sur cet écran, vous gérez les points de contrôle/questions d'une liste de contrôle. Les types de
réponses suivants sont pris en charge : texte, numéro, date, date et heure (date_time), case à
cocher, liste de choix simple, liste de sélection multiple, NFC et code QR.

- **Texte** : Saisie de texte flexible.
- **Numéro** : Saisie de valeurs numériques. Vous pouvez définir une valeur minimale et maximale à
  respecter lors de la saisie.
- **Date** : Sélection d'une date via le sélecteur de calendrier au format adapté à la langue.
- **Date et heure (date_time)** : Sélection de la date et de l'heure via les sélecteurs de
  calendrier et d'heure au format adapté à la langue.
- **Case à cocher** : Bascule Oui/Non.
- **Liste de sélection** : Les options possibles doivent être saisies séparées par des virgules. Une
  option est sélectionnée lors du remplissage de la liste. Vous pouvez choisir des couleurs
  d'arrière-plan (vert, jaune ou rouge) en ajoutant des balises entre crochets, par exemple
  `sans défauts reconnaissables [vert], réparation requise [rouge]` ou `défauts éliminés [jaune]`.
  Dans l'export PDF, l'option sélectionnée est imprimée sur un fond coloré.
- **Sélection multiple** : Les options possibles doivent être saisies séparées par des virgules. Une
  ou plusieurs options peuvent être sélectionnées lors du remplissage. Vous pouvez également
  spécifier des couleurs d'arrière-plan entre crochets, par exemple
  `option 1 [vert], option 2 [rouge]` ou `option 3 [jaune]`.
- **NFC** : Lire les étiquettes NFC physiques et transférer les données.
- **Code QR** : Scanner les codes QR avec la caméra et insérer la valeur dans le champ de réponse.

**Ajouter un point de contrôle/question** : Cliquez sur le bouton **`+`** en bas à droite pour
ouvrir la boîte de dialogue « Ajouter un point de contrôle/question ». Saisissez un titre,
choisissez un type de réponse, ajoutez éventuellement une description et un numéro de tri (attribué
automatiquement par défaut). Les nouvelles questions sont marquées comme obligatoires par défaut ;
vous pouvez les rendre facultatives. Cliquez sur « Enregistrer » pour valider.

**Ajuster l'ordre** : Le numéro de tri s'affiche pour chaque entrée (par exemple `#1`, `#2`).
Utilisez les flèches haut (↑) / bas (↓) pour réorganiser les questions ; les numéros des autres
entrées sont mis à jour automatiquement.

**Modifier un point de contrôle/question** : Appuyez sur l'icône Modifier (✏️) pour ajuster le
titre, la description, le numéro de tri, le type de réponse ou le caractère obligatoire/optionnel.

**Supprimer un point de contrôle/question** : Appuyez sur l'icône supprimer (🗑️) et confirmez la
suppression.

[Haut ↑](#my-checks---aide-utilisateur)

---

## Mes Journaux

![Mes Journaux](./images/fr/my-logs.png)

Cliquez sur la carte « Mes journaux » dans le tableau de bord pour ouvrir l'écran correspondant.
Consultez les journaux enregistrés, filtrez la liste, modifiez vos réponses et créez immédiatement
votre rapport PDF A4.

**Paramètres** : Cliquez sur l'icône d'engrenage (⚙) pour ouvrir le « Concepteur de rapports PDF ».
Personnalisez la mise en page des rapports PDF (en-tête, pied de page, sauts de page, affichage de
la date et du statut). Pour les images, vous pouvez ajuster vos valeurs pour S, M et L selon vos
préférences (par défaut : S = 100px, M = 200px, L = 300px).

**Ajouter un journal** : Cliquez sur le bouton **`+`** en bas à droite. Pour plus d'informations,
voir le chapitre [Effectuer des Inspections](#effectuer-des-inspections).

**Rechercher des journaux** : Appuyez sur l'icône de recherche (🔍) dans la barre supérieure pour
rechercher des journaux par date, titre ou notes.

**Filtrer par statut** : Filtrez la liste en appuyant sur un statut (Terminé, En cours). Cliquer sur
Tout retire le filtre.

**Modifier un journal** : Sur une carte, appuyez sur l'icône Modifier (✏️) pour ouvrir la fenêtre
d'édition et ajuster vos entrées.

**Supprimer un journal** : Appuyez sur l'icône supprimer (🗑️) sur une carte et confirmez la
suppression. La suppression d'un journal supprime toutes les réponses associées.

![Rapport PDF](./images/fr/pdf.png)

**Voir le PDF** : Appuyez sur l'icône PDF d'une carte pour ouvrir le document généré dans un lecteur
PDF afin de l'imprimer ou de le partager. Pour régénérer le PDF, modifiez et enregistrez à nouveau
le journal (toutes les questions obligatoires doivent être répondues). Attendez la disparition du
message de l'application avant d'appuyer sur l'icône PDF.

[Haut ↑](#my-checks---aide-utilisateur)

---

## Effectuer des Inspections

Cliquez sur la carte « Mes listes de contrôle » dans le tableau de bord puis sur une liste de
contrôle pour démarrer une inspection. Le formulaire « Remplir la liste de contrôle » s'ouvre.

- **Inspecteur** : Le nom est pré-rempli automatiquement depuis les paramètres et reste modifiable.
- **Date d'inspection** : Pré-remplie avec la date du jour et modifiable.
- **Statut** : Pré-rempli sur « En cours » et passe automatiquement à « Terminé » lorsque toutes les
  questions obligatoires sont répondues.
- **Notes** : Ajoutez des informations complémentaires ; elles s'affichent dans l'aperçu des
  journaux pour faciliter la recherche.

![Remplir la liste de contrôle](./images/fr/fill-out-checklist.png)

- **Points de contrôle / Questions** : Répondez à toutes les questions obligatoires. Vous pouvez
  enregistrer votre avancée à tout moment avec le bouton Enregistrer en haut ou en bas du
  formulaire. Si des questions obligatoires restent vides, le statut reste « En cours » ; dès que
  toutes sont remplies, il passe automatiquement à « Terminé » lors de l'enregistrement.
- **Tags NFC** : Appuyez sur le bouton NFC et placez un tag NFC à l'arrière de votre appareil (le
  NFC doit être activé sur l'appareil).
- **Codes QR** : Appuyez sur « Scanner le code QR » pour ouvrir la caméra et capturer le code
  (autorisation caméra requise).
- **Ajouter une image** : Appuyez sur « Prendre une photo » ou « Télécharger l'image » pour joindre
  une photo à une réponse. Les images sont stockées dans le dossier sécurisé de l'application
  (`/data/data/com.pobvol.mychecks`). Utilisez « S », « M », « L » pour choisir la taille dans le
  PDF (par défaut : S = 100px, M = 200px, L = 300px) pour chaque image.
- **Fichiers PDF et SQL** : Les fichiers PDF et SQL sont créés automatiquement dès qu'une liste
  complétée est enregistrée, respectivement dans `Download/pobvolMyChecks/pdf` et
  `Download/pobvolMyChecks/sql` (avec les fichiers de somme de contrôle et les copies d'images).

[Haut ↑](#my-checks---aide-utilisateur)

---

## Deep Links

Grâce aux **Deep Links**, vous pouvez lancer directement une liste de contrôle depuis l'extérieur de
l'application (par exemple depuis une liste de tâches HTML ouverte dans un navigateur ou via un code
QR) et pré-remplir automatiquement des champs.

**Format :**

```text
pobvolmychecks://fill?checklist=UVV&inspector=Max&location=Hall%201&notes=Echelle%2012
```

*(Le schéma `mychecks://fill?...` est également pris en charge. Les valeurs contenant des espaces ou
des caractères spéciaux doivent être encodées en URL.)*

- **Sélectionner la liste de contrôle** : `checklist` (ou `checklistId`, `id`, `title`) – recherche
  par identifiant ou partie du titre.
- **Pré-remplir les champs d'en-tête** : `inspector`, `location`, `date`, `notes`, `deviceId`
  (`device`, `snr`, `serial`).
- **Pré-remplir des points de contrôle/questions** : Tout paramètre supplémentaire dont le nom
  correspond au titre d'une question pré-remplit automatiquement le champ de réponse.
- **Conseil pratique** : Les tableurs comme Excel ou Google Sheets bloquent les schémas URL
  personnalisés pour des raisons de sécurité. Privilégiez l'ouverture de fichiers HTML dans un
  navigateur ou les codes QR (un exemple avec Excel et PowerShell est disponible sur GitHub dans
  `middleware/deep_link_test`).

[Haut ↑](#my-checks---aide-utilisateur)

---

## Sécurité des données & Export

Toutes les données sont stockées localement sur votre appareil. Vos paramètres personnels sont
stockés dans une zone sécurisée de l'application (`/data/data/com.pobvol.mychecks/shared_prefs`).
Les catégories, blocs de texte, listes de contrôle, points de contrôle/questions, journaux
d'inspection et réponses sont stockés dans une base de données locale Android SQLite
(`/data/data/com.pobvol.mychecks/databases`).

**Sauvegarde et export des données** : Vous pouvez créer une copie de sauvegarde de la base de
données à tout moment via l'écran d'accueil (menu « Gérer la base de données »). L'application crée
automatiquement des fichiers PDF et SQL dès qu'un contrôle est terminé. Les copies de la base de
données, les fichiers PDF, les images et les fichiers SQL se trouvent dans votre dossier de
téléchargement, sous-dossier `pobvolMyChecks` (`dbbackup`, `pdf`, `pictures`, `sql`). Vous pouvez
copier ces données sur un PC ou un autre appareil pour les sauvegarder.

**L'application ne transfère aucune donnée vers le cloud ou vers des serveurs tiers.**

[Haut ↑](#my-checks---aide-utilisateur)

---

## Technologie / Architecture

- **Langage de développement** : Kotlin
- **Framework UI** : Jetpack Compose & Material 3 (avec support Edge-to-Edge)
- **Base de données** : Room Persistence Library (SQLite avec migrations automatiques de schéma &
  suppression en cascade)
- **Création de documents** : API `PdfDocument` Android (rendu vectoriel A4)
- **Traitement d'image** : Coil Compose
- **Autorisations & Matériel** : Contrats caméra, dispatch NFC au premier plan et API Scoped Storage
  MediaStore
- **Appareils pris en charge** : Smartphones et tablettes Android
- **Langues prises en charge** : Allemand, anglais, espagnol et français

[Haut ↑](#my-checks---aide-utilisateur)

---

## Copyright

![GPLv3 ou ultérieure](./images/gplv3-or-later.png)

L'application **pobvol My Checks** est
un [Logiciel Libre](https://en.wikipedia.org/wiki/Free_software)☯ et open source
sur [GitHub](https://github.com/pobvolcom/pobvol_My_Checks_Android)☯. Vous pouvez télécharger,
installer, utiliser, modifier et redistribuer ce logiciel selon les termes de
la [GNU General Public License v3](https://www.gnu.org/licenses/gpl-3.0)☯. Copyright © 2026 Volker
Pobloth, pobvol Software Services. Développé avec Google Android Studio ainsi que Gemini 3.5 Flash
Lite et Gemini 3.6 Flash.

L'application est fournie dans l'espoir qu'elle soit utile, mais SANS AUCUNE GARANTIE ; même sans la
garantie implicite de MARCHANDABILITÉ ou d'ADÉQUATION À UN BUT PARTICULIER. Le contenu des sites
liés est toujours sous la responsabilité du fournisseur ou opérateur concerné des sites. Les liens
externes sont marqués de ce symbole : ☯

[Haut ↑](#my-checks---aide-utilisateur)
