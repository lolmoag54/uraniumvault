---
tags: [projet, mod-uranium, logique]
---

# Réacteur

Retour : [[Mod Uranium]] · Machines : [[Machines]]

Logique principale dans `RcreactorlogicProcedure` (appelée chaque tick), avec `RcmeltdownProcedure`, `RcscramProcedure`, `ReactorenergyoutputProcedure`, `RcwaterintakeProcedure` et les procédures d'affichage (`Rcgauge*`, `Rcbar*`, `Rcstatus`).

## Variables stockées dans le bloc (NBT)
| Clé | Défaut | Sens |
|---|---|---|
| `rcHeat` | 0 | Chaleur, bornée de 0 à 100 |
| `rcTank` | 0 | Réservoir de vapeur, 0 à 16 000 |
| `rcWater` | 0 | Eau stockée |
| `rcCap` | 8000 | Capacité de fluide du réacteur |
| `rcDepth` | 8 | Profondeur des barres de contrôle (0 = retirées, 15 = insérées à fond) |
| `rcVent` | 0 | Évent : 0 = auto, 1 = ouvert ; l'état fermé est géré par `Rcventclosed` (valeur à vérifier) |
| `rcScram` | faux | Arrêt d'urgence |
| `rcMox` | 0 | Niveau de carburant MOX |
| `rcFluid` / `rcSink` | vrai / vrai | Participe au réseau de fluides, comme puits (voir [[Fluides et tuyaux]]) |

## Boucle de calcul (chaque tick)
1. Prise d'eau (`Rcwaterintake`).
2. **Puissance** `p = (15 − rcDepth) / 15` si l'état `burn` > 0 et pas de SCRAM, sinon 0.
3. **Évent** actif si `rcVent == 1`, ou si `rcVent == 0` (auto) et réservoir ≥ 14 000.
4. **Vapeur** : `rcTank += p × 80` ; −60 si l'évent est actif ; bornée de 0 à 16 000.
5. **Refroidissement** `c = 0,05 + chaleur × 0,003` ; +0,04 avec évent ; si le réservoir est plein sans évent, `c = 0,02` ; si eau > 0 et chaleur > 50 : `c += 0,15` et l'eau diminue de 2.
6. **Chaleur** : `chaleur = chaleur + p × (0,3 + rcMox × 0,1) − c`, bornée de 0 à 100.
7. SCRAM actif → l'état `on` passe à faux.
8. Chaleur ≥ 100 → **fusion du cœur** (`Rcmeltdown`).

## SCRAM
- Bascule `rcScram`. En activant : `rcDepth = 15` (barres à fond).

## Fusion du cœur (explosion)
- Force SCRAM, `rcDepth = 15`, `rcHeat = 60`.
- Sons : deux explosions (hauteurs 1 et 0,5) + tonnerre ; particules d'explosion, grosse fumée, flammes.
- Explosion de type TNT de puissance **25**.
- Sphère de rayon **12** blocs remplacée par de l'air (cratère rond).
- **500** tentatives de placer du feu dans la zone (sur sol plein).
- Entités dans ~20 blocs : les objets au sol sont supprimés, les autres subissent 60 de dégâts d'explosion.

## Production d'énergie
`ReactorenergyoutputProcedure` pousse de l'énergie vers les câbles adjacents (câbles « F » cuivre) :

`FE par tick = 64 × (15 − rcDepth) / 15 × (1 + 0,5 × rcMox)`

Le MOX donne donc +50 % de puissance (et chauffe plus, voir étape 6). Détail du côté câbles : [[Énergie]].

## Éléments liés
`Reactor`, `Reactorblockadded`, `ReactorOnTickUpdate`, `Reactorcontrolgui`, `Reactorcraftingrecipe`, `Reactorprogressbar`, boutons `Rcdepthplus` / `Rcdepthminus` / `Rcdepthbar`, `Rcscram`, `Rcdismantle`, jauges `Rcgaugefuel` / `Rcgaugeheat` / `Rcgaugesteam`, barres `Rcbarfuel` / `Rcbarheat` / `Rcbartank` / `Rcbarwater`, voyants `Rcfueld*` / `Rcheatd*` / `Rcsteamd*`, évents `Rcventauto` / `Rcventopen` / `Rcventclosed` / `Rcventmark`, `Rcmachinethermal`.

Modèles : `reacteur_cuve.json`, `uraniumreactor.json` (voir [[Modèles Blockbench]]).
