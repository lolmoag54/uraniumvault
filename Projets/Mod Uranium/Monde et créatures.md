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
| Boss « Lien Thorium-Uranium » (`Thoriumboss`) | `Thoriumboss`, `Thoriumbossmort`, `ThoriumbossChaqueMiseAJourDeTickDeLentite`, `ThoriumbossQuandLentiteEstBlessee`, `ThoriumbossConditionDeLecture`, `ThoriumbossConditionDeLecture_death` | Modded Entity 3×5, 10 PV, attaque 3, vitesse 0,3, barre de boss verte, animations `idle`/`walk`/`death_sequence` ; pas de spawn naturel (`spawnThisMob: false`), œuf `thoriumboss_spawn_egg` ; à ≤5 PV, `mort` déclenche une séquence de 120 ticks puis auto-destruction (explosion de 10 dégâts dans 20 blocs, items détruits) ; aucun butin ; WIP |

Les trois sont dans l'almanach de l'[[Arbre technologique]] (touche M depuis l'écran de l'arbre) ; le boss y apparaît aussi comme nœud bonus du système Thorium.

## Minerais et blocs naturels
- Radium : objet `Rawradiumore` (« Raw radium ore », texture provisoire). L'ancien bloc `Penchblendeore` n'existe plus dans `elements/` ; aucun bloc de minerai de radium ni loot table associé pour l'instant (la pitchblende reste l'objet `Penchblende`, broyé par le concasseur)
- Uranium brut (`Rawuranium`, `RawuraniumDeepslate`)
- Fluorite (`FluoriteOre`, `DeepslateFluoriteOre`)
- Plomb (`Leadore`)
- Zicron (`ZicronOre`)

## Tags d'items (réparation)
`uranium_armor_repair_items`, `enriched_uranium_armor_armor_repair_items`, et un tag par outil (pioche, hache, pelle, houe, épée).

## Advancements (éléments existants)
`Welcometo`, `Beginrenewableenergie`, `Letthesunshine`, `Letscentrifuge`, `Weneeareactornow` (en parallèle de l'arbre technologique personnalisé).

Voir aussi [[Inventaire des éléments]].
