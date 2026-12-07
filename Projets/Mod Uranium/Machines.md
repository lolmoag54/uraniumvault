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
| Four de calcination | Nitrate de plutonium → PuO2 | `Calcinationfurnace`, `Calcinationfurnacegui`, `Calcinationfurnacerecipe` |
| Table de craft en plomb | Station de craft dédiée | `Leadcraftingtable`, `LeadcraftingtableGui`, `LeadcraftingtableOnTickUpdate`, `Leadcraftingtablerecipe` |
| Pompe à eau | Alimente le refroidissement | `Waterpump`, `Waterpumprecipe`, `Rcpumptick` |
| Réacteur | Fission, voir [[Réacteur]] | `Reactor`, `Reactorcontrolgui`, … |
| Encapsulating unit | Capsule vide + cristal radiférent → capsule radiférente (`Rdiderouscapsule`), FE | `Encapsulatingunit` (bloc), `Encapsulatingunitgui`, `Rcencapprogress`, `Rcencaptick` ; 30 FE/tick, 5 s, 20 000 FE max, propriété `encapsulating` |
| Analyseur XRF | Capsule radiférente → capsule valide (`Radiferouscapsuleanalysed`) ou invalide + rapport valide/invalide, FE | `XRFanalyser` (bloc, dureté 4 depuis le 2026-12-03), `XRFanalysergui`, `Rcxrfprogress`, `Rcxrftick` ; 40 FE/tick, 5 s, 20 000 FE max, propriété `analysing`, 60 % valide (`Radiferouscapsuleanalysed` en sortie 1), 40 % invalide (`Invalidradiferouscapsule` en sortie 2), sans rapports dans la version actuelle de Paul (`random(1,10) ≤ 6`) ; test des sorties corrigé par Paul (slots 1 et 2, vérifié dans `RcxrftickProcedure.java` le 2026-11-30), la machine démarre sorties vides |

## Fonctionnement vérifié dans le code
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
