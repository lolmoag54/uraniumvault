---
tags: [projet, mod-uranium, logique]
---

# Énergie (Forge Energy)

Retour : [[Mod Uranium]]

Système d'énergie « Forge Energy System V8 » (câbles, ForgeFlow) intégré au workspace. Les machines utilisent la capacité `Energy` de NeoForge (FE) ; les câbles sont des blocs dont le modèle s'adapte aux voisins.

## Câbles
- Bloc principal : `Cable` + variantes de forme selon les connexions : `E, F, I, L, LC, LCC, LT, LTC, S, T, TC, TX, TXC, TXCC, X, XC` (et `N` pour le modèle).
- Éléments associés : `CableForgeEnergyMain`, `CableModelUpdater*` (une procédure par forme + `Main`), `CableOnTickUpdate`.
- Les connexions sont mémorisées dans le bloc sous forme de drapeaux par direction, par exemple `cablesFCopperUp`, `cablesFCopperDown`, `cablesFCopperNorth`, `cablesFCopperSouth`, `cablesFCopperEast`, `cablesFCopperWest`.
- Quand de l'énergie est poussée dans un câble, la source écrit `forgeFlow = 1024` dans le câble (indicateur d'activité).
- Minuteur global `ForgeFlowTimerProcedure` : une variable monde `forgeFlow` compte à rebours de **300** ticks puis se recharge.
- Modèles : `electrical_cable*.json` (voir [[Modèles Blockbench]]).

## Producteurs
### Panneau solaire
`Solarpanel`, `SolarpanelBlockAdded`, `SolarpanelOnTickUpdate` (début des énergies renouvelables dans l'arbre). Modèle : `panneau_solaire.json`.
Puissance injectée dans le câble situé **sous** le panneau (connexion `cablesFCopperUp`), seulement s'il fait jour :
- **48 FE/tick** : temps clair
- **24 FE/tick** : pluie ou orage
- **12 FE/tick** : pluie + orage
La valeur maximale `maxSend` est passée de 64 à 48 le 2026-12-03.

### Éolienne
`Windturbine`, `WindpowerProcedure`, animations GeckoLib (`WindturbineConditionDeLecture` Slow / Medium / Fast, `WindturbineLorsDeLaMiseAJourDuTick`, `WindturbineQuandLeBlocEstAjoute`).
Puissance injectée selon la météo et la vue sur le ciel (mesurée sous l'éolienne) :
- **32 FE** : pluie ou orage avec ciel visible
- **16 FE** : temps clair avec ciel visible, ou pluie sans ciel visible
- **8 FE** : temps clair sans ciel visible
Elle pousse l'énergie dans les câbles adjacents (haut, nord, sud, est, ouest, bas). Valeurs réduites le 2026-12-03 (avant : 50 / 25 / 10).

### Réacteur
`64 × (15 − profondeur) / 15 × (1 + 0,5 × MOX)` FE par tick vers les câbles adjacents. Voir [[Réacteur]].

## Stockage
- Grosse batterie : `Grossebatterie`, `GrossebatterieBlockAdded`, `GrossebatterieOnTickUpdate`. Modèle : `battery.json`.
- Souhait : un seul modèle avec plusieurs textures selon le niveau de charge (voir [[Modèles Blockbench]]).

## Consommateurs
Concasseur, centrifugeuse (≥ 1000 FE requis), séparateur, etc. Voir [[Machines]].
