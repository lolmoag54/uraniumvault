---
tags: [projet, mod-uranium, logique, journal]
---

# Journal de l'arbre technologique

Retour : [[Mod Uranium]] · [[Arbre technologique]] · [[Journal]] · [[Fiche rapide]]

Suivi de tout ce qui touche l'arbre technologique (`UraniumTechTree.java`, `UraniumPonderPip.java`) : où on en est, ce qui a changé, ce qui reste à faire. La référence technique détaillée est [[Arbre technologique]] ; le détail du Ponder est dans [[Ponder - animations]].

## RÈGLE : à chaque changement
1. Ajouter ici une entrée datée (plus récent en haut) : ce qui a changé, pourquoi, état de compilation et de test.
2. Mettre à jour l'état actuel ci-dessous si une valeur change (nombre de nœuds, systèmes, touches, limites).
3. **Synchroniser** : répercuter dans [[Arbre technologique]], [[Journal]], [[Fiche rapide]], [[Systèmes techniques]] et les notes touchées, puis vérifier le workspace (`C:\Users\lolmo\Documents\mcreator_true`) contre le vault.
4. Ne pas modifier le workspace sans le noter ici (et jamais `radiocraft.mcreator` MCreator ouvert, voir [[Erreurs et pièges]]).

## État actuel (2026-12-23, fichiers vérifiés dans `mcreator_true`)
| Point | Valeur |
|---|---|
| Fichiers | `UraniumTechTree.java` (modifié le 2026-12-22 : touche configurable + fermetures), `UraniumPonderPip.java` (~6 Ko), `UraniumWindTurbineRenderer.java` (~7 Ko) ; `UraniumStorage.java` (~104 Ko) est le code du stockage, hors arbre |
| Systèmes | Metals → Thorium → Uranium → Radium → Plutonium (chaîne stricte) |
| Nœuds | 106 = 104 obligatoires (Metals 8, Thorium 15, Uranium 47, Radium 22, Plutonium 12) + 2 bonus (monazite, boss Thorium), chiffres de [[Arbre technologique]], **non recomptés dans le code** le 2026-12-11. Le journal du 2026-12-09 cite aussi une branche bonus « stockage » dans Radium sous la RAM, absente de ce décompte : à vérifier |
| Touches | **Techtree key** (élément MCreator `Techtreekey`, configurable dans Options → Contrôles, **K** par défaut) pour ouvrir/fermer l'arbre (et fermer almanach/fiche de craft/Ponder), **M** almanach (depuis l'arbre), **N** prochaine étape, **P** Ponder (la touche **T**, repli 2D, a été retirée le 2026-12-08) |
| Équipement | Ordre de puissance = ordre de l'arbre (2026-12-23) : Thorium 17 déf. (25 dur., rob. 1,0) → Uranium 20 déf. (3/8/6/3, 35 dur., rob. 2,5 ; outils eff. 18, dur. 4200, ench. 30, dég. 16/12/20/13/2, tier NETHERITE) → Vaelkor 20 dég., 1,3 vit. (eff. 20, dur. 5000, ench. 35) → Polonium 24 déf. (4/9/7/4, 45 dur., rob. 4,0, KB 0,1 ; outils eff. 24, dur. 6000, ench. 40, dég. 24/18/30/19,5/3, tier NETHERITE) → Slotin 40 dég., 1,5 vit. (eff. 36, dur. 8192, ench. 84, tier NETHERITE) ; Hazmat 7 déf. (inchangée) ; outils ≥ 2× netherite |
| Verrouillage | crafts (table + grille 2×2) et clic droit machines tant que le nœud n'est pas découvert |
| Chasses | `gate_uranium` = poisson-chat muté, `gate_radium` = cerf cristallin (attributions proposées par Claude, à confirmer) |
| Compilation | builds réussis les 2026-12-08, 09 et 10 (MCreator, *Regenerate Code + build*) d'après [[Journal]] ; Ponder v5 compilé ; équilibrage équipement compilé le 2026-12-22 (`compileJava` Gradle) ; outils 2× netherite compilés le 2026-12-23 (`compileJava` Gradle) |
| Test en jeu | fait par Claude les 2026-12-08, 09 et 10 (écran, verrouillage, Ponder, `/uranium unlockall`, mondes de test) d'après [[Journal]] |

## À faire / en attente
- Fait : l'écran, le verrouillage et le Ponder ont été testés en jeu les 2026-12-08 à 10 (cadrage, cartes, labels, fluidité du Ponder à revérifier si Paul se plaint).
- Fait : Ponder 3D (`UraniumPonderPip`) compilé et testé (v4 le 2026-12-08, v5 le 2026-12-09) ; sources dans `mcreator_true\ref`.
- Ajouter à l'arbre les éléments créés le 2026-12-06 : Motherboard, DRAM, Engravedsilicon, Engravingtool, Central unit (absents de l'arbre ; l'arbre ne contient que `silicon`, `ram`, `processor`). **Non revérifié dans le code le 2026-12-11** : le journal du 2026-12-09 ne cite que la mise à jour de `RecipeIndex` pour ces recettes, pas l'ajout de nœuds.
- Réglé le 2026-12-09 : recettes `Craft*` (capsule vide, Encapsulating unit, analyseur XRF, etc.), `Steelrecipe` et `SteelHammerRecipe`. Silicium gravé et outil de gravure : pas de recette connue (non revérifié).
- Fait le 2026-12-08 : `drop(...)` ajoutés dans l'almanach pour les trois mobs.
- Confirmer `pitch_ore` (pointe sur `rawradiumore`) et les attributions des chasses.
- Boss Thorium : butin ajouté le 2026-12-08 (uranium enrichi ×4, lâché 3 s après la mort) ; toujours pas de spawn naturel, reste un nœud bonus.

## Historique (plus récent en haut)

### 2026-12-23 : outils au minimum 2× netherite, réalignés sur l'arbre (compilé, non testé en jeu)
- Demande de Paul : « il faut que tout les outils soit au minimum 2x plus puissante que la netherite donc realigne moi les puissance a partir du tech tree ».
- MCreator fermé avant modification (vérifié : aucun processus MCreator/Java). Sauvegarde : `uranium.mcreator.bak_outils_2x` + copie des 24 fichiers concernés dans `%TEMP%\opencode\backup_outils2x_20261223`. Fichiers modifiés : 12 `.mod.json` (`UraniumSword/Pickaxe/Axe/Shovel/Hoe`, `PoloniumSword/Pickaxe/Axe/Shovel/Hoe`, `VaelkorGreatsword`, `SlotinScrewdriver`) + leurs 12 classes Java générées ; `uranium.mcreator` non modifié (aucune entrée de registre changée).
- Échelle obtenue (dégâts épée/pioche/hache/pelle/houe ; efficacité ; durabilité ; enchantement ; tier NETHERITE pour tous) :
  - **Uranium** (palier 3, premier palier d'outils du mod) : 16/12/20/13/2 ; 18 ; 4200 ; 30 — minimum 2× la netherite (8/6/10/6,5/1 ; eff. 9 ; dur. 2031 → minimum 4062 ; ench. 15 → minimum 30) ; vitesses vanilla 1,6/1,2/1,0/1,0/4,0.
  - **Vaelkor** (nœud bonus `vaelkor_sword` de `gate_uranium`, entre Uranium et Polonium dans l'arbre) : 20 dégâts, vitesse 1,3, eff. 20, durabilité 5000, enchant 35 ; vague de corium inchangée.
  - **Polonium** (palier 6, après Radium) : 24/18/30/19,5/3 ; 24 ; 6000 ; 40 — 3× la netherite aux dégâts ; vitesses vanilla.
  - **Slotin** (boss final Rufus, sommet) : 40 dégâts, vitesse 1,5, eff. 36, durabilité 8192, enchant 84 ; rayon Cherenkov et blink inchangés.
- Vaelkor n'est plus « au sommet » : il est placé entre les outils Uranium et les outils Polonium, conformément à son nœud du tech tree (avant Plastics → Radium → Polonium). Si Paul préfère le garder au-dessus de Polonium, il suffit de remonter ses valeurs.
- Armures inchangées ; marteau en acier (outil de fabrication) inchangé.
- Vérifié : `gradlew compileJava --offline -x createMinecraftArtifacts` → **BUILD SUCCESSFUL**. Non testé en jeu.
- À faire par Paul : rouvrir MCreator → **Build & Gradle → Regenerate Code** (les `.mod.json` doivent régénérer le Java à l'identique) puis tester.

### 2026-12-22 : équilibrage des armures et outils dans le sens de l'arbre (compilé, non testé en jeu)
- Demande de Paul : « par rapport au tech tree réarrange la puissance des armures et des outils dans le workspace pour que la puissance aille dans le même sens que le tech tree ».
- MCreator fermé avant modification (règle vault). Fichiers modifiés : 14 `.mod.json` (`UraniumSword`, `UraniumPickaxe`, `UraniumAxe`, `UraniumShovel`, `UraniumHoe`, `PoloniumSword`, `PoloniumPickaxe`, `PoloniumAxe`, `PoloniumShovel`, `PoloniumHoe`, `VaelkorGreatsword`, `UraniumArmor`, `Enriched_uranium_armorArmor`, `PoloniumArmor`) + les 14 classes Java générées correspondantes.
- Échelle obtenue (Thorium < Uranium < Polonium ; Vaelkor au sommet) :
  - **Thorium** (inchangé) : 17 déf. (2/7/6/2), durabilité 25, robustesse 1,0, enchant 12.
  - **Uranium** : 20 déf. (3/8/6/3), durabilité 35, robustesse 2,5, enchant 14, KB 0 ; armure isolée identique ; outils : eff. 9, durabilité 2000, enchant 15, dégâts épée/pioche/hache/pelle/houe 8/6/10/6,5/1, vitesses vanilla 1,6/1,2/1,0/1,0/4,0.
  - **Polonium** : 24 déf. (4/9/7/4), durabilité 45, robustesse 4,0, enchant 18, KB 0,1 ; outils : eff. 12, durabilité 3000, enchant 18, dégâts 11/8/12/8/1,5.
  - **Vaelkor** : 16 dégâts, vitesse 1,3, eff. 12, durabilité 4096, enchant 20, tier NETHERITE (avant : 32 dégâts, eff. 18, enchant 84, tier DIAMOND).
  - **Hazmat** : inchangée (7 déf., utilitaire radiation).
- Les anciennes stats uranium (90 déf. 12/36/30/12, 24 dégâts, vitesse 18, enchant 84, durabilité 3072) étaient des valeurs de test inversant l'ordre de l'arbre.
- Vérifié : `gradlew compileJava --offline -x createMinecraftArtifacts` → **BUILD SUCCESSFUL**. Non testé en jeu.
- À faire par Paul : rouvrir MCreator → **Regenerate Code** (les `.mod.json` doivent régénérer le Java à l'identique) puis tester.
- Remarque : `UraniumArmorEvenementDeTickProcedure` fait exploser l'armure uranium (puissance 100) et la détruit dès qu'elle est endommagée ; non modifié car hors demande, à vérifier.

### 2026-12-22 : touche de l'arbre = raccourci configurable MCreator (compilé, non testé en jeu)
- Demande de Paul : la touche qui ouvre l'arbre doit être celle définie dans MCreator (`Techtreekey`, « Techtree key », catégorie Inventaire, K par défaut), et non un raccourci distinct.
- `UraniumTechTree.java` : `TechTreeClient.KEY` = `UraniumModKeyMappings.TECHTREEKEY` (import `net.mcreator.uranium.init.UraniumModKeyMappings`) ; suppression du `KeyMapping` `key.uranium.tech_tree` (catégorie MISC) et du bloc `ModBus` qui l'enregistrait (`RegisterKeyMappingsEvent` n'est plus importé). Le tick `GameBus` consomme toujours `KEY.consumeClick()` et ouvre l'arbre quand aucun écran n'est ouvert.
- Fermetures : l'écran de l'arbre utilisait déjà `TechTreeClient.KEY.matches(e)` ; les `KEY_K` codés en dur sont retirés des fermetures de l'arbre, de l'almanach, de la fiche de craft et du Ponder, remplacés par `TechTreeClient.KEY.matches(e)` (Échap, E, M, P, C conservés). Changer la touche dans Contrôles change donc aussi la touche de fermeture.
- `key.uranium.tech_tree` reste dans `en_us.json` et `uranium.mcreator` mais n'est plus utilisé (aucun changement du registre ; MCreator était ouvert, seul le code verrouillé `UraniumTechTree.java` a été modifié).
- Vérifié : `gradlew compileJava --offline -x createMinecraftArtifacts` → **BUILD SUCCESSFUL**. La tâche `createMinecraftArtifacts` échouait car le client Minecraft lancé (PID 7924) verrouillait `build/moddev/artifacts/minecraft-patched-26.1.2.95.jar`. À faire par Paul : relancer le client pour tester la nouvelle touche.
- Remarque vault ↔ workspace : le vault mentionne un renommage `uranium` → `radiocraft` (2026-12-18) mais le workspace `mcreator_true` est toujours `uranium` (`MODID = "uranium"`, `uranium.mcreator`, aucun dossier `net/mcreator/radiocraft`). Signaler à Paul avant de corriger le reste du vault.

### 2026-12-20 : arbre branché sur la Façonneuse (non compilé, non testé)
- `UraniumTechTree.java` modifié (3 endroits dans `RecipeIndex`) : `load()` appelle `addShaper(...)` pour chaque motif de `ShaperLogic.shapes()` (carte « Shaper » 5×5, station `uranium:shaper`, note avec durée et FE, ingrédients comptés, `USED_IN` alimenté) ; `parseRecipe` ignore toute recette JSON dont le résultat est `ShaperLogic.isShaperOnly(...)`. Effet : « HOW TO GET » des machines et utilitaires montre le motif de la Façonneuse, plus l'ancien craft de table.
- 10 recettes manuelles `storage_*` déplacées dans `removed_recipes_shaper/` (workspace). Les entrées correspondantes de `RECIPE_FILES` sont inoffensives.
- Le dessin de la recette utilise `cell = 17` px : une grille 5×5 fait 85 px de large, à vérifier visuellement dans le panneau de détail.
- Reste : supprimer les 32 éléments recettes dans MCreator (liste dans [[Façonneuse (Shaper)]]), puis retirer leurs noms de `RECIPE_FILES`.

### 2026-12-19 : Façonneuse v2, crafts de machines réservés
- **Arbre non modifié ce jour-là** (voir l'entrée du 2026-12-20). Effet de bord : le blocage des crafts de machines est maintenant fait par `ShaperLogic` (résultat de la table, de la grille 2×2 et de la forge vidé pour 43 objets), en plus du verrouillage de l'arbre.
- **À faire avant de supprimer les anciens crafts** : brancher `RecipeIndex` sur `ShaperLogic.shapes()` (fait le 2026-12-20, voir ci-dessus). La Façonneuse elle-même n'a pas de nœud dans l'arbre.
- Non compilé, non testé en jeu. Détails : [[Façonneuse (Shaper)]].

### 2026-12-11 : synchronisation vault ↔ workspace
- Demande de Paul (« sync de tout ») ; le vrai workspace est `mcreator_true`. Vérifié : liste des éléments (≈ 420), fichiers Java (`UraniumTechTree.java` 295 374 octets, daté du 2026-12-09 13 h 30), présence des 20 `Adv*`, 15 `Craft*`, 40 éléments thorium, 36 fichiers de stockage. Aucun changement de l'arbre après le 2026-12-09 constaté (code de l'arbre non relu ligne par ligne). Ce journal avait pris du retard : les entrées des 2026-12-08 à 10 ci-dessous sont reprises de [[Journal]]. Rien modifié dans le workspace.

### 2026-12-10
- Pas de changement de l'arbre. Le stockage (UM-5) est passé en éléments MCreator ; noms de registre inchangés, donc l'arbre et ses recettes aussi. Le verrou de l'arbre passe avant les clics du stockage (`PlayerInteractEvent` à priorité basse).

### 2026-12-09
- Ticket UM-2 (Thorium) : système Thorium rempli (colonnes locales 0–9, décalages Uranium 15 / Radium 27 / Plutonium 30, 15 nœuds obligatoires), animation d'ouverture (onde radiale, anneaux, « pop » des nœuds, < 0,8 s), index objet → nœud mis en cache (appelé à chaque tick par les verrous). **Ponder v5** : mise en page selon la fenêtre, cadrage auto, balayage de caméra à l'ouverture, chute/écrasement/poussière des blocs, scènes des 4 machines thorium. Voir [[Ponder - animations]].
- Demande de Frivolus : arbre plus compréhensible (cadres de progrès vanilla, fond en texture de bloc par palier, flèches sur les liens, coche verte, carte « What to do next », textes simplifiés), commande `/uranium unlockall` et `/uranium resetall`, 20 achievements `Adv*`, recettes `Craft*`.
- Correctifs : `RecipeIndex` (liste de fichiers écrite à la main) ne connaissait pas plusieurs recettes (unité centrale, RAM, DRAM, carte mère, processeur, hexafluorure) → panneau « HOW TO GET » vide ; nœuds bonus sans combat affichés «BOSS» ; texte « Mine it with a pickaxe » pour du sable ; touche `key.uranium.tech_tree` non traduite.
- Ticket UM-5 (stockage) : branche **bonus** dans Radium sous la RAM + recettes dans `RecipeIndex` (d'après [[Journal]], à recouper avec le décompte des nœuds ci-dessus).

### 2026-12-08
- **Ponder v4** : bug « on voit en dessous » corrigé (pitch de la caméra inversé dans `UraniumPonderPip`) ; Ponder réservé aux 12 machines à interface (`PonderScreen.MACHINES`), une scène détaillée par machine avec vraie interface animée ; ouverture/fermeture animées ; raccourci T retiré. **Arbre** : icônes toujours visibles au dézoom, cadrage auto minimum 0,40×, animations d'ouverture/fermeture, légende encadrée, boutons < Back / Next > et Build again retirés, mini-carte masquée quand la place manque, message de verrouillage qui nomme le vrai système bloquant.
- Butins des mobs et `drop(...)` de l'almanach ajoutés ; éolienne : rendu custom `UraniumWindTurbineRenderer`. Build réussi, testé en jeu. Voir [[Journal]].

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
