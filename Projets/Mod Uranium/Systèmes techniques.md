---
tags: [projet, mod-uranium, logique, mcreator]
---

# Systèmes techniques

Retour : [[Mod Uranium]]

## Énergie (Forge Energy)
- Projet « Forge Energy System V8 » (câbles, ForgeFlow) intégré au workspace
- Les nouvelles machines doivent s'y intégrer correctement
- Fichier source fourni : `Forge_Energy_Project_V8.zip` (modèles Blockbench/JSON des câbles, procédures `.ptpl` énergie/fluide/pompe, PDF)

## Fluides
- Système complet dans le projet MCreator « uranium » : refroidir la centrifugeuse et le réacteur, extensible à d'autres blocs plus tard
- Choix : **fluides virtuels** dans MCreator (NBT, comme le système FE) d'abord, **fluides réels** (réservoirs NeoForge, seaux) ensuite
- Tuyaux : fonctionnent comme le système électrique, plusieurs modèles qui s'adaptent aux voisins, comme les câbles
- Le zip Forge Energy sert de base pour refaire le système de tuyaux

## Tech tree
- Écran d'arbre technologique dédié (touche **K**), en complément des advancements vanilla qui existent toujours ; rendu sobre et optimisé (cartes plates, liens fins, LOD, brouillard limité à la frontière)
- **106 nœuds** depuis le 2026-12-09 (Thorium rempli : 15 obligatoires + 2 bonus, monazite et boss) ; voir [[Arbre technologique]]
- Jar fourni pour récupérer des éléments : `nuclearsq-0_99_4-beta_1` (mod SQ-Nuclear)

## Réacteur : explosion
- Procédure d'explosion : grand cratère rond, feu, gros bruit d'explosion

## Presse hydraulique et générateur à charbon
- Fichier fourni : `presse_hydraulique_et_generateur_charbon_mcreator.zip` (éléments MCreator)
- À faire : créer les GUI nécessaires et mieux gérer la logique des deux machines

## Thorium (ticket Root UM-2) — fait le 2026-12-08/09
Consignes de lolmoag : minerai dans l'**Overworld**, **machines dédiées** pour ses crafts, **pas d'U-233** (« ça sert à rien »).
- **Monde** : `Thoriumore` (pierre, Y −16 à 80, 9 filons de 8 par chunk) et `ThoriumoreDeepslate` (deepslate, Y −64 à 0) lâchent `Rawthorium` (pioche en pierre minimum) ; `Monazitesand` (sable à gravité, pelle) remplace du sable de Y 50 à 100 (plages, déserts) : source optionnelle.
- **Chaîne** (aucune énergie FE, c'est le palier avant l'uranium) : minerai / sable de monazite → **Broyeur à thorium** (5 s) → concentré → **Cuve de lixiviation** (+ réactif de lixiviation, 8 s) → solution purifiée → **Séchoir de précipitation** (6 s) → oxyde ThO₂ → **Four métallurgique** (+ charbon ou charbon de bois, 10 s) → lingot → bloc de thorium, **armure thorium** (entre fer et diamant : 2/7/6/2, durabilité 25, robustesse 1, sans effet radioactif).
- Réactif : bouteille en verre + poudre à canon + poudre d'os + charbon (sans forme). Machines craftées avec des objets vanilla seulement (détail dans [[Recettes de craft]]).
- Détail des éléments, GUI et procédures : [[Machines]] ; arbre : [[Arbre technologique]] (Thorium = 15 nœuds obligatoires + monazite et boss en bonus, il faut tout découvrir pour ouvrir Uranium).
- Testé en jeu le 2026-12-09 : les 4 machines produisent (vérifié avec `/data get block`), interfaces et modèles OK.

## Voir aussi
[[Arbre technologique]] · [[Réacteur]] · [[Énergie]] · [[Fluides et tuyaux]] · [[Machines]] · [[Monde et créatures]] · [[Inventaire des éléments]]
