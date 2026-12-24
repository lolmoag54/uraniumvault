---
tags: [projet, minecraft, mcreator, mod]
statut: en cours
---

# Mod Uranium (MCreator)

Mod Minecraft développé avec MCreator, centré sur l'uranium, le plutonium et la chaîne nucléaire complète (minerai → enrichissement → réacteur → retraitement).

## Identité du mod
- Mod ID : `radiocraft` — nom affiché : `radiocraft` — version `0.0.2` — auteur : `Radioteam` — licence : Creative Commons Attribution-NonCommercial 3.0
- Description : RadioCraft, mod centré sur l'industrie nucléaire et les matériaux radioactifs (chaîne complète minerai → enrichissement → réacteur → retraitement)
- Plateforme : NeoForge `[26.1.2.95,)`, Minecraft `26.1.2` (dépendances déclarées : NeoForge + Minecraft uniquement)
- Package Java : `net.mcreator.radiocraft`
- Ancien nom avant le renommage du 2026-12-18 : mod ID `uranium`, nom « uranium », version `0.0.1`, auteur `moddeurs`. Compatibilité conservée : commandes `/uranium`, fichier `uranium_teleporteurs.dat`, id interne `"uranium"` (`SYS_URANIUM`)

## Emplacement
- Workspace actuel : `C:\Users\lolmo\Documents\mcreator_true` (fichier `radiocraft.mcreator`) ; l'ancien dossier `C:\Users\lolmo\Documents\mcreator` ne contient plus que `.git`
- Ancien chemin mentionné : `F:\mcreator\uranium` (git, générateur neoforge-26.1.2)
- Dossiers clés : `elements/` (536 entrées enregistrées), `models/` (modèles Blockbench/JSON), `src/main/java/net/mcreator/radiocraft/` (code généré + code perso), `src/main/resources/` (assets + data sous le namespace `radiocraft`)

## Répartition du travail
- Paul : les textures
- Claude : la logique (procédures, création des blocs, etc.)
- Paul donne accès à MCreator et Blockbench quand c'est utile

## Carte des notes
- [[Fiche rapide]] : à lire en premier (quelle note lire, chiffres clés, pièges de nommage)
- [[Erreurs et pièges]] : à relire avant d'écrire dans le workspace (MCreator ouvert, registre, GUI, outils)
- [[Journal]] : historique des mises à jour
- [[Recettes des machines]] : slots, entrées/sorties, FE et durée de chaque machine
- [[Recettes de craft]] : crafts en grille, alambic, forge, recettes cassées ou manquantes
- [[Guide modèles et textures]] : règles de Paul et conventions pour créer modèles et textures
- [[Textures]] : chemins et catégories des textures
- [[Workspace]] : liens de chaque fichier du workspace vers sa catégorie
- [[Chaîne uranium]] : matériaux, transformations, utilités
- [[Arbre technologique]] : les 5 systèmes (Metals, Thorium, Uranium, Radium, Plutonium), tous les nœuds
- [[Journal arbre technologique]] : où on en est sur l'arbre, historique, à faire ; **tout changement de l'arbre doit y être écrit puis synchronisé** (vault ↔ workspace)
- [[Ponder - animations]] : écran d'animations explicatives façon Create (rendu 3D PiP, DSL de scènes, contrôles, historique, pièges, pistes d'amélioration, **à lire pour reprendre le travail**)
- [[Machines]] : concasseur, centrifugeuse, séparateur, cristalliseur, etc.
- [[Réacteur]] : logique de chaleur, vapeur, SCRAM, fusion du cœur
- [[Énergie]] : Forge Energy, câbles, panneau solaire, éolienne, batterie
- [[Fluides et tuyaux]] : réseau de tuyaux de refroidissement
- [[Monde et créatures]] : dimension, biome, mobs, minerais
- [[Armes à feu]] : les 13 armes, les munitions, comment en ajouter une
- [[Modèles Blockbench]] : modèles demandés, style visuel, câbles et tuyaux
- [[Inventaire des éléments]] : liste complète des éléments MCreator
- [[Systèmes techniques]] : points en cours (fluides virtuels/réels, GUI, etc.)
