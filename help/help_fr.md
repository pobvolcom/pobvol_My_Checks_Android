🌐
**Langue :** [English](help_en.md) | [Deutsch](help_de.md) | [Español](help_es.md) | [Français](help_fr.md)

<img src="./images/pobvolMyChecksSocialMedia.jpg" width="100%" alt="pobvol My Checks Banner">

# ✅ pobvol My Checks - Aide utilisateur

<img src="./images/pobvol_my_checks.png" width="100" alt="Logo"> Avec l'application Android **pobvol
My Checks**, vous pouvez créer facilement et rapidement vos
propres listes de contrôle avec des points de contrôle et des questions, puis consigner les
résultats d'inspections et d'autres activités et les éditer sous forme de rapports PDF. Toutes les
données saisies sont automatiquement sauvegardées dans des fichiers SQL. Aucune programmation
complexe de structures de base de données n'est nécessaire. L'allemand, l'anglais, l'espagnol et le
français sont pris en charge.
L'application est un Logiciel Libre publié et distribué en open source sur GitHub.
L'application a été développée avec Google Android Studio, Gemini et Antigravity.

---

## ✨ Fonctionnalités principales

* 📋 **[Tableau de bord](#tableau-de-bord)**
  * Page d'accueil pour accéder à vos listes et données (journaux)
  * Des graphiques en barres indiquent le nombre de vos journaux par statut et par mois

* 📋 **[Mes listes de contrôle](#mes-listes-de-contrôle)**
  * Créez rapidement et facilement vos propres listes (clients, échelles, machines, contrôles UVV,
    etc.)
  * Accès rapide à vos listes par catégorie (Données de référence, UVV, Santé, etc.)
  * Filtrez vos listes par titre et description

* 📋 **[Points de contrôle / Questions](#points-de-contrôle--questions)**
  * Structurez votre liste à l'aide de points de contrôle (sections thématiques)
  * Ajoutez des questions (champs) avec les types de saisie suivants : texte libre, nombre, date,
    date et heure, case Oui/Non, sélection unique et multiple parmi des options librement
    définissables, balises NFC, codes QR, coordonnées GPS, calculs simples et reprise de données
    depuis une autre liste
  * Définissez si les saisies sont obligatoires ou facultatives et si elles doivent apparaître dans
    l'aperçu et dans les graphiques
  * Configurez le mode de tri des aperçus
  * Ajustez l'ordre des points de contrôle et des questions de manière simple et flexible

* 🔍 **[Effectuer une inspection](#effectuer-une-inspection)**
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

* 🔍 **[Mes journaux](#mes-journaux)**
  * Consultez les données saisies dans des documents PDF avec images, justificatifs PDF joints et
    vignettes de contrôle numériques
  * Signez numériquement les journaux terminés et analysez les valeurs numériques enregistrées sous
    forme de graphiques
  * Filtrez les aperçus par statut de traitement (En cours, Terminé, Signé)
  * Recherchez dans les aperçus par inspecteur, lieu, date et questions/réponses mises en évidence
  * Modifiez le tri des aperçus – selon vos besoins

* 🔗 **[Import de données via Deep Links](#deep-links)**
  * Lancez l'application via `pobvolmychecks://fill?...` (ou `mychecks://fill?...`)
  * Démarrez directement la saisie dans une liste sélectionnée
  * Transmettez les données d'inspecteur, de lieu, de date, de remarques et d'autres
    questions/champs

* 📥 **[Import de données depuis des fichiers CSV](#import-depuis-des-fichiers-csv)**
  * Importez des données de référence telles que clients, machines et échelles dans vos listes afin
    de les réutiliser dans des listes d'inspection
  * Importez des données d'inspection pour pré-créer des rapports dans lesquels il ne vous reste
    plus qu'à saisir les résultats de contrôle
  * Enregistrez vos fichiers CSV dans un format défini dans le dossier d'import
    `Download/pobvolMyChecks/import/`
  * Lancez l'application pour déclencher l'import automatique des données depuis les fichiers CSV

* 💾 **[Gestion des données](#gestion-des-données)**
  * Fonctionnement 100 % hors ligne – aucune connexion Internet requise
  * L'application ne transmet aucune donnée à des serveurs externes ou à des prestataires tiers
  * Créez des copies de sauvegarde locales de votre base de données SQLite et importez-les au besoin
  * Utilisez la base de données de démonstration incluse avec des exemples intégrés pour découvrir
    l'application

* ⚙️ **[Paramètres](#vos-paramètres)**
  * Appuyez sur l'icône de menu dans le tableau de bord et sélectionnez « Paramètres ». Le menu des
    paramètres s'ouvre et vous donne accès à toutes les options de configuration.

---

## Tableau de bord

Le tableau de bord est votre point de départ.

<img src="./images/fr/dashboard.png" alt="Tableau de bord">

Utilisez les cartes du tableau de bord pour accéder à vos
[Listes de contrôle](#mes-listes-de-contrôle) et [Journaux](#mes-journaux) :

- **Listes de contrôle** : Affiche le nombre de listes de contrôle et ouvre l'écran
  [Mes listes de contrôle](#mes-listes-de-contrôle).

- **Mes journaux par statut** : Affiche le nombre de journaux par statut (**Tous**, **Signé**,
  **Terminé**, **En cours**) sous forme de graphique en barres, chaque valeur étant affichée
  directement au-dessus de sa barre. Appuyer sur une barre ouvre [Mes journaux](#mes-journaux)
  directement filtré sur le statut choisi ; appuyer sur l'en-tête de la carte ouvre tous les
  journaux.

- **Mes journaux par mois** : Affiche le nombre de journaux par mois sous forme de graphique en
  barres (avec chaque valeur directement au-dessus de sa barre) pour les 6 derniers mois contenant
  des données. Si plus de 6 mois contiennent des valeurs, vous pouvez faire défiler vers la gauche
  et la droite par glissement ou à l'aide des boutons fléchés. Appuyer sur une barre de mois ouvre
  [Mes journaux](#mes-journaux) directement filtré sur le mois sélectionné ; appuyer sur l'en-tête
  de la carte ouvre tous les journaux.

L'icône du menu en haut à gauche ouvre un menu donnant accès à
- le contrat de licence,
- vos [Paramètres](#vos-paramètres),
- cette aide utilisateur (dans l'application, utilisez les icônes de loupe en haut à droite pour
  ajuster la taille du texte et appuyez sur une capture d'écran pour l'agrandir en plein écran),
- et vous pouvez également fermer l'application.

[Haut ↑](#-pobvol-my-checks---aide-utilisateur)

---

## Mes listes de contrôle

Appuyez sur la carte « Listes de contrôle » dans le tableau de bord pour ouvrir l'écran
correspondant.

<img src="./images/fr/my-checklists.png" alt="Mes listes de contrôle">

---

**Ajouter une liste de contrôle** : Créez de nouvelles listes très rapidement. Appuyez sur le bouton
**`+`** en bas à droite pour ouvrir « Ajouter une liste de contrôle ».

<img src="./images/fr/add-checklist.png" width="400" alt="Ajouter une liste de contrôle">

Saisissez un titre, attribuez une catégorie et, si vous le souhaitez, ajoutez une courte
description.

En option, sous *Copier les questions d'une liste existante*, vous pouvez reprendre directement les
points de contrôle d'une autre liste comme modèle.

Appuyez sur « Ajouter » pour enregistrer et afficher la nouvelle liste.

---

**Rechercher des listes** : Appuyez sur l'icône de recherche (🔍) dans la barre supérieure pour
rechercher par titre, description ou catégorie.

---

**Filtrer par catégorie** : Filtrez la liste en appuyant sur une catégorie (Santé, UVV, etc.).
Appuyer sur **Tous** annule le filtre.

---

**Modifier une liste** : Sur une carte, appuyez sur l'icône Modifier (✏️) pour ouvrir « Modifier la
liste » et ajuster le titre, la catégorie et la description.

<img src="./images/fr/edit-checklist.png" width="400" alt="Modifier la liste">

---

**Dupliquer une liste** : Sur une carte, appuyez sur l'icône Copier (📄) pour ouvrir « Dupliquer la
liste de contrôle ».

<img src="./images/fr/copy-checklist.png" width="400" alt="Dupliquer la liste de contrôle">

Ajustez le titre puis sélectionnez **[Dupliquer]**.
La nouvelle liste est créée comme copie de la liste choisie.

---

**Points de contrôle / Questions** : Sur une carte, appuyez sur l'icône Question (💬) pour ouvrir
l'écran « Questions de la liste » et gérer les points de contrôle de cette liste. Plus de détails
dans le chapitre [Points de contrôle / Questions](#points-de-contrôle--questions).

---

**Supprimer une liste** : Sur une carte, appuyez sur l'icône Supprimer (🗑️) et confirmez. La
suppression d'une liste supprime automatiquement les questions associées. Remarque : une liste qui
possède déjà un journal enregistré ne peut pas être supprimée.

---

**Consulter les journaux et ajouter une inspection** : Appuyez sur une liste de contrôle pour ouvrir
les journaux enregistrés pour cette liste. Appuyez sur le bouton **`+`** en bas à droite pour
ajouter un journal. Voir le chapitre [Effectuer une inspection](#effectuer-une-inspection).

---

**Afficher le(s) graphique(s)** : Dès qu'au moins 3 journaux ont été enregistrés pour une liste,
l'icône de graphique (📈) apparaît. Elle ouvre l'écran d'analyse : un premier graphique indique le
nombre de rapports par jour. Grâce aux puces de sélection sous les filtres de période
(**Sélectionner les séries**), vous pouvez choisir librement quelles questions numériques et
calculées (type *Nombre* ou *Calcul*) apparaissent dans les graphiques. La sélection initiale
reprend le réglage **Afficher dans les graphiques** de chaque question. Les filtres de période
(**Tous**, **1 mois**, **6 mois**) permettent de restreindre la plage affichée, et l'icône PDF
permet d'exporter et de partager directement les graphiques sélectionnés en PDF.

<img src="./images/fr/charts.png" alt="Graphiques">

[Haut ↑](#-pobvol-my-checks---aide-utilisateur)

---

## Points de contrôle / Questions

Sur cet écran, vous gérez les points de contrôle et les questions d'une liste de contrôle.

<img src="./images/fr/checkpoints-questions.png" alt="Points de contrôle / Questions">

---

Les types de réponse suivants sont pris en charge : En-tête de section, Texte, Nombre, Date, Date et
heure, Case à cocher, Boîte combinée (liste de sélection simple), Sélection multiple, NFC, Code QR,
Coordonnées GPS, Calcul et Autre liste.

- **En-tête de section** : Sert de titre pour structurer visuellement les longues listes de contrôle
  en sections thématiques (aucune saisie requise lors du remplissage).

- **Texte** : Saisie de texte flexible. Les textes courts sont alignés à droite dans le PDF ; les
  textes longs ou sur plusieurs lignes sont alignés à gauche.

- **Nombre** : Saisie de valeurs numériques. Vous pouvez définir une valeur minimale, une valeur
  maximale ainsi qu'une **Valeur par défaut** facultative (pré-remplie automatiquement lors de
  l'ouverture d'une nouvelle liste et modifiable à tout moment). Les bornes minimale et maximale ne
  peuvent pas être dépassées lors de la saisie. L'option **Afficher dans les graphiques** détermine
  si cette valeur est présélectionnée dans l'écran d'analyse.

- **Date** : Sélection d'une date via le calendrier au format adapté à la langue.

- **Date et heure (date_time)** : Sélection de la date et de l'heure via les sélecteurs de
  calendrier et d'heure au format adapté à la langue. Le bouton **Maintenant** permet d'insérer la
  date et l'heure actuelles en un seul geste et de les modifier ensuite si nécessaire.

- **Case à cocher** : Interrupteur Oui/Non.

- **Boîte combinée (Liste de sélection)** : Les options possibles doivent être saisies séparées par
  des virgules. Une option est ensuite sélectionnée lors du remplissage. Vous pouvez également
  définir des couleurs d'arrière-plan (vert, jaune ou rouge) avec des balises entre crochets, par
  exemple `sans défauts reconnaissables [vert], réparation requise [rouge]` ou
  `défauts éliminés [jaune]`. Dans le PDF, l'option choisie est imprimée sur un fond coloré.

- **Sélection multiple** : Les options possibles doivent être saisies séparées par des virgules. Une
  ou plusieurs options peuvent être choisies lors du remplissage. Vous pouvez aussi indiquer des
  couleurs d'arrière-plan entre crochets, par exemple `Option 1 [vert], Option 2 [rouge]` ou
  `Option 3 [jaune]`. Dans le PDF, les options sélectionnées sont imprimées sur un fond coloré.

- **NFC** : Lit les balises NFC physiques et transfère les données.

- **Code QR** : Scanne les codes QR avec la caméra et transfère la valeur dans le champ de réponse.

- **Coordonnées GPS** : Détermine la position actuelle directement via les services de localisation
  natifs d'Android (sans Google Play Services) au format `latitude, longitude`. Les coordonnées
  peuvent être modifiées manuellement à tout moment et ouvertes dans n'importe quelle application
  cartographique installée via **Ouvrir sur la carte**.

- **Calcul** : Calcule automatiquement des résultats en lecture seule à partir d'autres champs de
  la même liste de contrôle sans avoir à saisir de syntaxe de formule. Prend en charge les
  opérations numériques (`A − B`, `A + B`, `A × B`, `A ÷ B` avec unité et décimales facultatives,
  p. ex. `Kilométrage arrivée − Kilométrage départ` en `km`), les différences de temps entre deux
  champs Date ou Date et heure (p. ex. `Arrivée − Départ` au format `1,25 h (1 h 15 min)`,
  `1 h 15 min`, heures décimales, minutes ou jours) ainsi que **Valeur d'une liste liée** (extrait
  automatiquement n'importe quel champ du protocole choisi dans une question de type *Autre liste*
  en lecture seule, p. ex. `Client → N° client` ou `Client → Tarif horaire`). Un calcul peut
  également référencer d'autres calculs (p. ex. vitesse moyenne `Distance ÷ Durée` ou réutiliser une
  valeur numérique extraite dans une autre formule). L'option **Afficher dans les graphiques**
  détermine si le résultat est présélectionné dans les graphiques statistiques.

- **Autre liste** : Relie une **liste source** (par exemple une liste dédiée aux données de
  référence telles que *Clients*, *Machines*, *Sites* ou *Appareils de mesure*) afin de pouvoir
  sélectionner l'un de ses protocoles enregistrés comme réponse texte sans tout ressaisir. Les
  entrées proposées reprennent exactement la chaîne de résumé affichée dans l'aperçu des protocoles
  de la liste source (tous les champs configurés avec **Afficher dans l'aperçu des protocoles**).
  L'ordre respecte automatiquement le tri configuré dans la liste source (par défaut : date
  décroissante, ou la question définie via **Trier l'aperçu des protocoles par cette question**). Si
  la liste actuelle comporte d'autres champs modifiables portant le **même titre de question** que
  dans la liste source (p. ex. `N° client`, `Adresse` ou `Téléphone`), ils sont préremplis
  automatiquement lors de la sélection ; pour des champs de référence en lecture seule, utilisez une
  question de type **Calcul** avec **Valeur d'une liste liée**. Les valeurs choisies étant
  enregistrées directement dans le protocole, les rapports d'inspection restent fiables et
  historiquement intacts même si les données de référence sont modifiées ultérieurement, et
  fonctionnent immédiatement dans l'aperçu, la recherche, les rapports PDF et les exports SQL.

---

**Ajouter un point de contrôle/question** : Appuyez sur le bouton **`+`** en bas à droite pour
ouvrir « Ajouter une question ». Saisissez un titre et choisissez un type de réponse. Selon le type,
d'autres informations sont requises ou facultatives. Vous pouvez saisir une courte description et un
numéro de tri (attribué automatiquement sinon). Les nouvelles questions sont marquées comme requises
par défaut ; modifiez ce réglage si la réponse est facultative. L'option **Afficher dans l'aperçu
des protocoles** (*Non*, *Oui (valeur seule)*, *Oui (Titre : Valeur)*, *Oui – nouvelle ligne (valeur
seule)* ou *Oui – nouvelle ligne (Titre : Valeur)*) détermine si la réponse s'affiche directement
sur les cartes des journaux et si elle commence sur une nouvelle ligne. L'option **Trier l'aperçu
des protocoles par cette question** (*Non (Par défaut : Date ↓)*, *Croissant (↑)* ou *Décroissant
(↓)*) permet en outre de définir cette question comme critère de tri par défaut pour les journaux de
la liste (une seule question par liste au maximum fait office de tri par défaut ; elle est signalée
dans la liste des questions par le badge **Tri ↑** ou **Tri ↓**). Appuyez sur « Enregistrer » pour
valider.

---

**Ajuster l'ordre** : Un numéro de tri s'affiche pour chaque entrée (par exemple `#1`, `#2`).
Utilisez les flèches haut (↑) / bas (↓) pour réorganiser les questions ; les numéros des autres
entrées sont mis à jour automatiquement.

---

**Modifier un point de contrôle/question** : Appuyez sur l'icône Modifier (✏️) pour ajuster le
titre, la description, l'ordre de tri, le type de réponse, l'affichage et le tri par défaut dans
l'aperçu des protocoles ainsi que le caractère requis ou optionnel.

<img src="./images/fr/edit-checkpoint-question.png" width="400" alt="Modifier la question">

---

**Supprimer un point de contrôle/question** : Appuyez sur l'icône Supprimer (🗑️) et confirmez la
suppression.

[Haut ↑](#-pobvol-my-checks---aide-utilisateur)

---

## Effectuer une inspection

Appuyez sur la carte « Listes de contrôle » dans le tableau de bord, puis sur une carte de liste
pour ouvrir ses journaux. Démarrez la saisie d'une inspection en appuyant sur le bouton « + » en bas
à droite. Le formulaire « Ajouter une entrée » s'ouvre.

<img src="./images/fr/fill-out-checklist.png" alt="Ajouter une entrée">

---

- **Barre de progression dans l'en-tête** : Juste sous le titre et le statut de la liste, une barre
  de progression indique en direct combien de questions obligatoires ont déjà été remplies (p. ex.
  `3 / 5 (60 %)`). Dès que toutes les questions obligatoires sont complétées, l'indicateur passe au
  vert.

---

- **Données générales (Inspecteur, Date du contrôle, Lieu, Remarques)** :
  - **Inspecteur** : Pré-rempli automatiquement depuis vos paramètres ; modifiable.
  - **Date du contrôle** : Pré-remplie avec la date du jour ; modifiable.
  - **Lieu** : Pré-rempli automatiquement depuis le Concepteur PDF ; modifiable.
  - **Remarques** : Ajoutez si vous le souhaitez des informations complémentaires sur l'inspection
    (jusqu'à 500 caractères, compteur aligné à droite sous le champ). Elles s'affichent dans
    l'aperçu des journaux pour retrouver facilement une inspection.

---

- **Points de contrôle / Questions** : Répondez à toutes les questions requises. Les champs
  numériques dotés d'une **Valeur par défaut** configurée sont pré-remplis automatiquement lors
  d'une nouvelle inspection et restent modifiables à tout moment. Vous pouvez enregistrer votre
  avancement à tout moment et continuer plus tard via le bouton Enregistrer en haut ou en bas du
  formulaire. Tant que toutes les questions requises ne sont pas remplies, le statut reste « En
  cours » ; dès qu'elles sont toutes complétées, le statut passe automatiquement à « Terminé » lors
  de l'enregistrement.

---

- **Remarques de réponse & blocs de texte** : Directement sous chaque champ de saisie, à gauche, se
  trouve une barre d'icônes compacte pour les fonctions supplémentaires (pour les champs texte, le
  compteur `x / 500` s'affiche à droite). Appuyez sur l'icône de remarque pour afficher ou masquer
  le champ facultatif **Remarques de réponse** (jusqu'à 500 caractères), imprimé dans le PDF si
  l'option est activée. Pour les réponses texte comme pour les remarques de réponse, appuyez sur
  l'icône de blocs de texte à droite du champ pour insérer directement un texte standard issu de vos
  [Blocs de texte](#blocs-de-texte).

---

- **Réinitialiser la saisie** : Appuyez sur l'icône de réinitialisation (↺) dans la barre d'icônes
  sous une question pour remettre à vide (`NULL`) toutes les saisies de cette question : valeur de
  réponse, remarque de réponse, photo (avec réinitialisation de la taille d'image) et document PDF
  joint.

---

- **Date et heure (« Maintenant »)** : Pour les questions de type *Date et heure*, appuyez sur le
  bouton **Maintenant** pour insérer la date et l'heure actuelles en un seul geste (idéal par
  exemple pour les heures de départ et d'arrivée). Appuyez sur le champ ou l'icône d'horloge à tout
  moment pour modifier la valeur via les sélecteurs de calendrier et d'heure.

---

- **Coordonnées GPS** : Pour les questions GPS, appuyez sur **Obtenir la position GPS** afin de
  relever votre position actuelle directement via les services de localisation natifs d'Android
  (sans Google Play Services) au format `latitude, longitude`. L'autorisation de localisation et
  l'activation des services de localisation de l'appareil sont requises. Appuyer à nouveau sur le
  bouton pendant la recherche annule la demande. Les coordonnées restent modifiables manuellement à
  tout moment ; dès que des coordonnées valides sont saisies, le bouton **Ouvrir sur la carte** les
  affiche dans n'importe quelle application cartographique installée sur votre appareil.

---

- **Calculs** : Les champs de type *Calcul* sont évalués automatiquement en temps réel lors du
  remplissage d'une liste ainsi que lors de la modification ultérieure d'un journal enregistré, dès
  que les valeurs sources sont renseignées. Le résultat calculé est enregistré avec le journal et
  disponible dans l'aperçu des journaux, dans les rapports PDF et dans les graphiques statistiques.

---

- **Autre liste (Données de référence réutilisables)** : Pour les questions de type *Autre liste*,
  appuyez sur l'icône de liste à droite du champ de saisie (comme pour les blocs de texte) afin
  d'ouvrir un menu déroulant contenant les chaînes de résumé de tous les protocoles enregistrés dans
  la liste source associée (p. ex. tous vos clients). Appuyer sur une entrée remplace directement le
  texte du champ par cette chaîne de résumé, préremplit automatiquement les autres champs
  modifiables portant le même titre (p. ex. `N° client`, `Téléphone`) et met à jour en temps réel
  les champs **Calcul (Valeur d'une liste liée)** en lecture seule — ce qui évite toute saisie
  répétitive tout en permettant de modifier les champs éditables manuellement si besoin.

---

- **Balises NFC** : Pour les questions NFC, appuyez sur le bouton NFC et approchez une balise NFC de
  l'arrière de votre appareil pour la lire. Assurez-vous que le NFC est activé sur votre appareil.

---

- **Codes QR** : Pour les questions Code QR, appuyez sur « Scanner le code QR » pour ouvrir la
  caméra et capturer le code. L'autorisation d'accès à la caméra est requise.

---

- **Ouvrir le lien dans le navigateur** : Si une réponse texte, NFC ou Code QR contient une adresse
  web (URL), le bouton **Ouvrir le lien dans le navigateur** s'affiche automatiquement pour ouvrir
  la page directement.

---

- **Ajouter une image** : Appuyez sur l'icône d'appareil photo (*Prendre une photo*) ou de galerie
  (*Importer une image*) dans la barre d'icônes sous le champ de réponse pour joindre une photo. Les
  images sont enregistrées dans le dossier `/Download/pobvolMyChecks/pictures`. Choisissez via les
  puces « S », « M » et « L » la taille d'affichage dans le PDF (par défaut : S = 75px, M = 150px,
  L = 300px) individuellement pour chaque image/réponse.

---

- **Joindre un document PDF** : Appuyez sur l'icône PDF dans la barre d'icônes sous le champ de
  réponse pour joindre un **document PDF** facultatif à n'importe quelle réponse (par exemple des
  reçus, factures ou justificatifs ; plusieurs pièces peuvent être regroupées au préalable dans un
  seul PDF). Le PDF joint peut être ouvert directement dans une visionneuse PDF, remplacé par un
  autre ou supprimé depuis la carte de réponse. Le fichier est enregistré dans
  `/Download/pobvolMyChecks/documents`. Lors de la génération du rapport PDF, une mention apparaît
  sous la réponse et toutes les pages des PDF joints sont ajoutées automatiquement en annexe à la
  fin du rapport.

---

- **Fichiers PDF et SQL** : Les fichiers PDF et SQL sont créés automatiquement pour les listes
  entièrement remplies dès que toutes les données requises sont enregistrées, et le statut passe à
  « Terminé ». Le fichier PDF est enregistré dans `Download/pobvolMyChecks/pdf` et le fichier SQL
  dans `Download/pobvolMyChecks/sql` (accompagné de son fichier de somme de contrôle et d'une copie
  des images et documents PDF joints).

[Haut ↑](#-pobvol-my-checks---aide-utilisateur)

---

## Mes journaux

Appuyez dans le tableau de bord sur la carte « Mes journaux par statut » (ou directement sur une
barre de statut pour ouvrir la liste filtrée) ou sur la carte « Mes journaux par mois » (ou
directement sur une barre de mois pour filtrer sur ce mois) pour ouvrir l'écran correspondant.

<img src="./images/fr/my-logs.png" alt="Mes journaux">

---

Consultez les journaux enregistrés, filtrez la liste, modifiez vos réponses et créez immédiatement
votre rapport PDF au format A4.

---

**Paramètres** : Appuyez sur l'icône d'engrenage (⚙) pour ouvrir le menu des
[Paramètres](#vos-paramètres). De là, vous pouvez accéder notamment au
[Concepteur PDF](#concepteur-pdf) pour personnaliser la mise en page des rapports PDF (en-tête, pied
de page, sauts de page, date et statut) ainsi que les tailles d'image S, M et L (par défaut : 75px,
150px et 300px).

---

**Ajouter un journal** : Appuyez sur le bouton **`+`** en bas à droite. Pour plus d'informations,
voir le chapitre [Effectuer une inspection](#effectuer-une-inspection).

---

**Rechercher des journaux** : Appuyez sur l'icône de recherche (🔍) dans la barre supérieure pour
rechercher par date, titre de la liste, inspecteur, remarques, ainsi que dans toutes les réponses
affichées dans l'aperçu des protocoles (y compris le titre de la question lorsque l'option *Oui
(Titre : Valeur)* est sélectionnée).

---

**Filtrer par statut** : Filtrez la liste en appuyant sur un statut (Signé, Terminé, En cours).
Appuyer sur **Tous** annule le filtre.

---

**Trier les journaux** : Par défaut, les journaux sont triés par date décroissante — ou selon la
question définie comme critère de tri par défaut pour la liste sous
[Points de contrôle / Questions](#points-de-contrôle--questions). Appuyez sur la puce **Tri** située
sous les filtres de statut pour basculer à tout moment entre **Date** et n'importe quelle
question/réponse et choisir le sens de tri. La puce **Croissant / Décroissant** inverse le sens en
un geste et **Par défaut** rétablit l'ordre initial. Le tri tient automatiquement compte du type de
données (nombres et calculs de manière numérique, dates/heures chronologiquement, textes par ordre
alphabétique insensible à la casse) ; les réponses vides apparaissent toujours en bas de liste et,
en cas d'égalité, la date décroissante reste prioritaire. Lorsqu'un tri porte sur une question qui
n'est pas affichée autrement dans l'aperçu, sa valeur s'affiche automatiquement sur les cartes de
journal.

---

**Modifier l'entrée** : Sur une carte, appuyez sur l'icône Modifier (✏️) pour ouvrir « Modifier
l'entrée » et adapter vos saisies. Les journaux déjà signés peuvent également être modifiés : lors
d'un nouvel enregistrement, le statut repasse à **Terminé** (ou **En cours** si des champs requis
sont vides). Après vérification, le PDF peut ensuite être signé à nouveau.

---

**Supprimer un journal** : Sur une carte, appuyez sur l'icône Supprimer (🗑️) et confirmez la
suppression. Supprimer un journal efface toutes les réponses associées. Remarque : au statut
**Signé**, les journaux sont protégés contre toute suppression directe. Si vous souhaitez malgré
tout supprimer un journal signé, ouvrez-le via l'icône Modifier (✏️) et enregistrez-le à nouveau ;
le statut repassera alors à **Terminé** (ou **En cours**) et le journal pourra ensuite être
supprimé.

---

**Voir le PDF** : Sur une carte, appuyez sur l'icône PDF pour ouvrir le document généré (y compris
toutes les pages des PDF joints annexées à la fin) dans une visionneuse PDF afin de l'imprimer ou
de le partager. Pour générer une nouvelle version du PDF, modifiez le journal (✏️) et enregistrez-le
à nouveau. Lorsque toutes les questions requises sont remplies, un nouveau PDF est créé. Attendez
la disparition du message de l'application avant d'appuyer sur l'icône PDF.

<img src="./images/fr/pdf.png" alt="Rapport PDF">

---

**Signer PDF** : Pour les journaux terminés, l'icône de signature (✍️) est affichée. Appuyez dessus
pour apposer sur le rapport PDF la signature enregistrée dans le [Concepteur PDF](#concepteur-pdf).
Le statut passe alors à **Signé** et le fichier PDF est automatiquement régénéré.

[Haut ↑](#-pobvol-my-checks---aide-utilisateur)

---

## Deep Links

Grâce aux Deep Links, vous pouvez lancer une liste de contrôle directement depuis l'extérieur de
l'application (par exemple depuis une liste de tâches HTML dans un navigateur ou via un code QR) et
pré-remplir automatiquement des champs.

**Format :**

```text
pobvolmychecks://fill?checklist=UVV&inspector=Max&location=Hall%201&notes=Echelle%2012
```

*(Le schéma `mychecks://fill?...` est également pris en charge. Les valeurs contenant des espaces ou
des caractères spéciaux doivent être encodées en URL.)*

- **Sélectionner la liste de contrôle** : `checklist` (ou `checklistId`, `id`, `title`) – recherche
  par identifiant ou partie du titre.

- **Pré-remplir les données d'en-tête** : `inspector`, `location`, `date`, `notes`, `deviceId`
  (`device`, `snr`, `serial`).

- **Pré-remplir des points de contrôle personnalisés** : Tout paramètre supplémentaire dont le nom
  correspond au titre d'un point de contrôle (ou y est contenu) pré-remplit automatiquement son
  champ de réponse.

- **Conseil pratique** : Les tableurs comme Excel ou Google Sheets bloquent les schémas URL
  personnalisés pour des raisons de sécurité. Privilégiez les fichiers HTML ouverts dans un
  navigateur ou les codes QR (un exemple avec Excel et PowerShell est disponible sur GitHub dans
  `middleware/deep_link_test`).

[Haut ↑](#-pobvol-my-checks---aide-utilisateur)

---

## Import depuis des fichiers CSV

L'importation CSV automatique vous permet d'importer en masse des rapports (par exemple des données
de base clients, équipements ou sites) depuis des fichiers CSV dans des listes de contrôle
existantes.

* **Dossier d'import :** Placez un ou plusieurs fichiers `.csv` dans le sous-dossier
  `Download/pobvolMyChecks/import/`.
* **Exécution automatique :** Au démarrage de l'application (ainsi qu'immédiatement après la
  confirmation du dossier d'exportation), tous les fichiers `.csv` présents sont traités
  automatiquement. Une boîte de dialogue affiche l'avancement en direct puis un récapitulatif final
  (nouveaux, mis à jour, avertissements/erreurs).
* **Protection contre les doublons :** Une fois traité, chaque fichier `<nom>.csv` est
  automatiquement renommé en `<nom>.csv.done` afin de ne pas être réimporté au démarrage suivant.

**Structure d'un fichier CSV :**

```csv
header;checklist;Nom / Entreprise;Adresse;Contact;Téléphone;E-Mail;IDClient;**key**
data;Clients;A001 Import;Rue 1, 12345 Ville;A. Nom;0123-456;a@example.com;A001;IDClient
data;Clients;A002 Import;Rue 2, 12345 Ville;B. Nom;0123-789;b@example.com;A002;IDClient
```

* **Ligne d'en-tête (`header`) :** La première colonne contient le marqueur `header` et la deuxième
  `checklist`. Les en-têtes suivants correspondent aux titres des questions/points de contrôle qui
  recevront les réponses (sans tenir compte de la casse).
* **Lignes de données (`data`) :** La première colonne contient le marqueur `data`, la deuxième le
  titre de la liste de contrôle cible (p. ex. `Clients`), suivie des valeurs de réponse.
* **Séparateurs et encodage :** Les séparateurs (`;`, `,` ou tabulation) ainsi que l'encodage UTF-8
  (avec ou sans BOM) et Windows-1252/ISO-8859-1 (p. ex. exports Excel) sont détectés
  automatiquement.
* **Écrasement de rapports existants (`**key**`) :** Si la ligne d'en-tête contient la colonne de
  contrôle optionnelle `**key**`, chaque ligne `data` peut indiquer le titre de la question servant
  de clé unique (p. ex. `IDClient`). Si un rapport existe déjà dans la liste cible avec la même
  valeur clé (p. ex. `A001`), il est écrasé ; sinon, un nouveau rapport est créé.
* **Champs d'en-tête du rapport (optionnels) :** Les colonnes de contrôle optionnelles
  `**inspector**` (inspecteur), `**location**` (lieu), `**date**` (date, p. ex. `27/12/2026` ou
  `2026-12-27`), `**notes**` (notes) et `**status**` (`IN_PROGRESS`, `COMPLETED` ou `SIGNED`)
  permettent de définir les Données générales par ligne. En leur absence ou si une cellule est
  vide, les valeurs par défaut de l'application s'appliquent (paramètres enregistrés, date du jour
  et statut automatique selon les questions obligatoires).
* **Journal d'importation CSV :** Chaque import (fichiers traités, rapports créés/mis à jour,
  avertissements sur des listes ou colonnes introuvables et erreurs) est enregistré localement dans
  le dossier d'importation sous `Download/pobvolMyChecks/import/CSV-Import-Log.log`. Vous pouvez
  l'ouvrir directement via le bouton **Ouvrir le Journal d'importation CSV** de la boîte de
  dialogue de fin ou à tout moment via **Paramètres → Journal d'importation CSV** (avec **Retour à
  la ligne** et commandes de **zoom** pour la taille du texte), et le vider si besoin.

[Haut ↑](#-pobvol-my-checks---aide-utilisateur)

---

## Gestion des données

* **Stockage 100 % local :** Les données sont stockées uniquement sur votre appareil. L'application
  elle-même ne transfère aucune donnée vers le cloud ni vers des serveurs tiers.
* **Aucun partage de données :** Aucune donnée n'est transmise à des serveurs externes, des services
  cloud ou des tiers. Vous gardez à tout moment le contrôle total de vos données d'inspection.

**Paramètres personnels :** Vos paramètres personnels résident dans une zone protégée de
l'application (`/data/data/com.pobvol.mychecks/shared_prefs`).

**Base de données SQLite :** Les listes de contrôle, les journaux et les blocs de texte sont stockés
dans une base de données locale Android SQLite. Celle-ci se trouve également dans la zone protégée
de l'application (`/data/data/com.pobvol.mychecks/databases`).
L'image suivante illustre précisément les relations et la structure de la base de données SQLite –
des listes de contrôle aux points de contrôle / questions, journaux, réponses, photos, jusqu'aux
blocs de texte et tables de référence.

<img src="./images/sqlite-db-schema-pobvol-my-checks.jpg" alt="DB Schema">

**Fichiers PDF :** L'application crée automatiquement des fichiers PDF dès qu'une inspection est
terminée et enregistrée, dans votre dossier **Download**, sous-dossier `pobvolMyChecks/pdf`. Vous
pouvez supprimer les PDF dont vous n'avez plus besoin ; ils seront recréés si vous enregistrez à
nouveau le journal.

Les **images** jointes à vos réponses se trouvent dans votre dossier **Download**, sous-dossier
`pobvolMyChecks/pictures`, et sont utilisées lors de la régénération d'un PDF. Vous pouvez supprimer
les images inutiles, mais les images supprimées ne figureront plus dans les nouveaux PDF générés.

Les **documents PDF (pièces jointes)** ajoutés à des réponses individuelles se trouvent dans votre
dossier **Download**, sous-dossier `pobvolMyChecks/documents`. L'application annexe automatiquement
leurs pages lors de la génération du rapport PDF. Veuillez noter que les documents supprimés ne
pourront plus être joints lors d'une nouvelle génération du rapport PDF.

L'application crée automatiquement des **fichiers SQL** dès qu'un journal terminé est enregistré,
dans votre dossier **Download**, sous-dossier `pobvolMyChecks/sql`, avec un fichier de somme de
contrôle pour chaque SQL et des copies des images et documents PDF utilisés. Les fichiers SQL sont
régénérés à chaque nouvel enregistrement d'un journal terminé.

Les données situées dans votre dossier de téléchargement peuvent être synchronisées vers un PC ou le
cloud avec une autre application (par ex. Autosync). **L'application pobvol My Checks ne transmet
aucune donnée.**

[Haut ↑](#-pobvol-my-checks---aide-utilisateur)

---

## Vos paramètres

Appuyez sur l'icône du menu dans le tableau de bord et sélectionnez « Paramètres ».
Le menu des paramètres s'ouvre et vous donne accès à toutes les options de configuration.

<img src="./images/fr/settings.png" width="400" alt="Menu des paramètres">

---

### Mode d'affichage

Choisissez le mode d'affichage qui vous convient : Système / Clair / Sombre ou Thème personnalisé.

<img src="./images/fr/settings-display-mode.png" width="400" alt="Mode d'affichage">

---

### Affichage et couleurs

Personnalisez l'apparence selon vos besoins : les couleurs ainsi que la typographie (couleurs des
titres/textes, tailles de police et mise en gras) peuvent être configurées indépendamment par
**Mode** (*Mode clair*, *Mode sombre*, *Thème personnalisé*) et par **Type de carte** (*Liste*,
*Journaux*, *Autres*).

<img src="./images/fr/settings-design-and-colors.png" width="400" alt="Affichage et couleurs">

---

### Journal d'importation CSV

Consultez le journal des imports CSV effectués, y compris les avertissements et les erreurs. Dans la
boîte de dialogue du journal, vous pouvez activer **Retour à la ligne**, ajuster la taille du texte
à l'aide des icônes de loupe (**Réduire / Agrandir la taille du texte**) et vider le journal si
besoin.

<img src="./images/fr/settings-csv-import-log.png" width="400" alt="Journal d'importation CSV">

---

### Base de données

Gérez la base de données locale SQLite (export, import, données de démonstration, réinitialisation
et cache de l'application).

<img src="./images/fr/database.png" width="400" alt="Base de données">

- **Créer une copie de la base de données** : Enregistrez une copie de la base de données dans le
  dossier `/Download/pobvolMyChecks/dbbackup` sous le nom
  `yyyy-mm-dd-time-mychecks-dbbackup.sqlite3`.
- **Importer la base de données** : Importez une copie de la base de données depuis le dossier
  `/Download/pobvolMyChecks/dbbackup`. Attention ! Cette opération écrase vos données. Si vous en
  avez encore besoin, créez d'abord une copie de la base de données.
- **Charger les données de démo** : Pour découvrir l'application, vous pouvez charger une base de
  données de démonstration intégrée contenant des listes de contrôle et des journaux d'exemple.
  Attention ! Cette opération écrase vos données. Si vous en avez encore besoin, créez d'abord une
  copie de la base de données.
- **Réinitialiser la base de données** : Réinitialise la base de données à son état d'origine.
  Attention ! Cette opération écrase vos données. Si vous en avez encore besoin, créez d'abord une
  copie de la base de données.
- **Vider le cache de l'application** : Supprime le cache de l'application. Aucun paramètre ni
  aucune donnée importante n'est supprimé.

---

### Exporter les paramètres

Sauvegardez vos paramètres personnels dans un fichier.

<img src="./images/fr/settings-export-settings.png" width="400" alt="Exporter les paramètres">

---

### Importer les paramètres

Importez à nouveau dans l'application des paramètres sauvegardés précédemment.

<img src="./images/fr/settings-import-settings.png" width="400" alt="Importer les paramètres">

---

### Dossier d'exportation

Définissez le dossier d'exportation souhaité.

<img src="./images/fr/settings-export-folder.png" width="400" alt="Dossier d'exportation">

---

### Gérer les catégories

Adaptez les catégories de listes de contrôle (titre, icône et couleur) à vos besoins.

<img src="./images/fr/settings-categories.png" width="400" alt="Gérer les catégories">

---

### Concepteur PDF

Personnalisez la mise en page et le contenu de vos documents PDF.

<img src="./images/fr/pdf-designer.png" width="400" alt="Concepteur PDF">

- **Design d'En-tête** : Définissez le titre d'en-tête PDF ainsi que votre **Lieu d'inspection par
  défaut** (pré-rempli automatiquement lors de nouvelles inspections). Des interrupteurs permettent
  d'afficher ou masquer le titre de la liste, la description, le statut et les notes de soumission
  (éventuellement imprimées en gras).
- **Design des Réponses** : Choisissez via des interrupteurs d'inclure ou non les questions sans
  réponse, les titres de questions, les descriptions de questions, les valeurs de réponse, les notes
  de réponse et les images de réponse dans le rapport PDF.
- **Taille d'image dans le PDF** : Ajustez les tailles en pixels pour **S**, **M** et **L** selon
  vos préférences (par défaut : S = 75px, M = 150px, L = 300px).
- **Design de Pied de Page** : Saisissez un texte de pied de page / avertissement et choisissez
  d'imprimer ou non l'horodatage, les numéros de page, la date d'inspection et le nom de
  l'inspecteur.

---

### Inspecteur et signature

Saisissez votre nom dans le champ Inspecteur. Votre nom sera automatiquement repris dans les
journaux et imprimé dans le PDF. Enregistrez votre signature personnelle afin de pouvoir signer vos
rapports PDF terminés.

<img src="./images/fr/settings-inspector.png" width="400" alt="Inspecteur et signature">

---

### Synthèse vocale

Si vous le souhaitez, activez la synthèse vocale (TTS). Les messages de l'application vous seront
alors lus à voix haute.

<img src="./images/fr/settings-tts-on-off.png" width="400" alt="Synthèse vocale">

---

### Langue

Choisissez la langue souhaitée pour l'application (anglais, allemand, espagnol, français).

<img src="./images/fr/settings-language.png" width="400" alt="Langue">

---

### Blocs de texte

Enregistrez des blocs de texte réutilisables pour les insérer rapidement lors du remplissage de vos
listes de contrôle.

<img src="./images/fr/text-blocks.png" width="400" alt="Blocs de texte">

- **Ajouter un bloc de texte** : Appuyez sur le bouton **`+`** en bas à droite. La boîte de dialogue
  « Ajouter un bloc de texte » s'ouvre. Saisissez le texte puis appuyez sur « Enregistrer » pour le
  sauvegarder et l'afficher dans la liste.
- **Ajuster l'ordre** : Un numéro de tri s'affiche pour chaque entrée (par exemple `#1`, `#2`) et
  détermine sa position dans la liste. Utilisez les flèches haut (↑) / bas (↓) pour réorganiser les
  textes ; les numéros de tri des autres entrées sont automatiquement mis à jour.
- **Modifier un bloc de texte** : Appuyez sur l'icône Modifier (✏️) pour ouvrir « Modifier le bloc
  de texte » et adapter son contenu.
- **Supprimer un bloc de texte** : Appuyez sur l'icône Supprimer (🗑️) et confirmez la suppression.

[Haut ↑](#-pobvol-my-checks---aide-utilisateur)

---

## Technologie / Architecture

- **Langage de développement** : Kotlin

- **Framework UI** : Jetpack Compose & Material 3 (avec prise en charge Edge-to-Edge)

- **Base de données** : Room Persistence Library (SQLite avec migrations automatiques de schéma et
  suppressions en cascade)

- **Création de documents** : APIs Android `PdfDocument` & `PdfRenderer` (rendu vectoriel A4 avec
  ajout automatique des pages PDF jointes)

- **Traitement d'images** : Coil Compose

- **Autorisations & Matériel** : Camera Contracts, NFC Foreground Dispatch, services de
  localisation natifs d'Android (`LocationManager`) et APIs Scoped Storage MediaStore

- **Appareils pris en charge** : Smartphones, tablettes et appareils Android de bureau / ChromeOS

- **Langues prises en charge** : Allemand, anglais, espagnol et français

**Configuration minimale requise :**

- **Système d'exploitation** : Android 7.0 (Nougat, niveau d'API 24) ou supérieur (optimisé
  jusqu'au niveau d'API 37 d'Android)

- **Espace de stockage** : Env. 20 à 30 Mo pour l'application, plus de l'espace libre
  supplémentaire pour les bases de données locales, photos, rapports PDF et sauvegardes (selon
  l'utilisation)

- **Connexion Internet** : Non requise (100 % utilisable hors ligne ; l'application ne demande
  aucune autorisation Internet)

- **Matériel et autorisations optionnels** :
  - **Appareil photo** : Optionnel – uniquement requis pour les photos dans les rapports et le
    scanner de codes QR
  - **NFC** : Optionnel – uniquement requis pour la lecture de tags NFC
  - **GPS / Localisation** : Optionnel – uniquement requis pour l'enregistrement des coordonnées
    GPS
  - **Synthèse vocale (TTS)** : Optionnelle – utilise le moteur Text-to-Speech installé sur le
    système

[Haut ↑](#-pobvol-my-checks---aide-utilisateur)

---

## Licence et Copyright

L'application **pobvol My Checks** est un
[Logiciel Libre](https://fr.wikipedia.org/wiki/Logiciel_libre)☯ livré en open source. Développée
avec Google Android Studio, Gemini et Antigravity. Le code source est
publié sur [GitHub](https://github.com/pobvolcom/pobvol_My_Checks_Android)☯.

## ⚖️ Licence

![GPLv3 ou ultérieure](./images/gplv3-or-later.png)

Vous pouvez télécharger, installer, utiliser, modifier et redistribuer l'application selon les
termes de la [GNU General Public License v3](https://www.gnu.org/licenses/gpl-3.0)☯.

## ⚠️ Exclusion de garantie

L'application est fournie dans l'espoir qu'elle soit utile, mais SANS AUCUNE GARANTIE ; même sans la
garantie implicite de QUALITÉ MARCHANDE ou d'ADÉQUATION À UN USAGE PARTICULIER. Le développeur n'est
pas responsable des pertes de données ou des journaux erronés.

## ✅ Consentement

En cliquant sur [Accepter & Approuver] lors du premier démarrage, vous avez confirmé avoir lu,
compris et accepté ces conditions.

## 🔗 Liens externes

Le contenu des sites liés relève toujours de la responsabilité de leur fournisseur ou exploitant
respectif. Les liens externes sont signalés par ce symbole : ☯

## ©️ Droits d'auteur

Copyright © 2026 Volker Pobloth, pobvol Software Services. Tous droits réservés.

[Haut ↑](#-pobvol-my-checks---aide-utilisateur)
