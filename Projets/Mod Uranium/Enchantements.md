---
tags: [projet, mod-uranium, logique]
---

# Enchantements

Retour : [[Mod Uranium]] · [[Fiche rapide]] · Voir aussi : [[Systèmes techniques]] § Plastique et radiation

Ajoutés le 2026-12-23 (demande de Paul). Liste et valeurs choisies par Claude, à équilibrer.

| Nom (`uranium:id`) | Objets | Niv. max | Poids | Effet |
|---|---|---:|---:|---|
| Lead Lining (`lead_lining`) | armure | 3 | 5 | −5 % de radiation reçue par niveau et par pièce, plafond 60 % ; se multiplie avec la combinaison Hazmat |
| Iodine Weave (`iodine_weave`) | plastron | 3 | 4 | hors exposition, la dose baisse de 2 par seconde en plus par niveau (base 2) |
| Geiger Sense (`geiger_sense`) | casque | 1 | 3 | affiche débit et dose sans compteur (sans le son) |
| Cherenkov Stride (`cherenkov_stride`) | bottes | 3 | 3 | Rapidité I à III tant qu'il y a de la radiation autour du joueur ou dans son inventaire |
| Gamma Edge (`gamma_edge`) | épées, haches | 3 | 4 | Wither + surbrillance 3 s par niveau (Wither II au niveau 3) ; incompatible Fire Aspect |
| Chain Reaction (`chain_reaction`) | épées, haches | 3 | 2 | un monstre tué envoie une onde de 4 dégâts par niveau, rayon 2,5 + niveau ; ne touche que les monstres, ne casse rien, ne s'enchaîne pas |
| Thermal Core (`thermal_core`) | outils de minage | 1 | 1 | les blocs minés tombent déjà cuits ; incompatible Silk Touch |
| Curse of Contamination (`contamination`) | armure | 1 | 1 | malédiction, trésor : 0,5 rad/s par pièce |

## Où modifier quoi
- **Éléments MCreator** (dossier `enchantements`) : nom, niveau max, poids, coût d'enclume, objets, incompatibilités. **Ne pas renommer les éléments** : le code les retrouve par leur nom de registre.
- **Code verrouillé `UraniumEnchantments`** : effets, réglages en haut du fichier. Les effets liés à la radiation sont appelés par `UraniumRadiation` (1 fois par seconde).
- **Descriptions** : clés `enchantment.uranium.<id>.desc`, affichées en gris sur les livres enchantés.

## Obtention
- Table d'enchantement, butin et villageois (pas la malédiction : butin seulement).
- **Limite de MCreator** : les coûts sont fixes (niveau 1 : 1–6, niveau 2 : 11–16, niveau 3 : 21–26). Ces enchantements sortent donc plutôt sur les petites lignes de la table ; à 30 niveaux ils ne devraient presque jamais tomber. Pour changer ça, il faudrait verrouiller les éléments et écrire les JSON à la main.

## Tests (2026-12-23, solo, par commandes)
- Vérifiés : les 8 effets (radiation 4,00 → 3,40 avec Lead Lining III sur une pièce, dose −8/s avec Iodine Weave III, onde 20 → 12 PV au niveau 2, vache épargnée, minerai de fer → lingot).
- Durée de Gamma Edge passée de 2 à 3 s par niveau après le test : compilé, pas revu en jeu.
- Pas testé : table d'enchantement, villageois, butin, multijoueur.
