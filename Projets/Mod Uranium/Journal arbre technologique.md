---
tags: [projet, mod-uranium, logique, journal]
---

# Journal de l'arbre technologique

Retour : [[Mod Uranium]] · [[Arbre technologique]] · [[Journal]] · [[Fiche rapide]]

Suivi de tout ce qui touche l'arbre technologique (`UraniumTechTree.java`, `UraniumPonderPip.java`) : où on en est, ce qui a changé, ce qui reste à faire. La référence technique détaillée est [[Arbre technologique]] ; le détail du Ponder est dans [[Ponder - animations]].

## RÈGLE : à chaque changement
1. Ajouter ici une entrée datée (plus récent en haut) : ce qui a changé, pourquoi, état de compilation et de test.
2. Mettre à jour l'état actuel ci-dessous si une valeur change (nombre de nœuds, systèmes, touches, limites).
3. **Synchroniser** : répercuter dans [[Arbre technologique]], [[Journal]], [[Fiche rapide]], [[Systèmes techniques]] et les notes touchées, puis vérifier le workspace (`C:\Users\lolmo\Documents\mcreator`) contre le vault.
4. Ne pas modifier le workspace sans le noter ici (et jamais `uranium.mcreator` MCreator ouvert, voir [[Erreurs et pièges]]).

## État actuel (2026-12-22)
| Point | Valeur |
|---|---|
| Fichiers | `UraniumTechTree.java` (~350 Ko, modifié le 2026-12-22), `UraniumPonderPip.java` |
| Systèmes | Metals → Thorium → Uranium → Plastics → Radium → Polonium → Plutonium (chaîne stricte) |
| Nœuds | 167 (obligatoires + bonus), compteur en haut de l'arbre |
| Touches | **K** arbre, **F** recherche, **N** prochaine étape, **O** vue d'ensemble, **C** recette, **P** guide, **M** almanach, **Retour arrière** nœud précédent |
| Verrouillage | crafts (table + grille 2×2) et clic droit machines tant que le nœud n'est pas découvert |
| Chasses | `gate_uranium` = Vaelkor depuis le 2026-12-22 (avant : poisson-chat muté), `gate_radium` = cerf cristallin (attributions proposées par Claude, à confirmer) |
| Compilation | construit dans MCreator le 2026-12-22 |
| Test en jeu | fait en solo le 2026-12-22 (écran, recettes, guides) ; multijoueur non testé |

## À faire / en attente
- Lancer le client (`runClient`) : cadrage, taille des cartes, seuil des labels, fluidité du Ponder.
- Compiler et tester le Ponder 3D (`UraniumPonderPip`, API PiP de Minecraft 26.1) ; sources dans `mcreator\ref`.
- Ajouter à l'arbre les éléments créés le 2026-12-06 : Motherboard, DRAM, Engravedsilicon, Engravingtool, Central unit (absents de l'arbre ; l'arbre ne contient que `silicon`, `ram`, `processor`).
- Recettes introuvables qui bloquent Radium en survie : capsule vide, Encapsulating unit, analyseur XRF ; acier, silicium gravé et outil de gravure sans recette.
- Almanach : aucun `drop(...)` pour les trois mobs.
- Confirmer `pitch_ore` (pointe sur `rawradiumore`) et les attributions des chasses.
- Rufus : le texte « Defeat this creature to unlock the next tier » s'affiche sur son nœud alors qu'il n'y a pas de palier après lui (commun à tous les nœuds à tuer).
- Boss : à tester en multijoueur (nœud crédité à tous les joueurs dans 48 blocs).

## Historique (plus récent en haut)

### 2026-12-22 (après-midi) : boss final Rufus
- 4 nœuds bonus Plutonium : `critical_assembly` (19,10, parent `core`), `rufus` (20,10, à tuer), `slotin_screwdriver` (21,9) et `sleeping_core` (21,11). Almanach à 5 mobs. `RECIPE_FILES` + `critical_assembly_recipe`.
- Table de craft en plomb supprimée par l'équipe : nœud, recette 4×4 du réacteur et recette de la Façonneuse retirés. 167 nœuds en tout.
- Construit et vu en jeu : les 4 nœuds se débloquent dans l'ordre, la mort de Rufus est bien créditée.

### 2026-12-22 (nuit) : écran revu, fiche de recette, Façonneuse
- **Onglets** : `tabWidth(i, mode, done)`, 3 largeurs possibles ; les 8 onglets tiennent toujours. Bouton de statut « Show: all / to do / done ».
- **Cadrage** : `frame()` ne descend plus sous 0,5× (noms lisibles) et se centre sur la prochaine étape ; `snap()` arrondit le zoom au pixel ; `overview` (**O** ou bouton) montre tout le palier. `MIN_ZOOM` 0,1.
- **Recherche** : `searchResults()` / `drawSearch()` (8 résultats, ↑/↓, Entrée, clic). Toutes les touches sont avalées pendant la saisie (avant, R, N, E… lançaient les raccourcis).
- **Panneau** : découpe (`enableScissor`), défilement doux, cases claires (`Draw.slot`), ingrédients cliquables, historique (**Retour arrière**), croix de fermeture. « NEXT TO PLUTONIUM » retiré. Carte « What to do next » repliable, absente quand il n'y a rien à faire.
- **`CraftScreen`** (nouveau) : fiche de recette d'un objet, avec ou sans nœud. `RecipeIndex.BY_ITEM`, `TechTree.recipesFor / makes / nameOf`.
- **Touches selon le clavier** : `Draw.letter(e)` (M, Q et A étaient faux en AZERTY).
- `RECIPE_FILES` : 12 `comp_*`, `shaper_recipe`, `bismuth_ingot_smelting`, `plastic_sheet_smelting`. Réacteur : la recette 4×4 de la table de plomb (procédure `Reactorcraftingrecipe`) est affichée en plus de celle de la Façonneuse.
- Nœud bonus `shaper` (Metals 2,4, parent `steel`) : bonus pour ne bloquer aucune partie en cours. 164 nœuds en tout.
- Construit, vu en jeu.

### 2026-12-22 : boss Vaelkor et fusion avec la Façonneuse
- `gate_uranium` = tuer Vaelkor (même id, progression gardée) ; nœuds bonus `meltdown_sigil` (11,13), `vaelkor_sword` (12,9), `fusion_beacon` (Thorium 8,2) ; almanach à 4 mobs ; `RECIPE_FILES` + les 2 recettes d'invocation ; boss crédités à tous les joueurs proches.
- Le fichier envoyé avec la Façonneuse partait d'une version d'avant les guides du stockage : fusion des deux, rien de perdu (recettes de la Façonneuse et guides).
- Construit et vu en jeu.

### 2026-12-17 (soir) : guides du stockage
- Retour de Paul : « les crafts des nouveaux trucs et comment ils fonctionnent ne sont pas affichés ». Les recettes étaient bien indexées (HOW TO GET visible une fois le nœud débloqué) ; il manquait le **How it works**. Ajout de 11 nœuds `st_*` dans `PonderScreen.MACHINES` et de 7 scènes (`stNetworkScene`, `stTerminalScene`, `stBusScene`, `stWorkbenchScene`, `stWirelessScene`, `stEncoderScene`, `stAssemblerScene`) : blocs en 3D + explications, sans étape GUI (pas de texture). Description de `st_terminal` : mention de la table de craft. Testé (encodeur), synchronisé.

### 2026-12-17 (15 h 45) : lignes visibles au dézoom
- Les liens disparaissaient par morceaux en vue dézoomée (trait de 1 unité < 1 pixel). `lw(th) = max(th, ceil(th / zoom))` pour les liens, ombres, talons et cadres de talons ; `arrowHead(..., k)` agrandit la flèche (k ≤ 3). Testé en jeu, synchronisé.

### 2026-12-17 : espacement et autocraft
- Demande de Frivolus : lignes qui se touchent presque, nœuds trop proches. Plastics et Polonium remis en page (rangées paires, espacement 2 ; armures/outils en colonnes séparées ; plus de parent et enfant dans la même colonne).
- Nouveau rendu des liens entre systèmes (`farLink` : système différent et saut de plus de 2 colonnes, retour en arrière ou plus de 4 rangées d'écart) : **talon** court (`drawStub`, 20 px, flèche, mini-icône du parent dans un cadre 14×14, décalé de 13 px s'il y en a plusieurs) au lieu d'une longue ligne qui traverse l'arbre ; la ligne complète revient quand le lien est sur le chemin sélectionné.
- Nœuds bonus Radium `st_pattern` (13,6), `st_encoder` (14,6), `st_assembler` (14,7) ; `RECIPE_FILES` + `blank_pattern_recipe`, `pattern_encoder_recipe`, `crafting_assembler_recipe`.
- Build réussi, vu en jeu (talons OK, Plutonium bien espacé), synchronisé.

### 2026-12-14 : système Plastics (UM-8)
- `SYS_PLASTICS` (palier 4, ambre) entre Uranium et Radium ; paliers Radium 5, Polonium 6, Plutonium 7 ; `off()` Plastics 28, Radium 39, Polonium 54, Plutonium 55 ; `BG_BLOCKS` + `smooth_basalt` en 4ᵉ position.
- 19 nœuds (`pl_*`, `hz_*`, asphalte et bloc en bonus), `gate_uranium` ouvre Plastics, racines Radium (`pitch`, `portal`) sur `pl_sheet`.
- `process(...)` des 4 machines, `addManual` pour la pelle et le four ; 13 recettes dans `RECIPE_FILES` ; Ponder des 4 machines.
- Build réussi, testé en jeu (« Tier 4: Plastics »), synchronisé.

### 2026-12-13 : système Polonium (UM-7)
- `SYS_POLONIUM` (palier 5, violet) inséré entre Radium et Plutonium (`SYSTEMS` passe à 6, Plutonium palier 6) ; `off()` Polonium 42, Plutonium 43 ; `BG_BLOCKS` + `tuff_bricks` en 5e position.
- 22 nœuds Polonium (`po_*`, `pa_*`, `pt_*` bonus), `nitric` déplacé dans Polonium, racines Plutonium sur `po_ingot`, texte de `gate_radium` et du Ponder XRF → « polonium tier ».
- `RecipeIndex.RECIPE_FILES` + 16 recettes ; `process(...)` des 4 machines ; Ponder des 4 machines (`MACHINES`, `sceneFor`, `poStd`).
- Build réussi, testé en jeu (écran « Tier 5: Polonium »), synchronisé.

### 2026-12-07
- Création de ce journal. Reprise de tout l'historique des améliorations de l'arbre (ci-dessous) à partir de [[Arbre technologique]], de [[Journal]] et des comptes rendus de Paul.
- Constat de synchronisation : `UraniumTechTree.java` ne contient pas les cinq éléments électroniques du 2026-12-06 (voir « À faire »).

### 2026-12-06 : Ponder façon Create
- Demande de Paul : animations explicatives façon Ponder de Create (capture de référence), puis « fait la vue 3D comme Create ».
- v1 : classe `PonderScreen` dans `UraniumTechTree.java`, scène isométrique, bulles de texte, barre d'étapes, bouton **How it works (P)** ; scènes écrites à la main (énergie, éolienne, refroidissement, réacteur, centrifugeuse) et générées automatiquement pour les autres nœuds.
- v2 (retour « c'est moche ») : sol en losanges, plateforme auto-dimensionnée, 4 points de vue (Q/E), zoom molette, ombres, câbles et tuyaux dessinés comme des conduits.
- v3 : vrai rendu 3D via un renderer picture-in-picture (`UraniumPonderPip.java`), blocs réels, caméra orbitale (drag, Q/E, ↑/↓, molette, T pour le repli 2D). Sources Minecraft/NeoForge 26.1.2.95 copiées dans `mcreator\ref`. **Non compilé, non testé.** Piège : la première extraction des sources mélangeait des versions NeoForge.
- Paul exige un rendu fidèle à Create, sans substituts.

### 2026-12-05 : optimisation et simplification
- Retour de Paul : « c'est très mal optimisé ça lag et c'est très moche ».
- Cause du lag : diagonales dessinées pixel par pixel, anneaux point par point, dégradés en dizaines de bandes, halos/biseaux/rivets/anneaux rotatifs sur chaque nœud, particules, étoiles, poussière, scanlines, balayage radar, compteur Geiger, vignette.
- Corrections : `Draw.thickLine` en un seul quad pivoté, anneaux en segments, `fillGradient`, culling des nœuds et liens hors écran, LOD (sous 0,34× plaques sans icône ; labels à partir de 0,62× ou au survol).
- Rendu : fond dégradé + grille statique, cartes plates avec liseré de catégorie et pastille d'état, liens fins sans fourreau ni comètes, mini-carte en points avec bouton NEXT, pastilles de secteur, brouillard limité à la frontière directe et au boss, almanach simplifié (vitrine cadre + sol, portrait 3D et badge BOSS conservés). Les 90 nœuds et la progression ne changent pas.
- `gradlew compileJava` : BUILD SUCCESSFUL. Pas testé en jeu. Rien commité.

### 2026-12-05 (plus tôt) : refonte visuelle « complète »
- Demande « ajoute-moi tout ça » : plaques biseautées façon circuit imprimé, brouillard de guerre `???`, liens à fourreau et comètes, ambiance par système, mini-carte TACTICAL, anneaux de progression, panneau Trace / Almanac, touche N, toasts TECH UNLOCKED, célébrations SECTOR CLEAR / CORE ONLINE, compteur Geiger, almanach avec portraits 3D holographiques. Remplacée le soir même par la version simplifiée ci-dessus.

### 2026-12-04
- Boss Thorium intégré comme nœud bonus (`thorium_boss`, `bonusKill`), non bloquant ; crédité au joueur le plus proche (40 blocs) lors de la mort scénarisée.
- Icônes du cerf corrigées (`crystalstag_spawn_egg`), boss ajouté à l'almanach, superposition `fuelrod` / `ia_leggings` corrigée (armures isolées en colonne 10), scan d'inventaire passé par `canUse`, libellé « NEXT IN PLUTONIUM », onglet Thorium avec progression bonus `0/1`.
- Compilation réussie.

### 2026-12-01 : refonte à 5 systèmes
- Ordre voulu par Paul : Metals (acier, plomb) → Thorium → Uranium → Radium → Plutonium ; chaque partie part de la fin de la précédente.
- Nouveau type de nœud `kill(...)` (champ `kill`, déblocage par `LivingDeathEvent`) ; `gate_uranium` = poisson-chat muté, `gate_radium` = cerf cristallin ; `Raw radium ore` à la fin du Radium.
- Verrouillage côté serveur : résultat de la table de craft et de la grille 2×2 vidé, clic droit sur les machines annulé si `canUse` est faux. Fioles déplacées dans Uranium. Décalages de colonnes par système (`off()` : 0 / 5 / 9 / 21 / 24).

### 2026-11-30
- 6 nœuds Radium ajoutés (`encapsulating`, `empty_capsule`, `rdiderous_capsule`, `xrf`, `valid_capsule`, `invalid_capsule`) avec leurs procédés ; `pitch_ore` repointé de `penchblendeore` (disparu) vers `rawradiumore`.

### Avant le 2026-11-30 : première version et réécriture
- Écran d'arbre à la place des advancements normaux (ceux-ci existent toujours en parallèle), inspiré de SQ-Nuclear (jar `nuclearsq-0_99_4-beta_1` fourni par Paul), 3 systèmes (Radium, Uranium, Plutonium).
- Réécriture complète de la note [[Arbre technologique]] (structure en sections, tableau des systèmes, détail par système, recettes de machines, guide « Modifier l'arbre », « À surveiller »), avec vérification dans `UraniumTechTree.java` : **K** ouvre l'arbre, **M** ouvre l'almanach depuis l'arbre, le bouton ☢ de l'inventaire ouvre aussi l'arbre et clignote à un nouveau déblocage, almanach sans butin renseigné.
