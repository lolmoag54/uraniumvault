---
tags: [projet, mod-uranium, logique]
---

# Fiche rapide

Point d'entrée à lire en premier pour toute question sur le mod. Retour : [[Mod Uranium]]

## Quelle note lire selon la question
| Question sur… | Note |
|---|---|
| Matériaux, recettes, étapes uranium/plutonium | [[Chaîne uranium]] |
| Arbre technologique, nœuds, progression | [[Arbre technologique]] |
| Suivi de l'arbre : état, historique, à faire (**écrire chaque changement + synchroniser**) | [[Journal arbre technologique]] |
| Une machine précise | [[Machines]] |
| Recette, slots, FE, durée d'une machine | [[Recettes des machines]] |
| Recette de craft (grille), alambic, forge | [[Recettes de craft]] |
| Réacteur : chaleur, vapeur, SCRAM, explosion | [[Réacteur]] |
| Câbles, solaire, éolienne, batterie, FE | [[Énergie]] |
| Stockage en réseau (contrôleur, cellules, terminal, bus, sans fil, **autocraft**) | [[Systèmes techniques]] § Stockage |
| Polonium (bismuth, irradiation, dissolveur, dépôt, sublimation) | [[Systèmes techniques]] § Polonium |
| Plastique (pétrole), radiation, combinaison, compteur Geiger | [[Systèmes techniques]] § Plastique et radiation |
| Enchantements (effets, réglages, obtention) | [[Enchantements]] |
| Tuyaux, eau, refroidissement | [[Fluides et tuyaux]] |
| Dimension, biome, mobs, minerais | [[Monde et créatures]] |
| **Biomes, structures et blocs** de la dimension nucléaire | [[Biomes et structures du Wasteland]] |
| **40 mobs** de la dimension nucléaire | [[Créatures du Wasteland]] |
| **Boss** (Vaelkor, Donar, Orlogar, Vesper) : attaques, invocation, équilibrage | [[Monde et créatures]] § Boss |
| **Salles de boss** (téléportation du groupe, salles générées, sortie, morts) | [[Monde et créatures]] § Salles de boss |
| **Boss final** (Rufus, the Demon Core), dimension Ground Zero | [[Monde et créatures]] § Boss final |
| **Boss optionnel** (Uriel, the First Light), dimension The Empyrean, cinématiques | [[Monde et créatures]] § Boss optionnel |
| Modèles 3D, style, demandes de textures | [[Modèles Blockbench]] |
| Comment faire un modèle ou une texture (règles de Paul, conventions) | [[Guide modèles et textures]] |
| Modifier un bloc ou un objet du stockage (propriétés, modèle, ce qu'il ne faut pas toucher) | [[Guide modèles et textures]] § « Stockage (UM-5) » |
| Procédures de GUI : FE, température, eau, progression | [[Guide modèles et textures]] (section « Procédures de GUI ») |
| Textures (chemins, catégories) | [[Textures]] |
| Un élément ou fichier précis | [[Inventaire des éléments]], [[Workspace]] |
| Écrire ou modifier dans le workspace (registre, GUI, procédures, blocs), erreurs de compilation | [[Erreurs et pièges]] (règle n°1 : MCreator fermé) |
| Chantiers en cours, à faire | [[Systèmes techniques]] |
| Waystones (téléportation entre blocs découverts, coût en XP, écran, modèle de Paul) | [[Waystones]] |
| Armes à feu, munitions, ajouter une arme | [[Armes à feu]] |
| Shaders (Iris), dessin des boss, nuit des dimensions de boss | [[Erreurs et pièges]] § « Shaders et nuit » |
| Historique des changements | [[Journal]] |
| Vue d'ensemble visuelle des chaînes | [[Chaîne nucléaire.canvas]] |

## Consignes de travail (Frivolus)
- Demande qui arrive après plusieurs jours : **récupérer d'abord les changements distants dans MCreator** (Espace de travail à distance), attendre la fin (30 s ou plus), puis relire les fichiers avant de toucher à quoi que ce soit : l'équipe a pu changer des modèles.
- MCreator fermé (ou projet fermé) avant d'écrire dans le registre ou les éléments ; après un build réussi : flèche verte (synchronisation).
- Après chaque mise à jour du vault : dans Obsidian, **Ctrl+P → « GitHub Sync: Sync with Remote »**.
- Relire le vault dès qu'il faut une information (cahier des charges des blocs, style des modèles et textures : [[Guide modèles et textures]], [[Modèles Blockbench]], [[Textures]]) au lieu de deviner.

## Identité
- Mod ID `radiocraft`, nom affiché `radiocraft`, version 0.0.2, auteur `Radioteam`, licence CC BY-NC 3.0, NeoForge ≥ 26.1.2.95, Minecraft 26.1.2 ; dépendances déclarées : NeoForge + Minecraft (GeckoLib/JEI retirés)
- Package `net.mcreator.radiocraft`, ressources `radiocraft:*` (assets et data dans `assets/radiocraft/` et `data/radiocraft/`) ; ancien nom `uranium` / `net.mcreator.uranium` avant le renommage du 2026-12-18. Compatibilité conservée : commandes `/uranium`, fichier `uranium_teleporteurs.dat`, id interne `"uranium"`.
- Workspace : `C:\Users\lolmo\Documents\mcreator_true` (`radiocraft.mcreator`) ; vault : `C:\Users\lolmo\Documents\claude`
- Paul fait les textures ; Claude fait la logique et les modèles
- **Paul = lolmoag** (même personne, pseudo Discord/Root : lolmoag) ; Frivolus est l'autre membre de l'équipe

## Chaîne en une ligne
Ordre de l'arbre technologique (7 systèmes depuis le 2026-12-14) : Metals (acier, plomb) → Thorium (minerai Overworld → broyeur → cuve de lixiviation → séchoir → four métallurgique → lingot / armure, sans énergie) → Uranium → **Plastics** (sable bitumineux → extracteur à eau chaude → colonne de distillation → vapocraqueur → réacteur de polymérisation → feuille de plastique → combinaison anti-radiation, Geiger) → Radium → **Polonium** (bismuthinite → lingot de bismuth → cible → canal d'irradiation contre un réacteur → dissolveur + acide nitrique → cellule de dépôt + cuivre → four de sublimation → lingot / bloc / armure / outils) → Plutonium ; craft et machines verrouillés tant que la technologie précédente n'est pas découverte (voir [[Arbre technologique]])
Radium (branche annexe) : pitchblende → concasseur → séparateur → CIPU → concentré radiférent → cristalliseur → cristal radiférent → Encapsulating unit (+ capsule vide) → capsule radiférente → analyseur XRF → capsule validée (60 %) ou invalide (40 %)
minerai brut → concasseur → +acide sulfurique = yellowcake ; +fluor = hexafluorure → centrifugeuse → U-235 / U-238 → pastille → barre (+ zicronium) → réacteur → barre usagée → bassin → retraitement (PUREX) → nitrate Pu → purificateur → calcination → PuO2 → fabricateur MOX (+ UO2) → barre MOX / cœur de plutonium / composant endgame → fonderie → lingot de Pu-239

## Chiffres clés
- Façonneuse (Shaper) : GUI 5×5 (25 entrées + 1 sortie), 41 recettes à motif exact, 20–128 FE/tick, progression 5/2/1 par tick (1 / 2,5 / 5 s), 20 000 FE max (200 FE/tick max), propriété `shaping` ; sortie ×1–8 ; 400 à 12 800 FE par cycle (détail dans [[Machines]] et [[Recettes des machines]])
- Centrifugeuse : ≥ 1000 FE requis ; 20 % d'enrichi par cycle de 2 s ; 1 appauvri par cycle ; retire 10 000 FE à l'état 400
- Concasseur : 20 ticks (1 s) par item, uranium brut → ×2 concassé ; pitchblende → 0 ou 1 poudre
- Durées : centrifugeuse 2 s, séparateur 5 s, cristalliseur 6 s, retraitement 5 s, calcination 5 s, bassin 30 s (128 FE/tick et 12 d'eau par barre) ; détails dans [[Recettes des machines]]
- Retraitement : sort nitrate de plutonium ×1 + uranium appauvri ×2 + déchets ×1
- Crafts clés : pastille ×3 = 7 lingots de plomb + marteau + 1 enrichi ; barre = 3 pastilles + 2 zicronium ; MOX = 3 pastilles MOX + 2 zicronium (2026-12-23) ; 9 appauvri → 1 enrichi ; fluor, hexafluorure et concentré liquéfié = alambic (voir [[Recettes de craft]])
- CIPU : 30 FE/tick, 80 ticks (4 s), concentré → radiférent ou sable → silicium
- Réacteur : chaleur 0–100 (fusion à 100), vapeur 0–16 000, capacité 8000, profondeur 0–15 (défaut 8) ; énergie = 64 × (15 − profondeur) / 15 × (1 + 0,5 × MOX) FE/tick ; MOX = +50 % de puissance
- Fusion : cratère de rayon 12, explosion puissance 25, dégâts 60 dans ~20 blocs
- Tuyau : capacité 500, transfert max 40 par tick, équilibrage si écart > 4
- Machines thermiques (`Rcmachinethermal`) : chaleur 0–100, gain 0,5 en marche, refroidissement 0,04 + 0,003 × chaleur, +0,6 avec eau au-dessus de 40 (eau −1 par tick), surchauffe à 95 (retour à 60), eau max 4000
- Barres de GUI : FE 0–20 (pas 1000) ou 0–7 (pas 2500), chaleur = rcHeat ÷ 5, eau = rcWater ÷ 200, progression 0–8
- Éolienne : 32 FE (pluie/orage + ciel), 16 FE (clair + ciel ou pluie sans ciel), 8 FE (clair sans ciel), ciel testé au-dessus ; × bonus de hauteur `y/100` (0,25–1, plein à y = 100) ; puissance partagée entre les câbles branchés ; rendu custom `UraniumWindTurbineRenderer` (hélice 60/180/360 °/s avec accélération progressive, ne disparaît plus en levant la tête)
- Guides (**How it works**, touche P) : machines à interface, stockage et Façonneuse ; **fiche de recette** (touche C) pour tous les objets, avec le total des matières premières
- **Façonneuse** (`shaper`) : établi 5×5 qui fabrique toutes les machines. 20 000 FE ; premier courant : clic droit avec du charbon (1600 FE pièce, accroupi = toute la pile)
- **Musiques de boss** : une par boss et par phase (`vaelkor_phase1/2/3`, `thorium_…`, `orlogar_…`, `vesper_…`, `rufus_…`, Ressources → Sons), et 6 disques (`disc_vaelkor`, `disc_donar`, `disc_orlogar`, `disc_vesper`, `disc_rufus`, `disc_uriel`), voir [[Monde et créatures]] § Boss
- Panneau solaire : 48 FE/tick (clair + ciel), 24 FE/tick (pluie ou orage + ciel), 12 FE/tick (pluie + orage + ciel)
- ForgeFlow : compte à rebours de 300 ticks ; câble actif = `forgeFlow` 1024
- Équipement (2026-12-23) : échelle de puissance dans l'ordre de l'arbre — Thorium 17 déf. (25 dur., robustesse 1,0) → Uranium 20 déf. (3/8/6/3, 35 dur., robustesse 2,5 ; outils eff. 18, durabilité 4200, dégâts 9/7/11/7/1, enchant 30, tier NETHERITE) → Vaelkor 12 dégâts, 1,3 vitesse, eff. 20, dur. 5000, enchant 35 → grande aiguille d'Orlogar 12 dégâts, 1,4 vitesse, eff. 22, dur. 5500, enchant 38 → Polonium 24 déf. (4/9/7/4, 45 dur., robustesse 4,0, KB 0,1 ; outils eff. 24, durabilité 6000, dégâts 11/8/13/8/1, enchant 40, tier NETHERITE) → Slotin 15 dégâts, 1,5 vitesse, eff. 36, dur. 8192, enchant 84 ; **dégâts réduits le 2026-12-24** (« trop op »), efficacité et durabilité inchangées ; Hazmat 7 déf. (utilitaire)

## Commandes utiles
- `/uranium unlockall <joueur>` : tout l'arbre découvert, toutes les machines et crafts utilisables ; `/uranium resetall <joueur>` : remise à zéro (opérateur) — les commandes restent sous `/uranium` malgré le mod ID `radiocraft`

## Pièges de nommage
- Préfixe `Rc` = procédures « reactor control » (réacteur, mais aussi séparateur, CIPU, bassin, etc.)
- Formes de câbles et tuyaux : E F I L LC LCC LT LTC S T TC TX TXC TXCC X XC (+ N pour le modèle de câble) ; le sens exact de chaque lettre n'est pas documenté
- Élément `Foo` ↔ fichier Java `FooProcedure.java` ; fichiers de modèles en minuscules (`crusher.json`)
- `Penchblende` est l'orthographe du mod pour la pitchblende ; `Prossesor` pour le processeur
- L'œuf de spawn du cerf cristallin s'appelle `crystalstag_spawn_egg` ; l'ancien id `crystalstagspawnegg` (et l'élément `Crystalstagspawnegg`) a été supprimé le 2026-12-03

## Trous connus
- (Réglé le 2026-12-09 : toutes ces machines ont maintenant une recette `Craft*`, outils/armure uranium réparés) Anciennes recettes introuvables : capsule vide, Encapsulating unit, analyseur XRF, concasseur, centrifugeuse, séparateur, CIPU, cristalliseur, réacteur, solaire, éolienne, batterie, câbles, seau d'acide sulfurique (détail dans [[Recettes de craft]])
- Recettes des outils et armures en uranium : cassées (ingrédient `deleted_mod_element`)
- Arbre technologique : le nœud `pitch_ore` pointe par défaut sur `rawradiumore` (l'ancien `penchblendeore` n'existe plus) ; le système Radium ne peut pas être terminé en survie tant que la capsule vide n'est pas obtenable (voir [[Arbre technologique]])
- Butins des mobs (2026-12-08, compilés, non testés en jeu) : poisson-chat → morue ×1–2 + déchets de fission ×1 (30 %) ; cerf → cristal radiférent ×1–2 (50 %) ; boss → uranium enrichi ×4, lâché 3 s après sa mort (sinon `Thoriumbossmort` l'efface)
- Boss (2026-12-22) : **Vaelkor** (800 PV, sceau `meltdown_sigil`) garde la fin du système Uranium à la place du poisson-chat ; **Donar** (450 PV, balise `fusion_beacon`) remplace le Lien Thorium-Uranium depuis le 2026-12-23 et reste un bonus. Combat dans `UraniumBosses` ; à équilibrer par l'équipe et à tester en multijoueur
- Boss du Radium (2026-12-23) : **Orlogar, the Radium Clockmaker** (900 PV, 2 phases, clé `winding_key`) garde la fin du système Radium à la place du cerf cristallin. À tester en multijoueur et en survie
- Boss du Polonium (2026-12-23) : **Vesper, the Silent Dose** (950 PV, invitation `masked_invitation`), bonus. Combat pas encore vu en jeu en entier
- Boss optionnel (2026-12-23) : **Uriel, the First Light** (4 phases, 4 prises mortelles, cinématiques) dans la dimension **The Empyrean**, atteinte avec l'auréole de Trinity (`halo_of_trinity`). À équilibrer avec un équipement de survie et à tester en multijoueur
- Boss final (2026-12-22) : **Rufus, the Demon Core** (1024 PV, 3 phases) dans la dimension **Ground Zero**, atteinte avec l'assemblage critique (`critical_assembly`) + un cœur de plutonium. À équilibrer avec un équipement de survie et à tester en multijoueur
- Concasseur : 10 000 FE retirés par tick de broyage (probable valeur de test, à confirmer)
- Valeur exacte de l'évent « fermé » du réacteur : à vérifier
- Presse hydraulique et générateur à charbon : pas d'élément correspondant dans le workspace
- Fluides réels (réservoirs NeoForge, seaux) : à faire après les fluides virtuels
