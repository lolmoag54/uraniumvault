---
tags: [projet, mod-uranium, logique]
---

# Recettes des machines

Retour : [[Mod Uranium]] · [[Fiche rapide]] · Contexte : [[Machines]], [[Chaîne uranium]]

Données lues dans le code du workspace (`*recipe`, `Rc*tick`, `CentrifugeOnTickUpdate`). Une « progression » est une propriété de bloc entière qui monte à chaque appel du tick ; la durée en secondes suppose **1 appel par tick du jeu (20 par seconde)**, à vérifier dans le réglage de tick de chaque bloc.

## Tableau de synthèse
| Machine | Entrées (slot) | Sorties (slot) | FE | Progression | Durée |
|---|---|---|---|---|---|
| Concasseur | minerai d'uranium brut → ; pitchblende → (0) | uranium concassé ×2 ; poudre de pitchblende ×0 ou ×1 (1) | voir anomalies | `crushing` +5 par tick jusqu'à 100 | 20 ticks, 1 s |
| Centrifugeuse | hexafluorure d'uranium (0) | appauvri (2) à chaque cycle ; enrichi (1) en plus avec 20 % de chance | ≥ 1000 stocké, 10 000 retirés par cycle | `centrifugation` +10 par tick jusqu'à 400 | 40 ticks, 2 s |
| Séparateur | poudre de pitchblende (0) | concentré de pitchblende ×1 (1) + résidu rocheux ×1 (2) | 20 par tick | `separating` +1 jusqu'à 100 | 100 ticks, 5 s |
| CIPU | concentré de pitchblende ou sable (0) | concentré radiférent ×1 ou silicium ×1 (1) | 30 par tick | `processing` +1 jusqu'à 80 | 80 ticks, 4 s |
| Cristalliseur | base de cristalliseur (0) + concentré radiférent liquéfié (1) | cristal radiférent ×1 (2) | 25 par tick | `crystallizing` +1 jusqu'à 120 | 120 ticks, 6 s |
| Bassin de refroidissement | barre de combustible usagée (0) | barre usagée refroidie (1) | 128 par tick | `rcCool` +1 jusqu'à 600 (propriété `cooling` = rcCool ÷ 6) | 600 ticks, 30 s |
| Usine de retraitement | barre refroidie (0) + acide nitrique (1) + solvant TBP (2) | nitrate de plutonium ×1 (3) + **uranium appauvri ×2** (4) + déchets de fission ×1 (5) | 128 par tick | `reprocessing` +1 jusqu'à 100 | 100 ticks, 5 s |
| Purificateur de plutonium (2026-12-23) | nitrate de plutonium (0) | composé purifié ×1 (1) + déchets de fission ×1 (2) | 60 par pas (~6 060) | `purifying` +1 jusqu'à 100, tickRate 2 | ~202 ticks, ~10 s |
| Fabricateur MOX (2026-12-23) | dioxyde de plutonium (0) + dioxyde d'uranium (1) | pastille MOX ×2 (2) | 80 par pas (~8 080) | `blending` +1 jusqu'à 100, tickRate 3 | ~303 ticks, ~15 s |
| Fonderie de plutonium (2026-12-23) | composant endgame (0) + poudre de blaze (1) | lingot de plutonium 239 ×1 (2) | 160 par pas (~16 160) | `forging` +1 jusqu'à 100, tickRate 3 | ~303 ticks, ~15 s |
| Four de calcination | composé de plutonium purifié (0) + acide oxalique (1) | dioxyde de plutonium ×1 (2) | 128 par tick | `calcining` +1 jusqu'à 100 | 100 ticks, 5 s |
| Extracteur à eau chaude (plastique) | sable bitumineux (0) | bitume ×1 (1) + sable ×1 (2) | 20 par pas (~2 020) | `extracting`, tickRate 2 | ~10 s |
| Colonne de distillation (plastique) | bitume (0) | naphta ×1 (1) + résidu lourd ×1 (2) | 40 par pas (~4 040) | `distilling`, tickRate 3 | ~15 s |
| Vapocraqueur (plastique) | naphta (0) + fiole d'eau (1) | éthylène ×1 (2) | 80 par pas (~8 080) | `cracking`, tickRate 2 | ~10 s |
| Réacteur de polymérisation (plastique) | éthylène (0) + catalyseur (1) | granulés de PE ×4 (2) | 30 par pas (~3 030) | `polymerizing`, tickRate 3 | ~15 s |
| Canal d'irradiation (polonium) | cible de bismuth (0) | cible irradiée ×1 (1) | aucun, réacteur voisin en marche | `irradiating` +1 jusqu'à 100, tickRate 12 | ~1 212 ticks, ~60 s |
| Dissolveur (polonium) | cible irradiée (0) + acide nitrique (1) | nitrate bismuth-polonium ×1 (2) | 40 par pas (~4 040 par cycle) | `dissolving` +1 jusqu'à 100, tickRate 2 | ~202 ticks, ~10 s |
| Cellule de dépôt (polonium) | nitrate (0) + lingot de cuivre (1) | cuivre plaqué de polonium ×1 (2) | 30 par pas (~3 030 par cycle) | `plating` +1 jusqu'à 100, tickRate 3 | ~303 ticks, ~15 s |
| Four de sublimation (polonium) | cuivre plaqué (0) | lingot de polonium ×1 (1) + lingot de cuivre ×1 (2) | 120 par pas (~12 120 par cycle) | `subliming` +1 jusqu'à 100, tickRate 2 | ~202 ticks, ~10 s |

Chaque cycle consomme 1 unité de chaque entrée. Une machine ne travaille que si ses sorties sont vides ou du bon objet et sous 64 (62 quand elle ajoute 2).

## Énergie par cycle complet (calculée)
Séparateur 2000 FE · CIPU 2400 FE · cristalliseur 3000 FE · retraitement 12 800 FE · calcination 12 800 FE · bassin 76 800 FE · centrifugeuse 10 000 FE.

## Détails utiles
- **Concasseur** : la recette uranium brut ajoute **2** concassés ; la recette pitchblende ajoute `nextDouble(0, 2)` converti en entier, soit **0 ou 1** poudre (environ 50 % de chance de ne rien obtenir) tout en consommant l'entrée.
- **Centrifugeuse** : tirage `random(1, 10) ≤ 2`, soit 20 % de cycles avec un enrichi en plus. Elle utilise la propriété booléenne `on` (vraie tant qu'il y a de l'hexafluorure). Sa chaleur existe dans le code (`Rcthermalcentrifuge`), mais le GUI n'a qu'une barre FE.
- **Bassin** : consomme aussi de l'eau : `rcWater` doit être ≥ 1 et baisse de **0,02 par tick**, donc 12 d'eau par barre. Il s'initialise avec `rcFluid` = vrai, `rcSink` = vrai, `rcCap` = 4000 (voir [[Fluides et tuyaux]]). Propriété d'affichage `water` = rcWater ÷ 200. Il n'utilise pas la chaleur commune `Rcmachinethermal`.
- **Retraitement** : l'« U » du GUI est de l'**uranium appauvri** (×2). Les sorties 3, 4, 5 correspondent aux étiquettes Pu, U, Waste.
- **Cristalliseur** : l'ordre des slots est base en 0 et concentré liquéfié en 1.
- **CIPU** : `Poudreradiferecraft` (concentré de pitchblende → concentré radiférent) et `Siliciumcraft` (sable → silicium) sont appelées par `Rcciputick` selon le contenu du slot 0.
- Recettes de craft, alambic, forge et anomalies de craft : [[Recettes de craft]].

## Propriétés de bloc par machine (pour les procédures de GUI)
| Machine | Propriétés entières | Autres |
|---|---|---|
| Concasseur | `crushing` (0–100) | |
| Centrifugeuse | `centrifugation` (0–400) | `on` (booléen) |
| Séparateur | `separating` (0–100), `heat` (0–20), `water` (0–20) | `rcHeat`, `rcWater`, `rcWorking`, `rcHot` |
| CIPU | `processing` (0–80) | |
| Cristalliseur | `crystallizing` (0–120) | |
| Bassin | `cooling` (0–100), `water` (0–20) | `rcCool`, `rcWater`, `rcPInit` |
| Retraitement | `reprocessing` (0–100) | |
| Calcination | `calcining` (0–100) | |
| Façonneuse (Shaper) | `shaping` (0–100) | énergie 20 000 FE (200 FE/tick max), 26 cases (0–24 entrées, 25 sortie) |

Voir [[Guide modèles et textures]] pour la façon de transformer ces valeurs en images de barres.

## Façonneuse (Shaper) : ANCIENNE version, 41 recettes (2026-12-18)
> **Remplacée le 2026-12-19** par la v2 (43 recettes, GUI et logique refaits) : voir [[Façonneuse (Shaper)]]. Le tableau ci-dessous est conservé pour l'historique ; ses identifiants `radiocraft:` viennent de la copie renommée du workspace (voir le [[Journal]] du 2026-12-18) ; dans `mcreator_true`, le mod id est `uranium`.
Grille à 25 cases (motif exact : chaque case `-` doit être vide, chaque case nommée doit contenir au moins 1 objet du bon type ; le surplus au-delà de 1 dans une case n'est pas consommé). Une recette ne démarre que si la sortie est vide ou déjà du même objet avec la place nécessaire (limite 64). Chaque tick tant que la recette correspond et que le bloc a assez de FE : retrait de `FE/tick` et progression de `Progr./tick` ; à 100, 1 objet est retiré par case requise, la sortie est ajoutée (×Qté) et `shaping` revient à 0. Sinon `shaping` retombe à 0. La sortie tire ses composants (`ItemStack.isSameItemSameComponents`).

Légende : `Cu` cuivre · `R` redstone · `A` acier · `Fe` fer · `Pb` lingot de plomb · `Th` lingot de thorium · `V` verre · `BA` béton armé · `Brique` briques · `Proc` processeur · `Tuyau` tuyau de refroidissement · `HFour` haut fourneau · `Four` fourneau · `Chaudron` chaudron · `Établi` table de craft · `Pist` piston · `PistC` piston collant · `Tailleur` tailleur de pierre · `Silex` silex · `Lave` seau de lave · `Eau` seau d'eau · `Seau` seau vide · `Zi` zicronium · `Centri` centrifugeuse · `Coffre` coffre · `Enton` entonnoir · `DRAM` DRAM · `CM` carte mère · `RAM` RAM · `UC` unité centrale · `Perle` perle de l'ender · `Quartz` quartz · `BlocR` bloc de redstone · `CS` câble de stockage · `Vitre` vitre (`glass_pane`).

| Sortie (`id`) | Qté | FE/tick | Progr./tick | Durée | FE/cycle | Motif 5×5 |
|---|---:|---:|---:|---:|---:|---|
| Cable (`radiocraft:cable`) | 6 | 20 | 5 | 20 ticks (1 s) | 400 | `- Cu Cu Cu -`<br>`Cu R Cu R Cu`<br>`Cu Cu R Cu Cu`<br>`Cu R Cu R Cu`<br>`- Cu Cu Cu -` |
| Coolantpipe (`radiocraft:coolantpipe`) | 6 | 20 | 5 | 20 ticks (1 s) | 400 | `- A Cu A -`<br>`A Fe A Fe A`<br>`Cu A R A Cu`<br>`A Fe A Fe A`<br>`- A Cu A -` |
| StorageCable (`radiocraft:storage_cable`) | 8 | 32 | 5 | 20 ticks (1 s) | 640 | `- - Pb - -`<br>`- Pb Cu Pb -`<br>`Pb Cu R Cu Pb`<br>`- Pb Cu Pb -`<br>`- - Pb - -` |
| Grossebatterie (`radiocraft:grossebatterie`) | 1 | 40 | 2 | 50 ticks (2,5 s) | 2000 | `A Cu Pb Cu A`<br>`Cu A Pb A Cu`<br>`Pb Cu BlocR Cu Pb`<br>`Cu A Pb A Cu`<br>`A Cu Pb Cu A` |
| Leadcraftingtable (`radiocraft:leadcraftingtable`) | 1 | 40 | 2 | 50 ticks (2,5 s) | 2000 | `Pb A Pb A Pb`<br>`A Pb A Pb A`<br>`Pb A Établi A Pb`<br>`A Pb A Pb A`<br>`Pb A Pb A Pb` |
| Solarpanel (`radiocraft:solarpanel`) | 1 | 40 | 2 | 50 ticks (2,5 s) | 2000 | `A Cu A Cu A`<br>`Cu V V V Cu`<br>`A Quartz R Quartz A`<br>`Cu A A A Cu`<br>`A Cu A Cu A` |
| Waterpump (`radiocraft:waterpump`) | 1 | 40 | 2 | 50 ticks (2,5 s) | 2000 | `A Cu A Cu A`<br>`Cu Fe A Fe Cu`<br>`A A Tuyau A A`<br>`Cu Fe R Fe Cu`<br>`A Cu A Cu A` |
| Windturbine (`radiocraft:windturbine`) | 1 | 40 | 2 | 50 ticks (2,5 s) | 2000 | `A Cu A Cu A`<br>`Cu - A - Cu`<br>`A A Cu A A`<br>`Cu - Th - Cu`<br>`A Cu A Cu A` |
| CellWorkbench (`radiocraft:cell_workbench`) | 1 | 64 | 1 | 100 ticks (5 s) | 6400 | `A Cu Proc Cu A`<br>`Cu A A A Cu`<br>`Proc A Établi A Proc`<br>`Cu A A A Cu`<br>`A Cu Proc Cu A` |
| Closedindustrialprocessingunit (`radiocraft:closedindustrialprocessingunit`) | 1 | 64 | 1 | 100 ticks (5 s) | 6400 | `A Cu A Cu A`<br>`Cu A Proc A Cu`<br>`A V Four V A`<br>`Cu A A A Cu`<br>`A Cu A Cu A` |
| Crusher (`radiocraft:crusher`) | 1 | 64 | 1 | 100 ticks (5 s) | 6400 | `A BA A BA A`<br>`BA A Pist A BA`<br>`A Th Tailleur Th A`<br>`BA A A A BA`<br>`A BA A BA A` |
| Crystallizer (`radiocraft:crystallizer`) | 1 | 64 | 1 | 100 ticks (5 s) | 6400 | `A V Pb V A`<br>`V V V V V`<br>`Pb A Chaudron A Pb`<br>`V A R A V`<br>`A V Pb V A` |
| Hotwaterextractor (`radiocraft:hotwaterextractor`) | 1 | 64 | 1 | 100 ticks (5 s) | 6400 | `A Fe A Fe A`<br>`Fe A Seau A Fe`<br>`A Tuyau Four Tuyau A`<br>`Fe A Proc A Fe`<br>`A Fe A Fe A` |
| Leachingvat (`radiocraft:leachingvat`) | 1 | 64 | 1 | 100 ticks (5 s) | 6400 | `Fe Pb Fe Pb Fe`<br>`Pb Fe V Fe Pb`<br>`Fe Fe Chaudron Fe Fe`<br>`Pb Fe Cu Fe Pb`<br>`Fe Pb Fe Pb Fe` |
| Precipitationdryer (`radiocraft:precipitationdryer`) | 1 | 64 | 1 | 100 ticks (5 s) | 6400 | `Brique Fe Brique Fe Brique`<br>`Fe Fe V Fe Fe`<br>`Brique V Four V Brique`<br>`Fe Brique Brique Brique Fe`<br>`Brique Fe Brique Fe Brique` |
| Splitter (`radiocraft:splitter`) | 1 | 64 | 1 | 100 ticks (5 s) | 6400 | `A Pb A Pb A`<br>`Pb A V A Pb`<br>`A Th Pist Th A`<br>`Pb A Chaudron A Pb`<br>`A Pb A Pb A` |
| Thoriumgrinder (`radiocraft:thoriumgrinder`) | 1 | 64 | 1 | 100 ticks (5 s) | 6400 | `Fe A Fe A Fe`<br>`A Fe Pist Fe A`<br>`Fe Silex Tailleur Silex Fe`<br>`A Fe Fe Fe A`<br>`Fe A Fe A Fe` |
| Calcinationfurnace (`radiocraft:calcinationfurnace`) | 1 | 80 | 1 | 100 ticks (5 s) | 8000 | `BA A BA A BA`<br>`A BA A BA A`<br>`BA A HFour A BA`<br>`A BA A BA A`<br>`BA A BA A BA` |
| Centrifuge (`radiocraft:centrifuge`) | 1 | 80 | 1 | 100 ticks (5 s) | 8000 | `A Cu A Cu A`<br>`Cu A V A Cu`<br>`A Th R Th A`<br>`Cu A BA A Cu`<br>`A Cu A Cu A` |
| Coolingpool (`radiocraft:coolingpool`) | 1 | 80 | 1 | 100 ticks (5 s) | 8000 | `BA Fe BA Fe BA`<br>`Fe BA A BA Fe`<br>`BA BA Eau BA BA`<br>`Fe BA BA BA Fe`<br>`BA Fe BA Fe BA` |
| Depositioncell (`radiocraft:depositioncell`) | 1 | 80 | 1 | 100 ticks (5 s) | 8000 | `A BA A BA A`<br>`BA A Cu A BA`<br>`A V Proc V A`<br>`BA A Cu A BA`<br>`A BA A BA A` |
| Distillationcolumn (`radiocraft:distillationcolumn`) | 1 | 80 | 1 | 100 ticks (5 s) | 8000 | `A V A V A`<br>`V A Tuyau A V`<br>`A A Chaudron A A`<br>`V A Proc A V`<br>`A V A V A` |
| Encapsulatingunit (`radiocraft:encapsulatingunit`) | 1 | 80 | 1 | 100 ticks (5 s) | 8000 | `A Pb A Pb A`<br>`Pb A Pist A Pb`<br>`A V Proc V A`<br>`Pb A A A Pb`<br>`A Pb A Pb A` |
| ExportBus (`radiocraft:export_bus`) | 1 | 80 | 1 | 100 ticks (5 s) | 8000 | `A Cu Proc Cu A`<br>`Cu A Enton A Cu`<br>`Proc Enton Pist Enton Proc`<br>`Cu A R A Cu`<br>`A Cu Proc Cu A` |
| ImportBus (`radiocraft:import_bus`) | 1 | 80 | 1 | 100 ticks (5 s) | 8000 | `A Cu Proc Cu A`<br>`Cu A Enton A Cu`<br>`Proc Enton PistC Enton Proc`<br>`Cu A R A Cu`<br>`A Cu Proc Cu A` |
| IoPort (`radiocraft:io_port`) | 1 | 80 | 1 | 100 ticks (5 s) | 8000 | `A Cu A Cu A`<br>`Cu A Enton A Cu`<br>`A DRAM CM DRAM A`<br>`Cu A Enton A Cu`<br>`A Cu A Cu A` |
| Irradiationchannel (`radiocraft:irradiationchannel`) | 1 | 80 | 1 | 100 ticks (5 s) | 8000 | `BA A BA A BA`<br>`A BA Pb BA A`<br>`BA Pb Zi Pb BA`<br>`A BA Pb BA A`<br>`BA A BA A BA` |
| Metallurgicalfurnace (`radiocraft:metallurgicalfurnace`) | 1 | 80 | 1 | 100 ticks (5 s) | 8000 | `Brique A Brique A Brique`<br>`A Brique Fe Brique A`<br>`Brique Brique HFour Brique Brique`<br>`A Brique Lave Brique A`<br>`Brique A Brique A Brique` |
| Poloniumdissolver (`radiocraft:poloniumdissolver`) | 1 | 80 | 1 | 100 ticks (5 s) | 8000 | `A Pb A Pb A`<br>`Pb A V A Pb`<br>`A V Chaudron V A`<br>`Pb A Proc A Pb`<br>`A Pb A Pb A` |
| Polymerizationreactor (`radiocraft:polymerizationreactor`) | 1 | 80 | 1 | 100 ticks (5 s) | 8000 | `A Fe A Fe A`<br>`Fe A V A Fe`<br>`A Tuyau Pist Tuyau A`<br>`Fe A Proc A Fe`<br>`A Fe A Fe A` |
| Steamcracker (`radiocraft:steamcracker`) | 1 | 80 | 1 | 100 ticks (5 s) | 8000 | `A Cu A Cu A`<br>`Cu A Tuyau A Cu`<br>`A Brique HFour Brique A`<br>`Cu A Proc A Cu`<br>`A Cu A Cu A` |
| StorageBus (`radiocraft:storage_bus`) | 1 | 80 | 1 | 100 ticks (5 s) | 8000 | `A Cu Proc Cu A`<br>`Cu A Coffre A Cu`<br>`Proc Coffre Pist Coffre Proc`<br>`Cu A R A Cu`<br>`A Cu Proc Cu A` |
| StorageDrive (`radiocraft:storage_drive`) | 1 | 80 | 1 | 100 ticks (5 s) | 8000 | `A Cu A Cu A`<br>`Cu A DRAM A Cu`<br>`A CS CM CS A`<br>`Cu A DRAM A Cu`<br>`A Cu A Cu A` |
| StorageTerminal (`radiocraft:storage_terminal`) | 1 | 80 | 1 | 100 ticks (5 s) | 8000 | `A Cu A Cu A`<br>`Cu A Vitre A Cu`<br>`A Proc RAM Proc A`<br>`Cu A CS A Cu`<br>`A Cu A Cu A` |
| Sublimationfurnace (`radiocraft:sublimationfurnace`) | 1 | 80 | 1 | 100 ticks (5 s) | 8000 | `A BA A BA A`<br>`BA A Pb A BA`<br>`A Pb HFour Pb A`<br>`BA A Proc A BA`<br>`A BA A BA A` |
| WirelessAccessPoint (`radiocraft:wireless_access_point`) | 1 | 80 | 1 | 100 ticks (5 s) | 8000 | `A Cu Perle Cu A`<br>`Cu A Proc A Cu`<br>`A Proc CS Proc A`<br>`Cu A Proc A Cu`<br>`A Cu Perle Cu A` |
| XRFanalyser (`radiocraft:xr_fanalyser`) | 1 | 80 | 1 | 100 ticks (5 s) | 8000 | `A Cu A Cu A`<br>`Cu A V A Cu`<br>`A Pb Proc Pb A`<br>`Cu A R A Cu`<br>`A Cu A Cu A` |
| Reactor (`radiocraft:reactor`) | 1 | 128 | 1 | 100 ticks (5 s) | 12800 | `BA A BA A BA`<br>`A BA Pb BA A`<br>`BA Pb Zi Pb BA`<br>`A BA Tuyau BA A`<br>`BA A BA A BA` |
| Reprocessingplant (`radiocraft:reprocessingplant`) | 1 | 128 | 1 | 100 ticks (5 s) | 12800 | `A Pb A Pb A`<br>`Pb A BA A Pb`<br>`A Zi Centri Zi A`<br>`Pb A BA A Pb`<br>`A Pb A Pb A` |
| StorageController (`radiocraft:storage_controller`) | 1 | 128 | 1 | 100 ticks (5 s) | 12800 | `A Cu A Cu A`<br>`Cu A Proc A Cu`<br>`A CM UC CM A`<br>`Cu A Proc A Cu`<br>`A Cu A Cu A` |
| Teleporteur (`radiocraft:teleporteur`) | 1 | 128 | 1 | 100 ticks (5 s) | 12800 | `A DRAM A DRAM A`<br>`DRAM A Perle A DRAM`<br>`A Perle UC Perle A`<br>`DRAM A RAM A DRAM`<br>`A DRAM A DRAM A` |

Total : 41 recettes — 29 machines et utilitaires (câbles, tuyaux, batterie, générateurs, machines uranium/thorium et procédés avancés), 10 éléments de stockage, `Teleporteur` et `Leadcraftingtable`. Coût par cycle de 400 FE (câbles, 1 s) à 12 800 FE (retraitement, réacteur, contrôleur de stockage, téléporteur, 5 s).

## Anomalies à vérifier
- **Concasseur** : `CrusherrecipeProcedure` et `Crucherrecipepitchblende` retirent **10 000 FE à chaque tick de broyage**, alors que la condition de départ n'exige que 20 FE. Le tampon est donc vidé dès le premier tick. Probablement une valeur de test (20 serait cohérent avec le séparateur) : à confirmer avec Paul.
- **`Rcsplitpower`** renvoie l'image 1 à vide (voir le guide).
- **Pitchblende** : 50 % de chance de ne rien produire alors que l'entrée est consommée.
- **Presse hydraulique et générateur à charbon** : toujours aucun élément dans le workspace.
