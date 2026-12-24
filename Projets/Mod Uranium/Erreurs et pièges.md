---
tags: [projet, minecraft, mcreator, mod, pièges]
statut: à relire avant toute écriture dans le workspace
---

# Erreurs et pièges (à relire avant d'écrire dans le workspace)

Erreurs rencontrées pendant le travail sur le mod, avec la cause et la règle pour ne pas les refaire. Source : la mise en place des GUI et de la logique de l'Encapsulating unit et de l'analyseur XRF (2026-11-29). Voir aussi [[Journal]], [[Machines]], [[Guide modèles et textures]].

## 1. MCreator ouvert écrase `radiocraft.mcreator` (ex-`uranium.mcreator`)
- **Symptôme** : les entrées ajoutées à la main dans `radiocraft.mcreator` (GUI, procédures, objets) disparaissent. Arrivé deux fois, au build puis à une sauvegarde, tant que MCreator restait ouvert.
- **Conséquence** : les blocs pointent vers des éléments que MCreator ne connaît plus → la compilation Java échoue avec `cannot find symbol class <Nom>guiMenu` (ex. `EncapsulatingunitguiMenu`, `XRFanalyserguiMenu`).
- **Règle** :
  1. Demander à Paul de **fermer MCreator complètement, sans sauvegarder**, et attendre sa confirmation.
  2. Copier `radiocraft.mcreator` en `radiocraft.mcreator.bak_<sujet>` (les sauvegardes se numérotent : `bak_gui_xrf_encap`, `2`, `3` ; les anciennes sauvegardes du workspace s'appellent encore `uranium.mcreator.bak_*`).
  3. Éditer le registre.
  4. Dire à Paul de rouvrir le workspace puis de lancer **Build & Gradle → Regenerate Code** avant de recompiler.
- Ne jamais éditer `radiocraft.mcreator` ni les blocs pendant que MCreator tourne.

## 2. Un `.mod.json` sans entrée dans le registre est ignoré
- Créer `elements/<Nom>.mod.json` ne suffit pas : il faut aussi une entrée dans `mod_elements` de `radiocraft.mcreator`.
- Entrée minimale, à insérer juste après `"mod_elements": [` : `name`, `type` (`gui`, `procedure`, `item`, `block`…), `compiles: false`, `locked_code: false`, `registry_name`, `metadata: {files: []}`, `path` (ex. `~/machines`). MCreator remplit le reste.
- `registry_name` : `XRFanalyser` → `xr_fanalyser`, donc `XRFanalysergui` → `xr_fanalysergui` (la fonte de casse insère un `_`). Les classes générées gardent le nom de l'élément : `XRFanalyserguiMenu`.
- Une entrée écrite à la main reste `compiles: false` tant que **Regenerate Code** n'a pas été lancé : le code Java n'existe pas avant.

## 3. Référence à un élément inconnu → MCreator retire le champ du bloc
- Quand un bloc référençait `onTickUpdate: Rcencaptick` alors que la procédure n'était pas enregistrée, MCreator a **supprimé** le champ `onTickUpdate` du `.mod.json` du bloc à sa sauvegarde.
- **Règle** : enregistrer d'abord les procédures et GUI, puis (re)poser les champs sur les blocs. Après un incident, **revérifier** `onTickUpdate`, `guiBoundTo`, `customProperties` de chaque bloc touché. Test sans rien modifier : `edit_file` avec `dryRun: true` (message d'erreur si la chaîne est absente).

## 4. Vérifier ce que Paul a ajouté avant de créer
- Pendant mon travail, Paul avait créé lui-même `Validanalysis` (rapport valide) ; j'avais créé un doublon `Validanalysisreport`.
- **Règle** : avant de créer des objets, lister `elements/` (`search_files`) pour repérer ce que Paul a ajouté, et réutiliser ses éléments. Je ne supprime pas ses fichiers ; un doublon à moi est déplacé dans `Exports/_orphelins_*`.

## 5. Contraintes des outils (fichiers)
- **PNG** : `read_media_file` détecte les PNG par leur contenu, donc copier en `.bin` ou `.txt` ne permet **pas** de lire les octets bruts. Les essais ont laissé des fichiers parasites dans `Exports/` (`_lecture_rc_m_xtal.bin`, `.txt`) : aucun outil ne permet de supprimer, **ne pas créer de fichiers temporaires dans le vault ni le workspace**.
- On ne peut pas écrire de binaire (PNG) avec `write_file` ; `copy_file` copie bien les binaires (fonds de GUI). Les PNG nouveaux (ex. `rc_m_encap.png`) sont générés dans le conteneur puis donnés à Paul, qui les dépose dans `textures/screens/`.
- Vérifier les accents après `edit_file` (un « Leçon » est sorti mal encodé et a dû être corrigé).

## 6. Recette pour un nouveau GUI de machine (ce qui a marché)
- Copier la **géométrie** d'une machine existante : cristalliseur (2 entrées + 1 sortie, entrées en 185,63 / 185,85, sortie 251,73, flèche 211,74, barre FE 133,57, overlay en 126,38, décalage d'inventaire Y 3) ou séparateur (1 entrée en 191,73, sorties 251,63 / 251,85, overlay en 125,37, décalage 0).
- Fond du GUI : copie du fond de la machine modèle sous le nom `<registry_name du GUI>.png` (`encapsulatingunitgui.png`, `xr_fanalysergui.png`).
- Panneau `rc_m_*.png` : un par machine, pastille de **couleur unique** (déjà prises : jaune-orange retraitement, violet centrifugeuse, vert séparateur, teal cristalliseur, rouge calcinateur, bleu CIPU et bassin, orange concasseur ; ajoutés : magenta Encapsulating unit, blanc XRF).
- Flèche : `rc_arrow.png` (9 images) avec une procédure qui renvoie 0–8 selon la propriété 0–100 du bloc (`Rcxtalprogress` sert de modèle). Barre FE : `rc_bar_energy.png` (21 images) avec `Rcreppower` (palier de 1000 FE, plein à 20 000), à utiliser avec une capacité de 20 000 FE.
- Libellés : largeur de police ≈ 6 px par lettre (5 pour `t`, 3 pour `l`, 2 pour `.`). Sur le bord droit, un libellé à x=271 déborde au-delà de ≈ 26 px (« Waste » est déjà coupé) → abréviations (`Caps.`, `Cryst.`, `Rep.`). Un libellé à gauche d'un slot en x=185 doit commencer après la barre FE (x ≥ 150).
- Procédure de tick : modèle `Rcxtaltick` (hors client → si entrées OK et énergie ≥ coût → extraire l'énergie → si propriété ≥ 100 consommer/produire et remettre à 0, sinon +1 ; sinon propriété à 0). Tirage aléatoire : bloc `math_random_number_between` (comme `Uraniumcentrifugerecipe`).
- Bloc : `hasInventory`, `inventorySize`, `inventoryInSlotIDs` / `OutSlotIDs`, `hasEnergyStorage` (20 000, entrée/sortie 200), `guiBoundTo`, `openGUIOnRightClick: true`, propriété entière 0–100, `tickRate: 1`, `onBlockAdded: Crusherblockadded` (rend la machine connectable aux câbles ; `GrossebatterieBlockAdded` sur le XRF était une copie par erreur), `onTickUpdate`.

## 7. Noms à ne pas « corriger »
- `Rdiderouscapsule` (capsule radiférente, nom abrégé par erreur), `Radiferouscapsuleanalysed` (capsule valide), `Emptycapsule`, `Radiferouscrystal` (avec « y ») : respecter ces noms tels quels dans les procédures et GUI, sinon la référence casse. Texture provisoire : `texure_a_faire`.
- `crystalstag_spawn_egg` : l'ancien id `crystalstagspawnegg` et l'élément `Crystalstagspawnegg` ont été supprimés le 2026-12-03. Utiliser le nouveau dans l'arbre et l'almanach, sinon l'icône est vide.
- `Thoriumboss` : nom de registre `thoriumboss`, nom affiché « Thoriumboss » ; le lore l'appelle « Lien Thorium-Uranium ». Le nœud d'arbre utilise l'id d'entité `thoriumboss`.

## 8. Décisions à demander plutôt qu'à deviner
- Le taux de réussite de l'analyseur (70 % valide) a été choisi par défaut, sans réponse de Paul : à modifier dans `Rcxrftick` si besoin. Règle : poser la question quand la règle de jeu change le comportement, et noter dans le [[Journal]] si une valeur a été prise par défaut.

## 9. Test « slot vide » : vérifier le numéro de slot
- **Corrigé par Paul le 2026-11-30** : `RcxrftickProcedure.java` lit bien les slots 1 et 2 pour les sorties. La règle ci-dessous reste valable pour les prochaines machines.
- Dans `Rcxrftick`, les blocs `slot N == Blocks.AIR` des sorties lisaient le **slot 0** (copié de l'entrée) au lieu des slots 1 et 2 : la machine ne démarrait jamais avec des sorties vides.
- **Règle** : pour chaque test de sortie (vide OU déjà la bonne capsule), le slot testé comme vide doit être le même que celui testé comme capsule. Relire les numéros de slot après tout copier-coller de blocs.
- « Définir » dans un slot écrase la pile (quantité 1) : pour empiler, mettre quantité = quantité actuelle du slot + 1.

## 10. Ce qui a marché le 2026-12-08 (MCreator 2026.2)
- **Modifier une procédure sans l'éditeur** : fermer MCreator, modifier le `procedurexml` du `.mod.json` (même format JSON, indentation 2), rouvrir, *Construire & exécuter → Régénérer le code et construire*. Blocs utilisés sans souci : `variables_set_number` / `variables_get_number` (variable `local:nom` déclarée dans `<variables>`), `math_dual_ops` (`ADD`, `MINUS`, `MULTIPLY`, `DIVIDE`), `math_binary_ops` (`GT`, `LT`…), `controls_if`, `coord_y`.
- **Régénérer le code garde les fichiers ajoutés à la main** (`UraniumTechTree.java`, `loot_table/entities/*.json`).
- **Synchro** : la flèche verte de MCreator (*Espace de travail à distance → Synchronisation des changements locaux*) demande un message de commit et envoie **toutes** les modifs locales en attente, y compris celles des autres ; vérifier la liste avant de valider.
- Au lancement, MCreator peut afficher « Vous utilisez une version obsolète » : *Me le rappeler plus tard*.

## 11. Remplacer un rendu généré par MCreator sans verrouiller l'élément (2026-12-08)
- Un `BlockEntityRenderer` enregistré dans un fichier custom avec `@SubscribeEvent(priority = EventPriority.LOWEST)` sur `EntityRenderersEvent.RegisterRenderers` passe **après** celui de MCreator et le remplace (exemple : `UraniumWindTurbineRenderer`). Pas besoin de verrouiller le code de l'élément, MCreator peut continuer à régénérer.
- Un bloc animé plus grand qu'un bloc disparaît quand son pied sort de l'écran : surcharger `getRenderBoundingBox(be)` (et `shouldRenderOffScreen()`) dans le renderer.
- Pour tester en jeu depuis MCreator : bouton ▶ (Lancer le client), monde créatif, `/give @s radiocraft:<id>` pour débloquer les nœuds de l'arbre (les commandes d'administration restent `/uranium unlockall <joueur>`). Arrêter le client avec le carré rouge de MCreator avant de rebuild.
- Les classes du jar Minecraft sont en Java 25 : impossible de compiler hors MCreator avec un JDK 21.

## 12. Objets vanilla dans les `.mod.json` : noms « legacy » de MCreator (2026-12-09)
- MCreator 2026.2 garde des noms d'avant 1.13 pour certains objets ; un nom inconnu devient **`minecraft:air`** sans erreur (recette cassée, test de slot toujours faux).
- Vérifiés : `Items.COAL#0` (charbon), `Items.COAL#1` (charbon de bois), `Items.DYE#15` (poudre d'os), `Blocks.BRICK_BLOCK` (briques), `Blocks.SAND#0`. Fonctionnent tels quels : `Items.IRON_INGOT`, `Items.FLINT`, `Items.GUNPOWDER`, `Items.GLASS_BOTTLE`, `Items.COPPER_INGOT`, `Items.LAVA_BUCKET`, `Items.STICK`, `Blocks.PISTON`, `Blocks.STONECUTTER`, `Blocks.GLASS`, `Blocks.CAULDRON`, `Blocks.FURNACE`, `Blocks.BLAST_FURNACE`.
- Toujours relire les JSON générés dans `data/radiocraft/recipe/` (chercher `minecraft:air`) et le Java des procédures après un build.
- Après « Régénérer », MCreator réécrit les `.mod.json` (même contenu) : relire le fichier avant de l'écraser.
- Nouvelle recette JSON = l'ajouter aussi à `RecipeIndex.RECIPE_FILES` dans `UraniumTechTree.java`, sinon l'arbre affiche « No crafting recipe yet ».
- Dans un modèle JSON custom, ne mettre dans `textures` que les clés présentes dans le `.json.textures` (pas de `particle` en plus).

## 13. Commandes et textures vanilla dans le code custom (2026-12-09)
- Minecraft 26.1 : permission de commande = `.requires(Commands.hasPermission(Commands.LEVEL_GAMEMASTERS))` (plus de `hasPermission(2)`). Sources Minecraft lisibles dans le workspace : `build/moddev/artifacts/minecraft-patched-26.1.2.95-sources.jar`.
- Dessiner une texture vanilla ou un sprite dans un écran : `g.blit(RenderPipelines.GUI_TEXTURED, Identifier.withDefaultNamespace("textures/gui/sprites/advancements/task_frame_obtained.png"), x, y, 0f, 0f, w, h, 26, 26, 26, 26, couleur)`.
- Éléments achievement : `triggerxml` avec `advancement_trigger` + `item_in_inventory` / `item_predicate` ; clés de langue `advancements.<registre>.title` / `.descr`.

## 14. Stockage UM-5 et audit (2026-12-09)
- Un nouveau nœud de l'arbre de catégorie MACHINE **bloque le clic droit** sur son bloc tant qu'il n'est pas débloqué (`lockMachines`) : en test, faire `/uranium unlockall <joueur>` avant de croire à un bug.
- Un bloc qui ouvre une interface « mange » le clic droit des objets qui doivent agir sur lui (outil, terminal sans fil) : renvoyer `InteractionResult.PASS` dans `useItemOn` pour ces objets.
- Recette de forge (Smithing) MCreator : si le champ « modèle » (template) est vide, le JSON contient `"template": []` et la recette est refusée au chargement.
- Une recette dont l'objet de déblocage (`unlockingItems`) a été supprimé génère un progrès `radiocraft:deleted_mod_element` qui ne se charge pas : vérifier ce champ aussi.
- Données dans un composant d'objet (26.1) : utiliser `ItemStackTemplate` (immuable, avec `equals`) et pas `ItemStack`.
- Le journal du jeu (`run/logs/latest.log`) liste les textures manquantes et les fichiers de données refusés : c'est le meilleur audit après un build.

## 15. Modèles de blocs écrits en Java (2026-12-09, remplacé le 2026-12-10 par le §16 pour le stockage)
- À « Régénérer », MCreator recopie **tous** les `models/*.json` du workspace dans `assets/radiocraft/models/custom/` (même sans élément qui les utilise) en **retirant la section `textures`**. Un bloc écrit à la main peut donc utiliser un modèle MCreator : `models/block/<bloc>.json` = `{"parent": "radiocraft:custom/<modèle>", "textures": {"0": "radiocraft:block/…", "particle": …}}`.
- Les fichiers de `models/block/` et les blockstates qui n'appartiennent à aucun élément ne sont pas écrasés par la régénération.
- Ne pas renommer ni supprimer un de ces modèles dans MCreator : le bloc pointe dessus par son nom (sinon damier violet).
- Un modèle sans parent n'a pas de réglages d'affichage : mettre la section `display` dans le modèle Blockbench, sinon l'objet s'affiche mal en main et dans l'inventaire.

## 16. Logique en code personnalisé sur des éléments MCreator (stockage, 2026-12-10)
- Modèle à suivre pour garder des blocs modifiables dans MCreator avec une logique Java : les éléments MCreator gardent les propriétés, un élément **Code personnalisé** (verrouillé, entrée `type: code` dans le registre, sans `.mod.json`) retrouve les blocs **par nom de registre** et agit par événements : `PlayerInteractEvent.RightClickBlock/RightClickItem` (priorité `LOW` pour laisser passer `UraniumTechTree.lockMachines`), `BlockEvent.NeighborNotifyEvent` (pose, casse, `/setblock`), `LevelTickEvent.Post` (ticks), `ChunkEvent.Load` (retrouver les blocs-entités au chargement, à traiter au tick suivant).
- Ne jamais appeler `level.getBlockState` sur une position non chargée dans `NeighborNotifyEvent` (charge le chunk) : tester `level.isLoaded` d'abord.
- Dans un menu (`AbstractContainerMenu`), une méthode statique à soi nommée `setData(...)` est masquée par `AbstractContainerMenu.setData(int,int)` → erreur de compilation : donner d'autres noms (`partOf`, `savePart`).
- Données en plus de l'inventaire MCreator : `AttachmentType.builder(...).serialize(MapCodec)` enregistré dans `NeoForgeRegistries.Keys.ATTACHMENT_TYPES`, puis `be.getData/setData` + `be.setChanged()`.
- Inventaire MCreator : une case à la fois dans « entrée » et « sortie » = les entonnoirs ne peuvent ni mettre ni prendre (pratique pour une case cachée).
- Rotation MCreator : 1 = `getHorizontalDirection().getOpposite()`, 2 = `getNearestLookingDirection().getOpposite()`, 4 = `getClickedFace()` (vérifié dans le code généré).
- Un modèle Blockbench dont un cube n'a plus aucune face est **refusé** par Minecraft (« Expected between 1 and 6 unique faces, got 0 ») : supprimer le cube.
- Changer le type d'entité de bloc d'un bloc déjà posé dans un monde : une erreur « Invalid block entity » au chargement, puis l'entité est recréée vide.

## 17. Polonium UM-7 (2026-12-13)
- **Avant de commencer après plusieurs jours** : récupérer les changements distants dans MCreator (consigne de Frivolus) ; sinon la synchro finale demande une fusion manuelle.
- Fusion manuelle « Structure du dossier » à la synchronisation : seul l'arbre des dossiers était en conflit ; garder « le mien » quand on vient d'ajouter des dossiers, puis vérifier dans `uranium.mcreator` qu'aucun élément ne pointe vers un dossier absent.
- Juste après une synchro avec fusion, le build automatique peut échouer (100 erreurs « package … does not exist » dans du code généré) : **Régénérer le code et construire** corrige, puis re-synchroniser.
- Les fenêtres MCreator / Minecraft (javaw.exe / java.exe) peuvent être sur l'autre écran (LG TV) : changer d'écran avant de conclure qu'elles sont fermées. Le journal `~/.mcreator/logs/mcreator_<date>-N.log` dit si l'espace de travail est ouvert.
- En jeu, le clic droit envoyé par l'automatisation n'ouvre pas les interfaces (souris capturée) : tester les machines avec `/setblock`, `/item replace block … container.N with …`, `/data merge block … {energyStorage:{energy:20000}}` (clé d'énergie des blocs MCreator) et `/data get block … Items`.
- Recette de cuisson MCreator : `recipeType: "Smelting"` + `smeltingInputStack` / `smeltingReturnStack` (vérifié dans le JSON généré).
- Le nom affiché d'un onglet vient du champ `name` de l'élément onglet, pas de `language_map` (MCreator réécrit `item_group.*` à la régénération).
- Procédure qui teste un réacteur voisin : `blockstate_get_integer_property("burn", blockat(x+dx…)) > 0` (−1 si ce n'est pas un réacteur) + `block_nbt_num_get("rcDepth") < 15` + `!block_nbt_logic_get("rcScram")`.

## 18. Plastique UM-8 (2026-12-14)
- Ajouter un palier **au milieu** de la chaîne (Plastics entre Uranium et Radium) reverrouille les paliers suivants dans les mondes existants tant que le nouveau n'est pas fini : le dire à l'équipe.
- Code personnalisé qui réagit au joueur : `PlayerTickEvent.Post` (garder un `tickCount % 20`), données du joueur dans un attachment `AttachmentType.<Double>builder(() -> 0.0).serialize(Codec.DOUBLE.fieldOf("dose"))` (non copié à la mort = remis à zéro), message en barre d'action `sendOverlayMessage`. `MobEffects.NAUSEA` (ex-`CONFUSION`) compile en 26.1.
- Pour tester les effets en jeu il faut le mode **survie** (`/gamemode survival`) ; la protection se teste avec `/item replace entity @s armor.head with …`.
- Une fenêtre Root ou MCreator peut s'ouvrir sur l'autre écran : `computer_switch_display` avant de conclure qu'elle est fermée ; les clics sur la barre des tâches demandent l'autorisation « File Explorer ».

## 19. Autocraft et succès (2026-12-17)
- Recettes vanilla depuis le code en 26.1 : `level.recipeAccess().getRecipeFor(RecipeType.CRAFTING, CraftingInput.of(3, 3, liste), level)` → `Optional<RecipeHolder<CraftingRecipe>>` ; `recipe.assemble(input)` (plus d'argument registries) ; `getRemainingItems(input)` pour les seaux vides. Un objet « modèle » sérialisable = `ItemStackTemplate` (`fromNonEmptyStack`, `create()`, `CODEC`).
- `EditBox.setFilter` n'existe plus en 26.1 : filtrer la valeur à la lecture.
- Un nouveau `DataComponentType` du code perso se donne en commande : `/item replace block x y z container.0 with uranium:encoded_pattern[uranium:crafting_pattern={inputs:[{slot:0,item:{id:"minecraft:oak_log"}}],output:{id:"minecraft:oak_planks",count:4}}]` : pratique pour tester sans GUI.
- Pour tester un réseau sans GUI : bus de stockage (`[facing=north]` vise le bloc au **sud**) sur un coffre rempli par `/item replace`, énergie par `/data merge block … {energyStorage:{energy:100000}}`.
- Les succès MCreator s'affichent dans l'ordre de leurs **parents** : quand on ajoute un palier au milieu (Plastique), repointer le premier succès du palier suivant, sinon il pend sur l'ancien parent et la branche paraît dans le désordre.
- Ne jamais appeler une méthode statique `notify(...)` (ni `wait`) : dans une classe, l'appel résout vers `Object.notify()` → « required: no arguments ». Nom choisi : `tellPlayer`.
- Un `AbstractContainerScreen` jette l'objet tenu quand on clique **hors de `imageWidth × imageHeight`** : tout bouton ou panneau doit être dans le cadre (l'ancien panneau du terminal dépassait).
- Recettes d'établi côté serveur en 26.1 : `level.getServer().getRecipeManager().getRecipes()` ; le résultat sans entrée se lit via `recipe.display()` → `SlotDisplay.ItemStackSlotDisplay` / `ItemSlotDisplay` ; disposition : `ShapedRecipe.getWidth/getHeight/getIngredients()`, `ShapelessRecipe` → `placementInfo().ingredients()`. Le client n'a pas les recettes : les envoyer (paquet).
- Messages au joueur sans chat : `ServerPlayer.sendOverlayMessage(Component)` (barre d'action).
- Le clic droit automatisé ouvre bien les GUI en jeu (viser le bloc avec `/tp @s x y z yaw pitch`, puis clic droit au centre) : les interfaces peuvent être testées.
- Traits dessinés dans un `pose` mis à l'échelle (arbre zoomable) : une épaisseur fixe de 1 passe sous le pixel quand on dézoome et le trait disparaît par endroits ; calculer l'épaisseur avec le zoom (`ceil(1 / zoom)`).
- Écran des succès : le 2ᵉ onglet (lingot vert) est « Welcome to radiocraftica ». Écran de l'arbre : touche **K**.

## Liste de contrôle avant de rendre la main à Paul
1. MCreator fermé ? sauvegarde du registre faite ?
2. Chaque GUI / procédure / objet créé est dans `mod_elements` ?
3. Chaque bloc touché a encore `guiBoundTo`, `customProperties`, `onTickUpdate` ?
4. Éléments déjà créés par Paul réutilisés (pas de doublon) ?
5. PNG à déposer par Paul listés ? Fichiers temporaires évités ?
6. Paul sait qu'il faut rouvrir MCreator puis **Regenerate Code** ?
7. [[Journal]] et notes concernées mises à jour ?


## Sources Minecraft/NeoForge pour lire l'API (2026-12-06)
- Les sources lisibles sont dans `Documents\mcreator\ref` (voir [[Ponder - animations]] §3 pour le script d'extraction). **Toujours filtrer sur la version du projet (26.1.2.95)** : le cache Gradle contient d'autres versions de NeoForge et une extraction non filtrée mélange des classes incompatibles (ex. fabrique de PiP `Supplier` vs `Function<BufferSource, ...>`). Vérifier `ref\_sources.txt`.
- Minecraft patché : `Documents\mcreator\build\moddev\artifacts\minecraft-patched-26.1.2.95-sources.jar` ; NeoForge : `.gradle\caches\modules-2\files-2.1\net.neoforged\neoforge\26.1.2.95\...\neoforge-26.1.2.95-sources.jar`.
- Avant d'utiliser une méthode du GUI/rendu 26.1, la chercher dans `ref` : l'API a beaucoup changé (`GuiGraphicsExtractor`, `extractRenderState`, `Identifier`, `MouseButtonEvent`, `KeyEvent`).
- Claude n'a pas de shell dans les sessions Claude.ai : il ne peut pas compiler. Tout code livré sans compilation doit être signalé comme tel, et les risques listés (voir [[Ponder - animations]] §9).

## Boss et travail à plusieurs (2026-12-22)
- **Une version plus ancienne peut écraser un code verrouillé** : l'envoi de la Façonneuse a remis `UraniumStorage.java` et `UraniumTechTree.java` d'avant le 2026-12-17 (table de craft du terminal et guides du stockage perdus, remis le 2026-12-22). Règle : récupérer les changements **avant** de modifier ces fichiers, et fusionner au lieu de remplacer.
- La récupération MCreator continue en arrière-plan après le clic (30 s ou plus, fenêtre figée) : attendre « Modifications synchronisées » puis relire les fichiers.
- `Thoriumgrindercraft` était au registre sans fichier dans `elements/` : MCreator l'a retiré à la régénération. `ShaperLorsDeLaMiseAJourDuTick` l'appelait encore (ancien essai, la vraie logique est dans `ShaperLogic`) ; à supprimer ou refaire par l'équipe.
- **Fusion MCreator** (2026-12-22) : quand deux personnes envoient en même temps, la table des textes peut perdre les noms ajoutés par l'une d'elles, sans avertissement. Après une fusion, vérifier `language_map` dans `uranium.mcreator`, puis *Régénérer le code et construire*.
- **« cannot find symbol » partout dans une entité** : fichier généré sans ses `import` (envoyé avant la fin d'une régénération). Régénérer suffit. Règle : n'envoyer qu'après « BUILD SUCCESSFUL ».
- **Pas de musique en jeu** : regarder d'abord le curseur Musique (à zéro, le journal affiche `STARTED_SILENTLY`).
- **Touches** : `KeyEvent.key()` donne la position QWERTY. Sur un clavier AZERTY, M, Q, A, W et Z sont fausses : passer par `Draw.letter(e)`.
- **Texte sur un objet** dans un écran : les objets sont dessinés après le reste de la couche ; appeler `g.nextStratum()` avant d'écrire un nombre dessus.
- **Bloc qui ne se fabrique que dans une machine électrique** : vérifier que la première source d'énergie n'en dépend pas elle-même (cas de la Façonneuse).
- Tester en survie de nuit sur la plateforme de test : passer d'abord en paisible, sinon les zombies tuent le joueur pendant l'essai.
- **Avant un envoi MCreator**, extraire les changements et attendre « Modifications synchronisées » : les menus ne répondent pas pendant ce temps, les clics sont perdus.
- Modèle JSON d'objet : MCreator **retire le bloc `textures`** du fichier ; les textures passent par la table `.json.textures` et sont cherchées dans `textures/block/`.
- Animation d'entité : la même animation ne repart que si sa condition repasse à faux au moins 2 ticks (`attack` = 0 entre deux attaques).

## Orlogar (2026-12-23)
- **Savoir si MCreator est vraiment fermé** : sa fenêtre appartient à `javaw.exe` (`C:\Program Files\Pylo\MCreator\jdk\bin`), pas à `mcreator.exe`. La liste des applications peut donc dire « fermé » à tort. Si le registre a été écrit pendant qu'il était ouvert : *Fichier → Fermer ce projet* (il réécrit l'ancien), remettre le registre, puis rouvrir.
- **Blockbench 5 vers Java (Modded Entity)** : rotation d'animation = (−x, −y, z), position = (−x, y, z). À respecter pour écrire un `.bbmodel` par script.
- **Classes d'animation** : rester sous 2000 images clés par classe environ (limite Java de 64 Ko) ; celles d'Orlogar sont réparties sur 4 classes.
- Dans le jeu lancé par MCreator, la touche de l'arbre de Paul est **F16** : passer par le bouton ☢ de l'inventaire.

## Serveur dédié (2026-12-23) : corrigé
- Corrigé le 2026-12-23 : `bw` est passé dans `UraniumStorage.Ui`, et le corps de `TeleporteurListPayload.handleClient` dans `TeleporteurScreen.open` (cause confirmée). Le serveur démarre dans un essai hors MCreator. Ce qui suit décrit l'ancien problème.
- **Le mod ne démarre pas sur un serveur dédié** (essai hors MCreator avec le jar du projet). Ouvrir une partie au LAN n'est pas concerné. Deux causes trouvées, il peut y en avoir d'autres derrière :
  - `UraniumStorage` : la méthode `bw(Font, ...)` est dans la classe principale, qui est chargée aussi par le serveur. La mettre dans `Ui` suffit.
  - une classe d'écran (`Screen`) chargée pendant l'enregistrement des paquets ; suspect : `TeleporteurListPayload.handleClient` dans `TeleporteurSystem` (pas confirmé).
- Règle : aucune classe de `net.minecraft.client` dans la signature d'une méthode d'une classe commune.

## Machines ajoutées par fichiers (2026-12-23)
- **« actual and formal argument lists differ » sur les blocs et GUI tout neufs** : à la première régénération, MCreator ne connaît pas encore les arguments des nouvelles procédures. Lancer *Régénérer le code et construire* **une deuxième fois** suffit.
- Dans l'écran d'accueil de MCreator, un projet s'ouvre avec un double-clic.
- Tester une machine sans la fabriquer : `/item replace block`, puis `/data merge block … {energyStorage:{energy:20000}}`, puis clic droit au centre de la fenêtre.

## Boss final et dimension (2026-12-22)
- **Pas de type de monde « Void » dans MCreator 2026.2** (seulement Normal, Nether, End) : pour un monde vide, garder « Normal world gen » et mettre **l'air** comme bloc de remplissage et comme fluide.
- **Objet au modèle JSON magenta et noir** : sa texture doit être aussi dans `textures/block/` (MCreator la cherche là, même pour un objet). Cas du tournevis de Slotin.
- **Effet lointain invisible** : `RenderTypes.dragonRays()` passe par le brouillard, donc tout s'efface vers 200 blocs. Le ciel de Ground Zero a son propre rendu (`SKY_PIPELINE`, enregistré par `RegisterRenderPipelinesEvent`).
- **Falaises creuses** : un relief dessiné par le code doit descendre jusqu'au niveau de la colonne voisine la plus basse, sinon on voit le vide dessous.
- **Animation de marche** : elle s'ajoute à l'animation d'attaque en cours. Celle de Rufus ne joue que pendant la garde (`DemonCoreIdle`), sinon les jambes sautent.
- **Classe d'animation trop grosse** : une méthode Java est limitée à 64 Ko ; les animations de Rufus sont réparties sur 14 classes.
- Casser un bloc : l'événement s'appelle `net.neoforged.neoforge.event.level.block.BreakBlockEvent` (l'ancien `BlockEvent.BreakEvent` n'existe plus).

## Uriel : maillage, caméra et cinématiques (2026-12-24)
- **Le modèle d'Uriel ne se modifie ni dans MCreator ni dans Blockbench.** L'élément `Uriel` affiche « Biped » : c'est un bouche-trou, `UraniumRigClient` le remplace en jeu. Le maillage, les animations et les cinématiques sont dans `assets/uranium/rig/` (`uriel.mesh`, `uriel.rig`, `uriel_cine.json`), fabriqués par des scripts Python rangés dans `outils/uriel_sources.zip` à la racine du projet.
- **Ne pas supprimer le dossier `assets/uranium/rig/`** : le jeu ne démarre pas sans lui.
- Remplacer le rendu d'une entité MCreator : s'abonner à `EntityRenderersEvent.RegisterRenderers` avec `EventPriority.LOWEST`, le dernier enregistré gagne.
- **Caméra libre** : `ViewportEvent.ComputeFov` est le bon moment ; `Camera.setPosition` et `setRotation` sont protégées, on passe par la réflexion. Il faut la vue à la troisième personne pour que le joueur soit dessiné.
- Lumière et couleurs indépendantes du monde : pipelines à nous (`shaders/core/uriel` pour la matière, `uriel_glow` pour les lueurs), sans brouillard. Les pixels restent nets de près et ne scintillent pas de loin.
- **Faces confondues** : un script (`zfight.py`) écarte d'un dixième d'unité tout détail posé exactement dans le plan d'une autre face. À relancer si on change le modèle.
- **Coup d'épée naturel** (utile pour les prochains boss) : ne pas interpoler des angles entre deux poses, la lame prend des chemins bizarres. Un coup = un arc dans un plan : le buste part, la main suit, la lame traîne derrière puis rattrape la main à l'impact. La vitesse monte et redescend en douceur (pas plus de 60° par tick), le geste continue 6 ou 7 ticks après l'impact, et chaque coup au sol a son pas. Scripts : `escrime.py`, `coups.py`.
- **La lame doit passer à hauteur de joueur.** Uriel mesure 6,2 blocs : un coup à l'horizontale passait 3 ou 4 blocs trop haut et ne touchait jamais personne. `portee.py` donne la carte des positions touchées pour chaque coup.
- **Pieds qui glissent** : l'avance du corps est écrite dans l'animation (`Clip.go`). Le serveur avance de la même valeur (`stride`), et le client compense le retard du réseau (`push`).
- **Tenir une épée** : ce sont les articulations qui commandent, et la lame suit. `bras.py` cherche ensemble le coude, la torsion de l'avant-bras et le poignet, dans les limites d'un vrai bras. Garde : coude plié, lame levée vers l'adversaire. Pour prendre une épée plantée : deux mains sur la poignée, tirer droit vers le haut.
- **Pièces d'armure qui tremblent** : une épaulière qui mélange deux rotations se retourne d'un coup quand le bras passe à la verticale. Suivre seulement la direction du membre (`rig.suit`). `tremble.py` mesure les secousses os par os.
- **Fusion MCreator** : la fenêtre « Fusion de fichiers manuels requise » s'affiche, mais la fusion part **sans attendre la réponse**, avec « le mien » partout, et vide les textes ajoutés des deux côtés. Après une fusion : comparer `uranium.mcreator` avec les deux versions, remettre textes et dossiers (projet fermé), *Régénérer le code et construire*, puis synchroniser encore.
- **Fusion MCreator, fichiers générés** (2026-12-24) : le registre peut rester complet alors que `UraniumModItems.java`, `UraniumModTabs.java` et `en_us.json` ont perdu les ajouts de l'autre personne. Après chaque fusion : *Régénérer le code et construire* **avant** de renvoyer. Si le build échoue avec « cannot find symbol » sur un objet, reprendre ces fichiers du dernier envoi qui compilait.
- **Titres de boss** (`UraniumBosses`) : 15 à 21 pour Orlogar et les salles, 30 et 31 pour Uriel. `UraniumCinematics` (scènes courtes de lolmoag) ignore Uriel, qui a ses propres films (`UraniumCinema`).
- **Objet équipable sans élément d'armure** : `ModifyDefaultComponentsEvent` ajoute `EQUIPPABLE` et les attributs (dont `NeoForgeMod.CREATIVE_FLIGHT` pour voler en survie).
- Le bloc `chain` s'appelle maintenant `iron_chain`.

## Shaders et nuit (2026-12-24)
- **Dessin invisible avec Iris** : Iris ne dessine que ses propres programmes. Tout dessin fait avec un shader maison (`submitCustomGeometry` + pipeline du mod) disparaît. Règle : passer par `UraniumShade.put(...)`. Sans shaders il dessine normalement ; avec shaders il met le dessin de côté et le trace à la fin de l'image, avec la profondeur du monde.
- **Heure fixe = plein jour pour Iris** : `has_fixed_time` renvoie l'heure 0. Il faut une vraie horloge (`world_clock`) arrêtée : voir `UraniumNight`. `GroundZero` et `Empyrean` sont verrouillés pour garder ce réglage : ne pas les déverrouiller.
- **« Missing sampler » avec Iris dans le jeu lancé par MCreator** : contrôle propre au mode développement, désactivé par la propriété `neoforge.disableGlValidation` (mise par `UraniumShade`).
- **Touche R** : c'est aussi « recharger les shaders » d'Iris. `Glock17Client` la réserve à l'arme quand on en tient une.
- **Essayer avec des shaders** : Iris, Sodium et trois packs ont été ajoutés dans `run/mods` et `run/shaderpacks`. Touche `K` : activer ou couper. Ils ne font pas partie du mod et peuvent être supprimés.
- **Le registre se vérifie après la fermeture de MCreator** : arrivé encore une fois le 24/12, l'ancien registre a été réécrit à la fermeture.
