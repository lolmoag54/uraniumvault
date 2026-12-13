---
tags: [projet, mod-uranium, contenu]
---

# Monde et créatures

Retour : [[Mod Uranium]]

## Dimension : Radioactive Wasteland
- Élément `Radioactivewasteland` : allumeur de portail (nœud « Wasteland portal igniter » de l'arbre, système Radium).
- Fichiers de données : `dimension/radioactivewasteland.json`, `dimension_type/radioactivewasteland.json`, `timeline/radioactivewasteland_effects.json`.
- Code : `world/teleporter` (téléportation entre dimensions), `world/inventory` (menus).

## Biome : Sulfuric Wasteland
- `worldgen/biome/sulfuricwasteland.json` + arbre `sulfuricwasteland_tree` (configured et placed feature).
- Élément `Sulfuricwasteland`.

## Créatures
| Mob | Éléments | Remarques |
|---|---|---|
| Poisson-chat muté (`Poissonchatte`) | `Poissonchatte`, `PoissonchatteOnEntityTickUpdate`, `PoissonchattePlaybackCondition` (+ `_swim`) | Mob aquatique ; animations GeckoLib ; apparition via `poissonchatte_biome_modifier.json` ; œuf `poissonchatte_spawn_egg` |
| Cerf cristallin (`Crystalstag`) | `Crystalstag`, `CrystalstagConditionDeLecture_run` | Modded Entity (plus GeckoLib) ; 4 blocs de haut, 50 PV, armure 6, vitesse 0,4, attaque 3, knockback 6, résistance au knockback 3 ; montable au clic droit ; attiré par `Rawradiumore` ; apparition dans le Sulfuric Wasteland (ambient, 2–4) ; œuf `crystalstag_spawn_egg` ; immunisé feu, cactus, foudre, enclume, wither, souffle de dragon et potions |
| Boss « Lien Thorium-Uranium » (`Thoriumboss`) | `Thoriumboss`, `Thoriumbossmort`, `ThoriumbossChaqueMiseAJourDeTickDeLentite`, `ThoriumbossQuandLentiteEstBlessee`, `ThoriumbossConditionDeLecture`, `ThoriumbossConditionDeLecture_death` | Modded Entity 3×5, 10 PV, attaque 3, vitesse 0,3, barre de boss verte, animations `idle`/`walk`/`death_sequence` ; pas de spawn naturel (`spawnThisMob: false`), œuf `thoriumboss_spawn_egg` ; à ≤5 PV, `mort` déclenche une séquence de 120 ticks puis auto-destruction (10 dégâts d'explosion aux entités et objets au sol supprimés dans 40 blocs) ; butin uranium enrichi ×4 lâché 3 s après la mort ; WIP |

### Butins (2026-12-08, choix de Frivolus, compilés, non testés en jeu)
| Mob | Butin | Source |
|---|---|---|
| Poisson-chat muté | morue ×1–2 (100 %) ; déchets de fission ×1 (30 %) | `loot_table/entities/poissonchatte.json` |
| Cerf cristallin | cristal radiférent ×1–2 (50 %) | `loot_table/entities/crystalstag.json` |
| Boss Thorium | uranium enrichi ×4 (100 %) | `GameBus.bossLoot` dans `UraniumTechTree.java` |

- Les tables sont des fichiers JSON ajoutés à la main dans `src/main/resources/data/uranium/loot_table/entities/` (le champ « drop » de MCreator ne gère qu'un objet sans chance) ; le champ `mobDrop` des mobs reste vide.
- Boss : la mort scénarisée (`Thoriumbossmort`) supprime tous les objets au sol dans 40 blocs pendant quelques ticks, donc le butin tombe **3 s (60 ticks) après la mort**, à l'endroit du boss, via `GameBus.bossLoot` dans `UraniumTechTree.java` (`UraniumMod.queueServerWork`) ; pas de table de butin pour le boss, sinon il serait effacé ou donné deux fois.

Les trois sont dans l'almanach de l'[[Arbre technologique]] (touche M depuis l'écran de l'arbre) ; le boss y apparaît aussi comme nœud bonus du système Thorium.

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
