---
tags: [projet, mod-uranium, logique]
---

# Machines

Retour : [[Mod Uranium]]

Chaque machine a un élément bloc, un GUI, une procédure « OnTickUpdate » et souvent des barres de progression/énergie. Les procédures `Rc*` (préfixe « reactor control ») gèrent chaleur, eau et progression.

| Machine | Rôle | Éléments MCreator principaux |
|---|---|---|
| Concasseur (Crusher) | Broie l'uranium brut et la pitchblende | `Crusher`, `Crusherblockadded`, `CrusherOnTickUpdate`, `Crushergui`, `Crusherpowerbar`, `Crusherprogressbar`, `Crusherrecipe`, `Crucherrecipepitchblende` |
| Centrifugeuse | Sépare U-235 / U-238 à partir de l'hexafluorure | `Centrifuge`, `CentrifugeBlockAdded`, `CentrifugeOnTickUpdate`, `Centrifugegui`, `Centrifugeenergyprocedure`, `Progressbarcentrifugegui`, `Uraniumcentrifugerecipe` |
| Séparateur (Splitter) | Poudre → concentré + résidu (FE + chaleur + eau) | `Splitter`, `Splittergui`, `Rcsplit*` |
| Unité de traitement industrielle (CIPU) | Concentré radiférent, silicium | `Closedindustrialprocessingunit`, `Cipugui`, `Rcciputick`, `Rcciputprogress` |
| Cristalliseur | Cristaux radiférents | `Crystallizer`, `Crystallizergui`, `Rcxtaltick`, `Rcxtalprogress`, `Crystaliserbase` |
| Bassin de refroidissement | Refroidit les barres usagées | `Coolingpool`, `Coolingpoolgui`, `Coolingpoolrecipe`, `Rcpooltick`, `Rcpoolprogress`, `Rcpoolwater` |
| Usine de retraitement | PUREX : plutonium + déchets | `Reprocessingplant`, `Reprocessingplantgui`, `Reprocessingplantrecipe`, `Rcreptick`, `Rcrepprogress`, `Rcreppower` |
| Purificateur de plutonium (2026-12-23) | Nitrate → composé purifié + déchets | `Plutoniumpurifier`, `…gui`, `…tick`, `…progress` (modèle `plutonium_purifier`) |
| Fabricateur MOX (2026-12-23) | PuO2 + UO2 → 2 pastilles MOX | `Moxfabricator`, `…gui`, `…tick`, `…progress` (modèle `mox_fabricator`) |
| Fonderie de plutonium (2026-12-23) | Composant endgame + poudre de blaze → lingot de Pu-239 | `Plutoniumfoundry`, `…gui`, `…tick`, `…progress` (modèle `plutonium_foundry`) |
| Four de calcination | Composé de plutonium purifié → PuO2 | `Calcinationfurnace`, `Calcinationfurnacegui`, `Calcinationfurnacerecipe` |
| Table de craft en plomb | Station de craft dédiée | `Leadcraftingtable`, `LeadcraftingtableGui`, `LeadcraftingtableOnTickUpdate`, `Leadcraftingtablerecipe` |
| Pompe à eau | Alimente le refroidissement | `Waterpump`, `Waterpumprecipe`, `Rcpumptick` |
| Réacteur | Fission, voir [[Réacteur]] | `Reactor`, `Reactorcontrolgui`, … |
| Encapsulating unit | Capsule vide + cristal radiférent → capsule radiférente (`Rdiderouscapsule`), FE | `Encapsulatingunit` (bloc), `Encapsulatingunitgui`, `Rcencapprogress`, `Rcencaptick` ; 30 FE/tick, 5 s, 20 000 FE max, propriété `encapsulating` |
| Analyseur XRF | Capsule radiférente → capsule valide (`Radiferouscapsuleanalysed`) ou invalide + rapport valide/invalide, FE | `XRFanalyser` (bloc, dureté 4 depuis le 2026-12-03), `XRFanalysergui`, `Rcxrfprogress`, `Rcxrftick` ; 40 FE/tick, 5 s, 20 000 FE max, propriété `analysing`, 60 % valide (`Radiferouscapsuleanalysed` en sortie 1), 40 % invalide (`Invalidradiferouscapsule` en sortie 2), sans rapports dans la version actuelle de Paul (`random(1,10) ≤ 6`) ; test des sorties corrigé par Paul (slots 1 et 2, vérifié dans `RcxrftickProcedure.java` le 2026-11-30), la machine démarre sorties vides |
| Façonneuse (Shaper) | Craft de toutes les machines et utilitaires en grille 5×5, avec FE | `Shaper` (bloc), `Shapergui`, `ShaperLogic` (code verrouillé), `Rcshaperprogress` ; 41 recettes, 20–128 FE/tick, propriété `shaping` 0–100 |

## Machines thorium (2026-12-09, sans énergie)
Modèles Blockbench v2 (nuit du 09/12, inspirés de vraies machines : broyeur à boulets, cuve de lixiviation agitée, étuve à plateaux, four à arc électrique ; 26 à 34 cubes) `thorium_grinder`, `leaching_vat`, `precipitation_dryer`, `metallurgical_furnace` (atlas `thorium_machines.png` 256×256 + textures animées `thorium_drum`, `thorium_liquid`, `thorium_furnace_glow` ; `thorium_rollers` n'est plus utilisée), rotation horizontale, transparence CUTOUT. Procédures sur le modèle de `Siliciumcraft` sans énergie : produit 1 par cycle, propriété entière remise à 0 quand l'entrée manque.
| Machine | Slots | Cycle | Éléments |
|---|---|---|---|
| Broyeur à thorium | 0 = thorium brut ou sable de monazite → 1 = concentré | 100 ticks | `Thoriumgrinder`, `Thoriumgrindergui`, `Thgrindtick`, `Thgrindprogress` (propriété `grinding`) |
| Cuve de lixiviation | 0 = concentré, 1 = réactif → 2 = solution | 160 ticks | `Leachingvat`, `Leachingvatgui`, `Thleachtick`, `Thleachprogress` (`leaching`) |
| Séchoir de précipitation | 0 = solution → 1 = oxyde | 120 ticks | `Precipitationdryer`, `Precipitationdryergui`, `Thdrytick`, `Thdryprogress` (`drying`) |
| Four métallurgique | 0 = oxyde, 1 = charbon / charbon de bois → 2 = lingot | 200 ticks | `Metallurgicalfurnace` (lumière 3), `Metallurgicalfurnacegui`, `Thsmelttick`, `Thsmeltprogress` (`smelting`) |

## Façonneuse (Shaper) (livrée le 2026-12-18)
Bloc `Shaper` (modèle `faconneuse`, voir [[Modèles Blockbench]]) : assemble toutes les autres machines en grille **5×5** avec de l'énergie.

- **Bloc `Shaper`** : inventaire **26 slots** (25 entrées `0–24` + 1 sortie `25`), pile 64, inventaire lâché et comparateur activés, énergie **20 000 FE** (200 FE/tick max en réception et en extraction), propriété entière `shaping` (0–100), ouvre `Shapergui` au clic droit ; aucun `onTickUpdate` (toute la logique est dans `ShaperLogic`).
- **GUI `Shapergui`** (280×240, texture `shapergui.png`) : 25 cases d'entrée **sans restriction** (IDs 0–24), 1 case de sortie (ID 25), flèche de progression `rc_arrow.png` (9 images, procédure `Rcshaperprogress`), barre FE `rc_bar_energy.png` (21 images, procédure `Rcreppower`), labels `SHAPER` et `FE` (clés `gui.uranium.shapergui.label_title` / `label_fe`), inventaire joueur avec `inventoryOffsetX: 0`, `inventoryOffsetY: 39`.
- **Procédure `Rcshaperprogress`** : clone de `Rcxrfprogress` lisant la propriété `shaping`.
- **Code verrouillé `ShaperLogic`** (`src/main/java/net/mcreator/uranium/ShaperLogic.java`) : table des 41 recettes, consommation FE et progression ; ne dépend pas des classes générées (`Container`, énergie par `Capabilities.Energy.BLOCK` via `ILevelExtension.getCapability`, propriété et bloc retrouvés par nom de registre `uranium:shaper` / `shaping`). Les Façonneuses sont suivies par `ChunkEvent.Load`, `BlockEvent.NeighborNotifyEvent` et `LevelTickEvent.Post`.

## Machines plastique (2026-12-14, ticket UM-8)
Même principe que les machines polonium (procédures générées, propriété 0–100, tickRate pour la durée, FE retiré à chaque pas, `Crusherblockadded`, barre `Rcreppower`). Modèles provisoires = machines thorium sur l'atlas ambre `plastic_machines.png` (+ `plastic_drum`, `plastic_liquid`, `plastic_furnace_glow` animées).
| Machine | Slots | FE / tickRate / durée | Éléments |
|---|---|---|---|
| Extracteur à eau chaude (`hot_water_extractor`) | 0 sable bitumineux → 1 bitume + 2 sable | 20 par pas / 2 / ~10 s | `Hotwaterextractor`, `Hotwaterextractorgui` (`rc_m_plextract`), `Hotwaterextractortick`, `Hotwaterextractorprogress`, propriété `extracting` |
| Colonne de distillation (`distillation_column`) | 0 bitume → 1 naphta + 2 résidu lourd | 40 / 3 / ~15 s | `Distillationcolumn`, `Distillationcolumngui` (`rc_m_pldistill`), `…tick`, `…progress`, propriété `distilling` |
| Vapocraqueur (`steam_cracker`) | 0 naphta + 1 fiole d'eau → 2 éthylène | 80 / 2 / ~10 s | `Steamcracker`, `Steamcrackergui` (`rc_m_plcrack`), `…tick`, `…progress`, propriété `cracking` |
| Réacteur de polymérisation (`polymerization_reactor`) | 0 éthylène + 1 catalyseur → 2 granulés ×4 | 30 / 3 / ~15 s | `Polymerizationreactor`, `Polymerizationreactorgui` (`rc_m_plpoly`), `…tick`, `…progress`, propriété `polymerizing` |

## Machines polonium (2026-12-13, ticket UM-7)
Modèles provisoires = copies des machines thorium sur l'atlas violet `polonium_machines.png` (+ `polonium_drum`, `polonium_liquid`, `polonium_furnace_glow` animées). Procédures générées sur le modèle de `Rcencaptick` : entrées présentes + sorties libres (vide ou même objet, ≤ 63) → +1 sur la propriété à chaque appel, à 100 : consomme, produit, remet à 0 ; sinon remise à 0. Les machines FE retirent leur FE à chaque pas et ont `Crusherblockadded` (câbles) ; barre FE `Rcreppower`.
| Machine | Slots | FE / tickRate / durée | Éléments |
|---|---|---|---|
| Canal d'irradiation (modèle `irradiation_channel`) | 0 cible de bismuth → 1 cible irradiée | aucun (réacteur voisin qui brûle, `rcDepth < 15`, pas de SCRAM) / 12 / ~60 s | `Irradiationchannel`, `Irradiationchannelgui` (fond `rc_m_poirr`, emblème « 84 Po »), `Irradiationchanneltick`, `Irradiationchannelprogress`, propriété `irradiating` |
| Dissolveur de cibles (`polonium_dissolver`) | 0 cible irradiée + 1 acide nitrique → 2 nitrate Bi/Po | 40 par pas / 2 / ~10 s | `Poloniumdissolver`, `Poloniumdissolvergui` (`rc_m_podiss`), `Poloniumdissolvertick`, `Poloniumdissolverprogress`, propriété `dissolving` |
| Cellule de dépôt (`deposition_cell`) | 0 nitrate + 1 lingot de cuivre → 2 cuivre plaqué | 30 par pas / 3 / ~15 s | `Depositioncell`, `Depositioncellgui` (`rc_m_podep`), `Depositioncelltick`, `Depositioncellprogress`, propriété `plating` |
| Four de sublimation sous vide (`sublimation_furnace`) | 0 cuivre plaqué → 1 lingot de polonium + 2 lingot de cuivre | 120 par pas / 2 / ~10 s | `Sublimationfurnace`, `Sublimationfurnacegui` (`rc_m_posubl`), `Sublimationfurnacetick`, `Sublimationfurnaceprogress`, propriété `subliming` |

## Fonctionnement vérifié dans le code
### Façonneuse
- À chaque tick serveur, `ShaperLogic` cherche une recette dont le **motif 5×5 exact** correspond aux 25 slots (même objet dans chaque case requise, cases `-` vides ; la quantité au-delà de 1 dans une entrée est ignorée) et dont la sortie est vide ou déjà du même objet avec la place nécessaire (limite 64).
- Si la recette est valide, la sortie compatible et l'énergie ≥ `energyPerTick` : retire le coût en FE du stockage du bloc, augmente `shaping` de `progressPerTick` ; à 100, consomme **1 objet par case requise**, ajoute la sortie (×1 à ×8) et remet `shaping` à 0.
- Sinon (aucune recette, sortie incompatible ou pleine, énergie insuffisante) : `shaping` retombe immédiatement à 0.
- Durées : +5 par tick → 20 ticks (1 s) ; +2 → 50 ticks (2,5 s) ; +1 → 100 ticks (5 s). Coût par cycle : 400 à 12 800 FE.
- 41 recettes : 29 machines et utilitaires (dont câbles, tuyaux et batterie), 10 éléments de stockage, `Teleporteur` et `Leadcraftingtable`. Détail des motifs, coûts et durées dans [[Recettes des machines]].

### Concasseur
- Slot 0 = entrée. Uranium brut (normal ou deepslate) → `CrusherrecipeProcedure` ; pitchblende → `Crucherrecipepitchblende` ; sinon l'état `crushing` retombe à 0.
- Appelle `RcthermalcrusherProcedure` (chaleur de la machine) à chaque tick.

### Centrifugeuse
- Slot 0 = hexafluorure d'uranium ; il faut au moins **1000 FE** stockés, sinon l'état `on` passe à faux.
- Quand l'état `centrifugation` atteint **400**, la machine retire **10 000** d'énergie.
- Appelle `RcthermalcentrifugeProcedure` (chaleur) à chaque tick.
- Slot vide : `centrifugation` = 0 et `on` = faux.

## À compléter plus tard
- Les recettes de toutes les machines (entrées, sorties, slots, FE, durée) sont dans [[Recettes des machines]]. Le « U » du GUI du retraitement est de l'uranium appauvri (×2), ce qui règle le doute précédent.
- Reste à lire : `Poudreradiferecraft` et `Siliciumcraft` (sorties de la CIPU).
- Presse hydraulique et générateur à charbon : éléments fournis dans `presse_hydraulique_et_generateur_charbon_mcreator.zip` ; aucun élément correspondant n'apparaît dans `elements/` pour l'instant (voir [[Systèmes techniques]]).

Voir aussi [[Énergie]], [[Fluides et tuyaux]], [[Inventaire des éléments]].
