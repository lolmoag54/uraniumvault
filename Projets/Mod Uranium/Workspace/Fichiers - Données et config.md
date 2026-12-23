---
tags: [projet, mod-uranium, workspace, contenu]
---

# Fichiers - Données et config

Retour : [[Workspace]] · [[Mod Uranium]]

## Configuration du workspace
- [[radiocraft.mcreator]] : fichier de workspace MCreator (+ sauvegardes `.bak` ; ex-`uranium.mcreator`, anciennes sauvegardes `uranium.mcreator.bak_*`)
- [[build.gradle]], [[mcreator.gradle]], [[settings.gradle]], [[gradle.properties]]
- [[neoforge.mods.toml]] : `src/main/resources/META-INF/` (mod ID `radiocraft`, version `0.0.2`, auteur `Radioteam`, logo `logo.png`)
- Dossier `.mcreator/` : paramètres, historique local, sauvegardes, miniatures d'éléments

## Données du jeu (`src/main/resources/data/radiocraft/`)
- [[radioactivewasteland.json]] : dimension et type de dimension (+ timeline `radioactivewasteland_effects`) — voir [[Monde et créatures]]
- [[sulfuricwasteland.json]] : biome, avec l'arbre `sulfuricwasteland_tree`
- [[crystalstag_biome_modifier.json]] : apparition du cerf cristallin
- [[poissonchatte_biome_modifier.json]] : apparition du poisson-chat muté
- Autres sous-dossiers : recettes, loot tables, advancements, tags (réparation des outils et armures)

## Ressources client (`src/main/resources/assets/radiocraft/`)
Textures, modèles, états de blocs, sons et fichiers de langue. Les textures sont faites par Paul (voir [[Modèles Blockbench]]).
