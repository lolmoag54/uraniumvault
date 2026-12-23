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
Inspiré d'Applied Energistics 2, **sans** autocraft, spatial, météorites ni recettes d'AE2. Depuis le 2026-12-10 : blocs, câble (14 formes) et objets = **éléments MCreator** (dossier `computing/stockage`, onglet `Uraniumstorage`), logique = élément **Code personnalisé `UraniumStorage`** (verrouillé) branché par événements (clic droit, mise à jour des voisins, tick du niveau) ; données en plus de l'inventaire (priorité, filtres, mode) dans un *attachment* `radiocraft:storage_part`. Ce qu'on peut modifier dans MCreator et ce qu'il ne faut pas toucher : [[Guide modèles et textures]] § « Stockage (UM-5) ».
- **Réseau** : tous les blocs de stockage qui se touchent (câble de stockage, lecteur, terminal, bus, établi, IO port, point d'accès). Le graphe est mis en cache et recalculé seulement quand un de ces blocs est posé/cassé ou qu'un chunk change. Un bus ne se branche que par son dos.
- **Contrôleur** : obligatoire, reçoit des FE par les câbles en cuivre du mod (tampon 200 000 FE). Coût : 2 FE/t + 2 par lecteur + 1 par bus, terminal, établi, IO port, point d'accès. Sans énergie : réseau hors ligne (texture éteinte, terminal « Offline »). Un seul contrôleur compte (le premier).
- **Cellules** (dans le lecteur, 10 par lecteur) : objets 1k/4k/16k/64k octets, **63 types** max ; fluides 1k/4k/16k, **5 types** max (8 000 mB par octet). Chaque type coûte octets/128 ; 8 objets par octet. Les objets avec contenu (shulker plein, bundle plein, cellule pleine) sont refusés (protection NBT).
- **Priorité** (outil réseau en sneak sur un lecteur ou un bus, 0–9) : le réseau remplit d'abord les plus hautes priorités, et toujours d'abord là où l'objet est déjà rangé.
- **Établi de cellules** : partition (18 filtres fantômes, bouton « From cell »), carte **égalité** (même place pour chaque type), carte **trop-plein** (détruit l'excédent des objets de la partition ou déjà présents quand la cellule est pleine). Les cartes sont prises dans l'inventaire et rendues quand on les retire.
- **Terminal** : recherche par nom, `@mod`, `#tag` ; tri A-Z / quantité / mod ; clic gauche = une pile, droit = moitié, shift = vers l'inventaire ; « Dump » vide l'inventaire (pas la barre rapide) dans le réseau ; seaux pleins → cellules fluides, clic sur un fluide avec un seau vide → seau plein.
- **Bus** (toutes les 10 ticks, 16 objets par opération) : import (inventaire → réseau), export (filtre → inventaire), stockage (l'inventaire devient un stockage du réseau). Filtre 9 cases en liste blanche ou noire. Les côtés des machines (WorldlyContainer) sont respectés.
- **IO port** : vide une cellule dans le réseau ou la remplit depuis le réseau (bouton Mode), puis la pousse en sortie.
- **Sans fil** : point d'accès (portée 32 blocs + 16 par carte de portée, 4 max ; clic droit avec la carte, sneak main vide pour les reprendre). Terminal sans fil : clic droit sur le point d'accès pour le lier, puis clic droit dans les airs.
- **Outil réseau** : clic droit = diagnostic (état, blocs, FE/t, énergie, octets, types).
- Arbre : nœuds bonus du système Radium (sous la RAM) ; les blocs de stockage sont **verrouillés** tant que leur nœud n'est pas débloqué (normal, `/uranium unlockall` pour tester).
- **Énergie** : le panneau solaire ne se branche que **par-dessous** (drapeau `cablesFCopperDown` seulement) : poser un câble FE sous lui, puis le câble jusqu'au contrôleur.
- Recettes : voir les fichiers `data/radiocraft/recipe/storage_*.json` (processeur, RAM, DRAM, carte mère, unité centrale, acier, plomb, thorium). À ajuster librement.

## Voir aussi
[[Arbre technologique]] · [[Réacteur]] · [[Énergie]] · [[Fluides et tuyaux]] · [[Machines]] · [[Monde et créatures]] · [[Inventaire des éléments]]
