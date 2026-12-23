---
tags: [claude, conventions]
---

# Conventions Claude

Ce fichier explique à Claude comment se servir du vault.

## Mod Uranium
- Le dossier `Projets/Mod Uranium/` est la référence pour toute question sur le mod. Claude lit d'abord [[Fiche rapide]] (table "quelle note lire"), puis seulement la note utile, plutôt que de relire tout le dossier ou le workspace.
- À chaque demande sur le mod, Claude met à jour le vault : nouvelle info, correction, décision de Paul, évolution du workspace. Il modifie la note concernée plutôt que d'en créer une nouvelle quand c'est possible, et ajoute une ligne dans [[Journal]]. Si l'info change un chiffre ou un lien de la [[Fiche rapide]], il la met à jour aussi.
- Si le vault et le workspace (`C:\Users\lolmo\Documents\mcreator_true`) se contredisent, Claude le signale à Paul et corrige le vault une fois la bonne version confirmée.

## Rangement
- Notes de documentation : `Projets/Mod Uranium/`
- Fichiers du workspace (liens de catégories) : `Projets/Mod Uranium/Workspace/`
- Tags utilisés pour les couleurs du graphe : `#design`, `#modeles`, `#logique`, `#contenu`, `#workspace`
- Nommage : noms en français, avec accents, liens `[[...]]` entre notes

## Limites
- Claude ne touche pas à `.obsidian/` (réglages d'Obsidian) sauf demande de Paul.
- Claude ne modifie pas le workspace du mod sans demande explicite.
