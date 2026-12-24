---
tags: [projet, mod-uranium, armes]
---

# Armes à feu

Retour : [[Mod Uranium]] · [[Fiche rapide]] · [[Journal]]

10 armes ajoutées le 2026-12-24 (demande de Paul), en plus du Glock 17, de l'AK-47 et du fusil à pompe de l'équipe. Mêmes touches : clic gauche tirer, clic droit viser, R recharger. Toutes sont dans l'onglet des armes.

| Arme | Id | Munition | Chargeur | Dégâts | Particularité |
|---|---|---|---|---|---|
| Glock 17 | `glock17` | 9 mm | 17 | 4 (avant 7) | — |
| AK-47 | `ak47` | 7.62 | 30 | 3 (avant 9) | — |
| Fusil à pompe | `shotgun` | 12 | 6 | 8 × 2 (avant 8 × 4) | — |
| Neutron SMG | `neutron_smg` | 9 mm | 32 | 2,2 | tir très rapide |
| Half-Life Revolver | `half_life_revolver` | 7.62 | 6 | 9 | précis et lent |
| Twin Rod | `twin_rod` | 12 | 2 | 10 × 3 | deux canons, courte portée |
| Fallout Carbine | `fallout_carbine` | 7.62 | 30 | 3,5 | rafale de 3 |
| Cherenkov Rifle | `cherenkov_rifle` | 7.62 | 5 | 18 | lunette, traverse 4 cibles |
| Centrifuge Minigun | `centrifuge_minigun` | 7.62 | 150 | 1,8 | temps de lancement |
| Thorium Coil Gun | `thorium_coil_gun` | cellule | 16 | 5 | l'éclair saute sur 3 cibles |
| Corium Launcher | `corium_launcher` | obus | 4 | 12 | explosion et feu, **ne casse pas de blocs** |
| Radium Plasma Pistol | `radium_plasma_pistol` | cellule | 20 | 5 | brûle et fait briller |
| Polonium Railgun | `polonium_railgun` | cellule | 3 | 24 | traverse tout |

- **Munitions nouvelles** : cellule d'énergie (`energy_cell`, ×16 : 4 cuivre, 4 redstone, 1 pastille d'uranium) et obus de corium (`corium_shell`, ×4 : 1 croûte de corium, 2 pépites de plomb, 1 poudre à canon, 1 cuivre).
- **Point rouge** : va sur le SMG, le revolver, le Twin Rod, la carabine, le lance-corium et le plasma.
- **Contre les boss** : ×0,6 de dégâts, presque rien sur la posture.
- **Arbre technologique** : elles n'y sont pas, comme les trois anciennes.

## Changer ou ajouter une arme
- Statistiques : énumération `Gun` (code verrouillé). Effets spéciaux : `UraniumGuns`. Tenue en main : `hip()` dans `Glock17ItemRenderer`.
- Recettes : éléments `…Recipe`, modifiables dans MCreator.
- Modèles, textures, animations et sons : faits par script, sources dans `outils/armes_sources.zip` du projet. Sons dérivés des sons CC0 déjà présents.

## Testé
- Serveur d'essai : les 13 armes tirent et rechargent.
- En jeu (solo) : armes en main, visée, lunette du Cherenkov Rifle, rechargement du revolver, tir du lance-corium.
- **Pas testé** : fabrication en survie, multijoueur, durée des combats de boss avec ces armes.
