---
tags: [projet, mod-uranium, logique, machines]
---

# Façonneuse (Shaper) v2

Retour : [[Mod Uranium]] · [[Fiche rapide]] · Contexte : [[Machines]], [[Recettes des machines]], [[Recettes de craft]], [[Arbre technologique]]

Machine à grille 5×5 par laquelle passent **tous les crafts de machines et d'utilitaires** du mod (43 objets). Refaite le 2026-12-19 (GUI, logique, recettes) dans le workspace `Documents\mcreator_true` (mod id `uranium`, identifiants `uranium:`). Attention : le [[Journal]] du 2026-12-18 décrit un renommage en `radiocraft` (package `net.mcreator.radiocraft`, ids `radiocraft:`) dans une **autre copie** du workspace ; si c'est cette copie qui sert, remplacer toutes les occurrences de `uranium:` par `radiocraft:` dans `ShaperLogic` (légende, sorties des `add(...)`) et le package/`MODID`.

## État du workspace (2026-12-19)
Fait directement dans le workspace (sauvegarde : `uranium.mcreator.bak_shaper2`, `ShaperLogic.java.bak_v1`) :
- `src/main/java/net/mcreator/uranium/ShaperLogic.java` réécrit (voir « Logique »).
- `elements/Shaper.mod.json` : le bloc avait été remis à zéro (modèle `faconneuse`, plus d'inventaire ni d'énergie). Rebranché : propriété `CUSTOM:shaping` (0–100), `hasInventory`, `guiBoundTo` = `Shapergui`, ouverture au clic droit, **26 cases** (entrées 0–24, sortie 25), pile 64, énergie 20 000 FE (200 reçus, 200 extraits).
- `elements/Shapergui.mod.json` créé (200×212, décalage d'inventaire Y = 23) et `elements/Rcshaperprogress.mod.json` créé (clone de `Rcencapprogress`, lit `shaping`). Les deux sont déclarés dans `uranium.mcreator` (dossier `~/machines/Shaper`) avec les textes `gui.uranium.shapergui.label_title` et `label_fe`.

**Reste à la main** : copier les deux textures (le serveur de fichiers ne sait pas écrire du binaire) dans `src/main/resources/assets/uranium/textures/screens/` : `shapergui.png` (200×212, fond + inventaire) et `rc_m_shaper.png` (198×118, panneau sombre, cases, pastille rose). Puis fermer MCreator avant édition, le rouvrir et faire *Regenerate Code and Build*.

## GUI
- Fond `shapergui.png` + panneau `rc_m_shaper.png` posé en (114, 15) dans l'éditeur (convention des autres machines : le panneau porte titre, pastille, cases).
- Coordonnées éditeur = coordonnées GUI + (427 − 200)/2 horizontalement (113,5) et (240 − 212)/2 verticalement (14). Cases d'entrée à x = 150 + 18·colonne, y = 36 + 18·ligne ; sortie (285, 72) ; flèche `rc_arrow.png` en (246, 72) pilotée par `Rcshaperprogress` ; barre `rc_bar_energy.png` en (124, 35) pilotée par `Rcreppower` ; titre en (122, 18) ; libellé FE en (125, 87).
- Si l'inventaire est décalé de 1–2 px : régler `inventoryOffsetY` (formule MCreator : 84 + (hauteur − 166)/2 + décalage).
- Pastille rose : couleur propre à la Façonneuse.

## Logique (`ShaperLogic`)
- Motif exact sur la grille ; les cases `.` doivent rester vides ; **motif accepté aussi en miroir gauche/droite** ; 1 objet consommé par case requise.
- Chaque tick de recette : retrait de FE/tick et avance de `shaping` ; à 100 : consommation, sortie ajoutée (si place), retour à 0. Sinon retour à 0.
- Les recettes sont écrites avec des lettres (légende en tête de fichier). Une recette dont un objet est inconnu est ignorée avec un message dans les logs (pas d'air produit).
- Suivi des blocs : événements de chargement de chunk, notification de voisin, clic droit. Écriture de la propriété avec le drapeau 2.
- **Crafts réservés** : à chaque tick joueur, si le résultat de la table de craft, de la grille 2×2 ou de la forge est l'un des 43 objets, il est vidé avec le message « This can only be crafted in the Shaper. ». Les anciens crafts restent donc dans les données, mais sont inutilisables.
- API publique pour l'arbre technologique : `ShaperLogic.shapes()` (liste de motifs) et `ShaperLogic.isShaperOnly(Item)`.
- **2026-12-20** : dans `uranium.mcreator`, l'élément `ShaperLogic` est un **code verrouillé** (`type: code`, `locked_code: true`, fichier `src/main/java/net/mcreator/uranium/ShaperLogic.java`), pas une procédure : recréer un élément « procédure » `ShaperLogic` génère `procedures/ShaperLogicProcedure.java` avec `execute(...)`, incompatible avec cette classe autonome à événements (et en double avec `ShaperLogic.java`). L'ancien élément procédure et sa copie fautive sont dans `backup_shaperlogic_procedure_20261220/`. Message hors chat : `player.sendOverlayMessage(Component)` (remplace `displayClientMessage` en NeoForge 26.1.2).
- **2026-12-20 (crash GUI)** : MCreator avait régénéré `Shaper.mod.json` avec `inventorySize: 9` et sans propriété `shaping` → `IndexOutOfBoundsException` à l'ouverture (la GUI a 26 cases). Remis : 26 cases, pile 64, `inventoryOutSlotIDs: [25]`, `inventoryInSlotIDs: 0–24`, `CUSTOM:shaping` 0–100 ; `ShaperBlock`/`ShaperBlockEntity` régénérés en conséquence ; `RcshaperprogressProcedure.java` restauré et déclaré dans `uranium.mcreator` (flèche de progression de `ShaperguiScreen`). Toujours rouvrir le workspace dans MCreator avant de régénérer, pour qu'il recharge le `.mod.json` corrigé.

## Recettes (43) : version d'avant les composants
> **Remplacée le 2026-12-20** : les motifs actuels (avec les 12 composants intermédiaires) sont dans [[Composants intermédiaires]]. La table ci-dessous donne les motifs de base, sans les composants ; les lettres minuscules `a l k o i n f x s t y z` ajoutées depuis sont définies dans l'autre note.
Les 41 anciennes + `crafting_assembler` et `pattern_encoder` (leurs recettes d'origine 3×3, ingrédients inchangés, placées au centre de la grille 5×5). Coût max 12 800 FE par cycle.

| Sortie | Qté | FE/tick | Durée | FE/cycle | Motif |
|---|---:|---:|---|---:|---|
| `uranium:cable` | 6 | 20 | 20 ticks (1 s) | 400 | `.CCC.` / `CRCRC` / `CCRCC` / `CRCRC` / `.CCC.` |
| `uranium:coolantpipe` | 6 | 20 | 20 ticks (1 s) | 400 | `.ACA.` / `AIAIA` / `CARAC` / `AIAIA` / `.ACA.` |
| `uranium:storage_cable` | 8 | 32 | 20 ticks (1 s) | 640 | `..P..` / `.PCP.` / `PCRCP` / `.PCP.` / `..P..` |
| `uranium:grossebatterie` | 1 | 40 | 50 ticks (2,5 s) | 2000 | `ACPCA` / `CAPAC` / `PCbCP` / `CAPAC` / `ACPCA` |
| `uranium:leadcraftingtable` | 1 | 40 | 50 ticks (2,5 s) | 2000 | `PAPAP` / `APAPA` / `PAMAP` / `APAPA` / `PAPAP` |
| `uranium:solarpanel` | 1 | 40 | 50 ticks (2,5 s) | 2000 | `ACACA` / `CGGGC` / `AqRqA` / `CAAAC` / `ACACA` |
| `uranium:waterpump` | 1 | 40 | 50 ticks (2,5 s) | 2000 | `ACACA` / `CIAIC` / `AAYAA` / `CIRIC` / `ACACA` |
| `uranium:windturbine` | 1 | 40 | 50 ticks (2,5 s) | 2000 | `ACACA` / `C.A.C` / `AACAA` / `C.T.C` / `ACACA` |
| `uranium:cell_workbench` | 1 | 64 | 100 ticks (5 s) | 6400 | `ACXCA` / `CAAAC` / `XAMAX` / `CAAAC` / `ACXCA` |
| `uranium:closedindustrialprocessingunit` | 1 | 64 | 100 ticks (5 s) | 6400 | `ACACA` / `CAXAC` / `AGFGA` / `CAAAC` / `ACACA` |
| `uranium:crusher` | 1 | 64 | 100 ticks (5 s) | 6400 | `ABABA` / `BANAB` / `ATUTA` / `BAAAB` / `ABABA` |
| `uranium:crystallizer` | 1 | 64 | 100 ticks (5 s) | 6400 | `AGPGA` / `GGGGG` / `PAWAP` / `GARAG` / `AGPGA` |
| `uranium:hotwaterextractor` | 1 | 64 | 100 ticks (5 s) | 6400 | `AIAIA` / `IAQAI` / `AYFYA` / `IAXAI` / `AIAIA` |
| `uranium:leachingvat` | 1 | 64 | 100 ticks (5 s) | 6400 | `IPIPI` / `PIGIP` / `IIWII` / `PICIP` / `IPIPI` |
| `uranium:precipitationdryer` | 1 | 64 | 100 ticks (5 s) | 6400 | `KIKIK` / `IIGII` / `KGFGK` / `IKKKI` / `KIKIK` |
| `uranium:splitter` | 1 | 64 | 100 ticks (5 s) | 6400 | `APAPA` / `PAGAP` / `ATNTA` / `PAWAP` / `APAPA` |
| `uranium:thoriumgrinder` | 1 | 64 | 100 ticks (5 s) | 6400 | `IAIAI` / `AINIA` / `ILULI` / `AIIIA` / `IAIAI` |
| `uranium:calcinationfurnace` | 1 | 80 | 100 ticks (5 s) | 8000 | `BABAB` / `ABABA` / `BAHAB` / `ABABA` / `BABAB` |
| `uranium:centrifuge` | 1 | 80 | 100 ticks (5 s) | 8000 | `ACACA` / `CAGAC` / `ATRTA` / `CABAC` / `ACACA` |
| `uranium:coolingpool` | 1 | 80 | 100 ticks (5 s) | 8000 | `BIBIB` / `IBABI` / `BBOBB` / `IBBBI` / `BIBIB` |
| `uranium:depositioncell` | 1 | 80 | 100 ticks (5 s) | 8000 | `ABABA` / `BACAB` / `AGXGA` / `BACAB` / `ABABA` |
| `uranium:distillationcolumn` | 1 | 80 | 100 ticks (5 s) | 8000 | `AGAGA` / `GAYAG` / `AAWAA` / `GAXAG` / `AGAGA` |
| `uranium:encapsulatingunit` | 1 | 80 | 100 ticks (5 s) | 8000 | `APAPA` / `PANAP` / `AGXGA` / `PAAAP` / `APAPA` |
| `uranium:export_bus` | 1 | 80 | 100 ticks (5 s) | 8000 | `ACXCA` / `CADAC` / `XDNDX` / `CARAC` / `ACXCA` |
| `uranium:import_bus` | 1 | 80 | 100 ticks (5 s) | 8000 | `ACXCA` / `CADAC` / `XDSDX` / `CARAC` / `ACXCA` |
| `uranium:io_port` | 1 | 80 | 100 ticks (5 s) | 8000 | `ACACA` / `CADAC` / `AdmdA` / `CADAC` / `ACACA` |
| `uranium:irradiationchannel` | 1 | 80 | 100 ticks (5 s) | 8000 | `BABAB` / `ABPBA` / `BPZPB` / `ABPBA` / `BABAB` |
| `uranium:metallurgicalfurnace` | 1 | 80 | 100 ticks (5 s) | 8000 | `KAKAK` / `AKIKA` / `KKHKK` / `AKEKA` / `KAKAK` |
| `uranium:poloniumdissolver` | 1 | 80 | 100 ticks (5 s) | 8000 | `APAPA` / `PAGAP` / `AGWGA` / `PAXAP` / `APAPA` |
| `uranium:polymerizationreactor` | 1 | 80 | 100 ticks (5 s) | 8000 | `AIAIA` / `IAGAI` / `AYNYA` / `IAXAI` / `AIAIA` |
| `uranium:steamcracker` | 1 | 80 | 100 ticks (5 s) | 8000 | `ACACA` / `CAYAC` / `AKHKA` / `CAXAC` / `ACACA` |
| `uranium:storage_bus` | 1 | 80 | 100 ticks (5 s) | 8000 | `ACXCA` / `CAJAC` / `XJNJX` / `CARAC` / `ACXCA` |
| `uranium:storage_drive` | 1 | 80 | 100 ticks (5 s) | 8000 | `ACACA` / `CAdAC` / `AcmcA` / `CAdAC` / `ACACA` |
| `uranium:storage_terminal` | 1 | 80 | 100 ticks (5 s) | 8000 | `ACACA` / `CAgAC` / `AXrXA` / `CAcAC` / `ACACA` |
| `uranium:sublimationfurnace` | 1 | 80 | 100 ticks (5 s) | 8000 | `ABABA` / `BAPAB` / `APHPA` / `BAXAB` / `ABABA` |
| `uranium:wireless_access_point` | 1 | 80 | 100 ticks (5 s) | 8000 | `ACeCA` / `CAXAC` / `AXcXA` / `CAXAC` / `ACeCA` |
| `uranium:xr_fanalyser` | 1 | 80 | 100 ticks (5 s) | 8000 | `ACACA` / `CAGAC` / `APXPA` / `CARAC` / `ACACA` |
| `uranium:reactor` | 1 | 128 | 100 ticks (5 s) | 12800 | `BABAB` / `ABPBA` / `BPZPB` / `ABYBA` / `BABAB` |
| `uranium:reprocessingplant` | 1 | 128 | 100 ticks (5 s) | 12800 | `APAPA` / `PABAP` / `AZVZA` / `PABAP` / `APAPA` |
| `uranium:storage_controller` | 1 | 128 | 100 ticks (5 s) | 12800 | `ACACA` / `CAXAC` / `AmumA` / `CAXAC` / `ACACA` |
| `uranium:teleporteur` | 1 | 128 | 100 ticks (5 s) | 12800 | `AdAdA` / `dAeAd` / `AeueA` / `dArAd` / `AdAdA` |
| `uranium:crafting_assembler` | 1 | 128 | 100 ticks (5 s) | 12800 | `.....` / `.AGA.` / `.XMX.` / `.AcA.` / `.....` |
| `uranium:pattern_encoder` | 1 | 80 | 100 ticks (5 s) | 8000 | `.....` / `.AMA.` / `.pXp.` / `.AcA.` / `.....` |

### Légende des lettres
`A` steel · `C` lingot de cuivre · `R` redstone · `I` lingot de fer · `P` lingot de plomb (`lingotdeplomb`) · `p` feuille de plastique (`plasticsheet`) · `T` lingot de thorium · `G` verre · `B` béton armé · `K` briques · `Z` zicronium · `X` processeur (`prossesor`) · `Y` tuyau de refroidissement · `H` haut fourneau · `F` fourneau · `W` chaudron · `M` table de craft · `N` piston · `S` piston collant · `U` tailleur de pierre · `L` silex · `E` seau de lave · `O` seau d'eau · `Q` seau vide · `V` centrifugeuse · `J` coffre · `D` entonnoir · `d` DRAM · `m` carte mère · `r` RAM (`random_acces_memory`) · `u` unité centrale · `e` perle de l'ender · `q` quartz · `b` bloc de redstone · `c` câble de stockage · `g` vitre. `.` = case vide.

## Carnet de recettes (bouton « Recipes »)
Ajouté le 2026-12-20 sur demande de Paul : `src/main/java/net/mcreator/uranium/ShaperRecipeBook.java` (fichier ajouté à la main, non compilé, pas à déclarer dans MCreator).
- Un événement client `ScreenEvent.Init.Post` ajoute un bouton **Recipes** (44×14, en (143, 24) dans le GUI) dans l'écran dont la classe s'appelle `ShaperguiScreen` (reconnu par son nom : aucun lien de compilation avec le code généré par MCreator).
- Il ouvre un écran : liste des 43 recettes (9 par page, boutons < >), grille 5×5 avec les objets, sortie avec quantité, FE/tick, durée et FE par craft, info-bulle au survol, bouton Close ; Échap revient à la Façonneuse. Données : `ShaperLogic.shapes()`.
- Dessin et API d'écran copiés de l'arbre technologique : `UraniumTechTree.Draw` (rect, round, button, item, text, tooltip, frame1, arrow), `extractRenderState(GuiGraphicsExtractor, mx, my, pt)`, `mouseClicked(MouseButtonEvent, boolean)` avec zones cliquables recalculées à chaque image.
- Limites : pas de remplissage automatique de la grille (il faudrait un paquet serveur), pas de défilement à la molette (pagination par boutons), panneau de 290×176 px (coupé si l'échelle d'interface est trop grande).

## À faire ensuite
0. **2026-12-20 : arbre branché sur la Façonneuse** (voir ci-dessous, point 2 fait). Les 10 recettes manuelles `storage_*` ont été déplacées dans `removed_recipes_shaper/` (workspace) ; les 32 éléments recettes MCreator restent à supprimer à la main (point 3).
1. Poser les deux PNG, régénérer, tester (voir ci-dessus).
2. **Arbre technologique (fait le 2026-12-20, non compilé)** : `RecipeIndex.load()` ajoute, après la lecture des JSON, une carte « Shaper » 5×5 par machine ou utilitaire (méthode `addShaper`, d'après `ShaperLogic.shapes()`) et alimente `USED_IN` ; `parseRecipe` ignore les recettes JSON dont le résultat est `ShaperLogic.isShaperOnly(...)`, donc les anciens crafts de table n'apparaissent plus dans « HOW TO GET » même avant suppression. Les entrées de `RECIPE_FILES` pour les fichiers supprimés sont sans danger (lecture ignorée si absente).
3. Supprimer les anciens crafts de machines, dans MCreator : `CraftBattery, CraftCable, CraftCentrifuge, CraftCrusher, CraftCrystallizer, CraftEncapsulatingunit, CraftProcessingunit, CraftReactor, CraftSolarpanel, CraftSplitter, CraftWindturbine, CraftXrfanalyser` ; `Calcinationfurnacerecipe, Coolantpiperecipe, Coolingpoolrecipe, DepositioncellRecipe, DistillationcolumnRecipe, HotwaterextractorRecipe, IrradiationchannelRecipe, LeachingvatRecipe, Leadcraftingtablerecipe, MetallurgicalfurnaceRecipe, PoloniumdissolverRecipe, PolymerizationreactorRecipe, PrecipitationdryerRecipe, Reprocessingplantrecipe, SteamcrackerRecipe, SublimationfurnaceRecipe, ThoriumgrinderRecipe, Waterpumprecipe, CraftingAssemblerRecipe, PatternEncoderRecipe` ; fichiers manuels `storage_*` (access_point, cable, cell_workbench, controller, drive, export_bus, import_bus, io_port, storage_bus, terminal). À garder : `CraftEmptycapsule`, `CraftEmptyvial`, `CraftSulfuricacid`.
4. Choix de ne pas gater la fabrication dans la Façonneuse par l'arbre (la machine reste verrouillée à l'usage tant que son nœud n'est pas découvert) : à confirmer. La Façonneuse n'a pas de nœud dans l'arbre.
5. Rien de ce qui est dans ce tour (arbre, recettes assembleur/encodeur) n'a été compilé ; surveiller le build de `UraniumTechTree.java`.
