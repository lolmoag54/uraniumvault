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
| Four de calcination | nitrate de plutonium (0) + acide oxalique (1) | dioxyde de plutonium ×1 (2) | 128 par tick | `calcining` +1 jusqu'à 100 | 100 ticks, 5 s |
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

Voir [[Guide modèles et textures]] pour la façon de transformer ces valeurs en images de barres.

## Anomalies à vérifier
- **Concasseur** : `CrusherrecipeProcedure` et `Crucherrecipepitchblende` retirent **10 000 FE à chaque tick de broyage**, alors que la condition de départ n'exige que 20 FE. Le tampon est donc vidé dès le premier tick. Probablement une valeur de test (20 serait cohérent avec le séparateur) : à confirmer avec Paul.
- **`Rcsplitpower`** renvoie l'image 1 à vide (voir le guide).
- **Pitchblende** : 50 % de chance de ne rien produire alors que l'entrée est consommée.
- **Presse hydraulique et générateur à charbon** : toujours aucun élément dans le workspace.
