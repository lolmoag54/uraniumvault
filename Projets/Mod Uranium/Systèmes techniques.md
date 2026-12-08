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
- **90 nœuds** : 89 obligatoires + le boss Thorium (`thorium_boss`) en nœud bonus non bloquant ; voir [[Arbre technologique]]
- Jar fourni pour récupérer des éléments : `nuclearsq-0_99_4-beta_1` (mod SQ-Nuclear)

## Réacteur : explosion
- Procédure d'explosion : grand cratère rond, feu, gros bruit d'explosion

## Presse hydraulique et générateur à charbon
- Fichier fourni : `presse_hydraulique_et_generateur_charbon_mcreator.zip` (éléments MCreator)
- À faire : créer les GUI nécessaires et mieux gérer la logique des deux machines

## Thorium (ticket Root MOD-6) — plan proposé le 2026-12-08, en attente des réponses de Frivolus
- Chaîne : minerai de thorium / sable monazité (worldgen dans « l'endroit ») → **concasseur** → concentré brut → **CIPU** + acide sulfurique → solution de thorium (fiole) → **four de calcination** → oxyde ThO₂ → fonte (haut fourneau vanilla ou nouveau four) → lingot → armure thorium (palier intermédiaire, sans effet radioactif) ; option : barre de thorium au réacteur → Pa-233 → U-233 (texture `uranium233` déjà présente)
- Puis remplir le système Thorium de l'arbre (aujourd'hui seulement le boss bonus)
- **Problème** : Thorium est avant Uranium dans l'arbre, mais concasseur (Uranium), CIPU (Radium) et calcination (Plutonium) se débloquent après. Options : A déplacer Thorium après Uranium/Radium (conseillé), B machines dédiées au thorium, C déplacer le déblocage du concasseur/CIPU
- Questions ouvertes : « l'endroit » = dimension Radioactive Wasteland ou biome Sulfuric Wasteland ? A/B/C ? haut fourneau ou four métallurgique ? U-233 maintenant ou plus tard ?

## Voir aussi
[[Arbre technologique]] · [[Réacteur]] · [[Énergie]] · [[Fluides et tuyaux]] · [[Machines]] · [[Monde et créatures]] · [[Inventaire des éléments]]
