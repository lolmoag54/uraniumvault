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
Puissance de base selon la météo et la vue sur le ciel (mesurée **au-dessus** de l'éolienne, y + 1) :
- **32 FE** : pluie ou orage avec ciel visible
- **16 FE** : temps clair avec ciel visible, ou pluie sans ciel visible
- **8 FE** : temps clair sans ciel visible

**Bonus de hauteur** (2026-12-08, choix de Frivolus) : puissance × `y / 100`, borné entre 0,25 et 1 → pleine puissance à partir de y = 100, ×0,64 au niveau de la mer (y = 64), minimum ×0,25 (y ≤ 25). Exemple : 32 FE × 0,64 ≈ 20 FE à y = 64.

**Répartition** : la puissance (après bonus) est **partagée** entre les câbles branchés (haut, nord, sud, est, ouest, bas) au lieu d'être donnée en entier à chacun. Insertion directe sans simulation (l'énergie est créée, donc un surplus refusé est simplement perdu) ; la réserve de 10 000 FE du bloc reste inutilisée.

Animations Slow / Medium / Fast : mêmes conditions météo/ciel que la production (aussi testées en y + 1).

**Rendu (2026-12-08, demande de Frivolus)** : fichier custom `UraniumWindTurbineRenderer.java` (racine du package `net.mcreator.radiocraft`), qui **remplace** le `WindturbineRenderer` généré par MCreator (enregistré en priorité `LOWEST`, donc après lui : le dernier enregistrement gagne). Il garde le modèle `Modeleolienne` et la texture `eolienne_allumee` de Paul.
- **Accélération progressive** : l'hélice ne passe plus d'un coup d'une animation à l'autre quand la météo change. Angle et vitesse gardés par éolienne ; la vitesse rejoint la cible avec une constante de temps de 1,6 s (≈ 95 % en 5 s). Cibles : **60 °/s** (calme), **180 °/s** (normal), **360 °/s** (pluie/orage avec ciel) — avant : 60 / 240 / 1080 °/s, le « fast » faisait 3 tours par seconde. Mêmes conditions que la production (procédures `WindturbineConditionDeLecture*`). Le temps suit le jeu (s'arrête en pause).
- **Ne disparaît plus** quand on est près d'elle et qu'on lève la tête : Minecraft ne testait que le bloc du pied (1 bloc) pour savoir si l'éolienne était à l'écran, alors que le modèle fait ~6 blocs de haut. Boîte de rendu élargie à 9 × 9 × 9 blocs autour du pied (`getRenderBoundingBox`) + `shouldRenderOffScreen`. Ce n'était pas un problème du modèle Blockbench.
- ⚠️ Les animations `slow/medium/fast` de l'élément MCreator ne sont plus utilisées pour l'affichage : si Paul modifie l'animation dans Blockbench/MCreator, il faut adapter `UraniumWindTurbineRenderer` (rotation de la partie `elice` autour de Z).
- Testé en jeu le 2026-12-08 par Claude (éolienne visible en regardant vers le haut, rotation, passage à la pluie).

Historique : valeurs réduites le 2026-12-03 (avant : 50 / 25 / 10). Corrigé le 2026-12-08 : le ciel était testé **sous** l'éolienne, que le bloc lui-même cache, donc elle restait bloquée à 8/16 FE et en animation lente ; et chaque câble recevait la puissance entière (×6 possible).

### Réacteur
`64 × (15 − profondeur) / 15 × (1 + 0,5 × MOX)` FE par tick vers les câbles adjacents. Voir [[Réacteur]].

## Stockage
- Grosse batterie : `Grossebatterie`, `GrossebatterieBlockAdded`, `GrossebatterieOnTickUpdate`. Modèle : `battery.json`.
- Souhait : un seul modèle avec plusieurs textures selon le niveau de charge (voir [[Modèles Blockbench]]).

## Consommateurs
Concasseur, centrifugeuse (≥ 1000 FE requis), séparateur, etc. Voir [[Machines]].
