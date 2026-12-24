---
tags: [projet, mod-uranium, modeles, textures]
---

# Guide modèles et textures

Retour : [[Mod Uranium]] · [[Fiche rapide]] · Voir aussi : [[Modèles Blockbench]], [[Textures]]

Objectif : Claude applique ces règles sans que Paul ait à les réexpliquer. Chaque règle est marquée **[Paul]** (décidée ou demandée par Paul) ou **[convention]** (pratique technique habituelle, à confirmer si Paul veut autre chose).

## Qui fait quoi
- **[Paul]** Paul fait les textures lui-même ; Claude s'occupe de la logique (procédures, création des blocs, GUI) et des modèles.
- **[Paul]** Exceptions où Paul a demandé la texture à Claude : câbles (texture partagée), tuyaux, éolienne, cerf cristallin, et les versions « éteintes » de la centrifugeuse et du réacteur.
- **[Paul]** Paul donne accès à MCreator et à Blockbench quand c'est utile (serveur `blockbench` dans la config de Claude Desktop, `http://localhost:3000/bb-mcp`, Blockbench ouvert).

## Style visuel
- **[Paul]** Machines nucléaires : texture **sombre et usée**, dans le style du concasseur. Références : `nuclear_machines_worn.png`, `crusher.png`, `reacteur_inox_use.png`.
- **[Paul]** Modèles détaillés, **proches de leur équivalent réel**, avec texture usée : concasseur, réacteur, centrifugeuse, panneau solaire, bassin de refroidissement, usine de retraitement, four de calcination.
- **[Paul]** La batterie a une **texture différente** des machines nucléaires.
- **[Paul]** Les états éteints existent en plus pour la centrifugeuse et le réacteur (`centrifugeuse_off.png`, `reacteur_off.png`).

## Demandes précises par objet
| Objet | Règles |
|---|---|
| Concasseur | Modèle très détaillé |
| Réacteur | Détaillé, proche du réel, texture sombre et usée, version éteinte |
| Centrifugeuse | Même style, version éteinte |
| Panneau solaire | Même style sombre et usé |
| Bassin, retraitement, calcination | Plus détaillés, proches de l'équivalent réel, texture usée |
| Batterie | **Un seul modèle**, **plusieurs textures** (une par niveau de charge), pour connaître le niveau d'un coup d'œil. Existant : `battery_0` à `battery_5` |
| Câbles électriques | Tenus par des barres en métal ; **même texture pour toutes les formes**, un peu usée ; **meilleure résolution** ; cuivre bien reconnaissable ; cuivre qui sort **seulement aux bouts libres** ; entre deux câbles assemblés, **la gaine se rejoint, jamais de cuivre nu** (précisé par Paul le 2026-12-23) |
| Tuyaux (pipes) | Faits **à partir de tous les `.bbmodel` de câbles** ; texture usée **un peu cuivrée**, partagée par toutes les formes ; fonctionnent comme les câbles (formes qui s'adaptent aux voisins) |
| Éolienne | Projet GeckoLib Block de Paul : groupes `tronc` / `elice` / `electrical` ; animations `working_slow` / `working_mid` / `working_fast` ; textures existantes : `eolienne`, `_allumee`, `_eteinte`, `_glowmask` |
| Cerf cristallin | Modded Entity (plus GeckoLib) : **4 blocs de haut**, cristaux verts **émissifs**, texture **256×256**, animations `walk` / `run` ; plan de vues fourni par Paul |

## Conventions techniques (Blockbench → MCreator)
- **[convention]** Blocs fixes : format Blockbench « Java Block/Item » (JSON). Un bloc fait 16 unités ; les éléments doivent rester entre −16 et 32 sur chaque axe.
- **[convention]** Blocs et mobs animés : **GeckoLib** (éolienne = GeckoLib Block) ou **Modded Entity** avec modèle/animations Java (cerf cristallin, boss Thorium), animations nommées et reliées aux procédures (`WindturbineConditionDeLecture` Slow / Medium / Fast).
- **[convention]** Textures en puissances de 2 (16, 32, 64, 128…), densité de pixels cohérente sur un même modèle, dépliage UV propre, pas de faces inutiles cachées.
- **[convention] Textures opaques sans trous** : dessiner les usures, rayures et piqûres translucides sur un calque séparé, puis composer avec `alpha_composite` et forcer l'alpha à 255 sur toutes les tuiles opaques. Ne jamais écrire un fill RGBA semi-transparent directement sur la tuile : il remplace l'alpha du pixel et perfore la texture (défaut « troué » des machines thorium v3). Seuls les pixels de verre restent transparents.
- **[Paul]** **Éviter le z-fighting** (bug de texture où deux faces au même endroit se battent pour s'afficher et scintillent ; constaté sur la pastilleuse) :
  - ne jamais laisser deux faces dans le même plan qui se chevauchent (cubes superposés avec un dessus, un dessous ou un côté au même niveau) ;
  - pas de pièces rondes faites de carrés tournés superposés à la même hauteur : utiliser des tranches côte à côte, sans chevauchement (disque en paliers) ;
  - un détail posé sur une surface (trous, boulons, plaques) dépasse d'au moins 0,1 unité, pas 0,01 à 0,05 ;
  - supprimer les faces jamais visibles (dessous posé sur le socle, faces internes) ;
  - avant de livrer, vérifier par script qu'aucune paire de cubes n'a de faces coplanaires qui se chevauchent, puis regarder le modèle de près dans Blockbench.
- **[convention]** Émissif GeckoLib : fichier à part au nom `<texture>_glowmask.png` (exemples : `eolienne_glowmask`, `cerf_cristallin_glowmask`).
- **Noms de fichiers (observés dans le workspace)** : minuscules avec `_`, accents évités. Suffixes : `_off` / `_eteinte` éteint, `_allumee` allumé, `_usee` / `_use` / `_worn` usé, `_glowmask` émissif, `_0` à `_5` niveaux de charge.
- **Emplacements** : modèles dans `models/<nom>.json` (+ `.json.textures`, fichier de correspondance des textures créé par MCreator) ; textures dans `src/main/resources/assets/radiocraft/textures/` (`block/`, `item/`, `entities/`, `screens/`, `models/armor/`).
- **Câbles et tuyaux** : une forme par combinaison de voisins : `E F I L LC LCC LT LTC S T TC TX TXC TXCC X XC` (+ `N` côté câbles). Chaque forme a son modèle (`electrical_cable_<forme>.json`, `pipe_<forme>.json`) et son élément (`Cable<Forme>`, `Coolantpipe<Forme>`). Voir [[Énergie]] et [[Fluides et tuyaux]].
- **Armures** : deux couches de modèle porté (`*_layer_1.png`, `*_layer_2.png`) + quatre icônes d'objet par armure.

### Stockage (UM-5) : blocs et objets en éléments MCreator (depuis le 2026-12-10)
Les 10 blocs, le câble (14 blocs) et les 12 objets du stockage sont de **vrais éléments MCreator**, dossier `computing/stockage/` (`blocs`, `cable`, `objets`) + l'onglet `Uraniumstorage`. Toute la logique est dans l'élément **Code personnalisé `UraniumStorage`** (verrouillé, même dossier), qui retrouve les éléments par leur **nom de registre**.

**Ce qu'on peut changer librement dans MCreator** : nom affiché, texture, modèle (onglet Ressources → Modèles 3D), dureté, résistance, son, lumière, outil de minage, onglet créatif, taille de pile des objets, butin, capacité/débit d'énergie du contrôleur.

**À ne pas changer** (sinon le code ne retrouve plus le bloc ou casse son comportement) :
- le **nom de registre** de chaque élément (`storage_controller`, `storage_drive`, `storage_terminal`, `import_bus`, `export_bus`, `storage_bus`, `cell_workbench`, `io_port`, `wireless_access_point`, `pattern_encoder`, `crafting_assembler`, `storage_cable` + `storage_cable_<forme>`, `item_cell_1k`… `network_tool`, `blank_pattern`, `encoded_pattern`) ;
- la **rotation** : lecteur et terminal « Y (S/W/N/E) », bus « D/U/N/S/W/E depuis la face du bloc », formes du câble « D/U/N/S/W/E » ;
- la propriété logique **`active`** du contrôleur (le code l'allume/éteint ; l'état `active=true` utilise le mapping `on` du modèle) ;
- l'**inventaire** : lecteur 10 cases, établi 1, IO port 2 (case 0 = entrée, 1 = sortie), encodeur de motifs 2 (case 0 = motif vierge, 1 = motif encodé), assembleur 9 (motifs encodés), point d'accès 4 (cartes de portée), contrôleur et bus 1 (cachée) ; pas de GUI MCreator ni de procédure à brancher (les interfaces sont celles du code).

> **Mis à jour le 2026-12-23** : modèles du réseau refaits. Les clés sont maintenant `0` = texture du même nom que le modèle ; contrôleur `1` = `server_core_off` (éteint) / `server_core` (mapping `on`) ; câbles **et bus** : `0` = `storage_cable` (atlas partagé 1024×1024). Le tableau et les paragraphes sur les textures de bus et de câble ci-dessous décrivent l'ancienne version.
>
> **Taille des textures** : toutes les textures de blocs vont dans une seule grande image en mémoire vidéo. 40 textures en 1024×1024 l'ont fait passer à 16384×8192 ; viser 512 à 768 par bloc.

| Modèle (`models/…json`) | Élément | Clés de texture |
|---|---|---|
| `storage_controller` | `StorageController` (éteint = `default`, allumé = `on`) | `0` = `storage_controller` / `storage_controller_on` |
| `storage_cable` | `StorageCable` (câble seul + objet) | `0` = `storage_cable` |
| `storage_cable_<forme>` (13) | `StorageCable<FORME>` (posées par le code) | `0` = `storage_cable` |
| `storage_drive`, `storage_terminal` | lecteur, terminal (face avant au nord) | `1` = texture unique (`storage_drive` / `terminal`) |
| `import_bus`, `export_bus`, `storage_bus` | bus (**plaque au sud**, bout de câble vers le nord) | `0` = face, `1` = `bus_casing` (dos + tranches), `2` = `storage_cable` |
| `cell_workbench` | établi de cellules | `0` = `cell_workbench` |
| `io_port` | IO port | `0` = côté, `1` = dessus/dessous |
| `wireless_access_point` | point d'accès sans fil | `0` = socle, `1` = antenne |
| `pattern_encoder` (2026-12-17) | encodeur de motifs (copie de `cell_workbench`, provisoire) | `0` = `pattern_encoder` |
| `crafting_assembler` (2026-12-17) | assembleur (copie de `storage_drive`, provisoire) | `0` = `storage_casing`, `1` = `crafting_assembler` |

Objets `blank_pattern` / `encoded_pattern` : textures 16×16 provisoires (carte de portée recolorée gris / bleu).

**Formes du câble** : lettres = bras du modèle vu avec `facing=north` (n nord, s sud, e est, w ouest, u haut, d bas) : `s`, `ns`, `ed`, `wu`, `ned`, `sew`, `swu`, `sud`, `nseu`, `nswd`, `ewud`, `sewud`, `nsewud`. Avec les 6 orientations, ces 13 formes + le câble seul couvrent les 64 cas de voisins (calcul fait, le câble FE en utilise 17 parce que certaines font doublon). Le code (`updateCable`) choisit la forme et l'orientation à chaque bloc posé/cassé à côté. Garder les bras aux mêmes endroits si on retouche un modèle de forme.

**Résolution des textures de stockage** (depuis le 2026-12-12) : les **15 textures de bloc** du stockage sont en haute résolution, UV des modèles toujours 0–16. `storage_cable.png` est la seule redessinée finement (128×128, 8 px par unité ; lignes droites, croix de jonction). Les 10 autres textures statiques sont en **128×128**, agrandies en **nearest-neighbor ×8 exact** depuis les 16×16 d'origine : dessin et palette identiques. Les **3 faces avant des bus** ont ensuite été redessinées (voir ci-dessous). `storage_controller_on` est l'animée 4 frames en **128×512** (frames de 128×128, `.mcmeta` inchangé). Pour retoucher une texture de stockage, travailler directement en 128 (8 px = 1 unité d'UV) et garder les UV 0–16. Depuis le 2026-12-13, `bus_casing.png` (128×128, dessinée directement) s'ajoute pour le dos et les tranches des trois bus ; `storage_casing.png` reste dans les fichiers mais n'est plus référencée par les modèles actuels.

**Faces avant des bus** (depuis le 2026-12-12) : `bus_import`, `bus_export` et `bus_storage` sont **redessinées directement en 128×128**, elles ne sont plus des agrandissements. La zone utile est l'UV `[2,2,14,14]` (96 px centraux, 8 px = 1 unité) ; les 16 px de bord ne sont pas vus et servent de réserve pour les mipmaps. Dessin commun : cadre métal biseauté, panneau noir brossé, écran encastré avec scanlines, vis aux coins, `UM-5`, voyants, plaque de libellé. Couleurs d'accent : import bleu `(61,142,240)`, export orange `(240,138,42)`, stockage violet `(138,90,208)`. Le texte se lit normalement sur la face sud (pas en miroir). Sauvegardes de l'ancienne version : `_backup_stockage_2026-12-12/avant_bus_redessines/`.

**Dos et tranches des bus** (depuis le 2026-12-13) : `bus_casing.png` (128×128) remplace `storage_casing` sur la clé `1` des trois bus — dos, est, ouest, haut et bas. Panneau de service sombre : cadre biseauté, grilles d'aération, bride de connecteur autour du passage du câble, quatre vis, voyants verts, `UM-5` et `UM-5 BUS`. Le centre du dos (6×6) est masqué par l'embout `cable_stub`, donc les détails restent sur le pourtour. Les UV des tranches réutilisent les 2 unités extérieures du dos (`est [0,2,4,14]`, `ouest [12,2,16,14]`, `haut [2,12,14,16]`, `bas [2,0,14,4]`) : garder les détails dans cette bande si la texture est retouchée, sinon ils se répètent sur les côtés. Sauvegarde et aperçu : `_backup_stockage_2026-12-12/avant_bus_casing/`.

**Texture et embout des bus** : `storage_cable.png` fait **128×128** (8 px par unité, UV 0–16 inchangées), métal sombre + lignes vertes du `storage_casing` (même vert `(23,128,58)`). Le cœur central (`[5,5,11,11]`) porte une **croix verte + un nœud compact** pour les jonctions ; les faces qui croisent deux axes gardent cette UV.

**UV des cœurs droits** : les faces visibles qui ne croisent qu'un axe réutilisent les bandes des bras, pour garder exactement la même largeur de ligne et de rainure :
- ligne le long de `v` (dessus/dessous d'un câble N-S, côté d'un câble vertical) → bande haut `[5,0,11,5]` ;
- ligne le long de `u` (côté d'un câble N-S, dessus/dessous d'un câble E-O) → bande droite `[11,5,16,11]`.
Modèles concernés : `storage_cable_ns`, `_s`, `_ed`, `_sew`, `_sud`, `_wu`. Ne pas remettre de bordure noire sur le pourtour de la texture : elle couperait les lignes vertes aux bords des blocs.

L'embout `cable_stub` des trois bus va jusqu'au bord du bloc (`z=0`) et reprend les UV latérales des bras du câble : le laisser affleurant pour éviter un trou face à un câble voisin.

**Modifier un modèle** :
1. Ouvrir `models/<nom>.json` dans Blockbench (textures dans `src/main/resources/assets/radiocraft/textures/block/`).
2. Garder le **même nom de fichier** et les **mêmes clés de texture** (`0`, `1`, `2`). Pour une nouvelle texture : l'ajouter aussi dans le mapping du modèle (Ressources → Modèles 3D → *Modifier le mappage de textures*).
3. Exporter en « Java Block/Item » par-dessus `models/<nom>.json` (ou *Importer un modèle JSON 3D* avec le même nom), UV entre 0 et 16, face avant au nord (bus : plaque au sud).
4. Si la forme change, mettre à jour la **boîte de collision** dans l'élément (onglet Bounding box).
5. *Construire & exécuter → Régénérer le code et construire*, tester, puis flèche verte.

## Textures de GUI (`textures/screens/<machine>gui.png`)
Base : trois captures d'écran fournies par Paul (Reprocessing plant, Centrifuge, Mineral separator). Tout nouveau GUI de machine doit reprendre le même modèle. Marquage : **[capture]** = observé sur les captures, **[déduit]** = déduit du code du mod, à confirmer par Paul.

### Éléments communs à tout GUI de machine [capture]
1. **Cadre extérieur** gris clair avec ombre, comme une fenêtre.
2. **Barre de titre** sombre : nom de la machine en **MAJUSCULES**, police pixel monospace claire, alignée à gauche.
3. **Pastille carrée de couleur** en haut à droite de la barre de titre, **une couleur par machine** (jaune-orangé pour le retraitement, violet pour la centrifugeuse, vert pour le séparateur).
4. **Panneau intérieur** très sombre (noir-bleuté) avec de petits points aux quatre coins (vis).
5. **Barre FE** à gauche : tube vertical sombre à graduations, étiquette « FE » en dessous.
6. **Cases de la machine** : carrés gris à bord clair, avec **une étiquette courte en anglais** à côté de chaque case quand il y en a plusieurs (Rod, HNO3, TBP, Powder, Conc., Rock…).
7. **Flèche noire** entre les entrées et les sorties (progression).
8. **Inventaire du joueur** sous le panneau : 3 rangées de 9 cases, puis la hotbar séparée par un petit espace ; fond gris clair, cases grises à bord clair. Identique dans tous les GUI : le recopier tel quel d'un GUI existant.

### Ce que chaque GUI doit contenir
| Machine | Titre | Pastille | Barres | Entrées (étiquettes) | Sorties (étiquettes) | Statut |
|---|---|---|---|---|---|---|
| Retraitement (`reprocessingplantgui`) | REPROCESSING PLANT | jaune-orangé | FE | Rod, HNO3, TBP | Pu, U, Waste | [capture] |
| Centrifugeuse (`centrifugegui`) | CENTRIFUGE | violet | FE | 1 case sans étiquette | 2 cases sans étiquette | [capture] |
| Séparateur (`splittergui`) | MINERAL SEPARATOR | vert | FE, T (chaleur), H2O (eau) | Powder | Conc., Rock | [capture] |
| Concasseur (`crushergui`) | CRUSHER | à choisir | FE, et T si la chaleur est affichée | minerai | poudre | [déduit] |
| CIPU (`cipugui`) | nom à choisir | à choisir | FE | concentré, sable | concentré radiférent, silicium | [déduit] |
| Cristalliseur (`crystallizergui`) | CRYSTALLIZER | à choisir | FE | concentré liquéfié, base | cristal radiférent | [déduit] |
| Bassin (`coolingpoolgui`) | COOLING POOL | à choisir | FE, H2O | Rod | Rod refroidie | [workspace] : le bassin consomme 128 FE par tick et de l'eau |
| Calcination (`calcinationfurnacegui`) | CALCINATION FURNACE | à choisir | FE | nitrate de plutonium, acide oxalique | PuO2 | [déduit] |

Rappel des règles de couleur : jamais la même pastille pour deux machines. Vérifier si les couleurs correspondent aux icônes `rc_m_*` du panneau du réacteur (non vérifié).

### Règles de fabrication
- **[convention]** MCreator ne dessine pas les cases : la texture doit contenir les cadres de cases **exactement aux coordonnées des slots** définis dans l'éditeur de GUI. Cadre de 18×18 px, commençant 1 px avant la position du slot (zone d'objet de 16×16 au centre).
- **Marche à suivre** : noter les positions (x, y) de tous les slots, étiquettes, barres et de la flèche dans l'éditeur MCreator, puis dessiner autour.
- **Barres et flèche** : le fond dessine le tube et la flèche vides ; le remplissage est animé par les feuilles d'images existantes : `energy_bar_sheet_16x48x8` (barre FE, zone de 16×48), `energy_gauge_sheet_64x64x8`, `crusher_progress_sheet_72x48x9` et `centrifuge_progress_sheet_72x48x9` (flèche de progression). Les tailles sont lues dans les noms de fichiers : à vérifier avant de dessiner. Pour la chaleur et l'eau, voir `rc_bar_heat` et `rc_bar_water`.
- **Texte** : titre et étiquettes en police pixel monospace sur la capture ; les reproduire à l'identique. Vérifier dans l'éditeur de GUI s'ils sont dessinés dans la texture ou ajoutés comme libellés MCreator.
- **Rien ne doit dépasser du cadre** : l'étiquette « Waste » paraît coupée au bord droit sur la capture du retraitement. Garder au moins 4 px de marge ou raccourcir le texte.
- **Style** : un GUI est propre, plat et sombre, lisible. Il n'a pas l'aspect « usé » des blocs.
- **Cohérence** : mêmes positions de barre FE, même bloc d'inventaire, mêmes bords et mêmes points de coin dans tous les GUI. Reprendre le fichier d'un GUI existant comme base.
- **Taille du fichier** : reprendre celle d'un GUI existant (relever les dimensions dans le workspace, non notées ici).

### Liste de contrôle pour un nouveau GUI
1. Titre en majuscules + pastille de couleur unique
2. Barres utiles : FE, T si la machine chauffe, H2O si elle utilise de l'eau
3. Une case par entrée et par sortie, avec étiquettes si plus d'une
4. Flèche de progression
5. Inventaire identique aux autres
6. Alignement testé dans MCreator, étiquettes non coupées

## Procédures de GUI : énergie (FE), température, eau, progression
Source : procédures lues dans le workspace (`Rcsplit*`, `Rcthermalsplit`, `Rcmachinethermal`, `Rcreppower`, `Rcpoolwater`, `Crusherpowerbar`). **[workspace]** = lu dans le code ; **[déduit]** = généralisé à d'autres machines, à confirmer.

### Principe commun [workspace]
Chaque barre ou flèche d'un GUI est une image animée (feuille d'images). Une procédure d'affichage **renvoie un nombre = le numéro de l'image à montrer**. Chaque machine a donc :
- une procédure de **tick** (logique + copie des valeurs dans le bloc) ;
- une procédure d'**affichage par barre** : FE, température, eau, progression.

| Affichage | Nom type | Renvoie | Images dans la feuille | Source de la valeur |
|---|---|---|---|---|
| FE | `<machine>power` | 0 à 20 (pas de 1000 FE) ou 0 à 7 (pas de 2500 FE, concasseur) | 21 ou 8 | énergie stockée du bloc |
| Température | `<machine>heat` | 0 à 20 | 21 | propriété de bloc `heat` = `rcHeat` ÷ 5 |
| Eau | `<machine>water` | 0 à 20 | 21 | propriété de bloc `water` = `rcWater` ÷ 200 |
| Progression | `<machine>progress` | 0 à 8 (pas de 12,5 %) | 9 | propriété de progression de la machine |

Règle : nombre d'images de la feuille = valeur maximale + 1. Cela correspond aux feuilles existantes : `energy_bar_sheet_16x48x8` (8 images, barre FE du concasseur) et `*_progress_sheet_72x48x9` (9 images, flèches). Les barres à 21 images (FE, chaleur, eau du séparateur et du retraitement) sont [déduit].

### Prérequis dans l'élément bloc MCreator
- Propriétés de bloc entières : `heat` (0–20), `water` (0–20) et une propriété de progression propre à la machine (`separating` 0–100 pour le séparateur ; `centrifugation` jusqu'à 400 pour la centrifugeuse). Si une propriété manque, la procédure d'affichage renvoie −1 et l'image est fausse.
- Capacité d'énergie (FE) sur le bloc.
- Données du bloc : `rcHeat` (0–100), `rcWater` (0–4000), `rcWorking`, `rcHot`, `rcMInit`, `rcFluid`, `rcSink`, `rcCap`.

### FE (électricité) [workspace]
- **Lire** : l'énergie stockée passe par la capacité `Capabilities.Energy.BLOCK` du bloc (`EnergyHandler`, `getAmountAsInt()`, API de transfert de NeoForge 26.1). Dans MCreator, c'est le bloc « énergie stockée du bloc ».
- **Afficher** : `image = min(N−1, ⌊énergie ÷ pas⌋)`. `Rcreppower` : pas de 1000, 0 sous 1000, 20 à partir de 20 000. `Crusherpowerbar` : 0 à vide, puis pas de 2500, 7 au-dessus de 15 000 ; `Centrifugeenergyprocedure` est identique (8 images, même feuille).
- **Incohérence connue** : `Rcsplitpower` renvoie **1** dès que l'énergie est entre 0 et 999 (même à vide), car son premier test est `< 0` : l'image 0 n'est jamais utilisée. Si la barre vide doit s'afficher vide, tester `< 1000 → 0` comme `Rcreppower`.
- **Consommer** (dans le tick) : ouvrir une transaction, `extract(montant)`, puis valider (`Transaction.openRoot()`, `extract(n, tx)`, `tx.commit()`). Coûts relevés : séparateur 20 FE par tick de travail ; centrifugeuse ≥ 1000 FE requis puis 10 000 retirés à l'état 400 ; surchauffe : 1 000 000 retirés pour tout vider.

### Température [workspace]
1. Le tick de la machine appelle d'abord `Rcthermal<machine>` (ex. `Rcthermalsplit`). Elle met `rcWorking` à vrai quand la progression est > 0, à faux sinon, puis appelle `Rcmachinethermal`.
2. `Rcmachinethermal` est **commune à toutes les machines : ne pas la dupliquer**. Au premier tick elle initialise `rcFluid` = vrai, `rcSink` = vrai, `rcCap` = 4000. À chaque tick :
   - gain **0,5** si la machine travaille et n'est pas « chaude » ;
   - refroidissement **0,04 + 0,003 × chaleur** ;
   - s'il y a de l'eau et chaleur > 40 : refroidissement **+0,6** et eau **−1** ;
   - chaleur bornée entre 0 et 100 ;
   - `rcHot` passe à vrai à **95** et revient à faux à **60** ; tant qu'elle est vraie, toute l'énergie est retirée et la machine s'arrête.
3. Le tick copie `rcHeat ÷ 5` dans la propriété `heat`.
4. L'affichage (`Rcsplitheat`) renvoie la propriété `heat`.
- **Conséquence calculée [déduit]** : sans eau, une machine qui tourne en continu finit par atteindre 95 et se bloque. Avec de l'eau, la chaleur se stabilise vers 40.

### Eau [workspace]
- L'eau arrive par les tuyaux dans `rcWater` (voir [[Fluides et tuyaux]]), plafonnée à `rcCap` (4000 pour les machines thermiques) ; `Rcmachinethermal` en consomme 1 par tick quand la chaleur dépasse 40.
- Le tick copie `rcWater ÷ 200` dans la propriété `water` (0–20).
- L'affichage (`Rcsplitwater`, `Rcpoolwater`) renvoie la propriété `water`.

### Progression (flèche) [workspace]
- Le tick incrémente la propriété de progression à chaque tick valide (séparateur : +1 jusqu'à 100, puis production), et la remet à 0 si la recette n'est plus valide.
- `Rcsplitprogress` convertit la propriété en 9 images (0 à 8) par paliers de 12,5 %.

### Squelette d'un tick de machine (modèle : `Rcsplittick`) [workspace]
1. Côté serveur seulement.
2. Appeler `Rcthermal<machine>`.
3. Vérifier la recette : entrée dans le slot 0, sorties vides ou du bon objet avec moins de 64, énergie suffisante.
4. Si c'est bon : extraire l'énergie ; si la progression est ≥ 100, retirer 1 entrée, ajouter 1 à chaque sortie et remettre la progression à 0 ; sinon l'augmenter de 1.
5. Sinon : progression à 0.
6. Copier `rcHeat ÷ 5` dans `heat` et `rcWater ÷ 200` dans `water`.

### Liste de contrôle : ajouter FE, température ou eau à un GUI
1. Propriétés de bloc `heat`, `water` et progression créées avec les bonnes bornes
2. Tick de la machine qui appelle `Rcthermal<machine>` et copie les valeurs
3. Une procédure d'affichage par barre qui renvoie le numéro d'image
4. Feuille d'images avec le bon nombre d'images (valeur max + 1)
5. Barre ajoutée dans le GUI MCreator comme image animée liée à la procédure
6. Texture de fond avec le tube vide à la bonne place (voir la section précédente)
7. Test en jeu : machine à vide, en marche, avec et sans eau

## Procédure de Claude pour une demande de modèle ou de texture
1. Lire cette note et la [[Fiche rapide]] ; ne pas redemander le style ni les conventions.
2. Ouvrir seulement 1 à 3 textures de référence du dossier `Textures/` du vault (chaque image coûte des tokens).
3. Créer ou modifier le modèle dans Blockbench via le serveur `blockbench` quand il est connecté, sinon livrer le fichier et dire où il est.
4. Contrôler le z-fighting **et les limites des UV (0 à 16)** par script avant de livrer, puis regarder le modèle de près.
5. Respecter les formes, les états (allumé / éteint / usé) et les suffixes ci-dessus.
6. Ne pas écraser un fichier du workspace sans demande explicite de Paul.
7. Mettre à jour le vault : [[Modèles Blockbench]], [[Textures]] si besoin, et une ligne dans le [[Journal]].

## Modèle de demande (prompt de Paul)
À copier pour chaque nouveau modèle, avec la photo jointe. **Remplir les quatre champs entre crochets** : s'ils restent vides, Claude doit les redemander avant de commencer.

```
Fais-moi un modèle 3D Blockbench de la machine sur la photo jointe, pour le Mod Uranium.

- Nom du modèle : [nom_en_minuscules]
- Rôle dans le mod : [ex. presse à pastilles, étape U-235 → pastille]
- Taille : [1 bloc / plusieurs blocs]
- États à prévoir : [aucun / allumé + éteint]

Avant de commencer, lis sur Obsidian la Fiche rapide puis « Guide modèles et textures », et applique-le sans me redemander le style. Le plus important :
- format Java Block/Item, front au nord, cubes rangés en groupes nommés en français ;
- modèle détaillé et proche de la vraie machine, même disposition que la photo ;
- texture faite par toi, sombre et usée comme le concasseur, même densité de pixels que crusher.png ;
- aucun z-fighting : vérifie-le par script, puis regarde le modèle de près avant de me le livrer ;
- n'écris rien dans le workspace MCreator sans me demander.

À la fin, montre-moi une capture du modèle, dis-moi ce qu'il reste à enregistrer, puis mets à jour « Modèles Blockbench » et le Journal.
```

### Leçons de l'analyseur XRF (à appliquer sans qu'on le demande)
- **[convention]** Vue de face (depuis le nord), l'ouest (x = 0) est à **droite** : placer les éléments en conséquence pour garder la disposition de la photo.
- **[convention]** **Toutes les coordonnées UV entre 0 et 16**, sans exception : une seule face qui déborde d'une fraction de pixel fait rejeter tout le modèle par Minecraft (cube plein violet, journal : « Cannot compute translucency out of bounds »). À vérifier par script en même temps que le z-fighting.
- **[convention]** L'export JSON doit contenir une section `textures` (`"0": "<nom>"`, `"particle": "<nom>"`), sinon `#0` ne pointe vers rien.
- **[convention]** Livrer aussi le fichier `<nom>.json.textures` (format `mappings` → `default` → `map`, comme `crusher.json.textures`) ; le modèle doit être dans `mcreator/models/` (bibliothèque de MCreator), pas seulement dans `src/`.
- **[convention]** Vitre ou pièce semi-transparente : le bloc doit être en transparence **TRANSLUCENT** dans MCreator (CUTOUT la rend opaque).
- **[convention]** Dans MCreator : texture principale (« Bas / principal ») et texture de particule = la texture du modèle.
- **[convention]** Donner à chaque cube une origine centrée sur lui-même : sinon Blockbench trie mal les faces translucides et cache l'intérieur derrière la vitre (sans effet sur l'export si aucun cube n'est tourné).
- **[convention]** Une autorisation d'écrire dans le workspace vaut pour l'action demandée : la redemander pour chaque nouvelle écriture (le contrôle de sécurité bloque sinon).

## À vérifier
- Résolutions exactes des textures de machines et des câbles (non relevées)
- Besoins de texture pour pastille, barre MOX, barre usagée et acide sulfurique (aucune texture identifiée, voir [[Textures - Objets]])
