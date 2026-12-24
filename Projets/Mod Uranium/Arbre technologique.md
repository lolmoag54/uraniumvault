---
tags: [projet, mod-uranium, logique]
---

# Arbre technologique

Retour : [[Mod Uranium]] · [[Fiche rapide]]
Voir aussi : [[Chaîne uranium]] · [[Machines]] · [[Monde et créatures]]

> **Règle :** tout changement de l'arbre est écrit dans [[Journal arbre technologique]] (entrée datée + état actuel) puis synchronisé ici et dans [[Journal]], [[Fiche rapide]] et [[Systèmes techniques]], avec vérification contre le workspace.

Écran personnalisé façon arbre de technologies, propre au mod (les advancements vanilla existent toujours en parallèle). Tout est dans `UraniumTechTree.java` : données de l'arbre, écran, almanach, index des recettes et synchronisation réseau.

## En bref
| Élément | Valeur |
|---|---|
| Ouverture | touche configurable dans MCreator (élément `Techtreekey`, « Techtree key », catégorie Inventaire, **K** par défaut) ou bouton **☢** dans l'inventaire |
| Almanach | touche **M** depuis l'arbre |
| Progression | 5 systèmes en chaîne stricte, **104 nœuds obligatoires + 2 bonus = 106** (depuis le 2026-12-09) |
| Déblocage | objet dans l'inventaire (scan 1×/s, si le système est ouvert et les parents découverts) ou mob tué pour les nœuds de chasse |
| Verrouillage | crafts et machines bloqués tant que le nœud n'est pas découvert |
| Fichier | `src/main/java/net/mcreator/uranium/UraniumTechTree.java` (workspace `mcreator_true`, mod id `uranium`) |

## Architecture du fichier
| Classe / bloc | Rôle |
|---|---|
| `TechTree` | systèmes, catégories, nœuds (`add`, `auto`, `kill`, `bonusKill`), recettes manuelles (`process`, `addManual`, `station`), almanach (`mob`) |
| `RecipeIndex` + `Json` | indexe les recettes JSON de `data/uranium/recipe/` et les tables de butin des minerais pour relier recettes et drops aux nœuds ; depuis le 2026-12-20, ajoute aussi les motifs 5×5 de la Façonneuse (`ShaperLogic.shapes()`, méthode `addShaper`) et ignore les recettes JSON des objets « Façonneuse uniquement » (voir [[Façonneuse (Shaper)]]) |
| `TechTreeCommon` | serveur : attachment `radiocraft:tech_unlocked`, scan d'inventaire, event de mort, verrouillage, paquet `tech_sync` |
| `TechTreeClient` | client : touche configurable MCreator (`UraniumModKeyMappings.TECHTREEKEY`), bouton d'inventaire, ouverture de l'écran |
| `TechTreeScreen` | écran de l'arbre : zoom, filtres, recherche, panneau de détail, animations |
| `AlmanacScreen` | almanach des mobs (touche M depuis l'arbre) |
| `CraftScreen` | fiche de recette d'un objet : grille, quantités, matières premières, utilisations (touche C) |
| `PonderScreen` | guides « How it works », voir [[Ponder - animations]] |

## Les 7 systèmes
| # | Système | Couleur | Icône | Décalage | Nœuds | Contenu |
|---|---|---|---|---|---|---|
| 1 | Metals | gris acier `0xFF9AA4B0` | `steel` | 0 | 8 | départ auto, acier, plomb (minerai → lingot → pépite/bloc), marteau |
| 2 | Thorium | bleu `0xFF4DA3FF` | `thoriumboss_spawn_egg` | 5 | 15 + 3 bonus | minerai (Overworld), broyeur, cuve de lixiviation, séchoir, four métallurgique, lingot, bloc, armure ; monazite et boss en bonus |
| 3 | Uranium | vert vif `0xFF7BE83A` | `enricheduranium` | 15 | 47 | minerais, concasseur, énergie, fioles, centrifugeuse, réacteur, outils et armures |
| 4 | Plastics (2026-12-14) | ambre `0xFFE8B04A` | `plasticsheet` | 28 | 17 + 2 bonus | sable bitumineux, extracteur, distillation, vapocraqueur, polymérisation, feuille, combinaison, Geiger ; asphalte et bloc de plastique en bonus |
| 5 | Radium | vert menthe `0xFF47E5A6` | `radiferouscrystal` | 39 | 22 | pitchblende, séparateur, CIPU, cristalliseur, capsules, XRF, portail |
| 6 | Polonium (2026-12-13) | violet `0xFFB58CFF` | `poloniumingot` | 54 | 17 + 5 bonus | bismuthinite, cible, canal d'irradiation, acide nitrique, dissolveur, cellule de dépôt, four de sublimation, lingot, bloc, armure ; outils en bonus |
| 7 | Plutonium | orange-rouge `0xFFFF6A4D` | `plutoniumdioxide` | 55 | 19 + 10 bonus | bassin, retraitement, purificateur, calcination, MOX, fonderie, lingot ; assemblage critique, Rufus et Uriel avec leurs récompenses en bonus |

Les colonnes des nœuds sont **locales à chaque système** ; `off()` ajoute le décalage (0 / 5 / 15 / 28 / 39 / 54 / 55 depuis le 2026-12-14 ; 0 / 5 / 15 / 27 / 42 / 43 le 2026-12-13 ; 0 / 5 / 15 / 27 / 30 avant le Polonium) pour aligner les systèmes de gauche à droite. Les rangées sont globales (0 à 18).

**Chaîne stricte** : un système est terminé quand tous ses nœuds obligatoires sont découverts ; le suivant s'ouvre alors. Les nœuds bonus (`bonusKill`) sont visibles et déblocables mais ne comptent pas. Depuis le 2026-12-09, Thorium a 15 nœuds obligatoires : Metals → Thorium → Uranium. Le boss Thorium et le sable de monazite restent optionnels.

## Déblocage et progression
### Nœuds
- `auto(...)` : débloqué dès le départ (`start`, titre « Welcome »).
- `add(...)` : se débloque quand l'objet `item` est dans l'inventaire du joueur **et** que le système est ouvert et les parents découverts (`canUse`). Vérification côté serveur toutes les 20 ticks (1 s), tous les slots, la quantité n'importe pas.
- `kill(...)` : se débloque quand le joueur tue l'entité ciblée (`LivingDeathEvent`), à condition que les parents soient déjà découverts (`canUse`).
- `bonusKill(...)` : comme `kill`, mais le nœud est bonus : il ne compte pas pour terminer son système.
- Chaque déblocage affiche « Tech unlocked: … » et est synchronisé.
- Sauvegarde : attachment `radiocraft:tech_unlocked` (`copyOnDeath`) ; le client reçoit la liste complète à la connexion, au respawn et à chaque changement.
- Un nœud dont l'`item` n'existe pas dans le registre ne se débloque jamais (et bloque ses enfants et son système). Les nœuds de chasse n'utilisent pas d'objet, seulement une icône (œuf de spawn).
- L'écran affiche les nœuds découverts, les **prochaines étapes directes** (parents découverts + système ouvert) et, en **brouillard de guerre**, les silhouettes `???` de la **frontière directe** (nœuds dont un parent est déjà révélé) ainsi que le nœud bonus Thorium. Le reste de l'arbre demeure caché. Ces silhouettes ne débloquent rien et ne montrent ni titre, ni description, ni recette : le survol affiche seulement « Undiscovered technology » et un clic rappelle le bandeau « follow the gold next steps » (ou **N** pour être guidé). Le cadrage initial n'utilise que les nœuds révélés ; la mini-carte donne l'étendue complète de l'arbre.

### `canUse`
`TechTreeCommon.canUse(have, n)` renvoie vrai si le nœud est déjà découvert (ou `auto`), sinon si son système est ouvert **et** que tous ses parents sont découverts. C'est la règle utilisée par le verrouillage des crafts, le clic droit sur les machines, le scan d'inventaire et les nœuds de chasse.

### Systèmes et chasses
| Passage | Nœud-gate | Parents requis | Condition |
|---|---|---|---|
| Metals → Uranium | aucun (Thorium sans nœud obligatoire) | `hammer` termine Metals | terminer les 8 nœuds Metals |
| Thorium (bonus) | `thorium_boss` | `fusion_beacon` (bonus) | tuer le boss `thoriumboss` (optionnel, ne débloque rien) |
| Uranium → Plastics | `gate_uranium` | `meltdown_sigil` (bonus, parent `spent`) | tuer **Vaelkor** (`vaelkor`) ; poisson-chat muté avant le 2026-12-22. Id du nœud inchangé : les joueurs qui l'avaient le gardent |
| Radium → Polonium | `gate_radium` | `winding_key` (bonus, parent `pitch_ore`) | tuer **Orlogar** (`orlogar`) ; cerf cristallin avant le 2026-12-23. Id du nœud inchangé : les joueurs qui l'avaient le gardent |
| Plutonium → fin | — | — | terminer les 12 nœuds |

- Les nœuds-gates ont une icône d'œuf de spawn, comptent dans la progression du système et sont les **nœuds finaux** d'Uranium et de Radium : il faut tuer le mob pour ouvrir le système suivant. Le nœud `thorium_boss` est une exception : bonus, il ne compte pas.
- Tuer le mob trop tôt ne compte pas : le nœud n'est débloqué que si ses parents sont déjà découverts (et, pour un nœud bonus, si le système Thorium est ouvert).
- L'attribution des deux chasses aux paliers est une **proposition de Claude** ; un seul texte à changer dans `UraniumTechTree.java` suffit.

### Verrouillage des crafts (2026-12-01)
Côté serveur (`TechTreeCommon.GameBus`) :
- **Table de craft et grille 2×2** (`CraftingMenu` + `InventoryMenu`) : le slot de résultat est vidé à chaque tick tant que `canUse` est faux ; message « Locked: discover the previous technologies first (…) ».
- **Machines** (nœuds de catégorie Machines) : le clic droit sur le bloc est annulé.
- **Limites** : la table de craft en plomb et les GUI de machines ne sont protégées qu'à l'ouverture (clic droit) ; une fois le GUI ouvert, il n'y a pas de verrou interne. Les variantes non listées dans l'arbre (formes de câbles/tuyaux, objets vanilla) ne sont jamais bloquées, et utiliser un objet déjà en poche n'est pas bloqué (seuls le craft et l'ouverture des machines le sont).
- Compilé avec succès le 2026-12-04 (`gradlew compileJava`) ; pas encore testé en jeu.

## Écran et commandes
### Ouverture
- **Techtree key** en jeu : élément MCreator `Techtreekey` (`key.uranium.techtreekey`, catégorie Inventaire, **K** par défaut, modifiable dans Options → Contrôles). `TechTreeClient.KEY` pointe sur `UraniumModKeyMappings.TECHTREEKEY` (depuis le 2026-12-22 ; l'ancien KeyMapping `key.uranium.tech_tree` en catégorie MISC n'est plus enregistré).
- Bouton **☢** ajouté à côté de la grille de craft dans l'inventaire (survie et créatif) ; il clignote quand un nouveau nœud a été débloqué.
- Depuis l'écran, la touche configurée (Techtree key) ou **E** referme (l'almanach, la fiche de craft et le Ponder ferment aussi avec la touche configurée, en plus de M/P/C et Échap).
- **Animations (2026-12-08)** : à l'ouverture, l'en-tête descend, le pied de page monte, la légende/mini-carte/panneau glissent depuis les bords, l'arbre fait un léger zoom depuis le centre (0,93 → 1) et un balayage lumineux traverse l'écran (0,38 s). À la fermeture (Échap, touche configurée, E), tout se replie en 0,22 s avant de rendre la main au jeu ; les clics et touches sont ignorés pendant ce temps. Les icônes sont masquées sous 35 % d'ouverture (elles ne savent pas s'estomper).

### Commandes
> **Depuis le 2026-12-22** : **F** recherche (Entrée ou clic = aller au nœud), **O** vue d'ensemble / vue lisible, **C** fiche de recette, **P** guide (ou fiche si le nœud n'a pas de guide), **Retour arrière** nœud précédent, **←/→** palier précédent / suivant. Statut : **Show: all / to do / done**. **Trace** s'appelle maintenant **Path**.

| Action | Commande |
|---|---|
| Sélectionner un nœud | clic gauche |
| Déplacer la vue | clic gauche + glisser |
| Zoomer | molette (0,2× à 2,5×) ; le cadrage automatique ne descend plus sous 0,40× |
| Défiler le panneau de détail | molette au-dessus du panneau |
| Rechercher | **F** ou clic sur le champ, taper ; ↑/↓ + Entrée ou clic sur un résultat ; Échap pour quitter |
| Filtrer par catégorie | **Tab** (cycle), **0** (tout), **1–8** (catégorie) |
| Filtrer par statut | bouton **Show: all / to do / done** |
| Réinitialiser la vue | **R** |
| Rejouer l'animation de construction | **B** (le bouton **Build again** a été retiré le 2026-12-08) |
| Prochaine étape | **N** ou bouton **NEXT** de la mini-carte |
| Mini-carte tactique | clic pour recentrer la vue ; le cadre blanc montre la zone visible |
| Tracer le chemin d'un nœud | bouton **Trace** du panneau de détail |
| Almanach des mobs | **M**, bouton **Mobs** de l'en-tête ou bouton **Almanac** du panneau |
| Fermer | **Échap** (panneau puis écran), touche configurée (Techtree key) ou **E** |
| Changer de système | onglets ou pastilles de secteur en bas (la barre **< Back / Next >** a été retirée le 2026-12-08, doublon des onglets) |
| Navigation almanach | **↑/↓** pour changer de mob, clic sur un butin pour le retrouver dans l'arbre |

### Affichage
- En-tête : compteur global `découverts / total`, barre de progression, boutons **Mobs**, filtre de statut, recherche, onglets **All** + **1. Metals** … **5. Plutonium** avec progression par système et cadenas sur les onglets verrouillés. L'onglet Thorium affiche la progression du boss bonus (`0/1`) et n'est marqué « Completed! » qu'une fois le boss tué ; les autres onglets comptent uniquement les nœuds obligatoires.
- Fond sobre : dégradé vertical, grille statique discrète, léger lavis de la couleur du système actif et ombres haute/basse. Plus de filigrane, de poussière, de scanlines, de bande de balayage ni de compteur Geiger.
- Nœuds en cartes simples : plaque sombre, liseré de catégorie à gauche, icône et pastille d'état (vert = découvert, or = prochaine étape). Contour doré pulsant pour les prochaines étapes, badge **BOSS** au-dessus du nœud bonus. Les liens sont fins, orthogonaux ou en « Z » (un seul segment incliné), gris pour les liens normaux, or pour les prochaines étapes, blancs pour le chemin sélectionné ; un point mobile discret circule sur les liens utiles. Le brouillard est une carte sombre avec `?`.
- **Talons** (2026-12-17) : un lien qui vient d'un autre système de loin (plus de 2 colonnes, en arrière ou plus de 4 rangées d'écart) n'est plus tracé en entier : une petite flèche avec la mini-icône du parent se colle au nœud. Sélectionner le nœud (ou Trace) affiche la vraie ligne.
- Mini-carte **TACTICAL** en bas à droite : points des nœuds visibles, cadre du secteur actif, rectangle de la vue et bouton **NEXT**. Plus de topologie ni de balayage radar. Clic sur la carte = recentrer la vue.
- Pastilles de progression par secteur en bas à gauche (une case + une mini-barre, clic = ouvrir le système), légende des catégories à gauche dans un cadre (clic = filtre ; masquée si l'écran fait moins de 430 px de large), bouton **Reset view**.
- Mise en page adaptée aux grandes échelles d'interface (2026-12-08) : mini-carte masquée si la zone de l'arbre fait moins de 230 px de haut ou si le panneau de détail ne laisse pas 360 px ; message de verrouillage qui nomme le vrai système bloquant (`blockingSystem`, avant : « Finish Thorium (0/0) » alors que c'était Metals qui bloquait).
- Panneau de détail : statut (`UNLOCKED` / `NEXT STEP` / `LOCKED`), « Have: n », description, boutons **Trace** / **Almanac**, **HOW TO GET** (jusqu'à 4 recettes), **REQUIRES**, **USED FOR**, **NEXT TO PLUTONIUM** (ou **NEXT IN PLUTONIUM** pour un nœud Plutonium ; progression Plutonium, affichée pour tous les nœuds), **DROPPED BY**.
- Juice de déblocage léger : une onde courte, un flash coloré bref, un toast « TECH UNLOCKED » avec icône et barre de vie, un son de succès ; fin de secteur = bandeau **SECTOR CLEAR**, arbre complet = **CORE ONLINE**. Plus de particules ni d'anneaux multiples.
- Animations : ouverture/fermeture (voir « Ouverture »), apparition des nœuds, zoom avec LOD (labels masqués quand on dézoome, **icônes toujours visibles**), pulse des prochaines étapes. Pas d'étoiles, de poussière ni de scanlines.

### Performances (2026-12-05)
- Les lignes diagonales utilisent un seul quad pivoté (`Draw.thickLine`) au lieu d'un `fill` par pixel ; les anneaux sont dessinés en segments et les dégradés passent par `fillGradient`.
- Seuls les nœuds et liens à l'écran sont dessinés. LOD : sous 0,42× les nœuds deviennent des plaques simplifiées (cadre 2 px de la couleur d'état) **avec l'icône agrandie ×1,75** pour rester lisible ; les labels n'apparaissent qu'à 0,62× ou au survol. (Avant le 2026-12-08 l'icône disparaissait : avec une grande échelle d'interface on ne voyait plus que des traits.)
- Le brouillard est limité à la frontière directe (et au boss bonus) : beaucoup moins de cartes et de liens à dessiner.
- Suppression des particules, étoiles, poussière, scanlines, balayage radar, halos, anneaux rotatifs et du compteur Geiger.

## Détail des systèmes
### Metals — 8 nœuds + 1 bonus
- **Bonus `shaper`** (2026-12-22) : la Façonneuse, parent `steel`. Recette à l'établi : 4 plaques d'acier, 1 engrenage, 2 moteurs, 1 établi, 1 boîtier. Premier courant : charbon à la main.
- `start` (Welcome, auto, icône uranium enrichi) → `leadore` et `steel`.
- `leadore` → `lead` → `nugget`, `lead_block`, `lead_table`.
- `steel` + `lead` → `hammer` (fin du système).
- Particularité : les nœuds du plomb sont dans Metals, même s'ils sont déclarés au milieu du bloc Uranium dans le code ; la table de craft en plomb est une machine.
- Fin : `hammer` ouvre Thorium. Acier (`Steelrecipe` : 2 fer + 1 charbon → 2) et marteau (`SteelHammerRecipe`) ont une recette depuis le 2026-12-09 ; avant, Metals ne pouvait pas être fini en survie.

### Thorium — 15 nœuds + 2 bonus (depuis le 2026-12-09, ticket UM-2)
Colonnes locales 0–9 (décalage 5). Aucune machine thorium n'utilise d'énergie FE.
| Nœud | Objet | (col, rang) | Parents |
|---|---|---|---|
| `th_raw` | `rawthorium` | 0, 2 | — (recettes « Mining » sur `thoriumore` et `thoriumore_deepslate`) |
| `th_monazite` (bonus) | `monazitesand` | 0, 4 | — |
| `th_grinder` | `thoriumgrinder` | 1, 3 | `th_raw` |
| `th_conc` | `thoriumconcentrate` | 2, 3 | `th_grinder` |
| `th_reagent` | `leachingreagent` | 2, 5 | `th_conc` |
| `th_vat` | `leachingvat` | 3, 4 | `th_conc`, `th_reagent` |
| `th_solution` | `thoriumsolution` | 4, 4 | `th_vat` |
| `th_dryer` | `precipitationdryer` | 5, 4 | `th_solution` |
| `th_oxide` | `thoriumoxide` | 6, 4 | `th_dryer` |
| `th_furnace` | `metallurgicalfurnace` | 7, 4 | `th_oxide` |
| `th_ingot` | `thoriumingot` | 8, 4 | `th_furnace` |
| `th_block`, `ta_helmet`, `ta_chestplate`, `ta_leggings`, `ta_boots` | bloc et armure | 9, 3 / 9, 5–8 | `th_ingot` |
| `fusion_beacon` (bonus) | `fusion_beacon` | 8, 2 | `th_ingot` |
| `thorium_boss` (bonus, Donar depuis le 2026-12-23) | `thoriumboss_spawn_egg` | 8, 1 | `fusion_beacon` |
| `donar_hammer` (bonus) | `donar_hammer` | 7, 1 | `thorium_boss` |
- Helper `bonus(...)` : nœud bonus sans combat (se débloque par l'inventaire, ne compte pas pour finir le système). Étiquette « BONUS » (« BOSS » seulement pour les nœuds de chasse).
- Tous les nœuds obligatoires de Thorium doivent être découverts pour ouvrir Uranium (`systemDone`).
- Le boss reste bonus. Depuis le 2026-12-22, `GameBus.onKill` crédite **tous les joueurs dans 48 blocs** quand un boss (`thoriumboss`, `vaelkor`) meurt.

### Uranium — 47 nœuds
**Racines** (parent `hammer`) : `raw`, `raw_deep`, `fluorite`, `fluorite_deep`, `zicron_ore`, `solar`, `sulfuric`, `empty_vial`.
- **Minerais** : uranium brut (+ deepslate), fluorite (+ deepslate), zicron ; `zicron_ore` → `zicron` → `zicronium` (gaine des barres).
- **Traitement** : `raw`/`raw_deep` → `crusher` → `crushed` ; `sulfuric` + `crushed` → `yellowcake` ; `fluorite` → `fluoride` → `fluor` ; `yellowcake` + `fluor` → `hexa`.
- **Énergie** : `solar` → `cable` → `battery`, `wind` ; `cable` + `steel` → `processor`.
- **Plomb / refroidissement** : `lead` → `concrete` ; `coolantpipe`, `waterpump`.
- **Fioles** (déplacées ici le 2026-12-01 pour ne pas dépendre de Radium) : `empty_vial` → `sterile_vial` ; `empty_vial` + `waterpump` → `water_vial` ; elles servent ensuite à Radium (concentré liquéfié).
- **Enrichissement** : `hexa` + `cable` → `centrifuge` → `enriched` (20 %/cycle) et `depleted` (1/cycle).
- **Réacteur** : `enriched` + `hammer` → `pellet` ; `pellet` + `zicronium` → `fuelrod` ; `fuelrod` + `concrete` → `reactor` → `spent` → `gate_uranium`.
- **Équipement** : 5 outils (`u_pickaxe`, `u_axe`, `u_sword`, `u_shovel`, `u_hoe`) et 4 pièces d'armure uranium (`ua_*`), parents `depleted` ; `insulated` (parent `enriched`) → 4 pièces d'armure isolée (`ia_*`).
- Bonus (2026-12-22) : `meltdown_sigil` (11, 13) et `vaelkor_sword` (12, 9).
- Fin : `gate_uranium` (tuer Vaelkor ; poisson-chat avant le 2026-12-22) ouvre **Plastics** depuis le 2026-12-14 (avant : Radium).

### Plastics — 17 nœuds + 2 bonus (2026-12-14, ticket UM-8)
- Colonnes locales 0–10, rangées 8–14. `pl_oilsand` (parent `gate_uranium`) → `pl_extractor` (+ `cable`) → `pl_bitumen` → `pl_column` → `pl_naphtha` et `pl_residue` (→ `pl_asphalt` bonus) ; `pl_naphtha` + `water_vial` → `pl_cracker` → `pl_ethylene` → `pl_catalyst` ; `pl_ethylene` + `pl_catalyst` → `pl_reactor` → `pl_pellets` → `pl_sheet` → `pl_block` (bonus), `hz_helmet/chestplate/leggings/boots`, `pl_geiger` (+ `processor`).
- Ponder : `pl_extractor`, `pl_column`, `pl_cracker`, `pl_reactor` (scènes `plExtractorScene`…).

### Radium — 22 nœuds
1. `pl_sheet` (fin de Plastics, avant le 2026-12-14 : `gate_uranium`) → `pitch` (`penchblende`, Pitchblende) et `portal` (allumeur du portail Wasteland).
2. `pitch` + `crusher` → `powder` (0–1 poudre).
3. `powder` → `splitter` → `conc` + `rock` (FE + chaleur + eau).
4. `conc` → `closed` (CIPU) → `radiferous_conc` ; `closed` + sable → `silicon` → `ram`.
5. `radiferous_conc` + fiole d'eau (`water_vial`, Uranium) → `liquified_conc` (alambic / brewing stand).
6. `conc` + `closed` → `crystallizer` → `crystal_base` ; `crystallizer` + `liquified_conc` + `crystal_base` → `radiferous_crystal`.
7. `radiferous_crystal` → `encapsulating` → `empty_capsule` ; `encapsulating` + `empty_capsule` → `rdiderous_capsule`.
8. `rdiderous_capsule` → `xrf` → `valid_capsule` (60 %) ou `invalid_capsule` (40 %).
9. `valid_capsule` → `pitch_ore` (Raw radium ore) → `winding_key` (bonus, 13, 4) → `gate_radium` (icône `orlogar_spawn_egg`, tuer Orlogar) → ouvre Polonium. Bonus après lui : `minute_hand` (14, 0) et `stopped_watch` (14, 4).

- `portal` est une branche indépendante (parent `gate_uranium`) : allumeur du portail vers la Radioactive Wasteland (voir [[Monde et créatures]]).
- `pitch_ore` pointe sur `rawradiumore` (l'ancien `penchblendeore` n'existe plus) ; choix par défaut à confirmer.
- L'almanach utilise `crystalstag_spawn_egg` (et `gate_radium` jusqu'au 2026-12-23) ; l'ancien id `crystalstagspawnegg` a été supprimé le 2026-12-03.

### Polonium — 17 nœuds + 5 bonus (2026-12-13, ticket UM-7)
- Ouvert par `gate_radium` (Orlogar depuis le 2026-12-23, avant : chasse au cerf cristallin, texte « unlock the polonium tier »). Colonnes locales 0–12, rangées 3–7.
- `po_ore` (bismuth brut) → `po_bismuth` → `po_target` (+ `steel`) → `po_channel` (+ `reactor`) → `po_irradiated` ; `nitric` (déplacé du Plutonium, parent `gate_radium`) ; `po_irradiated` + `nitric` → `po_dissolver` → `po_nitrate` → `po_cell` → `po_plated` → `po_furnace` → `po_ingot` → `po_block`, `pa_helmet/chestplate/leggings/boots` ; outils `pt_*` en bonus.
- Boss (2026-12-23), 4 nœuds bonus : `po_ingot` → `masked_invitation` (9, 6) → `vesper` (9, 8, à tuer) → `vesper_needle` (8, 10) et `antidote_charm` (10, 10). Pour rendre Vesper obligatoire : `bonusKill` → `kill`, et `bonus` → `add` pour l'invitation.
- Ponder : `po_channel`, `po_dissolver`, `po_cell`, `po_furnace` (scènes `poChannelScene`…, GUI via `thStd` / `poStd`). Recettes de machines par `process(...)`, minage et four par `addManual`.

### Plutonium — 19 nœuds + 5 bonus (depuis le 2026-12-23)
> Ajout du 2026-12-23 : `nitrate` → `pu_purifier` → `pu_purified` → `calcination` ; `uo2` (parents `po_ingot` + `depleted`) + `dioxide` → `mox_fab` → `mox_pellet` → `mox` ; `dioxide` → `pu_component` → `pu_foundry` → `pu_ingot` → `pu_block` (bonus). Le reste ci-dessous est inchangé.
- **Racines** (parents `spent` + `po_ingot` depuis le 2026-12-13, avant `gate_radium`) : `cooling_pool`, `tbp`, `oxalic` ; `nitric` est maintenant dans Polonium.
- `cooling_pool` → `cooled`.
- `cooled` + `nitric` + `tbp` → `reprocessing` → `nitrate` + `waste`.
- `nitrate` + `oxalic` → `calcination` → `dioxide`.
- `dioxide` → `mox` (aussi parent `fuelrod`) et `core`.
- Fin de chaîne : pas de nœud de chasse.
- **4 nœuds bonus** depuis le 2026-12-22 (boss final) : `core` → `critical_assembly` → `rufus` (à tuer) → `slotin_screwdriver` et `sleeping_core`. Voir [[Monde et créatures]] § Boss final.
- **5 nœuds bonus** depuis le 2026-12-23 (boss optionnel) : `rufus` → `trinitite` → `halo_of_trinity` → `uriel` (à tuer) → `fiat_lux` et `wings_of_uriel`.

### Équipement — échelle de puissance (2026-12-23)
La puissance des armures et des outils suit l'ordre de l'arbre (Thorium < Uranium < Vaelkor < Polonium < Slotin) ; les outils sont au minimum à 2× la netherite :
| Palier | Armure (casque/plastron/jambières/bottes) | Durabilité | Robustesse | KB | Outils (eff. / durabilité / enchant / dégâts épée-pioche-hache-pelle-houe) |
|---|---|---|---|---|---|
| Thorium (2) | 2/7/6/2 = 17 | 25 | 1,0 | 0 | — (pas d'outils) |
| Uranium (3) | 3/8/6/3 = 20 | 35 | 2,5 | 0 | 18 / 4200 / 30 / 16-12-20-13-2 |
| Uranium isolé (3) | 3/8/6/3 = 20 | 35 | 2,5 | 0 | — |
| Polonium (6) | 4/9/7/4 = 24 | 45 | 4,0 | 0,1 | 24 / 6000 / 40 / 24-18-30-19,5-3 |
| Hazmat | 1/3/2/1 = 7 | 15 | 0 | 0 | — (utilitaire radiation) |

**Dégâts réduits le 2026-12-24** : épée/pioche/hache/pelle/houe uranium 9/7/11/7/1, polonium 11/8/13/8/1 ; Vaelkor 12 ; Slotin 15. Les dégâts du tableau ci-dessus et des lignes suivantes sont les anciens ; le reste (efficacité, durabilité, armures) n'a pas changé. Valeurs à jour : [[Systèmes techniques]].

Vaelkor's Greatsword (arme unique, entre Uranium et Polonium dans l'arbre) : 20 dégâts, vitesse 1,3, eff. 20, durabilité 5000, enchant 35, tier NETHERITE ; vague de corium inchangée. Slotin's Screwdriver (boss final Rufus, sommet) : 40 dégâts, vitesse 1,5, eff. 36, durabilité 8192, enchant 84, tier NETHERITE ; rayon Cherenkov et blink inchangés. Détail des changements : [[Journal arbre technologique]].

## Catégories
| ID | Label | Couleur | Exemples |
|---|---|---|---|
| `ores` | Ores | `0xFF2FC4B2` | minerais |
| `materials` | Materials | `0xFF6FCF3A` | poudres, bases, composants |
| `metals` | Metals | `0xFF9AA4B0` | acier, plomb (lingot, pépite, bloc), zicronium |
| `machines` | Machines | `0xFFE08A2B` | concasseur, centrifugeuse, séparateur |
| `energy` | Energy | `0xFFF2D13B` | solaire, câbles, batterie, éolienne |
| `fluids` | Chemicals | `0xFF3AA0E0` | acides, fioles, TBP |
| `nuclear` | Nuclear | `0xFFE0443A` | hexafluorure, uranium enrichi, capsules, PuO2 |
| `gear` | Gear | `0xFFA97BEA` | outils, armures, marteau |

## Recettes de machines déclarées à la main
| Nœud | Machine | Entrées | Sortie | Durée / énergie |
|---|---|---|---|---|
| `crushed` | Concasseur | uranium brut ou deepslate ×1 | 2 concassé | 1 s/item |
| `powder` | Concasseur | pitchblende ×1 | 0–1 poudre | 1 s/item |
| `enriched` | Centrifugeuse | hexafluorure ×1 | 1 enrichi (20 %/cycle) + 1 appauvri | 2 s/cycle |
| `depleted` | Centrifugeuse | hexafluorure ×1 | 1 appauvri/cycle (20 % aussi enrichi) | 2 s/cycle |
| `conc` + `rock` | Séparateur | poudre ×1 | concentré + résidu | 5 s, FE + chaleur + eau |
| `cooled` | Bassin | barre usagée ×1 | barre refroidie | 30 s, 128 FE/t, 12 eau/barre |
| `nitrate` + `waste` | Retraitement | barre refroidie + acide nitrique + TBP | nitrate ×1 + uranium appauvri ×2 + déchets ×1 | 5 s |
| `dioxide` | Calcination | nitrate + acide oxalique | dioxyde | 5 s |
| `radiferous_conc` | CIPU | concentré de pitchblende ×1 | concentré radiférent | 30 FE/t, 80 ticks |
| `silicon` | CIPU | sable ×1 | silicium | 30 FE/t, 80 ticks |
| `radiferous_crystal` | Cristalliseur | concentré liquéfié + base | cristal radiférent | 6 s |
| `rdiderous_capsule` | Encapsulating unit | capsule vide + cristal radiférent | capsule radiférente | 5 s, 30 FE/t |
| `valid_capsule` / `invalid_capsule` | Analyseur XRF | capsule radiférente | validée 60 % / invalide 40 % | 5 s, 40 FE/t |
| `liquified_conc` | Alambic / brewing stand | fiole d'eau + concentré radiférent | concentré liquéfié | — |
| `hexa` | Alambic / brewing stand | yellowcake + fluor | hexafluorure | — |

Détail des slots et des GUI : [[Recettes des machines]] ; recettes de craft : [[Recettes de craft]].

## Almanach des mobs
- Touche **M** depuis l'arbre (ou clic sur **Mobs** dans l'en-tête).
- Sept mobs (Vaelkor et Rufus ajoutés le 2026-12-22, Orlogar et Uriel le 2026-12-23, badge BOSS) : poisson-chat muté (`poissonchatte`, aquatique), cerf cristallin (`crystalstag`, montable et attiré par le minerai de radium brut) et boss Lien Thorium-Uranium (`thoriumboss`, nœud bonus Thorium).
- Fiche détaillée : **portrait 3D holographique** du mob (entité cliente mise en cache, créée via `EntityType.create`, rendue avec `InventoryScreen.renderEntityInInventoryFollowsAngle`), dans une vitrine simple (cadre + sol), avec une rotation douce qui suit la souris. Le boss garde un badge **BOSS** et une couleur or.
- Affiche nom, id, info et section **DROPS**. Chaque butin a une pastille colorée selon la chance (vert ≥ 100 %, or ≥ 30 %, rouge sinon), une barre de chance et un lien vers l'arbre. Butins renseignés le 2026-12-08 (choix de Frivolus) :
  - Poisson-chat muté : morue ×1–2 (100 %), déchets de fission `fissionwaste` ×1 (30 %)
  - Cerf cristallin : cristal radiférent `radiferouscrystal` ×1–2 (50 %)
  - Boss Thorium : uranium enrichi `enricheduranium` ×4 (100 %), lâché 3 s après sa mort (voir [[Monde et créatures]])
- Les vrais drops en jeu viennent des tables de butin `data/radiocraft/loot_table/entities/<mob>.json` (fichiers ajoutés à la main, hors MCreator) et, pour le boss, de `GameBus.bossLoot` ; les `drop(...)` de l'almanach ne font que les afficher : **modifier les deux ensemble**.
- Clic sur un mob = le sélectionner ; clic sur un butin = retour à l'arbre sur le nœud correspondant s'il est révélé ; **↑/↓** change de mob ; **M/K/E/Échap** ferme.

## Ponder : scènes animées façon Create (2026-12-06, refait le 2026-12-08)
> **Depuis le 2026-12-08 (v4, demande de Frivolus)** : le bouton **How it works (P)** n'existe **que pour les 12 machines à interface** (concasseur, centrifugeuse, séparateur, CIPU, cristalliseur, encapsulation, XRF, bassin, retraitement, calcination, table en plomb, réacteur). Les minerais et objets n'ont plus de Ponder : leur panneau montre juste les crafts (**HOW TO GET**). Chaque machine a une scène écrite à la main avec une étape qui montre **sa vraie interface** animée. Détails : [[Ponder - animations]] §0. Les paragraphes ci-dessous décrivent les anciennes versions.
Classe `PonderScreen` dans `UraniumTechTree.java` (avant `Draw`). Bouton **How it works (P)** dans le panneau de détail (touche **P** depuis l'arbre), réservé aux nœuds découverts ou « prochaine étape » (pas de spoiler sur les nœuds verrouillés).
- **Rendu** : vue isométrique fixe (pas de caméra libre). Plateforme 5×5 en béton blanc/gris, vrais blocs du mod rendus par leur modèle d'objet GUI (`g.item` mis à l'échelle), tri du fond vers l'avant, chute des blocs à l'apparition. Projection : x/z → (±7,07 ; +3,54) px, y → −8,66 px, × un facteur calculé selon la taille de l'écran.
- **Interface** : en-tête « Thinking about… » + icône + titre, bulle de texte reliée au bloc ciblé, objets qui circulent (redstone = énergie, seau d'eau = eau, ingrédients, résultats), barre d'étapes cliquable, boutons Close / ‹ / Replay / › / Pause. Touches : **→/D** suivant, **←/A** précédent, **R** rejouer, **Espace** pause, **Esc/P/E/K** fermer.
- **Scènes écrites à la main** (par id de nœud) : `solar`/`cable`/`battery` (énergie), `wind`, `coolantpipe`/`waterpump`, `reactor`/`spent`, `centrifuge`/`enriched`/`depleted`.
- **Scènes automatiques** pour tous les autres nœuds : machine (cherche une recette qui l'utilise comme station et la montre au travail, avec câble + panneau solaire si la note contient « FE »), craft (table de craft ou station), minerai (pioche), chasse (`kill`), sinon simple icône + description.
- **Ajouter une scène** : dans `sceneFor`, ajouter un `case "id_noeud"` et une méthode `new Scene().step("texte").at(x,y,z).put("id", x,y,z).flow("id", n, x,y,z, x,y,z)` ; les clés sont des ids de nœud ou d'objet (`minecraft:...`), un id inconnu s'affiche en barrière. Sol = y 0, blocs au sol = y 1, grille 0–4.
- **Mise à jour 2026-12-06 (v3, vrai rendu 3D)** : tout le détail technique, le DSL, les contrôles, les décisions, la checklist de test et les pistes d'amélioration sont dans [[Ponder - animations]] (note de référence, à lire en premier). Les deux paragraphes « Rendu » / « v2 » ci-dessus décrivent les versions 2D (icones d'objets), conservées comme repli (touche T).
- Textes en anglais, comme le reste de l'arbre.
- **Mise à jour 2026-12-06 (v2, après capture « c'est moche »)** : sol plat en losanges (une seule primitive par case, damier blanc/gris + tranches latérales) au lieu de cubes de béton ; plateforme **auto-dimensionnée** autour de la scène (+1 case de marge) donc blocs bien plus gros ; **4 points de vue** par rotation de 90° autour du centre (boutons View < / View >, touches **Q/E**, fondu entre deux vues) ; **molette = zoom** ; ombres portées ; **câbles et tuyaux dessinés comme de vrais conduits** reliés (`cable(x,y,z,...)` / `pipe(...)` dans le DSL, polylignes qui poussent puis impulsions jaunes/bleues) ; bulle de texte placée dans la marge. Limite connue : les blocs restent des icônes d'objet GUI (même face visible quelle que soit la vue) ; la vraie 3D avec rotation par face demande l'API de rendu PiP de Minecraft 26.1 (sources non disponibles).

## Modifier l'arbre
- Ajouter un nœud : `add("id", "item", "Titre", "Description", col, row, CATEGORIE, SYS_X, "parent1", "parent2")`.
- Nœud automatique : `auto(...)`.
- Nœud de chasse : `kill("id", "spawn_egg_item", "Titre", "Description", col, row, CATEGORIE, SYS_X, "entity_id", "parent")`.
- Nœud bonus : `bonusKill(...)` (mêmes arguments que `kill`) ; il ne compte pas pour terminer le système.
- Recette de machine : `process("nodeId", "machineId", out, "note", ing("item", n))`.
- Recette manuelle : `addManual("nodeId", new Recipe(...))` ; station : `station(...)`.
- Almanach : `mob("entity_id", "Nom", "icon", "info", drop("item", min, max, chance))`.
- Colonnes locales, `off()` gère le décalage ; éviter deux nœuds aux mêmes `(col, row)`. La superposition `fuelrod` / `ia_leggings` a été corrigée le 2026-12-04 (armures isolées déplacées en colonne 10, rangées 8–11).
- Nouveau système : `TechSystem`, ajout dans `SYSTEMS`, cas dans `off()`.

## À surveiller
- **Ponder** : v4 compilée et **testée en jeu par Claude le 2026-12-08** (concasseur : 3D vue du dessus, étape interface, fermeture). Les 11 autres machines n'ont pas été ouvertes une par une en jeu : vérifier l'alignement des slots et des sprites de leur interface.
- **Radium en survie** : aucune recette de craft pour la capsule vide, l'Encapsulating unit ni l'analyseur XRF (voir [[Recettes de craft]]) ; Radium ne peut pas être terminé en survie tant que ce n'est pas réglé (en créatif, pas de souci).
- **Onglets** : avec 6 onglets (All + 5 systèmes), les derniers peuvent être coupés sur un petit écran ; les pastilles de secteur en bas permettent quand même de changer de système (si l'écran fait au moins 760 px de large).
- **Verrouillage** : compilé avec succès le 2026-12-04 (`gradlew compileJava`) ; pas encore testé en jeu.
- **Capsule invalide** : 40 % des analyses seulement ; le nœud finira par se débloquer, mais pas du premier coup.
- **Nom** : le nœud `rdiderous_capsule` s'appelle « Radiferous capsule » dans l'arbre ; l'objet s'appelle encore « Rdiderous capsule » en jeu (nom d'affichage de Paul, voir [[Erreurs et pièges]] §7).
- **`pitch_ore`** : pointé sur `rawradiumore` par défaut ; à confirmer avec Paul si le futur minerai de radium aura un autre nom.
- **Almanach** : butins renseignés le 2026-12-08 ; garder `drop(...)`, les tables `loot_table/entities/` et `bossLoot` synchronisés. Compilé avec succès, pas encore testé en jeu.
- **Boss** : combat, PV et invocation dans [[Monde et créatures]] § Boss (2026-12-22).
- **Panneau de détail** : la section Plutonium est affichée pour tous les nœuds ; le libellé devient « NEXT IN PLUTONIUM » sur un nœud Plutonium.

## Lisibilité (2026-12-09, demande de Frivolus : « différence entre visibilité et compréhension »)
- **Cadres des progrès vanilla** (`textures/gui/sprites/advancements/*_frame_*.png`) : tâche = objet, objectif arrondi = machine, défi = boss ; doré = découvert (+ coche verte), gris = pas encore.
- **Fond** : texture de bloc vanilla assombrie qui suit le glisser (Metals pierre taillée, Thorium deepslate, Uranium blackstone, Radium briques de boue, Plutonium briques du Nether).
- **Liens** : fléchés (on lit de gauche à droite) ; clair = fait, or = mène à la prochaine étape, sombre = caché. Plus de points qui défilent.
- **Carte « What to do next »** en bas à gauche (remplace la légende des couleurs) : prochaine(s) étape(s), machine à utiliser, ingrédients avec quantité (vert si on les a déjà). Clic = centre l'arbre dessus.
- Textes simplifiés : titre « Uranium Research », sous-titre « Tier 2: Thorium - 5 of 15 discovered », « Tiers », « New discovery », « Thorium tier complete! ». Anneaux et balayage d'ouverture retirés (on garde l'apparition des nœuds).
- **Commande** : `/uranium unlockall <joueurs>` (tout découvert : toutes les machines s'ouvrent, tous les crafts marchent), `/uranium resetall <joueurs>` (remise à zéro). Opérateurs seulement (`Commands.LEVEL_GAMEMASTERS`), dans `TechTreeCommon.GameBus.onCommands`.

## Historique
- **2026-12-24** : les 40 mobs du Wasteland ajoutés à l'almanach (voir [[Créatures du Wasteland]]).
- **2026-12-23 (boss)** : Donar remplace le Lien Thorium-Uranium (nœud `thorium_boss` inchangé, + `donar_hammer`) ; Vesper ajoutée en bonus du Polonium (4 nœuds).
- **2026-12-23** : Orlogar remplace le cerf cristallin en fin de Radium ; 3 nœuds bonus (clé, grande aiguille, montre), almanach à 6 mobs, recette `winding_key_recipe` ajoutée à `RECIPE_FILES`. Le cerf reste dans l'almanach.
- **2026-12-23** : boss optionnel Uriel (5 nœuds bonus Plutonium, almanach à 7 mobs). Les 16 recettes d'établi supprimées par l'équipe sont retirées de `RECIPE_FILES` : ces machines n'affichent plus que leur carte Façonneuse.
- **2026-12-22 (après-midi)** : boss final Rufus (4 nœuds bonus Plutonium, almanach à 5 mobs). Table de craft en plomb retirée (nœud, recette du réacteur, recette de la Façonneuse) puisque l'équipe a supprimé le bloc. Touche d'ouverture prise dans `UraniumModKeyMappings.TECHTREEKEY`.
- **2026-12-22** : Vaelkor remplace le poisson-chat en fin d'Uranium, nœuds sceau, épée et balise, almanach à 4 mobs. **Fusion** : l'envoi de la Façonneuse par l'équipe avait été fait à partir d'une ancienne version et avait effacé les guides « How it works » du stockage ; ils sont remis, avec les recettes de la Façonneuse.
- **2026-12-17 (soir)** : guides **How it works** pour le stockage et l'autocraft (contrôleur/câble/lecteur/cellules, terminal + table de craft, bus, atelier de cellules, sans fil, motifs/encodeur, assembleur). Détail : [[Journal arbre technologique]], [[Ponder - animations]].
- **2026-12-17** : mise en page aérée de Plastics et Polonium ; liens longs entre systèmes affichés en **talons** (mini-icône du parent devant le nœud, la ligne entière seulement sur le chemin sélectionné) ; 3 nœuds bonus d'autocraft (`st_pattern`, `st_encoder`, `st_assembler`, sous le terminal de stockage). Détail : [[Journal arbre technologique]].
- **2026-12-09 (nuit)** : passe lisibilité (voir section ci-dessus), commande unlockall/resetall, `RECIPE_FILES` complété avec les 15 recettes `craft_*`.
- **2026-12-09** : système Thorium rempli (ticket UM-2), décalages 15/27/30. Ouverture v3 : onde radiale depuis le centre de la vue (délai ≤ 0,48 s + 0,3 s), deux anneaux, voile de couleur et « pop » `easeOutBack` des nœuds (`appear`, `drawNodes`). Optimisation : `nodeOfItem` passe par un index en cache. `RecipeIndex.RECIPE_FILES` complété (recettes qui manquaient + thorium + acier) : **toute nouvelle recette JSON doit y être ajoutée**, sinon « No crafting recipe yet ». Message des nœuds sans recette : « No crafting recipe yet: this item is still work in progress in the mod. » ; minerais en sable : « Dig it with a shovel ». Testé en jeu.
- **2026-12-05 (soir)** : simplification et optimisation de l'écran (retour de Paul : « c'est très mal optimisé ça lag et c'est très moche »). Fond dégradé + grille statique, cartes de nœuds plates, liens fins sans fourreau ni comètes, mini-carte en points, pastilles de secteur, suppression des particules/étoiles/poussière/scanlines/balayage radar/halos/anneaux/Geiger, brouillard limité à la frontière directe + boss. Les diagonales et anneaux passent par des quads pivotés et des segments. `gradlew compileJava` réussi ; pas encore testé en jeu.
- **2026-12-05** : refonte visuelle complète de l'écran (demande de Paul « ajoute-moi tout ça ») : plaques biseautées façon circuit imprimé, brouillard de guerre `???` non interactif, liens à fourreau/cœur/comètes, ambiance par système (teinte, filigrane, grille parallaxe, poussière, scanlines), mini-carte **TACTICAL** avec bouton **NEXT** et recentrage, anneaux de progression par secteur, panneau **Trace** / **Almanac**, guide **N** vers la prochaine étape, toasts **TECH UNLOCKED**, célébrations **SECTOR CLEAR** / **CORE ONLINE**, compteur Geiger au survol Radium, et almanach avec portraits 3D holographiques (boss avec halo/hazard). `gradlew compileJava` réussi ; pas encore testé en jeu.
- **2026-12-04** : boss Thorium intégré comme nœud bonus (`thorium_boss`, `bonusKill`) ; icônes du cerf corrigées (`crystalstag_spawn_egg`), boss ajouté à l'almanach, superposition `fuelrod`/`ia_leggings` corrigée (armures isolées en colonne 10), scan d'inventaire passé par `canUse` (progression stricte), libellé « NEXT IN PLUTONIUM », onglet Thorium avec progression bonus `0/1` / « Bonus remaining » et crédit du nœud boss au joueur le plus proche lors de la mort scénarisée ; compilation Gradle réussie.
- **2026-12-01** : refonte de 3 à 5 systèmes (Metals → Thorium → Uranium → Radium → Plutonium), chaîne stricte, nœuds de chasse et verrouillage des crafts.
- **2026-11-30** : 6 nœuds Radium ajoutés (encapsulation et XRF) ; `pitch_ore` repointé de `penchblendeore` vers `rawradiumore`.
- **Avant le 2026-12-01** : 3 systèmes, dans cet ordre :

| Système | Couleur | Icône | Palier |
|---|---|---|---|
| Radium | vert menthe | `radiferouscrystal` | 1 |
| Uranium | vert vif | `enricheduranium` | 2 |
| Plutonium | orange-rouge | `plutoniumdioxide` | 3 |

Voir aussi [[Chaîne uranium]], [[Machines]].
