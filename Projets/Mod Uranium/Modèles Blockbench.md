---
tags: [projet, mod-uranium, blockbench, modeles]
---

# Modèles Blockbench

Retour : [[Mod Uranium]]

## Style commun
Texture sombre et usée (style du concasseur). Les textures sont faites par Paul ; Claude fait les modèles et les textures éteintes si demandé.

## Modèles présents dans `models/`
| Fichier | Contenu |
|---|---|
| `crusher.json` | Concasseur (très détaillé) |
| `centrifugeuse.json` | Centrifugeuse à uranium |
| `uraniumreactor.json`, `reacteur_cuve.json` | Réacteur nucléaire |
| `panneau_solaire.json` | Panneau solaire |
| `battery.json` | Grosse batterie |
| `coolingpool.json` | Bassin de refroidissement |
| `reprocessingplant.json` | Usine de retraitement |
| `calcinationfurnace.json` | Four de calcination |
| `cristalliseur.json` | Cristalliseur |
| `separateur.json` | Séparateur de minerai |
| `pompe_a_eau.json` | Pompe à eau |
| `plaque_de_plomb_1.obj` (+ `.mtl`) | Plaque de plomb |
| `electrical_cable*.json` | Câbles (16 formes + `n`) |
| `pipe*.json` | Tuyaux (mêmes formes que les câbles) |
| `dildo.json` | Modèle d'un objet divers |
| `animations/` | Animations GeckoLib |
| `mojmap-26.1.x/` | Dossier de modèles du workspace (contenu non détaillé) |

Chaque modèle JSON a un fichier compagnon `.json.textures` (liste des textures).

## Demandes faites par Paul
| Bloc | Demande |
|---|---|
| Concasseur (crusher) | Modèle très détaillé |
| Réacteur nucléaire | Texture sombre et usée comme le concasseur ; puis version plus détaillée, proche du réel, texture usée |
| Centrifugeuse à uranium | Même style sombre et usé |
| Panneau solaire | Même style sombre et usé |
| Centrifugeuse + réacteur | Textures éteintes en plus |
| Coolingpool | Plus détaillé, proche de l'équivalent réel, texture usée |
| Reprocessingplant | Idem |
| Calcinationfurnace | Idem |
| Batterie | Détaillée, texture différente des machines nucléaires |
| Baie de stockage (`storage_drive`) | Remplacer le cube plat par un vrai rack serveur ; texture plus usée et moins flashy |
| Terminal (`terminal`) | Nouveau bloc dans la même direction artistique que `storage_drive` : console à écran, clavier et grilles, usée et sobre, sans accent flashy |
| Antenne (`antenne`) | Nouveau bloc dans la même direction artistique que `storage_drive` et `terminal` : antenne de télécommunication détaillée, sombre et usée (socle, armoire, mât en treillis, parabole, panneaux secteurs), sans accent flashy |

## Batterie
- Besoin de connaître le niveau de charge
- Préférence : **un seul modèle** avec **plusieurs textures** (une par niveau de charge), pas un modèle par niveau

## Câbles électriques
- Plusieurs projets Blockbench (`electrical_cable_*`) : câbles tenus par des barres en métal
- Tous partagent la même texture, un peu usée
- Texture de meilleure qualité (plus haute résolution), cuivre bien reconnaissable
- Chaque extrémité de câble montre du cuivre qui sort

## Tuyaux (pipes)
- Faits à partir de tous les `.bbmodel` de câbles
- Texture usée un peu cuivrée, partagée comme pour les câbles
- Fonctionnent comme les câbles : plusieurs modèles qui s'adaptent aux voisins (voir [[Fluides et tuyaux]])

## Autres projets Blockbench en cours
- Pastilleuse (projet `pastilleuse`, Java Block/Item, 1 bloc, 134 cubes) : modèle inspiré d'une remplisseuse de gélules rotative industrielle (photo de Paul). Groupes `socle`, `cadre`, `tourelle` (plateau rotatif + 8 porte-segments), `tremies` (3 trémies à grilles), `capot` (hotte + lampe), `doseur` (disque doseur, pistons de tassage, colonne et entonnoir), `carter`, `fermeture`, `ejection`. Face avant = nord. Texture `pastilleuse` 128×128 faite par Claude (style sombre et usé du concasseur : inox usé, acier bleu-gris rouillé, gris acier, bande jaune/noire sur le socle, grilles, bleu, lampe, panneau rouillé pour le carter), 4 px par unité comme `crusher.png`, chaque face découpée à sa taille réelle. Texture non enregistrée sur disque pour l'instant. Pas encore enregistré dans le workspace ni relié à un élément MCreator.
- **Baie de stockage `storage_drive`** (projet `storage_drive`, Java Block/Item, 1 bloc, 84 cubes, 7 groupes) : remplace le cube plat du bloc `StorageDrive` par un rack serveur à 6 baies (2 colonnes × 3 rangées). Groupes `socle` (plinthe, 4 pieds, bande hazard ternie), `caisson` (flancs, plancher, plafond, fond de baie, montants, traverses), `cadre`, `baies` (6 tiroirs : façade à grille perforée, étiquette 1–6, loquet vertical, 2 vis, LED verte/ambre), `capot` (couvercle + 7 ailettes de ventilation), `details` (3 rails centraux + 2 rails horizontaux), `arriere` (panneau, ventilateur, prise, étiquette). Face avant = nord ; baies x 2,5–7,5 / 8,5–13,5, rangées y 2,75–6,0 / 6,5–9,75 / 10,25–13,5 ; la face nord est en miroir (glyphes dessinés pré-miroités). Texture `storage_drive` 128×128, 4 px/unité, atlas en quadrants (avant 0–8/0–8, côté 8–16/0–8, dessus 0–8/8–16, arrière 8–16/8–16) + tuiles 2×2 pour loquet / vis / rail / grip ; style concasseur très usé (gris bleu-noir, rouille, rayures, grilles, LED discrètes, hazard ternie, pas d'accent vif). Z-fighting : 0 paire de faces coplanaires (script) ; UV 0–16 et bbox 0,1–15,9 × 0–15,65 × 0–15,95 vérifiés sur l'export. Fichiers dans `Documents/blockbensh/storage_drive/` : `storage_drive.bbmodel`, `storage_drive.json`, `storage_drive.json.textures`, `storage_drive.png`, captures `preview_front.png` et `preview_3q.png`. Capture : ![[storage_drive.png]]. **Pas encore importé dans le workspace.** À l'import : remplacer `models/storage_drive.json` et sa texture, ou créer une variante pour ne pas écraser l'ancien modèle plat.
- **Terminal `terminal`** (projet `terminal`, Java Block/Item, 1 bloc, 44 cubes, 7 groupes) : console informatique industrielle dans la même DA que `storage_drive`. Groupes `socle` (4 pieds + plinthe à bande hazard ternie), `caisson` (corps + couvercle à débord), `ecran` (panneau-branding + vitre légèrement saillante, pas de cadre à trou), `console` (pupitre à 2 rangées de touches, boutons rouge/vert, petit levier, lecteur de carte, 2 voyants), `panneaux` (trappe basse à poignée, évents latéraux à 4 lattes, grille de toit à 5 lattes), `details` (antenne + feu), `arriere` (porte, cadre de ventilateur, prise, câble). Face avant = nord (miroir horizontal : glyphes pré-miroités) ; écran de face, clavier dessous, trappe d'accès en bas. Texture `terminal` 256×256, 4 px/unité, atlas en quadrants 64×64 (avant 0,0 ; côté 64,0 ; dessus 128,0 ; arrière 192,0) + patches écran 50×16, clavier 56×11, bezel 56×22, trappe 57×6, évent latéral 48×34, hazard, étiquette, rail ; gris bleu-noir, rouille, rayures, grilles, LEDs vert/ambre discrètes, hazard ternie, pas d'accent vif. 222 faces texturées, 2 faces cachées supprimées (cadre de ventilateur), 0 paire de faces coplanaires, UV 0–16 et bbox 0,2–15,8 × 0–15,98 × 0,06–15,84 vérifiés sur l'export. Fichiers dans `Documents/blockbensh/terminal/` : `terminal.bbmodel`, `terminal.json`, `terminal.json.textures`, `terminal.png` (256×256), captures `preview_front.png` (600×600) et `preview_3q.png` (700×700) + vues brutes `front.png` / `three_quarter.png`. Capture : ![[terminal.png]]. **Pas encore importé dans le workspace.** À l'import : `models/block/terminal.json` + `textures/block/terminal.png` (opaque, pas de rendu translucide), puis élément MCreator `Terminal` et son bloc.
- **Antenne `antenne`** (projet `antenne`, Java Block/Item, 1 bloc, 88 cubes, 7 groupes) : bloc autonome dans la même DA que `storage_drive` et `terminal`, avant = nord. Groupes `socle` (dalle béton 12×12 à bande hazard ternie, dessous texturé et fermé, 4 plaques d'ancrage, 4 boulons), `armoire` (caisson 8×8, 4 montants, porte à poignée, voyants vert/ambre, évents est/ouest, presse-étoupe, collier de mât, goulotte et collier), `mat` (mât en treillis 3,6×3,6 à 3 niveaux de traverses, échelles et barreaux, gaine, serre-câbles ; 100 % axis-aligned, faces cachées supprimées), `parabole` (réflecteur circulaire à anneaux concentriques ouvert au nord, 4 rims, 2 supports, tige, cornet, LNB), `panneaux` (2 panneaux secteurs est/ouest 1,6×2,6 + supports, chapeaux et LEDs), `plateforme` (plancher diamond plate 5,2×5,2, 4 boulons, caisson radio, mât de phalange, gyrophare, paratonnerre), `details` (plaque de marque, prise de terre). Texture `antenne` 256×256, 4 px/unité, atlas en quadrants 64×64 (avant 0,0 ; côté 64,0 ; dessus 128,0 ; arrière 192,0) + patches porte, hazard, acier, béton, câble, équipement, lampes, LED vert/ambre/rouge, étiquette, mât, parabole, diamond plate, ventilations, panneau ; gris bleu-noir, rouille, rayures, grilles, hazard ternie, LEDs discrètes, pas d'accent vif. 470 faces texturées, 58 faces cachées supprimées, 0 paire de faces coplanaires, UV 0–16 et bbox 2–14 × 0–15,95 × 2–14 vérifiés sur l'export. Fichiers dans `Documents/blockbensh/antenne/` : `antenne.bbmodel`, `antenne.json`, `antenne.json.textures`, `antenne.png` (256×256), captures `preview_front.png` (600×600) et `preview_3q.png` (700×700) + vues brutes `front.png` / `three_quarter.png` (1402×903). Capture : ![[antenne.png]]. **Pas encore importé dans le workspace.** À l'import : `models/block/antenne.json` + `textures/block/antenne.png` (opaque), puis élément MCreator `Antenne` et son bloc ; le point d'accès sans fil existant garde son modèle `access_point_antenna`.
- **IO port `io_port` et établi de cellules `cell_workbench` (stockage UM-5), refaits en détaillé le 2026-12-12** (demande de Paul : reprendre le type de modèle fait par OpenCode, qui n'était qu'un cube plat de 16×16×16 avec 2 textures). Générés par script (pas ouverts dans Blockbench : le serveur `blockbench` n'était pas connecté), même DA que `storage_drive` / `terminal` / `antenne` : gris bleu-noir, rouille et rayures, hazard ternie, LED discrètes. Les deux blocs n'ont **pas de rotation** dans MCreator, donc les 4 côtés sont identiques et le texte se lit de l'extérieur sur chaque face.
  - **IO port** (51 cubes, 4 groupes `socle`, `caisson`, `baies`, `pont`) : plinthe hazard, caisson 14×9 avec 4 montants d'angle, **baie sur chaque côté** (cadre en relief, LED bleues à gauche = entrée, LED orange à droite = sortie, LED verte au centre, plaque « IO PORT », fentes d'aération), pont supérieur avec **deux cadres de cellule** (IN bleu à l'ouest, OUT orange à l'est), rails, pont central avec LED verte, 4 boulons. Texture `io_port` **512×512, 8 px/unité** (demande de Paul, style de l'atlas du terminal : plus sombre, grain fin, vis, rouille en bas ; 256×256 à l'origine).
  - **Établi de cellules** (58 cubes, 7 groupes `socle`, `caisson`, `tiroirs`, `plan`, `station`, `cartes`, `pylones`) : plinthe hazard, caisson avec **tiroir sur chaque côté** (cadre, poignée, 2 LED vertes, « CELL »), plan de travail à bandeau « CELL WB UM-5 », **station de programmation** centrale (fente de cellule, contacts cuivre, voyants) entourée d'un anneau, **2 plateaux de 3 cartes** (ambre, verte, bleue) à l'est et à l'ouest, 4 pylônes à lampe ambre. Texture `cell_workbench` **512×512, 8 px/unité** (même reprise que l'IO port).
  - Contrôles par script : 0 paire de faces coplanaires de même sens (z-fighting), faces cachées supprimées (IO port 270 → 198 faces, établi 336 → 253), UV toutes entre 0 et 16, bbox 0–16 × 0–16 × 0–16 (IO port, **bloc complet** : caisson monté à y=14,5, pont et cadres jusqu'à y=16, baie décalée vers le haut, vents haut et bas) et 0–16 × 0–13,5 × 0–16 (établi), chaque cube a au moins une face. Faces au bord du bloc avec `cullface`. Section `display` copiée des autres modèles du stockage.
  - Fichiers livrés dans le chat (pas dans le workspace) : `io_port.bbmodel`, `io_port.json`, `io_port.json.textures`, `io_port.png`, et la même série pour `cell_workbench`. Le `.bbmodel` embarque la texture ; il est écrit à la main au format Java Block/Item et **n'a pas été ouvert dans Blockbench** : ouvrir d'abord le `.json` si le `.bbmodel` pose problème.
  - **À l'import** : remplacer `models/io_port.json` et `models/cell_workbench.json` (+ leurs `.json.textures`), déposer `io_port.png` et `cell_workbench.png` dans `textures/block/`, puis dans `models/block/<bloc>.json` écrit à la main mettre `"0": "radiocraft:block/io_port"` (ou `cell_workbench`) à la place de `io_port_side` / `cell_workbench_side` (les clés `1` et `2` ne servent plus). Noms de registre, rotation et inventaire inchangés ; si le contour de sélection ne suit pas, la boîte de collision reste celle d'un bloc plein. Anciennes textures `io_port_side/top` et `cell_workbench_side/top` laissées en place. **Pas encore importé, pas testé en jeu.**
- Analyseur XRF (projet `analyseur_xrf`, Java Block/Item, 1 bloc, 92 cubes) : spectromètre à fluorescence X avec passeur d'échantillons (photo de Paul), rôle prévu : **contrôle des pastilles** avant les barres. Une seule texture, pas d'état allumé/éteint. Face avant = nord, même disposition que la photo (comptoir à gauche, colonne centrale en saillie, vitre bleue en haut, gyrophare jaune). Groupes `socle` (plinthe à bandes jaune/noir), `armoire` (caisson, portes, poignées, plaques, portes latérales), `comptoir` (plateau, rebord, lecteur à écran), `module` (base, flancs, dos, montants, toit, onglets), `vitrage` (vitre avant + vitre côté ouest), `colonne` (corps, porte perforée à chevron, chapeau, poignée), `commandes` (boutons rouge et bleu), `gyrophare`, `passeur` (plateaux, poste de chargement, rail, poutre, bras, moteur, pince, chaîne porte-câbles, boîtier) + sous-groupe `godets` (42 godets). Texture `analyseur_xrf` 128×128 faite par Claude, 4 px par unité comme `crusher.png`, chaque face découpée à sa taille réelle dans des zones de matières (carrosserie grise sale, acier sombre rouillé, verre bleu translucide, plateaux bleu-gris, inox, bandes jaune/noir, caoutchouc, lampe, boutons, écran, plaques). Z-fighting : 0 paire de faces coplanaires dans le même sens (script), 108 faces cachées supprimées, faces en bord de bloc avec `cullface`. **La vitre est translucide** : le bloc devra être en rendu « translucent » dans MCreator. Capture : ![[analyseur_xrf.png]] (dossier `Captures/`). Projet, texture et JSON pas encore enregistrés sur disque ; rien écrit dans le workspace.
- Éolienne GeckoLib Block (groupes tronc / elice / electrical, animations working_slow / working_mid / working_fast) construite par Paul ; texture demandée à Claude. Le mod contient bien un élément `Windturbine` (voir [[Énergie]]).
- **Boss Vaelkor, the Meltdown Knight** (2026-12-22, fait par Claude) : chevalier de 4 blocs en armure de réacteur, épée-barre de combustible, halo en trèfle radioactif, bras gauche en corium, cape. Modèle Java `ModelVaelkor` (91 os), animations `VaelkorAnimation` (17), pas de `.bbmodel` pour l'instant. Boss Thorium : 4 animations en plus dans `LienThoriumCombatAnimation` (fichiers de Paul non modifiés).
- **Boss optionnel Uriel, the First Light** (2026-12-23, fait par Claude) : **pas un modèle Blockbench**, mais aux mêmes codes que Rufus et Vaelkor : cubes, 2 pixels par unité, palette plomb, acier, laiton, plus un émail blanc usé à lui. 9 042 faces, 329 os, pennes une par une, cheveux et étoffes simulés, quatre apparences. Fichiers `assets/uranium/rig/`, sources Python dans `outils/uriel_sources.zip`. Voir [[Erreurs et pièges]] § Uriel.
- **Boss final Rufus, the Demon Core** (2026-12-22, fait par Claude) : colosse de 8 blocs, 475 cubes. Poitrine = le vrai dispositif de 1945 (noyau de plutonium entre deux demi-sphères), tournevis géant planté dedans, épaules et avant-bras en assemblages de combustible, blindage de plomb, capuche de scaphandre, couronne de barres de contrôle qui s'ouvre en phase 3. Modèle Java `ModelDemonCore`, 37 animations réparties sur 14 classes (limite Java de 64 Ko par méthode), pas de `.bbmodel` pour l'instant. Trois calques lumineux, un par phase. Bloc `critical_assembly` (assemblage critique) : `models/critical_assembly.json`. Capture : ![[rufus_ground_zero.jpg]]
- **Boss « Lien Thorium-Uranium »** (Thorium-Uranium Link) : cahier des charges rédigé par Claude le 2026-12-03 d'après un plan technique de Paul (vues face / arrière / profil / dessous, détail tête et réacteur central, notes de matériaux et d'animations). Géant biomécanique asymétrique, GeckoLib Entity, 4,5 blocs de haut (72 px, plafond 2,5× le joueur), 2 jambes, longue queue articulée. Côté gauche = uranium (vert rugueux, bras-canon, réacteur), côté droit = thorium (bleu lisse, chaînes et circuits orange, bras-pince), cœur de fusion vert/bleu, liens d'énergie violets « MCP Obsidian ». Animations : `walk`, `attack_slam`, `attack_beam_cannon`, `attack_particle_burst`, `death_sequence` (+ `idle` conseillée). Texture 256×256 + `_glowmask` (convention du cerf). **Modélisé puis converti en Modded Entity (box UV) le 2026-12-03** : projet `Documents/blockbensh/boss thorium/LienThoriumUranium.bbmodel`, 634 cubes, 58 groupes, texture 1024×512 + `_glowmask` (16 cellules de 256×128, panneaux de 64 px), 6 animations `idle`, `walk`, `attack_slam`, `attack_beam_cannon`, `attack_particle_burst`, `death_sequence` intactes. Refonte des volumes (demande « pro » de Paul) : crâne étagé avec arcades, orbites et crocs ; arrière de tête blindé (plaques, ouïes, nuque, colonne lumineuse) au lieu de la boîte noire ; cornes en 10 segments orientés effilés ; crête à 3 ailettes ; cœur de fusion aplati et encadré, dégradé vert (uranium, +X) / bleu (thorium, −X) piloté par les UV ; pince à doigts courbés en 4 segments et anneaux de poignet ; cuisses, tibias, genoux, chevilles et talons ajoutés. Textures repeintes à la main (palette désaturée, rayures, rouille, éclats), glowmask recalculée. Seconde passe « magnifique » le même jour : atlas v9 plus clair et plus contrasté (aciers hiérarchisés, tuiles 64×32 biseautées avec rivets/éclats/coulures, cellules hazard/os/laiton/rouille), ré-UV en masse de 214 cubes (uranium vert acier, thorium bleu acier, articulations sombres, trims clairs, tête neutre), bouche de canon détaillée (cadre, iris, cœur lumineux), colliers de barre, nervures et plaque hazard du bras, évents et liserés lumineux, yeux rallumés avec pupilles en fente. Passe « peur » le même jour (retour de Paul : canon « bizarre et pas dans la même ligne que le bras droit », boss pas assez effrayant) : coude gauche ramené de +28° à −8° pour aligner les deux bras, bouche de canon recentrée sur l'axe du fût et garnie de 4 griffes, tête inclinée de 7° vers l'avant, mâchoire assombrie (lèvre, bloc de mâchoire, menton, boulons) avec 6 crocs élargis et glow vert dans les interstices, défenses de coin recourbées vers l'avant, pointes d'épaules retexturées acier/noir. Réduction finale (demande de Paul, plafond 2,5× le joueur) : échelle uniforme 0,3522 sur les cubes, les pivots et les keyframes de position → 72 px (4,5 blocs) de haut. 634 cubes au total. `autouv` forcé à 0 partout (obligatoire pour ce format). Fichiers sauvegardés. **Version importée dans MCreator le 2026-12-03** : export Java de 634 cubes (`models/.../ModelLienThoriumUranium.java`, `client/model/...`, `client/animations/...`), élément `Thoriumboss` (livingentity, 3×5, 10 PV, barre de boss verte, animations `idle`/`walk`/`death_sequence`). La passe « Mechagodzilla » du 2026-12-04 (755 cubes) n'est **pas encore exportée/importée** : les fichiers Java du 2026-12-03 sont donc en retard sur le projet Blockbench. Avant = +X (uranium vert, côté gauche du plan), −X = thorium bleu, face avant = −Z ; rotation X positive = membre qui part vers l'avant. La branche Thorium de l'[[Arbre technologique]] contient maintenant un nœud bonus `thorium_boss`, non bloquant tant que le boss n'a pas de spawn naturel. Passe « Mechagodzilla » le 2026-12-04 (demande de Paul : plus cyborg/mécha, beau et effrayant, vert/bleu prononcés uniquement sur les avant-bras) : palette gunmetal/acier/chrome + joints noirs + accents cuivre, suppression des restes « troll », tête reconstruite en coin (crâne, front incliné, sourcils anguleux, yeux verts enveloppants, museau étagé, mâchoire ouverte à crocs, crête de lames, ailerons et colliers), ailerons dorsaux et de queue agrandis, avant-bras uranium vert saturé avec panneau lumineux et canon, avant-bras thorium bleu nuit avec fenêtre bleue encadrée et pince à glows. 755 cubes, 58 groupes, 6 animations, `autouv=0`, 72 px de haut. Attention UV : les petits cubes doivent être décalés du coin sombre des tuiles (`[540,12]` chrome, `[280,12]` acier, `[528,424]` cuivre). Sauvegarde `.bbmodel` 2 205 043 o ; les exports Java du 2026-12-03 (634 cubes) sont toujours en place et doivent être régénérés pour la version 755 cubes.
- Cerf cristallin (projet `cerf_cristallin`) : converti en **Modded Entity** (plus GeckoLib) le 2026-12-02, modèle `Modelcerf_cristallin`, 4 blocs de haut, texture 256×256 `cerf_cristallin.png` (glowmask encore sur disque mais non branchée), animations `walk` et `run`. Élément `Crystalstag` (voir [[Monde et créatures]]).

- **Boss Lien Thorium-Uranium, passe « détails » du 2026-12-05** : +44 cubes (799 au total, 58 groupes, animations intactes ; ajouts placés dans des groupes non tournés pour suivre les animations). Bloc propulseur dorsal (2 nacelles acier avec chapeaux, bagues, évents, étais vers le rail dorsal, tuyères cuivre avec lueur verte côté +X et bleue côté −X, dans `torse`), carapace dorsale large avec liseré et 3 évents (`torse`), gardes de hanche arrière (`bassin`), genouillères latérales à pointes (`genou_av_g/d`), gardes de cuisse avant (`jambe_av_g/d`). UV dans les tuiles sûres : acier `[280,12]`, chrome `[540,12]`, cuivre `[528,424]`, joint sombre `[8,8]`, lueur verte `[340,140]`, lueur bleue `[850,140]` (le glowmask couvre déjà les tuiles de lueur). Z-fighting contrôlé par script : 0 face coplanaire de même sens. Piège : un script avec un nom de groupe inexistant place le cube à la racine, vérifier le parent. Pas encore sauvegardé sur disque (le `.bbmodel` est à enregistrer par Paul) ; exports Java toujours périmés.

- **Boss Lien Thorium-Uranium, refonte complète « stylée » du 2026-12-05** (demande de Paul : redesign libre, garder seulement la structure logique pour les animations). Ancienne géométrie supprimée (696 cubes, dont la passe « détails » du même jour), **hiérarchie, pivots, rotations de repos et 6 animations intacts**. Conservés tels quels : chaîne de queue `queue_1` à `queue_pointe` et `epave` (103 cubes). Reconstruit : 258 cubes, **361 cubes au total**, 58 groupes, hauteur ≈ 69 px (avant 72), largeur −22/+24. Parti pris : sous-structure sombre (joint `[8,8]`) + plaques claires chrome `[540,12]` et acier `[280,12]`, accents cuivre, lueurs vertes (+X uranium) et bleues (−X thorium), avant-bras vert saturé (`GS` `[530,140]`) et bleu nuit (`BS` `[780,140]`), crocs `[790,270]`, noir `[790,488]`. Pièces : tête agrandie ×1,2 (crête étagée, arcade, museau, yeux verts à pupille en fente, joues, oreilles, nuque lumineuse, cornes en 3 segments dans `debris_corne_*`, sourcils dans `brow_angry_*`, **mâchoire inférieure et 4 crocs désormais dans `machoire`**, jamais animée pour l'instant) ; torse en V avec plastrons-portes `plastron_g/d` (articulés par l'animation `attack_particle_burst`), cœur de fusion recentré sur `(0,39.8,-6.3)` (moitiés verte/bleue, deux anneaux carrés `anneau_vert` ±2,9 et `anneau_bleu` ±3,6, cristaux en croix), bloc propulseur dorsal et 5 ailerons dorsaux répartis dans `debris_dos_1/2/3` ; épaulières allégées avec 3 piques dans `spikes_epaule_*` ; bras gauche : canon `canon_uranium` (base, fût, 3 bobines cuivre, 4 ailettes, bouche à frein et lueur) ; bras droit : pince thorium à doigts en 3 segments `doigt_haut/bas` ; jambes : cuisses blindées, genouillères à pointe, tibias, pieds à 3 griffes et talon. Conventions respectées : un seul atlas, UV box dans des tuiles sûres, 0 groupe de cubes à la racine, z-fighting vérifié par script puis corrigé (7 cas). Pas encore sauvegardé sur disque ; exports Java toujours périmés.

- **Boss Lien Thorium-Uranium, passe « pro » complexité du 2026-12-05** (suite de la refonte, 496 cubes au total, 58 groupes, structure et animations intactes) : **tête entièrement refaite** (cou à bagues et câbles, crâne à arcade et crête étagée avec flancs, museau long à narines, dents hautes et crocs, orbites avec œil vert, pupille en fente, joues à évents, oreilles, nuque à ailettes et fentes lumineuses, cornes en 4 segments dans `debris_corne_*`, sourcils dans `brow_angry_*`, mâchoire dans `machoire` avec dents et langue lumineuse, tête relevée de 1,5) ; **queue entièrement refaite** (chaîne `queue_1` à `queue_6` + `queue_pointe`, segments à noyau sombre, plaques dessus/dessous/flancs, fentes lumineuses verte/bleue, colliers, ailerons en 3 niveaux, lame terminale à barbes, construits dans le repère droit de chaque groupe) ; **greebles** (nervures de bras, rails et viseur du canon, lueurs de bobines, pouce de la pince, ailettes d'avant-bras, pistons de genou, ailerons de tibia, plaques d'orteils, bagues de cheville, tuyaux dorsaux, omoplates, fentes d'abdomen). **Texture** : bruit fin, lignes de panneaux, rivets, rayures et éclats ajoutés par script sur les familles acier, chrome, joint sombre, vert, bleu nuit et cuivre (tuiles de lueur et glowmask non touchés) ; modification faite dans Blockbench, annulable via l'historique, **non enregistrée sur disque**. Z-fighting recontrôlé par script (hors `epave`, dont les cubes au sol sont coplanaires avec les semelles depuis l'ancienne version).

- **Boss Lien Thorium-Uranium, passe « armes + animations » du 2026-12-07** (demande de Paul) : **avant-bras refaits** (29 cubes communs), côté uranium +X avec canon massif fixé au bout de l'avant-bras (racine `[13,4 ; 31,1 ; −3,5]`, sous-arbre translaté de `[0,−9,5,+2,5]`), bouche vers l'avant (−Z) et solidaire du bras (aucune clé propre dans les 6 animations ; `canon_uranium` : fût, 3 bobines cuivre, 4 ailettes, bouche à frein et cœur lumineux) et côté thorium −X avec pince massive (`pince_thorium`, pouce, `doigt_haut` / `doigt_bas` articulés) ; pauldrons angulaires de 28 cubes chacun, lames arrière, vent frontal à lamelles, liserés glow vert/bleu et rivets cuivre. **Animations retravaillées** : `idle` 4 s ; `walk` 1,6 s avec cycle de jambes et pieds à plat (`pied = −(jambe + genou)`, interpolations linéaires) ; `attack_slam` 2,4 s joué avec la pince ; `attack_beam_cannon` 3,8 s : bras à 88°, coude à −80°, bouche maintenue horizontale vers −Z pendant la fenêtre 1,4–3,0 s (l'avant-bras reste vertical, donc tir à hauteur de hanche) ; `attack_particle_burst` 4 s (noyau plafonné à ×1,85, queue remontée pendant l'impact) ; `death_sequence` 6 s en squat assis (boss à −8, descente du bassin recalée pour garder les pieds au sol, torse −76°, tête +4°, bras 76/78°, pieds à plat, queue relevée, épave révélée à 4,45 s). **839 cubes, 58 groupes, 6 animations**, `autouv=0`, aucune rotation de cube hors `epave`, hauteur 71,98 px (bbox avec l'épave). Audit de contact au sol sur toute la durée : pieds et corps au-dessus du sol (pieds à ±0,4 au pire) ; seule la pointe de queue descend à −0,36 (burst) / −0,79 (mort) au pic ; 0 collision canon/tête/torse/jambes/pince sur les 6 animations (seul `attack_slam` frôle `hip_guard_l` à 2,0 s). Sauvegarde finale vérifiée : `backup_20261207_canon_bout_bras_beam/LienThoriumUranium.bbmodel` = fichier live, 2 385 337 o, SHA-256 `A4D9951F3759A153F2C5387F767A96CE454C06BDAFF060DDC7C570A4DAAC2096`.

**Exports Java toujours périmés** (version 634 cubes de 2026-12-03) : à régénérer après accord de Paul, MCreator étant ouvert.

## Refonte des machines et du réseau (2026-12-23)

Demande de Paul. **Importé, compilé, vu en jeu.** Remplace les descriptions plus anciennes de cette note pour les blocs ci-dessous. Faits par script, même style que les machines plutonium.

**Machines (30)** : `irradiation_channel`, `polonium_dissolver`, `deposition_cell`, `sublimation_furnace`, `hot_water_extractor`, `distillation_column`, `steam_cracker`, `polymerization_reactor`, `crafting_assembler`, `pattern_encoder`, `crusher`, `centrifugeuse`, `separateur`, `panneau_solaire`, `pompe_a_eau`, `battery`, `coolingpool`, `analyseur_xrf`, `calcinationfurnace`, `reprocessingplant`, `cristalliseur`, `reacteur_cuve` (CIPU), `uraniumreactor`, `pastilleuse` (encapsuleuse), `thorium_grinder`, `leaching_vat`, `precipitation_dryer`, `metallurgical_furnace`, `faconneuse`, `teleporteur`.

**Réseau UM-5** : `storage_controller` (mappings `default` éteint / `on` allumé), `storage_drive` (10 baies), `terminal`, `cell_workbench`, `io_port`, `antenne`, `import_bus` / `export_bus` / `storage_bus`, `storage_cable` + 13 formes.

- Une texture par modèle, au **même nom que le modèle** (clé `0`), clé `1` = texture animée. Exceptions : `battery_0` à `battery_5`, `centrifugeuse_off`, `teleporteur_off`, `storage_controller_on`. Les 14 câbles et les 3 bus partagent `storage_cable.png`.
- Nouvelles textures animées : `bitumen_froth`, `uranium_core_glow`, `cherenkov_pool`, `uranium_solution`, `server_core` (+ `server_core_off` fixe).
- Voyants, liquides et feux ont une émission lumineuse (`light_emission` dans le JSON), sauf batterie, centrifugeuse, téléporteur et contrôleur (un seul modèle pour plusieurs états). Un nouvel export depuis Blockbench peut perdre ce champ.
- Résolution : 16 px/unité sur les faces à texte ou détails, 8 px/unité sur les faces nues, textures de 512 à 1024.
- Contrôles par script : 0 paire de faces coplanaires, UV 0–16. Pièces inclinées non couvertes par le contrôle. Pas ouverts dans Blockbench.
- Plus utilisées : `nuclear_machines_worn`, `reacteur_inox_use`, `cristalliseur_use`, `pompe_usee`, `separateur_usee`, `thorium_machines`, `polonium_machines`, `plastic_machines`, `bus_casing` (fichiers laissés en place).
- Sources : `Documents/blockbensh/sources_modeles_2026-12-23.zip` (`.bbmodel` + planches). Anciens modèles : `_backup_modeles_blocs_2026-12-23/`.

## Câbles électriques et tuyaux refaits (2026-12-23)

Demande de Paul. **Importés, compilés, vus en jeu.** Remplacent les anciennes versions.

- **Câbles** (`electrical_cable` + 16 formes) : 4 conducteurs à gaine noire et bande orange, tenus par des cadres de barres en métal ; **gaine continue d'un bloc à l'autre, sans cuivre nu aux jonctions** (correction demandée par Paul le 2026-12-23), bornes en cuivre seulement sur le boîtier d'un bout libre ; boîtier à arêtes d'acier et panneau « danger électrique » aux coudes et croisements ; collier jaune au milieu des câbles droits.
- **Tuyaux** (`pipe` + 16 formes) : tuyau rond en cuivre patiné, brides en acier boulonnées à chaque bout, raccord à plaques boulonnées aux coudes et croisements ; manchon bleu à regards d'eau au milieu des tuyaux droits.
- Une seule texture par famille : `electrical_cable_worn.png` (896×896) et `pipe_worn.png` (640×640). Clés inchangées : `1` ou `2` selon le modèle pour les câbles, `pipe_worn` pour les tuyaux. `electrical_cable_n` (utilisé par aucun élément) n'a pas été touché.
- Contrôles par script : 0 paire de faces coplanaires, UV 0–16.
- Sources : `Documents/blockbensh/sources_cables_tuyaux_2026-12-23.zip`.

## Machines plutonium (2026-12-23)

Demande de Paul : refaire de zéro les modèles des 3 machines plutonium (avant : copies des machines polonium), chacune unique, selon [[Guide modèles et textures]]. **Importées dans le workspace, compilées et vues en jeu.**

| Modèle | Équivalent réel | Cubes | Faces | Groupes |
|---|---|---:|---:|---|
| `plutonium_purifier` | colonnes d'échange d'ions : 3 colonnes de liquide animé dans un châssis ouvert, vannes, tuyauterie cuivre, cuve de nitrate, filtre HEPA, pupitre | 197 | 853 | socle, chassis, colonnes, vannes, tuyauterie, cuve, filtration, pupitre |
| `mox_fabricator` | boîte à gants : vitre inclinée à 22,5°, 2 gants, presse à pastilles, plateau de pastilles, trémies PuO2 / UO2, tiroir de sortie | 151 | 708 | socle, sortie, plan, boite, gants, presse, plateaux, toit, tremies, filtre, arriere, voyant |
| `plutonium_foundry` | four à induction à creuset : bobines cuivre, tourillons, vérins, coulée animée dans la lingotière, hotte, armoire électrique, pile de lingots | 120 | 572 | socle, supports, creuset, coulee, lingotiere, lingots, verins, armoire, hotte, pupitre |

- Face avant = nord, une texture par machine **1024×1024** (16 px/unité, chaque face découpée à sa taille), plus `plutonium_liquid` (purificateur) et `plutonium_furnace_glow` (fonderie) animées, clé `1`. Rendu CUTOUT (vitres = pixels vides + reflets).
- Contrôles par script : 0 paire de faces coplanaires, UV 0–16, faces cachées supprimées (la partie inclinée de la boîte à gants n'est pas couverte par le contrôle, vérifiée à l'œil). Ouverts dans Blockbench 5.2.4.
- Sources : `Documents/blockbensh/plutonium_machines/<modèle>/` (`.bbmodel`, `.json`, `.json.textures`, `.png`, 3 aperçus). Anciens modèles : `_backup_modeles_plutonium_2026-12-23/` dans le workspace. `plutonium_machines.png` n'est plus utilisée.

## Machines thorium v3 (2026-12-14)

Quatre remplacements complets des modèles v2, livrés dans
`C:/Users/lolmo/Documents/blockbensh/thorium_machines_v3/` et **pas encore
importés dans le workspace**. Style concasseur : acier bleu-gris sombre, peinture
teal usée, bandes hazard ternies, rouille discrète, étiquettes pseudo-anglaises.

| Dossier | Bloc / modèle MCreator | Cubes | Groupes |
|---|---|---:|---:|
| `thorium_grinder/` | `thoriumgrinder` → `models/thorium_grinder.json` | 303 | 12 |
| `thorium_leach/` | `leachingvat` → `models/leaching_vat.json` | 230 | 11 |
| `thorium_dryer/` | `precipitationdryer` → `models/precipitation_dryer.json` | 151 | 9 |
| `thorium_furnace/` | `metallurgicalfurnace` → `models/metallurgical_furnace.json` | 381 | 11 |

- Face avant = nord, groupes en français, échelle 1 bloc = 16 unités, aucune
  modification de blockstate nécessaire.
- Contrôles : 0 paire de faces coplanaires qui se chevauchent, UV 0–16, bbox
  dans 0–16, aucune face inutile dans le JSON exporté.
- Atlas partagé `thorium_machines.png` **512×512** (32 px/unité), plus bandes
  animées **256×2048** en 8 frames : `thorium_drum` (tambour), `thorium_liquid`
  (solution de lixiviation), `thorium_furnace_glow` (bain et coulée), chacune
  avec son `.mcmeta` (frametime 2/3/4). Le séchoir n'utilise que l'atlas.
- Défaut « textures trouées » corrigé : les rayures et piqûres étaient dessinées
  en RGBA directement sur les tuiles, et les composites d'usure écrasaient
  l'alpha ; 52 622 pixels semi-transparents dans l'atlas et des trous dans les
  bandes liquide/glow. Les passes sont maintenant faites sur calque, composées
  avec `alpha_composite`, puis l'alpha est forcé à 255. **Seule la tuile verre
  de l'atlas est transparente** (fenêtres du séchoir) ; le bloc doit rester en
  rendu *cutout*.
- Livraison par dossier : `.bbmodel` (source Blockbench, textures intégrées),
  `.json` + `.json.textures` aux noms du workspace, textures + `.mcmeta`, et
  captures 720×720 `preview_front/nw/se` (+ `preview_top` pour le four).
- Import : voir `README.md` dans le dossier de livraison (sauvegarde, copie des
  `.json` dans `mcreator_true/models/`, des PNG dans `textures/block/`, import
  MCreator, mapping `0` = `thorium_machines`, `1` = drum/liquid/glow). Les
  quatre modèles seulement référencent ces textures (vérifié).

## Façonneuse (2026-12-15)

Demande de Paul : modèle Blockbench d'une **façonneuse**, machine qui fabrique
toutes les autres machines du mod — 1 bloc, **aucun état** allumé/éteint, pas de
photo de référence donc créée selon le style du mod (style concasseur sombre et
usé). Livrée dans `C:/Users/lolmo/Documents/blockbensh/faconneuse/`, **pas
encore importée dans le workspace**. **Inscriptions en anglais depuis le
2026-12-16** (demande de Paul) : plaque `SHAPER`, portes `DOOR`, décalque
`DANGER TOOL`, pupitre `UM-SHAPER` / `AUTO MODE` / `RUN STOP HOLD HOME JOG` /
`SPIN` / `LOAD`, `UM-9`, `CNC`.

- **Concept** : centre d'usinage CNC à portique (« machine-mère »), projet
  `faconneuse` Java Block/Item, 1 bloc, **276 cubes**, **9 groupes** (`Socle`,
  `Caisson`, `Portes`, `Pupitre`, `Toit`, `Côté est`, `Magasin d'outils`,
  `Côté ouest`, `Arrière`), 1363 faces texturées. Face avant = nord ; vu de
  face, l'ouest (`x = 0`) est à droite : pupitre et carrousel d'outils à
  droite, porte de service à gauche.
- **Contenu** : socle béton à plinthe hazard et boulons d'ancrage ; caisson
  peint teal usé à montants et chapeau ; deux portes coulissantes à hublots
  (scène d'usinage : table, étau, pièce cuivre, broche, fraise, arrosage,
  copeaux), poignées, charnières, plinthes et décalques ; pupitre CNC (écran
  vert, cadrans, voyants, touches RUN/STOP/HOLD/HOME/JOG, plaque `SHAPER`,
  clavier 16 touches, volant MPG, arrêt d'urgence, interrupteur à clé, tour
  lumineuse rouge/ambre/verte) ; toit (moteur de broche cylindrique en paliers,
  réservoir de liquide de coupe à jauge et chapeau inox, tuyauterie cuivre,
  armoire électrique à ailettes, caisson de filtration à grille, 4 oreilles de
  levage) ; côté est (porte de service à grande grille, jauge de niveau en
  verre à raccords cuivre, décalques) ; côté ouest (carrousel à 8 porte-outils
  avec outils inox et pointes cuivre, conduite cuivre, grille, étiquette
  `DOOR`) ; arrière (deux portes à grilles, coffret disjoncteur à levier,
  câbles caoutchouc à presse-étoupe, conduite cuivre).
- **Texture** `faconneuse` **512×512** (32 px/unité, atlas en régions : acier,
  acier sombre, peinture teal usée, béton, grille, hazard, cuivre, caoutchouc,
  graphite, verre teinté opaque, pupitre CNC 192×128, hublot 128×160,
  plaques/décalques, lampes, inox). Style concasseur : gris bleu-noir, teal
  usé, rouille discrète, rayures, bandes hazard ternies ; alpha 255 partout,
  aucune transparence.
- **Contrôles** : 0 paire de faces coplanaires de même sens (z-fighting) sur le
  JSON exporté, UV 0–16, aucun rectangle dégénéré, bbox
  0,13–15,6 × 0–15,32 × 0,3–15,6, origines des cubes centrées, texture
  embarquée identique au PNG, `textures` = `{"0":"faconneuse","particle":"faconneuse"}`,
  `.json.textures` au format `mappings.default.map`.
- **Blockbench** : ouvert, contrôlé dans Blockbench 5.2.4 (276 cubes,
  9 groupes, 1 texture), sauvegardé depuis Blockbench et exporté Java
  Block/Item (`format_version` 1.21.11, credit `Made with Blockbench`) ; les
  rotations par défaut de Blockbench pour blocs sont conservées (pas de
  `head`). Capture réelle du viewport : `capture_blockbench.png`.
- **Fichiers** dans `Documents/blockbensh/faconneuse/` : `faconneuse.bbmodel`,
  `faconneuse.json`, `faconneuse.json.textures`, `faconneuse.png`,
  `capture_blockbench.png`, aperçus 720×720 `preview_front.png`,
  `preview_3q.png`, `preview_nw.png`, `preview_se.png`, `README.md`, scripts
  `tools/texgen_faconneuse.py`, `tools/modelgen_faconneuse.py`,
  `tools/render_faconneuse.py`.
- **Pas encore importé dans le workspace, pas testé en jeu.** Aucun élément
  MCreator `Faconneuse` ni recette n'existe. À l'import : `models/faconneuse.json`
  + `.json.textures`, `textures/block/faconneuse.png` (opaque), élément bloc
  `Faconneuse` (texture principale et de particule = `faconneuse`), mapping `0`
  → `faconneuse`, face avant au nord.

## Boss et armes faits par script (2026-12-24)
- **Boss lisses** (Vaelkor, Donar, Orlogar, Vesper, Rufus) et **10 armes à feu** : modélisés par script, pas dans Blockbench. Il n'y a pas de `.bbmodel` : pour les changer, demander à Claude.
- Sources : `outils/boss_sources.zip`, `outils/armes_sources.zip` et `outils/musiques_sources.zip` dans le dossier du projet MCreator.
