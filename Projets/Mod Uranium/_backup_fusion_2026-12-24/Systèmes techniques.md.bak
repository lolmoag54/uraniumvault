---
tags: [projet, mod-uranium, logique, mcreator]
---

# Systèmes techniques

Retour : [[Mod Uranium]]

## Énergie (Forge Energy)
- Projet « Forge Energy System V8 » (câbles, ForgeFlow) intégré au workspace
- Les nouvelles machines doivent s'y intégrer correctement
- Fichier source fourni : `Forge_Energy_Project_V8.zip` (modèles Blockbench/JSON des câbles, procédures `.ptpl` énergie/fluide/pompe, PDF)

## Fluides
- Système complet dans le projet MCreator « uranium » : refroidir la centrifugeuse et le réacteur, extensible à d'autres blocs plus tard
- Choix : **fluides virtuels** dans MCreator (NBT, comme le système FE) d'abord, **fluides réels** (réservoirs NeoForge, seaux) ensuite
- Tuyaux : fonctionnent comme le système électrique, plusieurs modèles qui s'adaptent aux voisins, comme les câbles
- Le zip Forge Energy sert de base pour refaire le système de tuyaux

## Tech tree
- Écran d'arbre technologique dédié (touche configurable **Techtree key** dans MCreator/Contrôles, **K** par défaut), en complément des advancements vanilla qui existent toujours ; rendu sobre et optimisé (cartes plates, liens fins, LOD, brouillard limité à la frontière)
- **106 nœuds** depuis le 2026-12-09 (Thorium rempli : 15 obligatoires + 2 bonus, monazite et boss) ; voir [[Arbre technologique]]
- Jar fourni pour récupérer des éléments : `nuclearsq-0_99_4-beta_1` (mod SQ-Nuclear)

## Réacteur : explosion
- Procédure d'explosion : grand cratère rond, feu, gros bruit d'explosion

## Presse hydraulique et générateur à charbon
- Fichier fourni : `presse_hydraulique_et_generateur_charbon_mcreator.zip` (éléments MCreator)
- À faire : créer les GUI nécessaires et mieux gérer la logique des deux machines

## Thorium (ticket Root UM-2) — fait le 2026-12-08/09
Consignes de lolmoag : minerai dans l'**Overworld**, **machines dédiées** pour ses crafts, **pas d'U-233** (« ça sert à rien »).
- **Monde** : `Thoriumore` (pierre, Y −16 à 80, 9 filons de 8 par chunk) et `ThoriumoreDeepslate` (deepslate, Y −64 à 0) lâchent `Rawthorium` (pioche en pierre minimum) ; `Monazitesand` (sable à gravité, pelle) remplace du sable de Y 50 à 100 (plages, déserts) : source optionnelle.
- **Chaîne** (aucune énergie FE, c'est le palier avant l'uranium) : minerai / sable de monazite → **Broyeur à thorium** (5 s) → concentré → **Cuve de lixiviation** (+ réactif de lixiviation, 8 s) → solution purifiée → **Séchoir de précipitation** (6 s) → oxyde ThO₂ → **Four métallurgique** (+ charbon ou charbon de bois, 10 s) → lingot → bloc de thorium, **armure thorium** (entre fer et diamant : 2/7/6/2, durabilité 25, robustesse 1, sans effet radioactif).
- Réactif : bouteille en verre + poudre à canon + poudre d'os + charbon (sans forme). Machines craftées avec des objets vanilla seulement (détail dans [[Recettes de craft]]).
- Détail des éléments, GUI et procédures : [[Machines]] ; arbre : [[Arbre technologique]] (Thorium = 15 nœuds obligatoires + monazite et boss en bonus, il faut tout découvrir pour ouvrir Uranium).
- Testé en jeu le 2026-12-09 : les 4 machines produisent (vérifié avec `/data get block`), interfaces et modèles OK.

## Équipement — échelle de puissance (2026-12-23)
La puissance des armures et des outils suit l'ordre de l'arbre technologique (Thorium < Uranium < Vaelkor < Polonium < Slotin ; Hazmat utilitaire) ; depuis le 2026-12-23, tous les outils sont au minimum à 2× la netherite (dégâts, efficacité, durabilité, enchantement) :
- **Thorium** (palier 2) : armure 2/7/6/2 = 17 défense, durabilité 25, robustesse 1,0, sans effet radioactif (inchangée).
- **Uranium** (palier 3) : armure 3/8/6/3 = 20 défense, durabilité 35, robustesse 2,5 ; armure isolée identique avec protection radiation ; outils : efficacité 18, durabilité 4200, enchantement 30, dégâts épée/pioche/hache/pelle/houe 16/12/20/13/2, vitesses vanilla, tier NETHERITE (minimum 2× netherite : dégâts 8/6/10/6,5/1, eff. 9, dur. 2031, ench. 15).
- **Vaelkor** (arme unique, nœud bonus `gate_uranium`, entre Uranium et Polonium dans l'arbre) : 20 dégâts, vitesse 1,3, efficacité 20, durabilité 5000, enchantement 35, tier NETHERITE ; vague de corium inchangée.
- **Polonium** (palier 6, onglet Polonium) : armure 4/9/7/4 = 24 défense, durabilité 45, robustesse 4,0, KB 0,1 ; outils : efficacité 24, durabilité 6000, enchantement 40, dégâts 24/18/30/19,5/3, vitesses vanilla, tier NETHERITE.
- **Slotin** (outil de boss final, après Rufus) : 40 dégâts, vitesse 1,5, efficacité 36, durabilité 8192, enchantement 84, tier NETHERITE ; rayon Cherenkov et blink inchangés.
- **Hazmat** : 1/3/2/1 = 7 défense, utilitaire radiation (inchangée).
Le marteau en acier (outil de fabrication pour les pastilles, pas une arme/outil de minage) reste inchangé.

## Stockage en réseau (ticket Root UM-5) — fait le 2026-12-09
<<<<<<< HEAD
Inspiré d'Applied Energistics 2, **sans** autocraft, spatial, météorites ni recettes d'AE2. Depuis le 2026-12-10 : blocs, câble (14 formes) et objets = **éléments MCreator** (dossier `computing/stockage`, onglet `Uraniumstorage`), logique = élément **Code personnalisé `UraniumStorage`** (verrouillé) branché par événements (clic droit, mise à jour des voisins, tick du niveau) ; données en plus de l'inventaire (priorité, filtres, mode) dans un *attachment* `radiocraft:storage_part`. Ce qu'on peut modifier dans MCreator et ce qu'il ne faut pas toucher : [[Guide modèles et textures]] § « Stockage (UM-5) ».
=======
Inspiré d'Applied Energistics 2 (autocraft ajouté le 2026-12-17), **sans** spatial, météorites ni recettes d'AE2. Depuis le 2026-12-10 : blocs, câble (14 formes) et objets = **éléments MCreator** (dossier `computing/stockage`, onglet `Uraniumstorage`), logique = élément **Code personnalisé `UraniumStorage`** (verrouillé) branché par événements (clic droit, mise à jour des voisins, tick du niveau) ; données en plus de l'inventaire (priorité, filtres, mode) dans un *attachment* `uranium:storage_part`. Ce qu'on peut modifier dans MCreator et ce qu'il ne faut pas toucher : [[Guide modèles et textures]] § « Stockage (UM-5) ».
>>>>>>> 8598819ab248eabec3b9466bfcfee544fbcabebb
- **Réseau** : tous les blocs de stockage qui se touchent (câble de stockage, lecteur, terminal, bus, établi, IO port, point d'accès). Le graphe est mis en cache et recalculé seulement quand un de ces blocs est posé/cassé ou qu'un chunk change. Un bus ne se branche que par son dos.
- **Contrôleur** : obligatoire, reçoit des FE par les câbles en cuivre du mod (tampon 200 000 FE). Coût : 2 FE/t + 2 par lecteur + 1 par bus, terminal, établi, IO port, point d'accès. Sans énergie : réseau hors ligne (texture éteinte, terminal « Offline »). Un seul contrôleur compte (le premier).
- **Cellules** (dans le lecteur, 10 par lecteur) : objets 1k/4k/16k/64k octets, **63 types** max ; fluides 1k/4k/16k, **5 types** max (8 000 mB par octet). Chaque type coûte octets/128 ; 8 objets par octet. Les objets avec contenu (shulker plein, bundle plein, cellule pleine) sont refusés (protection NBT).
- **Priorité** (outil réseau en sneak sur un lecteur ou un bus, 0–9) : le réseau remplit d'abord les plus hautes priorités, et toujours d'abord là où l'objet est déjà rangé.
- **Établi de cellules** : partition (18 filtres fantômes, bouton « From cell »), carte **égalité** (même place pour chaque type), carte **trop-plein** (détruit l'excédent des objets de la partition ou déjà présents quand la cellule est pleine). Les cartes sont prises dans l'inventaire et rendues quand on les retire.
- **Terminal** : recherche par nom, `@mod`, `#tag` ; tri A-Z / quantité / mod ; clic gauche = une pile, droit = moitié, shift = vers l'inventaire ; « Store inventory » vide l'inventaire (pas la barre rapide) dans le réseau ; seaux pleins → cellules fluides, clic sur un fluide avec un seau vide → seau plein.
  - **Table de craft intégrée (2026-12-17)** : grille 3×3 à droite. On y met des objets du réseau, on prend le résultat ; chaque ingrédient utilisé est **rechargé depuis le réseau**, restes (seaux…) rangés dans le réseau. **Shift-clic** sur le résultat = une pile d'un coup. **Alt+clic** sur un objet = sa recette posée dans la grille avec les ingrédients du réseau ; la recherche montre aussi (coin bleu) ce qu'une recette d'établi sait faire, clic = recette dans la grille. **Clear** remet la grille dans le réseau (fait aussi à la fermeture).
  - Messages (grille, autocraft) affichés dans le terminal, plus dans le chat ; hors terminal → barre d'action.
- **Bus** (toutes les 10 ticks, 16 objets par opération) : import (inventaire → réseau), export (filtre → inventaire), stockage (l'inventaire devient un stockage du réseau). Filtre 9 cases en liste blanche ou noire. Les côtés des machines (WorldlyContainer) sont respectés.
- **IO port** : vide une cellule dans le réseau ou la remplit depuis le réseau (bouton Mode), puis la pousse en sortie.
- **Sans fil** : point d'accès (portée 32 blocs + 16 par carte de portée, 4 max ; clic droit avec la carte, sneak main vide pour les reprendre). Terminal sans fil : clic droit sur le point d'accès pour le lier, puis clic droit dans les airs.
- **Outil réseau** : clic droit = diagnostic (état, blocs, FE/t, énergie, octets, types).
- Arbre : nœuds bonus du système Radium (sous la RAM) ; les blocs de stockage sont **verrouillés** tant que leur nœud n'est pas débloqué (normal, `/uranium unlockall` pour tester).
- **Énergie** : le panneau solaire ne se branche que **par-dessous** (drapeau `cablesFCopperDown` seulement) : poser un câble FE sous lui, puis le câble jusqu'au contrôleur.
<<<<<<< HEAD
- Recettes : voir les fichiers `data/radiocraft/recipe/storage_*.json` (processeur, RAM, DRAM, carte mère, unité centrale, acier, plomb, thorium). À ajuster librement.
=======
- **Autocraft (2026-12-17)** : recettes d'**établi** seulement (pas de four ni de machines du mod).
  - **Motif vierge** (×2 : redstone aux coins, feuilles de plastique, quartz au centre) → **encodeur de motifs** : grille fantôme 3×3 (clic avec un objet = fantôme, clic vide = efface), aperçu du résultat, **Encode** écrit la recette sur un motif vierge (case du haut) dans la case du bas, **Clear** vide la grille, **Load** recopie la grille d'un motif encodé posé en haut (pour le modifier). Infobulle du motif : résultat et ingrédients.
  - **Assembleur** (bloc du réseau, 9 motifs) : les objets de ses motifs deviennent « craftables » dans le terminal (coin orange). **Ctrl+clic** ou **clic molette** = lancer ; clic simple suffit si le réseau n'en a aucun (affiché « Craft »). Quantité dans le champ **Craft** du terminal (1–4096). Sous-crafts automatiques (un motif planches sert aux bâtons…), profondeur 16, 4096 étapes max, 8 tâches à la fois ; s'il manque quelque chose, le terminal (ou la barre d'action) dit quoi et combien.
  - Vitesse : 1 étape par assembleur toutes les 10 ticks (8 max). Énergie : 20 FE par étape + 2 FE/t par assembleur. Les ingrédients sont pris dans le réseau au moment de l'étape ; résultat et restes (seaux vides…) rangés dans le réseau, ou posés sur le contrôleur s'il est plein. La tâche s'arrête avec un message si un ingrédient a disparu ou si on retire tous les assembleurs.
  - Test sans GUI : `/uranium autocraft <x y z d'un bloc du réseau> <quantité>` avec l'objet voulu en main (opérateurs).
- Recettes : voir les fichiers `data/uranium/recipe/storage_*.json` (processeur, RAM, DRAM, carte mère, unité centrale, acier, plomb, thorium). À ajuster librement.
>>>>>>> 8598819ab248eabec3b9466bfcfee544fbcabebb

## Polonium (ticket Root UM-7) — fait le 2026-12-13
Consigne de lolmoag : entre le radium et le plutonium, sert à faire armure, outils, etc., **en respectant la vraie chaîne de fabrication**. Le Po-210 réel se fait en irradiant du bismuth 209 dans un réacteur ; c'est la chaîne suivie.
- **Monde** : `Bismuthiniteore` (pierre, Y −48 à 40, 6 filons de 7) et `BismuthiniteoreDeepslate` lâchent `Rawbismuth` (pioche en fer). Four → `Bismuthingot`.
- **Cible** : 4 lingots de bismuth + 5 acier (acier aux coins et au centre) → 2 `Bismuthtarget`.
- **Canal d'irradiation** (pas de FE) : poser **contre le réacteur** (un des 6 côtés). Il travaille seulement si le réacteur brûle (`burn > 0`), barres pas complètement enfoncées (`rcDepth < 15`) et pas de SCRAM ; ~60 s par cible (tickRate 12) ; si le réacteur s'arrête, la progression attend.
- **Dissolveur** (FE, 20 000 max) : cible irradiée + acide nitrique → nitrate bismuth-polonium (~10 s, 40 FE par pas ≈ 4 000 FE).
- **Cellule de dépôt** (FE) : nitrate + lingot de cuivre → cuivre plaqué de polonium (~15 s, ≈ 3 000 FE). Dans la réalité le polonium se dépose tout seul sur l'argent ou le cuivre.
- **Four de sublimation sous vide** (FE) : cuivre plaqué → **lingot de polonium** + lingot de cuivre rendu (~10 s, 120 FE par pas ≈ 12 000 FE : batterie conseillée).
- **Équipement** : bloc de polonium (luminosité 4), armure 3/8/6/3 (durabilité 35, robustesse 2,5, recul 0,05 — entre diamant et netherite), 5 outils niveau netherite. Pas d'effet radioactif pour l'instant.
- Machines branchées aux câbles FE comme l'Encapsulating unit (`Crusherblockadded` à la pose). Les durées se règlent par le **tickRate** du bloc (propriété 0–100, +1 à chaque appel).
- Visuels **provisoires** (recolorations violettes des machines et objets thorium) : à refaire par lolmoag si besoin, les noms de modèles et textures sont dans [[Machines]].
- Arbre : 17 nœuds obligatoires + 5 outils bonus ; finir le Polonium ouvre le Plutonium. Voir [[Arbre technologique]].
- Testé en jeu le 2026-12-13 (les 4 machines produisent, vérifié avec `/data get block`).

## Plastique et radiation (ticket Root UM-8) — fait le 2026-12-14
Choix de Frivolus : plastique tiré du **pétrole**, utilisé pour la **combinaison anti-radiation**, plus ce qui est utile et réaliste. Le Minecraft vanilla n'a pas de pétrole : on part des **sables bitumineux** (procédé réel de l'Athabasca).
- **Monde** : `Oilsand` remplace du sable de Y 45 à 100 (5 filons de 14 par chunk, plages et déserts), tombe comme du sable, pelle.
- **Chaîne** (tout en FE, 20 000 FE de stockage par machine) : sable bitumineux → **extracteur à eau chaude** (bitume + sable rendu, ~10 s, ≈ 2 000 FE) → **colonne de distillation** (naphta + résidu lourd, ~15 s, ≈ 4 000 FE) → **vapocraqueur** (naphta + fiole d'eau, ~10 s, ≈ 8 000 FE) → bonbonne d'éthylène → **réacteur de polymérisation** (+ catalyseur Ziegler-Natta, ~15 s, ≈ 3 000 FE) → 4 granulés de polyéthylène → **four** → feuille de plastique.
- **Utilisations** : combinaison anti-radiation (4 pièces, protection 1/3/2/1, durabilité 15, réparable avec des feuilles), compteur Geiger, bloc de plastique (déco), **asphalte** avec le résidu lourd (vitesse ×1,3).
- **Radiation** (`UraniumRadiation.java`, élément Code personnalisé verrouillé) :
  - débit par seconde = Σ poids × √(nombre) sur l'inventaire ; poids (rad/s) : uranium brut 0,02 ; concassé, pitchblende, poudre 0,03 ; yellowcake, appauvri, hexafluorure 0,05 ; concentré de pitchblende, capsules 0,1 ; pastille 0,2 ; enrichi, concentrés radiférents, radium brut 0,3 ; nitrate et lingot de polonium, cuivre plaqué 0,5–0,8 ; cristal radiférent 0,8 ; barre neuve, cible irradiée 1 ; MOX, barre refroidie, nitrate de Pu 1,5 ; PuO₂ 2 ; déchets, cœur de Pu 3 ; barre usagée 4 ; bloc de polonium 4,5 ;
  - + 2 si un réacteur brûle à moins de 4 blocs (± 3 en hauteur), + 1,5 dans la dimension Radioactive Wasteland ;
  - combinaison : −25 % par pièce ; dose 0–1000, −2/s sans exposition, remise à 0 à la mort ; effets faim 100, faiblesse 250, nausée 450, poison 650, wither 850 (jamais en créatif ni spectateur) ;
  - compteur Geiger en main (principale ou secondaire) : barre d'action « ☢ x rad/s | dose y/1000 | suit z % » + clics ; clic droit : rapport (débit autour, débit reçu, état).
  - Pour équilibrer : modifier `SOURCES` et les seuils en haut du fichier, rien d'autre.
- Visuels provisoires (recolorations) ; arbre : 17 nœuds obligatoires (dont la combinaison et le Geiger) + asphalte et bloc en bonus, voir [[Arbre technologique]].
- Testé en jeu le 2026-12-14 (machines, Geiger, combinaison).

## Boss — fait le 2026-12-22
Vaelkor (fin du système Uranium) et Lien Thorium-Uranium (bonus Thorium) : moteur `UraniumBosses`, tout est dans [[Monde et créatures]] § Boss. À faire par l'équipe : test en multijoueur et équilibrage.

## Voir aussi
[[Arbre technologique]] · [[Réacteur]] · [[Énergie]] · [[Fluides et tuyaux]] · [[Machines]] · [[Monde et créatures]] · [[Inventaire des éléments]]
