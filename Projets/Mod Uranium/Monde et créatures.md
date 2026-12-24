---
tags: [projet, mod-uranium, contenu]
---

# Monde et créatures

Retour : [[Mod Uranium]]

## Dimension : Radioactive Wasteland
- Élément `Radioactivewasteland` : allumeur de portail (nœud « Wasteland portal igniter » de l'arbre, système Radium).
- Fichiers de données : `dimension/radioactivewasteland.json`, `dimension_type/radioactivewasteland.json`, `timeline/radioactivewasteland_effects.json`.
- Code : `world/teleporter` (téléportation entre dimensions), `world/inventory` (menus).
- **11 biomes et 15 structures** depuis le 2026-12-24 : [[Biomes et structures du Wasteland]]. **40 créatures** : [[Créatures du Wasteland]].

## Dimension : Ground Zero (2026-12-22)
- Éléments `GroundZero` (dimension) et `AshenPlain` (biome). Pas de portail : on y va avec l'assemblage critique, voir § Boss final.
- Plaine de cendres sous une éclipse : failles violettes, arbres morts, pylônes tordus, tours de refroidissement en ruine, arène de Rufus au centre. Aucun mob n'y apparaît.
- Le relief est dessiné par le code (`UraniumGroundZero.Terrain`) et 3 fichiers JSON hors MCreator (`ground_zero_terrain`), le ciel par `UraniumGroundZero.Client.sky`. Dans l'élément, les blocs de remplissage et de fluide sont **de l'air exprès** : ne pas les changer.
- **Un monde déjà visité garde l'ancien relief** : pour voir un changement, prendre un monde neuf.

## Dimension : The Empyrean (2026-12-23)
- Éléments `Empyrean` (dimension) et `EmpyreanVoid` (biome). Pas de portail : on y va avec l'auréole de Trinity, voir § Boss optionnel.
- Quatre lieux **empilés** autour de (0, 0) : cathédrale (y 0), nef des nuages (y 110), cadran (y 200), désert (y 285). Chaque ciel cache les autres lieux. Le vide du jugement est au-dessus du plafond du monde (y 560).
- Les blocs viennent de `assets/uranium/rig/empyrean.vox` (posés par `UraniumEmpyrean.Terrain`) et de 3 fichiers JSON hors MCreator (`empyrean_terrain`). Ciels : `textures/environment/empyrean_1` à `empyrean_5`. Remplissage et fluide sont **de l'air exprès**.
- **Les arènes se remettent à neuf toutes seules** quand `empyrean.vox` change, même dans un monde déjà visité (`UraniumEmpyrean.check` ; numéro de version dans `uranium_empyrean.txt`, à la racine du monde). On ne peut ni casser ni poser de blocs, sauf en créatif.

## Biome : Sulfuric Wasteland
- `worldgen/biome/sulfuricwasteland.json` + arbre `sulfuricwasteland_tree` (configured et placed feature).
- Élément `Sulfuricwasteland`.

## Créatures
Les 40 mobs de la dimension ont leur propre note : [[Créatures du Wasteland]]. Ici, les mobs plus anciens et les boss.

| Mob | Éléments | Remarques |
|---|---|---|
| Poisson-chat muté (`Poissonchatte`) | `Poissonchatte`, `PoissonchatteOnEntityTickUpdate`, `PoissonchattePlaybackCondition` (+ `_swim`) | Mob aquatique ; animations GeckoLib ; apparition via `poissonchatte_biome_modifier.json` ; œuf `poissonchatte_spawn_egg` |
| Cerf cristallin (`Crystalstag`) | `Crystalstag`, `CrystalstagConditionDeLecture_run` | Modded Entity (plus GeckoLib) ; 4 blocs de haut, 50 PV, armure 6, vitesse 0,4, attaque 3, knockback 6, résistance au knockback 3 ; montable au clic droit ; attiré par `Rawradiumore` ; apparition dans le Sulfuric Wasteland (ambient, 2–4) ; œuf `crystalstag_spawn_egg` ; immunisé feu, cactus, foudre, enclume, wither, souffle de dragon et potions |
| Boss **Vaelkor, the Meltdown Knight** (`Vaelkor`) | `Vaelkor`, 16 procédures `Vaelkor*`, `MeltdownSigil`, `VaelkorGreatsword`, code `UraniumBosses` | Boss de fin du système Uranium (2026-12-22) ; détail dans § Boss |
| Boss **Donar, the Thorium Thunderer** (`Thoriumboss`) | `Thoriumboss` (nom d'élément gardé), `FusionBeacon`, `DonarHammer`, code `UraniumDonar` | Boss bonus du Thorium ; remplace le « Lien Thorium-Uranium » depuis le 2026-12-23. Les anciennes procédures `Thoriumboss*` sont gardées mais ne servent plus ; détail dans § Boss |
| Boss **Vesper, the Silent Dose** (`Vesper`) | `Vesper`, `MaskedInvitation`, `VesperNeedle`, `AntidoteCharm`, code `UraniumVesper` | Boss bonus du Polonium, entre Orlogar et Rufus (2026-12-23) ; détail dans § Boss |
| Boss **Orlogar, the Radium Clockmaker** (`Orlogar`) | `Orlogar`, 16 procédures `Orlogar*`, `WindingKey`, `MinuteHand`, `StoppedWatch`, code `UraniumOrlogar` | Boss de fin du système Radium (2026-12-23), à la place du cerf cristallin ; détail dans § Boss |
| Boss optionnel **Uriel, the First Light** (`Uriel`) | `Uriel`, `Trinitite`, `HaloOfTrinity`, `FiatLux`, `WingsOfUriel`, code `UraniumUriel`, `UraniumEmpyrean`, `UraniumCinema`, `UraniumRig`, `UraniumRigClient` | Dans l'Empyrean, après Rufus (2026-12-24) ; détail dans § Boss optionnel |
| Boss final **Rufus, the Demon Core** (`DemonCore`) | `DemonCore`, 38 procédures `DemonCore*`, `CriticalAssembly`, `SlotinScrewdriver`, `SleepingCore`, code `UraniumRufus` et `UraniumGroundZero` | Dans Ground Zero, après le Plutonium (2026-12-22) ; détail dans § Boss final |

### Boss refaits (2026-12-24, demande de Paul)
Vaelkor, Donar, Orlogar, Vesper et Rufus ont un nouveau modèle lisse (comme Uriel), une phase de plus et 3 attaques de plus. **Ce qui suit complète les tableaux plus bas**, qui restent valables pour les anciennes attaques.
- **Phases** : Vaelkor, Donar, Orlogar et Vesper passent à 66 % puis 33 % de vie (avant : 50 %). Rufus a une 4ᵉ forme à 18 %.
- **Numéros** (`Dataattack`) : 14 dès la phase 1, 15 dès la phase 2, 16 en phase 3, 17 = passage en phase 3. Rufus : 24 dès la phase 2, 25 dès la phase 3, 26 en phase 4, 23 = passage en phase 4.

| Boss | 14 (Rufus 24) | 15 (Rufus 25) | 16 (Rufus 26) |
|---|---|---|---|
| Vaelkor | cage de barres de contrôle, puis elles tombent dedans | épée plantée : trois étoiles de failles décalées | trois plongeons de comète, éruptions à chaque impact |
| Donar | marteau en spirale, relié à lui par des arcs | serpent de foudre : il tourne mal, le semer dans les virages | trois anneaux bleus : être dans l'un d'eux quand le marteau tombe |
| Orlogar | aiguilles figées autour du joueur, puis elles partent une à une | l'impact d'abord, le rocher ensuite, à l'endroit marqué | il devient l'horloge : sauter les deux aiguilles, éviter les heures |
| Vesper | couteaux semés en spirale | bal masqué : cinq passages en éventail | pluie de poison : suivre les deux lumières vertes |
| Rufus | deux moitiés se referment : rester dans la fente, puis changer | cinq ondes de plus en plus rapides | trois électrons en orbite : passer entre les tours |

- **Code** : `UraniumFury` (attaques, `DMG_*`, `CD_*`), `UraniumStage` (décor et ciel des salles), `UraniumForge` + `UraniumForgeClient` (modèles, animations dans `assets/uranium/rig`). L'ancien modèle MCreator n'est plus dessiné.
- **Nuit** : `UraniumNight` fige l'heure à 19000 dans `boss_arena`, `ground_zero` et `empyrean` (horloge `uranium:boss_night`). La pluie n'est pas dessinée dans ces dimensions.
- **Disques** : le boss en lâche un par joueur présent quand il meurt (`UraniumDiscs`, dossier `~/mob/disques`). 6 disques : Vaelkor, Donar, Orlogar, Vesper, Rufus, Uriel.
- **Balles contre les boss** : ×0,6 de dégâts et presque pas d'effet sur la posture.
- **Musiques** : compositions originales ; instruments VSCO 2 CE (domaine public), FluidR3, et chœur Sonatina Symphonic Orchestra (*CC Sampling Plus 1.0* : à créditer sur la page du mod).

### Boss (2026-12-22, demande de Paul : « des attaques stylées, un peu comme un boss d'Elden Ring »)
**Principe** : les deux boss sont de vrais éléments MCreator (modèle, texture, PV, vitesse, animations, calques lumineux modifiables dans MCreator). Leur combat est dans un seul code personnalisé verrouillé, `UraniumBosses` (`~/mob`, `UraniumBosses.java`). L'IA de l'élément est donc **vide exprès** : ne pas y ajouter de tâches.
- Données d'entité synchronisées : `attack` (numéro de l'attaque en cours), `phase` (0 pas encore réveillé, 1, 2), `poise` (posture 0–100). Chaque animation a sa procédure de condition `attack == N`.
- Tester une attaque en jeu : `/data merge entity @e[type=uranium:vaelkor,limit=1] {Dataattack:5}` (numéros ci-dessous).
- **Invocation** : clic droit avec l'objet, n'importe où sauf dans une salle de boss ou Ground Zero, pas en paisible. Il emmène le groupe dans une salle générée, voir § Salles de boss. L'objet est rendu au point de départ si tout le groupe meurt.
- **Posture** (barre dorée sous la vie) : chaque coup la remplit, elle redescend après 4 s sans coup. Pleine : le boss est étourdi et prend ×1,6.
- **Dégâts reçus** : au-delà de 8 par coup, le surplus est divisé par 8 (sinon l'épée en uranium le tuait en quelques secondes). Feu, chute, noyade et environnement ignorés.
- **Plusieurs joueurs** : +50 % de PV par joueur en plus (dans 48 blocs, à l'invocation), une épée par joueur, et tous les joueurs proches ont le nœud de l'arbre.
- Les coups irradient un peu (la combinaison protège). **Aucun bloc n'est cassé** : rochers et pics sont des décors temporaires.
- Les grosses attaques sont annoncées au sol (cercle ou ligne qui se remplit : plein = impact). Les anneaux au ras du sol se **sautent**.
- **Barre de vie en haut** (2026-12-22), à la place exacte de la barre de l'Ender Dragon ou du Wither (événement `BossEventProgress`), dessinée comme une barre de combustible : **verte** en phase 1, puis **orange** (Vaelkor) ou **bleue** (Lien Thorium) en phase 2, **dorée** quand le boss est étourdi. Les dégâts récents restent en clair, avec leur total à droite ; posture juste dessous. Texture `textures/screens/uranium_boss_bar.png` (256×64, une bande par couleur), code `onVanillaBar` / `bar` dans `UraniumBosses`. Titres, tremblements et flashs suivent l'option vanilla « effets d'écran ».
- **Musiques** (2026-12-22) : une par boss et par phase, code `Theme` / `wanted` / `music` dans `UraniumBosses.Client`. Le boss vivant le plus proche (64 blocs) choisit le morceau ; la musique d'ambiance se tait. Vaelkor : silence pendant l'implosion, puis la phase 2 part pile sur l'explosion. Mort ou éloignement : fondu de 3,5 s. Volume : curseur **Musique** du jeu.
  - Vaelkor : ré mineur, chœur, cors et cordes (96 puis 144 bpm). Reactodon : do mineur, enclumes, synthé, guitares et orgue (108 puis 160 bpm).
  - **Remplacer un morceau** : garder le même nom de son et changer le fichier `.ogg` dans Ressources → Sons (Ogg Vorbis, catégorie *music*).
  - Droits : composition originale ; instruments VSCO 2 CE (domaine public), GeneralUser GS et FluidR3 (libres d'utilisation).

**Vaelkor** : 800 PV, 4 blocs de haut, invoqué avec le **sceau de fusion** (`meltdown_sigil`). Phase 2 à 50 % (« MELTDOWN », vert → orange).
| N° | Attaque | Réponse |
|---|---|---|
| 1 | Combo de 3 coups, le dernier au sol (phase 2 : 3 fissures) | esquiver sur le côté |
| 2 | Estoc en dash (aussi pour punir un joueur qui mange) | pas de côté au flash |
| 3 | Grand saut + onde de choc (2 ondes en phase 2) | sortir du cercle, sauter |
| 4 | Vague de corium (1 ligne, 3 en phase 2) | sortir des lignes |
| 5 | Pluie de crayons de combustible (ils explosent en phase 2) | bouger sans arrêt |
| 6 | **Criticality** (phase 2) : aspire puis explose, 46 dégâts à 15 blocs | casser sa posture (×2,6) ou se cacher derrière un mur |
| 7 | Tourbillon (phase 2) | reculer |
| 8 | Griffe de corium + cercles de pics | reculer |
| 9 | Pas rapide · 10 changement de phase · 11 étourdi · 12 entrée · 13 mort | — |

**Donar, the Thorium Thunderer** (2026-12-23, choix de Paul : tout refaire, dieu du tonnerre ; remplace le Lien Thorium-Uranium) : 450 PV, invoqué avec la **balise de fusion** (`fusion_beacon`). Phase 2 à 50 % (vert thorium → bleu orage). Combat dans le code verrouillé `UraniumDonar`. Idée : le thorium porte le nom de Thor ; son marteau est une cuve de réacteur.
| N° | Attaque | Réponse |
|---|---|---|
| 1 | Revers, revers, enclume | esquiver sur le côté |
| 2 | Marteau lancé, il revient | se placer **devant un aimant** : le marteau y reste collé |
| 3 | Saut foudroyant | sortir du cercle |
| 4 | La foudre suit les joueurs | bouger |
| 5 | Paratonnerres reliés par des arcs | lire les lignes |
| 6 | Tourbillon | reculer |
| 7 | **L'orage** : le sol se charge | sauter quand il frappe, casser sa posture (×2,2) ; après, il est à genoux (×1,4) |
| 8 | Claque de tonnerre · 9 il devient éclair · 10 changement de phase · 11 étourdi · 12 entrée · 13 mort | — |

- **Récompense** : marteau de Donar (`donar_hammer`, 11 dégâts, vitesse 1,0 ; clic droit : la foudre tombe où on regarde, recharge 5 s).
- Si `attack_combo`, `attack_leap` ou `attack_spin` change, régénérer la table `Blade` de `UraniumDonar`.
- Vu en jeu en entier (solo). Pas testé : survie, vrai multijoueur.

**Vesper, the Silent Dose** (2026-12-23, choix de Paul : assassin empoisonneur, entre Orlogar et Rufus) : 950 PV, invoquée avec l'**invitation masquée** (`masked_invitation`). Phase 2 à 50 % (violet → rose, elle boit son propre poison). Combat dans le code verrouillé `UraniumVesper`.
- **La dose** : chaque coup et chaque nuage remplit une jauge au-dessus de la barre d'objets. Pleine : 20 dégâts. Marcher dans un **cercle vert** (antidote) la fait redescendre.

| N° | Attaque | Réponse |
|---|---|---|
| 1 | Rafale de coups de lame | reculer |
| 2 | Trois traversées | pas de côté |
| 3 | Éventail de couteaux | passer entre |
| 4 | Fioles et nuages | sortir des nuages |
| 5 | Disparition, puis coup dans le dos | suivre ses yeux et ses fioles qui brillent ; la frapper invisible casse sa posture (×2,4) |
| 6 | Valse | reculer |
| 7 | Doubles (phase 2) | trouver la vraie |
| 8 | **Le dernier bal** (phase 2) : elle traverse la salle | lire les lignes ; après, elle est à bout de souffle (×1,5) |
| 9 | Pas de côté · 10 changement de phase · 11 étourdie · 12 entrée · 13 mort | — |

- **Invitation** : 4 fioles en verre, 2 lingots de polonium, 2 diamants, 1 nitrate de polonium au centre.
- **Récompenses** : aiguille de Vesper (`vesper_needle`, 9 dégâts, vitesse 2,2 ; clic droit : invisible 4 s, le premier coup fait ×2 et empoisonne, recharge 15 s) et charme antidote (`antidote_charm` : dans l'inventaire, ni poison ni wither, et la radiation baisse doucement).
- Vue en jeu **jusqu'à son entrée seulement**. Attaques, phase 2, mort, jauge et objets : pas vus en jeu.
- Tester : `/data merge entity @e[type=uranium:vesper,limit=1] {Dataattack:5}` (ou `type=uranium:thoriumboss` pour Donar).

**Orlogar, the Radium Clockmaker** (2026-12-23, choix de Paul : horloger au radium, obligatoire, 900 PV, 2 phases) : 4,5 blocs de haut, invoqué avec la **clé de remontage** (`winding_key`). Phase 2 à 50 % (« MIDNIGHT », vert radium → violet). Combat dans le code verrouillé `UraniumOrlogar` (`~/mob/orlogar`), moteur commun `UraniumBosses`. Idée : les cadrans de montres ont vraiment été peints au radium pour briller la nuit.
| N° | Attaque | Réponse |
|---|---|---|
| 1 | Tic, tac, coup de masse (onde à sauter en phase 2) | esquiver sur le côté |
| 2 | Estoc en dash (punit aussi un joueur qui mange) | pas de côté |
| 3 | Balancier : 5 battements, une moitié du cadran à la fois | changer de côté à chaque battement |
| 4 | Engrenages boomerang : 3 lancers (3 × 3 en phase 2) ; ils reviennent | sortir des lignes |
| 5 | Les deux aiguilles de lumière tournent autour de lui | sauter |
| 6 | Les douze coups : 12 repères d'heure tombent autour du joueur, puis le centre | sortir du cercle |
| 7 | **Écho** (phase 2) : le chemin des 4 dernières secondes explose à l'envers | ne pas revenir sur ses pas |
| 8 | **Minuit** (phase 2) : 46 dégâts à 21 blocs après 12 coups de cloche | aller dans un **cercle vert**, derrière un mur, ou casser sa posture (×2,4) ; après, il est épuisé (×1,4) |
| 9 | Saut de seconde (téléportation) · 10 changement de phase · 11 étourdi · 12 entrée · 13 mort | — |

- Tester : `/data merge entity @e[type=uranium:orlogar,limit=1] {Dataattack:5}`. En créatif, il ne vise personne : pratique pour filmer une attaque.
- **Clé** : 4 acier, 3 cristaux radiférents, 1 capsule validée, 1 horloge.
- **Récompenses** (une de chaque par joueur, 1100 XP) : **grande aiguille** (`minute_hand`, 12 dégâts, vitesse 1,4 ; clic droit : fige les monstres 3 s à 8 blocs, puis 8 dégâts, recharge 12 s ; sur un boss : +25 de posture) et **montre arrêtée** (`stopped_watch` : annule une mort, ramène 4 s en arrière avec la moitié de la vie, recharge 5 min ; sans effet contre `/kill` et le vide).
- **Musique** : `orlogar_phase1` (120 bpm, 3 temps) et `orlogar_phase2` (150 bpm), tic-tac permanent. Composition originale, instruments FluidR3.
- Si `attack_combo` ou `attack_thrust` change, régénérer la table `Blade` de `UraniumOrlogar`.
- **Testé en jeu** (solo, 2026-12-23) : invocation, entrée, attaques 1 à 8, phase 2, étourdissement, mort, butin, succès, musiques, pouvoir de l'aiguille, montre, nœud de l'arbre. **Pas testé** : saut de seconde vu de près, multijoueur, fabrication de la clé en survie, combat complet sans commandes.

**Équilibrage** : constantes `DMG_*`, `SOFT_CAP`, `POISE_*` en haut des classes ; PV et vitesse dans l'élément MCreator. **Si une animation d'épée de Vaelkor change, la table `Blade` de `UraniumBosses` doit être régénérée** (les coups touchent là où passe la lame).
**Testé en jeu** (solo, 2026-12-22) : invocation, entrée, phase 2, posture, mort, butin, nœuds, départ du boss, et les attaques sauf l'estoc, le pas rapide, le coup de queue et l'étourdissement de la charge contre un mur (pas vus pendant le test). **Pas testé** : multijoueur, difficulté réelle avec une armure de survie.

### Salles de boss (2026-12-23, demande de Paul)
Code verrouillé `UraniumArenas` (`~/mob`), dimension vide `uranium:boss_arena` (2 fichiers JSON hors MCreator, `dimension` et `dimension_type`).
- **Départ** : l'objet dessine un cercle de 10 blocs (`PARTY`). Après 4 s, le porteur et tous les joueurs dans le cercle partent. On peut encore entrer dans le cercle ou en sortir pendant ce temps. Le boss arrive 5 s après.
- **Une salle par boss**, rayon 27, reconstruite à neuf à chaque combat (fissures, piliers cassés ou heure de l'horloge changent) :

| Boss | Salle | Utile au combat |
|---|---|---|
| Vaelkor | **The Melted Vault** : enceinte de confinement fondue | 6 piliers pour s'abriter de Criticality |
| Donar | **The Unfinished Torus** : tore de fusion, moitié verte, moitié bleue | 4 aimants qui retiennent son marteau |
| Vesper | le salon (`Room.SALON`) | antidotes (cercles verts) |
| Orlogar | **The Stopped Clock** : cadran au sol, grande horloge arrêtée | 4 montants pour s'abriter de Minuit |
| Rufus | son arène de Ground Zero (inchangée), même rayon de départ | — |

- **Plusieurs groupes à la fois** : 16 emplacements (`SLOTS`), espacés de 256 blocs.
- **Victoire** : une lumière s'ouvre à l'entrée, y rester 2,5 s ramène au point de départ (12 s si on y était déjà). Le butin oublié suit le dernier qui part.
- **Mort** : affaires et XP tombent au point de départ. Un joueur mort ne peut pas revenir dans ce combat. Tous morts : le boss repart et l'objet est rendu.
- **Déconnexion ou redémarrage** : le joueur est ramené chez lui en revenant.
- Dans une salle : on ne casse et on ne pose rien (sauf en créatif), pas de seaux, les explosions ne cassent rien, personne ne sort avant la fin.
- Décor : fonctions `vault`, `tokamak`, `clock` (bloc selon x, h, z). Tester une attaque : mêmes commandes qu'avant, dans la salle.
- **Phase 2** : la salle change avec le boss (une onde remplace les blocs, la forme ne bouge pas) ; elle se calme à sa mort. Code : `turn`, `repaint`. Le boss arrive 7 s après les joueurs (`CALL`).

### Cinématiques (2026-12-23, demande de Paul)
Code verrouillé `UraniumCinematics` (`~/mob`). Une scène à l'arrivée dans chaque salle et à Ground Zero, à l'entrée du boss, à chaque changement de phase et à la mort. Vues en jeu en solo pour les 4 boss.
- La touche de saut passe la scène (pas essayé en jeu). Personne ne prend de dégâts pendant une scène.
- Changer un plan : `arrival`, `arrivalZero`, `intro`, `phase`, `death` dans `Client` (angle, distance, hauteur, champ).

### Boss final : Rufus, the Demon Core (2026-12-22, demande de Frivolus)
**1024 PV, 8 blocs de haut**, élément `DemonCore`. Combat dans un code verrouillé : `UraniumRufus` (attaques), `UraniumGroundZero` (dimension, arène, récompenses, ciel), `UraniumBosses` (effets, barre, musique). Même principe que les autres boss : IA vide exprès, une animation MCreator par numéro d'attaque.
- **Idée** : le « demon core » est un vrai noyau de plutonium (1945) qui a tué deux personnes, dont Louis Slotin quand son tournevis a glissé. Rufus dort à genoux au centre de l'arène, le tournevis dans la poitrine.
- **Y aller** : poser l'**assemblage critique**, clic droit avec un **cœur de plutonium** pour l'armer (le cœur est consommé), puis clic droit pour partir (tout le monde à 10 blocs part aussi). Tant que Rufus est vivant, on peut revenir **gratuitement**. Sortie : la faille lumineuse au bout de la route, fermée pendant le combat.
- **Mourir** : les objets tombent à l'entrée de Ground Zero, sans disparaître. Rufus se rendort et l'arène se répare quand il n'y a plus personne.
- **Phases** : bleu, puis violet à 66 % (il arrache le tournevis et s'en sert de lance), puis rouge à 33 % (les barres de contrôle s'ouvrent en couronne). L'éclipse, la brume, la barre et la musique suivent la phase.

| N° | Attaque | Réponse |
|---|---|---|
| 1 | Combo : direct droit, direct gauche, marteau + onde | esquiver sur le côté, sauter l'onde |
| 2 | Coup de pied au sol | reculer |
| 3 | Grand saut (3 de suite en phase 3) | sortir du cercle |
| 4 | Garde | **arrêter de taper**, sinon contre (5) |
| 6 | Rayon Tcherenkov qui balaie (2 rayons en phase 3) | sauter ou passer derrière un monolithe |
| 7 | Météores | bouger |
| 8 | Briques de tungstène lancées | bouger |
| 9 | Lance : 2 balayages puis estoc (phase 2) | reculer, puis pas de côté |
| 10 | Lance plantée : murs de feu qui tournent | tourner avec eux |
| 11 | **Effondrement** : 3 ou 4 quartiers de sol tombent 13 s | rester au centre ou sur les quartiers intacts |
| 12 | **« Weightless »** : gravité inversée | se mettre dans un **cercle bleu** |
| 13 | Ombres : ses propres clones, ou les fantômes de Vaelkor et du boss Thorium, font chacun une attaque | esquiver, ils disparaissent |
| 14 | **« Tickling the Dragon »** (phase 3) : nova mortelle | se cacher **derrière un monolithe de plomb** ; après, il est épuisé et prend ×1,7 |
| 15 | Croix de rayons tournante (phase 3) | tourner avec elle |
| 16 | Téléportation dans le dos + coup de lance | se retourner |

17 et 18 changements de phase · 19 étourdi · 20 réveil · 21 mort · 22 sommeil.
- **Tester** : `/execute in uranium:ground_zero run tp @s 0.5 64 57.5 180 0`, puis `/data merge entity @e[type=uranium:demon_core,limit=1] {Dataattack:14}` (numéro ci-dessus) ou `{Dataphase:3}`. En créatif il ne se réveille pas tout seul : `{Dataphase:1,Dataattack:20}`.
- **Arène** (centre 0 64 0, rayon 34) : 6 monolithes de plomb (abri), bassin de réacteur sous le sol (il renvoie en haut avec des dégâts), centre toujours solide (9,5 blocs). On ne peut ni casser ni poser de blocs à moins de 76 blocs, sauf en créatif. Rufus casse les monolithes ; ils reviennent avant chaque nova.
- **Plusieurs joueurs** : ses dégâts reçus sont divisés par 1 + 0,5 par joueur en plus (l'équivalent de +50 % de PV) ; tournevis et noyau pour chacun.
- **Récompenses** : **tournevis de Slotin** (`slotin_screwdriver`, 15 dégâts ; clic droit : rayon, recharge 4 s ; accroupi + clic droit : téléportation courte), **noyau endormi** (`sleeping_core` : immunité aux radiations tant qu'on le porte), 4 cœurs de plutonium, 24 uranium enrichi, 3000 XP.
- **Équilibrage** : constantes `DMG_*` et `CD_*` en haut de `UraniumRufus` ; PV dans l'élément MCreator. **Si une animation de poing ou de lance change, la table `Tab` de `UraniumRufus` doit être régénérée** (les coups touchent là où passent les mains et la pointe).
- **Musique** : thème bâti sur le *Dies irae* du XIIIᵉ siècle, qui grandit : phase 1 lente avec chœur d'hommes (80 bpm), phase 2 (140 bpm), phase 3 à 164 bpm qui monte de ton, puis requiem à sa mort. Silence voulu au réveil et avant chaque explosion. Les changements de morceau ont été vérifiés dans le journal du jeu.
  - Droits : composition originale. Chœur : échantillons **Sonatina Symphonic Orchestra** (Mattias Westlund), licence *Creative Commons Sampling Plus 1.0* : **à créditer sur la page du mod**, et pas d'usage dans une publicité. Autres instruments : comme les musiques des autres boss.
- **Testé en jeu** (solo) : réveil, 3 phases, combo, saut, rayon, météores, lance, murs de feu, effondrement, gravité, ombres, nova à l'abri d'un monolithe, croix, téléportation, mort, butin, retour, nouvel essai gratuit, arbre et succès. **Pas vus de près** : coup de pied, garde et contre, briques. **Pas testé** : multijoueur, combat complet avec un équipement de survie.

### Boss optionnel : Uriel, the First Light (2026-12-24, demande de Frivolus)
Élément `Uriel` : **400 PV par phase** (×1, ×1,1, ×1,1, ×1,4), 6,2 blocs de haut. **Quatre phases, quatre corps, quatre lieux.** Combat dans un code verrouillé : `UraniumUriel` (attaques), `UraniumEmpyrean` (dimension, objets, ciels), `UraniumCinema` (cinématiques), `UraniumRig` et `UraniumRigClient` (squelette, maillage, rendu, barre, musique), `UraniumBosses` (effets communs).
- **Idée** : « Trinity » est le nom du premier essai nucléaire (16 juillet 1945, 5 h 29 min 45 s). Uriel, l'archange dont le nom veut dire « feu de Dieu », est la première lumière.
- **Y aller** : clic droit avec l'**auréole de Trinity**, tout le monde à 6 blocs part aussi. Même objet pour revenir, sauf pendant le combat. Pas d'accès en mode paisible.
- **Mourir** : les objets attendent sous le portail de la cathédrale, sans disparaître. Quand il n'y a plus personne, le combat repart de zéro ; la cinématique d'arrivée est raccourcie si on l'a déjà vue.
- **Passer une cinématique** : garder la touche accroupi une seconde (tous les joueurs doivent le faire). La prise et la mort d'Uriel ne se passent pas.

| Phase | Lieu | Corps | Attaques (numéro) |
|---|---|---|---|
| 1 | cathédrale en ruine | chevalier en émail blanc, plomb et laiton, heaume à fente en croix | litanie 1, vêpres 2, stations 3, angélus 4, plumes 5, rosace 6, volte 7, **prise 8 : la paume** |
| 2 | nef au-dessus des nuages | heaume brisé, visage d'émail aux yeux clos, cœur d'implosion, six ailes de tôle | sanctus 10, assomption 11, tempête 12, lances 13, croix 14, nimbe 15, **prise 16 : le rapace** |
| 3 « BE NOT AFRAID » | cadran, ciel irréel | yeux ouverts, trois anneaux de cyclotron à yeux | regard 20, roues 21, silence 22, rayons 23, éclipse 24, **prise 25 : l'anneau** |
| 4 « TRINITY » | désert devant l'explosion figée | croûte noire bordée de braise, deux épées chauffées à blanc | apocalypse 30, partage 31, soleils 32, compte à rebours 33, **prise 34 : l'étreinte**, éclipse 24 |

- **À savoir** : rosace = rester sur la **part d'or** du vitrail · regard = **ne pas le regarder** · silence = le temps s'arrête, chercher l'ouverture entre les dix épées · partage = sauter au deuxième coup · compte à rebours = lui faire assez de dégâts en dix secondes, sinon 90 de dégâts partout.
- **Les quatre prises** (mortelles, même en armure) s'annoncent toutes par une **main de lumière blanche et rouge et une cloche**, au moins 2 secondes avant :
  - **La paume** (1) : il montre sa main, l'arme derrière la hanche, puis se fend de dix blocs. Pas de côté quand la ligne rougit.
  - **Le rapace** (2) : il s'envole, un cercle suit le joueur, puis il fond dessus. Sortir du cercle quand il rougit.
  - **L'anneau** (3) : un anneau se referme sur le joueur, où qu'il soit. Il cesse de suivre 0,7 seconde avant la fin : c'est là qu'il faut sortir.
  - **L'étreinte** (4) : ses six ailes aspirent, puis se referment. Courir loin de lui sans s'arrêter.
- 40 et 41 étourdi · 50 arrivée · 51, 52, 53 changements de phase · 54 exécution (celle de la phase en cours) · 55 mort.
- **Tester** : `/give @s uranium:halo_of_trinity`, clic droit, puis `/data merge entity @e[type=uranium:uriel,limit=1] {Dataattack:21}` (numéro ci-dessus ; 51 à 55 lancent les cinématiques). En créatif, le jugement ne tue pas.
- **Équilibrage** : `HP`, `DMG` et `GRAB_EVERY` (temps entre deux prises, 35 s) en haut de `UraniumUriel` ; PV de base dans l'élément MCreator. Plusieurs joueurs : +50 % de PV par joueur en plus.
- **Récompenses** : **Fiat Lux** (`fiat_lux`, 17 dégâts ; clic droit : croissant de lumière ; accroupi + clic droit : cinq colonnes, recharge 10 s), **ailes d'Uriel** (`wings_of_uriel` : à la place du plastron, vol libre et protection de netherite), 16 trinitites, 2 cœurs de plutonium, 10 000 XP. Un seul lot, pas un par joueur.
- **Musique** : grand orgue et chœur latin. Le motif bref, bref, long est son nom : le chœur chante et crie vraiment « U-ri-el », avec de vraies paroles partout (« Noli timere » = n'aie pas peur, « Trinitas », « Fiat lux », « Lux aeterna »). Soprano solo dans les passages calmes, batterie et guitares à partir de la phase 2, coupures nettes où il ne reste que le chœur. Le grand thème (« el · fiat lux · gloria ») revient dans les quatre phases, chaque fois plus haut, avec cuivres et tambours. Phase 1 à 100 bpm, phase 2 en ternaire à 138, phase 3 à 146 (horloge et grappes d'orgue), phase 4 à 172 puis mi majeur. Les morceaux des cinématiques sont calés à l'image près : **si une cinématique change de durée, son morceau doit être refait**. Textes : *Sanctus*, *Lux aeterna*, *Libera me*, *Fiat lux* (domaine public). Paroles : voix du chœur SSO articulées avec `espeak-ng`. Droits : composition originale ; chœur **Sonatina Symphonic Orchestra** (Mattias Westlund, *CC Sampling Plus 1.0*), **à créditer**, pas d'usage publicitaire.
- Construit, synchronisé (0/0). **Testé en jeu** en solo le 2026-12-24 : arrivée, changements de phase, les 4 prises et leurs exécutions, mort et butin, plusieurs attaques, arènes remises à neuf dans un ancien monde. **Pas testé** : multijoueur, victoire en survie avec un équipement normal, musique à l'oreille (seulement mesurée).

### Butins (2026-12-08, choix de Frivolus, compilés, non testés en jeu)
| Mob | Butin | Source |
|---|---|---|
| Poisson-chat muté | morue ×1–2 (100 %) ; déchets de fission ×1 (30 %) | `loot_table/entities/poissonchatte.json` |
| Cerf cristallin | cristal radiférent ×1–2 (50 %) | `loot_table/entities/crystalstag.json` |
| Vaelkor | épée de Vaelkor ×1 par joueur, uranium enrichi ×8, barre de combustible ×2, XP | `UraniumBosses` (`Vaelkor.finish`) |
| Orlogar | grande aiguille et montre arrêtée (×1 par joueur), 1100 XP | `UraniumOrlogar` (`finish`) |
| Donar | marteau de Donar (×1 par joueur), uranium enrichi ×4, 450 XP | `UraniumDonar` |
| Vesper | aiguille et charme antidote (×1 par joueur), lingot de polonium ×6, 1200 XP | `UraniumVesper` |
| Uriel | Fiat Lux, ailes d'Uriel, trinitite ×16, cœur de plutonium ×2, 10 000 XP | `UraniumUriel` (`rewards`) |
| Rufus | tournevis de Slotin et noyau endormi (×1 par joueur), trinitite ×8 par joueur (depuis le 2026-12-23), cœur de plutonium ×4, uranium enrichi ×24, 3000 XP | `UraniumRufus` (`death`) |

- Les tables sont des fichiers JSON ajoutés à la main dans `src/main/resources/data/radiocraft/loot_table/entities/` (le champ « drop » de MCreator ne gère qu'un objet sans chance) ; le champ `mobDrop` des mobs reste vide.
- Boss : la mort scénarisée (`Thoriumbossmort`) supprime tous les objets au sol dans 40 blocs pendant quelques ticks, donc le butin tombe **3 s (60 ticks) après la mort**, à l'endroit du boss, via `GameBus.bossLoot` dans `UraniumTechTree.java` (`RadiocraftMod.queueServerWork`) ; pas de table de butin pour le boss, sinon il serait effacé ou donné deux fois.

Tous sont dans l'almanach de l'[[Arbre technologique]] (touche M depuis l'écran de l'arbre) ; le boss y apparaît aussi comme nœud bonus du système Thorium.

## Minerais et blocs naturels
- Radium : objet `Rawradiumore` (« Raw radium ore », texture provisoire). L'ancien bloc `Penchblendeore` n'existe plus dans `elements/` ; aucun bloc de minerai de radium ni loot table associé pour l'instant (la pitchblende reste l'objet `Penchblende`, broyé par le concasseur)
- Uranium brut (`Rawuranium`, `RawuraniumDeepslate`)
- Fluorite (`FluoriteOre`, `DeepslateFluoriteOre`)
- Plomb (`Leadore`)
- Zicron (`ZicronOre`)
- Thorium (`Thoriumore`, `ThoriumoreDeepslate`, `Monazitesand`), bismuthinite (`Bismuthiniteore`, `BismuthiniteoreDeepslate`, Y −48 à 40, 2026-12-13)
- **Sable bitumineux** (`Oilsand`, 2026-12-14) : remplace du sable de Y 45 à 100 (5 filons de 14 par chunk), tombe comme du sable, pelle ; source du pétrole (voir [[Systèmes techniques]] § Plastique et radiation)

## Radiation (2026-12-14)
Objets radioactifs dans l'inventaire, réacteur en marche à moins de 4 blocs et la dimension Radioactive Wasteland donnent une dose (faim, faiblesse, nausée, poison, wither). Combinaison anti-radiation et compteur Geiger : voir [[Systèmes techniques]] § Plastique et radiation.

## Tags d'items (réparation)
`uranium_armor_repair_items`, `enriched_uranium_armor_armor_repair_items`, et un tag par outil (pioche, hache, pelle, houe, épée).

## Advancements (éléments existants)
`Welcometo`, `Beginrenewableenergie`, `Letthesunshine`, `Letscentrifuge`, `Weneeareactornow` (en parallèle de l'arbre technologique personnalisé).

Voir aussi [[Inventaire des éléments]].
