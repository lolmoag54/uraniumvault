---
tags: [projet, mod-uranium, logique]
---

# Fluides et tuyaux

Retour : [[Mod Uranium]]

## Principe actuel : fluides « virtuels » dans les données du bloc
Choix de Paul : fluides virtuels dans MCreator (NBT, comme le système FE) d'abord ; fluides réels (réservoirs NeoForge, seaux) ensuite. Le système est extensible à d'autres blocs.

## Réseau de tuyaux (`RcpipetickProcedure`)
Chaque tuyau et chaque machine qui participe au réseau porte :
- `rcFluid` = vrai : fait partie du réseau
- `rcSink` : vrai pour un **puits** (réservoir, machine), faux pour un **tuyau**
- `rcCap` : capacité (tuyau : **500** ; réacteur : **8000**)
- `rcWater` : quantité d'eau stockée

À chaque tick, un tuyau regarde ses 6 voisins (haut, bas, 4 côtés) :
- Voisin **puits** : transfère `min(40, quantité du tuyau, place restante du puits)`.
- Voisin **tuyau** : si le tuyau a plus de 4 unités d'écart, transfère la moitié de l'écart, plafonné à **40** par tick (équilibrage).

## Blocs
- `Coolantpipe` (tuyau de liquide de refroidissement) + variantes de forme : `E, F, I, L, LC, LCC, LT, LTC, S, T, TC, TX, TXC, TXCC, X, XC` — même principe que les câbles.
- `Rcpipeshape`, `Rcpipeupdate`, `Rcpipetick` : formes, mises à jour et transfert.
- `Coolantpiperecipe` : recette.
- `Waterpump` (pompe à eau) + `Rcpumptick`, `Waterpumprecipe`.
- Modèles : `pipe*.json` (voir [[Modèles Blockbench]]), `pompe_a_eau.json`.

## Consommateurs de fluides
- Réacteur : prise d'eau `Rcwaterintake`, refroidissement (voir [[Réacteur]]).
- Bassin de refroidissement : `Rcpoolwater`.
- Séparateur : `Rcsplitwater`.
- Machines à chaleur : `Rcthermalcrusher`, `Rcthermalcentrifuge`, `Rcthermalsplit`, `Rcmachinethermal`.

## Fluides réels déjà déclarés
- Acide sulfurique (`Sulfuricacid`, classe `SulfuricacidFluid`, seau `sulfuricacid_bucket`).
- Acide nitrique, acide oxalique, solvant TBP existent comme éléments (`Nitricacid`, `Oxalicacid`, `Tbpsolvent`).

## À faire (demandé par Paul)
- Tuyaux qui fonctionnent comme le système électrique (modèles adaptés aux voisins) : base fournie dans `Forge_Energy_Project_V8.zip` (procédures `.ptpl` énergie/fluide/pompe).
- Passer aux fluides réels ensuite.
