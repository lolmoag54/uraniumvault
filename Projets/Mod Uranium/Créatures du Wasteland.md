---
tags: [projet, mod-uranium, contenu, mobs]
---

# Créatures du Wasteland

Retour : [[Monde et créatures]] · [[Fiche rapide]]

**40 mobs** pour la dimension Radioactive Wasteland (demandes de Paul du 2026-12-23 : « plusieurs mobs radioactifs, une dizaine tous différents », puis « ajoute une trentaine de plus »). Idées, valeurs et butins choisis par Claude, à équilibrer.

**État (2026-12-24)** : installés, **BUILD SUCCESSFUL**. Vus en jeu : les 40 modèles, immobiles, sans erreur, et les apparitions naturelles dans la Red Forest. Attaques, pouvoirs et butins testés seulement sur un serveur d'essai avec un joueur simulé. Pas testé : combats dans le vrai jeu, équilibrage en survie, vrai multijoueur. Pas synchronisé avec l'équipe. Sauvegardes : `_archives/workspace/uranium.mcreator.bak_mobs_wasteland`, `_archives/_backup_mobs_wasteland_2026-12-23/`.

## Comment c'est fait
- Un vrai élément MCreator par mob (`~/mob/wasteland/<mob>`) : modèle, 2 textures (dont `_glow`), animations, PV, vitesse, sons, IA de base, apparition. La donnée `attack` choisit l'animation ; une petite procédure par attaque (`attack == N`).
- Les pouvoirs sont dans deux codes verrouillés : `UraniumWasteland` (fonctionnement commun et les 10 premiers) et `UraniumWastelandMore` (les 30 autres). Dégâts : constantes en haut de chaque classe.
- **Le coup instantané de l'IA MCreator est intercepté** : il lance l'animation, et ne touche que si la cible est restée à portée. Ne pas retirer « attack on collide » de l'IA.
- **Changer la fréquence** : poids et taille de groupe dans l'élément MCreator. Jour, nuit, grottes : méthode `spawns` des deux codes (`DAY = 3` : un monstre sur trois essais apparaît aussi de jour).
- Chaque nouveau biome a sa propre liste de créatures (élément « Biome »), voir [[Biomes et structures du Wasteland]]. Les 40 peuvent apparaître dans le Sulfuric Wasteland. Dans « lush caves », le code met les mêmes mobs **à la place des zombies, creepers et squelettes** (événement `PotentialSpawns`).
- Butins : `data/uranium/loot_table/entities/<mob>.json`, hors MCreator (le champ « drop » reste vide).
- Projets Blockbench : `_archives/blockbench_wasteland.zip` dans le workspace.
- Tester : `/summon uranium:<id>` en survie (ils ignorent le mode créatif).
- Tous sont dans l'almanach de l'arbre (touche M).

## Liste
| Mob | id | Genre | PV | Dégâts | Ce qu'il fait | Butin |
|---|---|---|---|---|---|---|
| **Isotope Hound** | `isotope_hound` | hostile | 24 | 5 | Chasse en meute ; hurle pour appeler, bondit (il s'accroupit avant) | bone ×0–2 ; rawuranium (40 %) |
| **Waste Roach** | `waste_roach` | hostile | 9 | 3 | 60 % de chances de courir 5 s sans tête au lieu de mourir | cruched_rawuranium (20 %) |
| **Drum Crab** | `drum_crab` | hostile | 36 | 7 | Se fait passer pour un vieux baril ; rentre dedans quand il a mal | iron_nugget ×3–7 ; lingotdeplomb (50 %) ; fissionwaste (35 %) |
| **Lost Liquidator** | `lost_liquidator` | hostile | 28 | 6 | Compteur Geiger qui clique plus vite en approchant ; crache du gaz, sa bouteille fuit à sa mort | pepitedeplomb ×1–4 ; geigercounter (4 %) ; hazmat_suit_helmet/hazmat_suit_chestplate/hazmat_suit_leggings/hazmat_suit_boots (8 %) |
| **Twin Vulture** | `twin_vulture` | hostile | 18 | 5 | Tourne au-dessus, puis plonge | feather ×1–3 ; phantom_membrane (20 %) |
| **Elephant's Foot** | `elephant_foot` | hostile | 80 | 10 | Corium vivant : irradie de près, traînée brûlante, lave en cloche ; faible dans l'eau | fissionwaste ×1–2 ; depleteduranium ×1–3 (60 %) ; magma_cream ×1–2 (40 %) |
| **Cherenkov Jelly** | `cherenkov_jelly` | ambiance | 14 | — | Paisible ; pique au contact, éclair aveuglant si on la frappe | prismarine_crystals ×1–3 ; glow_ink_sac (40 %) |
| **Radshroom** | `radshroom` | animal | 16 | 1 | Ami : absorbe la radiation autour de lui ; lui donner un objet radioactif soigne la dose et il suit 2 min | red_mushroom/brown_mushroom ×1–2 |
| **Rod Scorpion** | `rod_scorpion` | hostile | 70 | 7 | Pinces, dard empoisonné de près, 3 aiguilles de loin | uraniumpellet ×1–3 ; fuelrod (50 %) |
| **Unstable Nucleus** | `unstable_nucleus` | hostile | 22 | 4 | Se divise en explosant et déclenche les autres noyaux ; le tuer avant évite l'explosion | enricheduranium (60 %) ; uraniumpellet ×1–2 (50 %) |
| **Cesium Toad** | `cesium_toad` | hostile | 20 | 4 | Langue qui attire, bond ; **explose dans l'eau** (un seau suffit) | slime_ball ×1–2 ; fissionwaste (15 %) |
| **Radon Wraith** | `radon_wraith` | hostile | 24 | 6 | Traverse les murs, étouffe ; se dissipe au grand jour ; flèches ×0,2 | amethyst_shard ×1–2 (70 %) ; ghast_tear (10 %) |
| **Bone Seeker** | `bone_seeker` | hostile | 24 | 5 | Squelette au strontium 90, lance ses côtes (faiblesse) | bone ×1–3 ; bone_meal ×1–2 (50 %) |
| **Tritium Firefly** | `tritium_firefly` | ambiance | 3 | — | Paisible ; fiole vide = 2 min de vision nocturne | glowstone_dust |
| **Sunflower Sentinel** | `sunflower_sentinel` | hostile | 22 | 4 | Immobile ; tire le jour, dort la nuit | sunflower ; cruched_rawuranium (40 %) |
| **Red Pine** | `red_pine` | hostile | 70 | 11 | Arbre de la forêt rouge ; ses racines retiennent (cercle orange) ; craint le feu | spruce_log ×2–5 ; resin_clump ×1–3 (60 %) |
| **Coolant Eel** | `coolant_eel` | aquatique | 18 | 5 | Dans l'eau ; décharge sur tout ce qui nage à 5 blocs | prismarine_shard ×1–2 ; copper_ingot (40 %) |
| **Wormwood Boar** | `wormwood_boar` | neutre | 28 | 5 | Neutre ; charge si on reste trop près ou si on le frappe ; s'assomme contre un mur | porkchop ×1–3 ; leather (50 %) |
| **Ashmane** | `ashmane` | animal | 36 | 3 | Cheval rapide, clic droit pour monter ; le cavalier perd 4 de dose par seconde | leather ×1–2 ; radiferouscrystal (15 %) |
| **Control Spider** | `control_spider` | hostile | 34 | 6 | Tire des barres de contrôle qui ralentissent | string ×1–3 ; pepitedeplomb ×1–2 ; spider_eye (30 %) |
| **Slag Mole** | `slag_mole` | hostile | 26 | 6 | Plonge sous terre et ressort sous les pieds (cercle) | raw_iron ×1–2 ; raw_copper ×1–3 (60 %) ; rawthorium (30 %) |
| **Trench Worm** | `trench_worm` | hostile | 44 | 8 | Caché dans le sol, jaillit à côté du joueur, crache de l'acide | rawuranium ×1–3 ; clay_ball ×1–3 |
| **Ash Bear** | `ash_bear` | hostile | 60 | 7 | Deux coups de patte ; rugissement qui ralentit et l'accélère | beef ×1–3 ; leather ×1–2 |
| **Lamp Moth** | `lamp_moth` | ambiance | 8 | — | Attiré par une torche dans le noir ; poussière qui donne la nausée | string ; blaze_powder (40 %) |
| **Sump Rat** | `sump_rat` | hostile | 10 | 2 | Vole jusqu'à 16 objets d'une pile du sac (jamais la barre rapide), les rend en mourant | rotten_flesh (60 %) |
| **Cable Centipede** | `cable_centipede` | hostile | 30 | 5 | Arc électrique qui saute d'un joueur à l'autre | copper_ingot ×1–3 ; copper_coil (20 %) |
| **Survey Drone** | `survey_drone` | hostile | 16 | 1 | Scanne 2,5 s (se cacher coupe le rayon), puis appelle tous les monstres à 32 blocs | redstone ×1–3 ; circuit_board (20 %) ; electric_motor (15 %) |
| **Roof Rover** | `roof_rover` | hostile | 55 | 7 | Pousse avec sa lame, fonce, puis surchauffe 4 s (dégâts ×2) | iron_ingot ×1–3 ; steel ×1–2 (50 %) ; electric_motor (25 %) |
| **Lead Golem** | `lead_golem` | animal | 90 | 11 | Défend les joueurs et baisse la dose à 6 blocs ; lingot de plomb = soin et suit 5 min | lingotdeplomb ×2–4 |
| **Glass Snail** | `glass_snail` | animal | 14 | 1 | Paisible ; renvoie les projectiles | glass ×1–2 ; slime_ball (50 %) |
| **Sarcophagus Tortoise** | `sarcophagus_tortoise` | animal | 120 | 10 | Paisible ; on peut monter sur son dos ; écrase si on la frappe | reinforcedconcrete ×2–4 ; turtle_scute (40 %) |
| **Plasma Mosquito** | `plasma_mosquito` | hostile | 9 | 2 | S'accroche et boit ; un coup le décroche | redstone (60 %) |
| **Spore Puffer** | `spore_puffer` | hostile | 12 | 5 | Gonfle et éclate en nuage empoisonné | gunpowder ×1–2 ; yellowcake (25 %) |
| **Tripod Hen** | `tripod_hen` | animal | 8 | 1 | Pond de l'uranium brut (4 à 7 min) ; graines de blé pour accélérer | chicken ; feather ×1–2 (70 %) |
| **Iodine Goat** | `iodine_goat` | neutre | 20 | 4 | Neutre ; un seau donne du lait et enlève 150 de dose (recharge 2 min) | mutton ×1–2 ; amethyst_shard (30 %) |
| **Yellowcake Slime** | `yellowcake_slime` | hostile | 24 | 6 | Saute pour écraser, se divise en trois | yellowcake ×1–2 (70 %) ; slime_ball |
| **Scalpel Mantis** | `scalpel_mantis` | hostile | 26 | 5 | Deux coupes, ou traverse le joueur (ligne verte) | iron_nugget ×2–5 ; steel (40 %) |
| **Shard Roller** | `shard_roller` | hostile | 14 | 5 | Roule, rebondit, éclate en aiguilles | rawuranium (60 %) ; amethyst_shard (40 %) |
| **Haunted Glovebox** | `haunted_glovebox` | hostile | 30 | 4 | Gifle, ou attrape et secoue ; la frapper fait lâcher | plasticsheet ×1–2 (60 %) ; glass_pane ×1–3 |
| **Tower Strider** | `tower_strider` | hostile | 160 | 14 | La plus grosse, rare ; écrase et lâche de la vapeur à 6 blocs | reinforcedconcrete ×3–6 ; uraniumpellet ×2–4 ; fuelrod |
