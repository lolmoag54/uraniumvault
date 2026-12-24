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

## 2026-12-24 : 40 mobs dans l'almanach
- Les 40 mobs du Wasteland ont leur fiche (touche M), voir [[Créatures du Wasteland]]. Aucun nœud ajouté. Compilé dans MCreator.

## 2026-12-23 : Donar et Vesper
- 5 nœuds bonus : `donar_hammer` (Thorium) ; `masked_invitation`, `vesper`, `vesper_needle`, `antidote_charm` (Polonium). `thorium_boss` garde son id et désigne maintenant Donar. Rien n'est obligatoire : la progression des joueurs ne change pas. Compilé dans MCreator.

## 2026-12-23 : textes des objets d'invocation
- Textes de `fusion_beacon`, `winding_key` et `meltdown_sigil` changés : ils emmènent le groupe dans une salle de boss (voir [[Monde et créatures]] § Salles de boss). Aucun nœud ajouté ni déplacé. Compilé.

## 2026-12-23 : fin de la chaîne plutonium
- 9 nœuds ajoutés (8 obligatoires + `pu_block` en bonus) : `pu_purifier`, `pu_purified`, `uo2`, `mox_fab`, `mox_pellet`, `pu_component`, `pu_foundry`, `pu_ingot`, `pu_block`. Plutonium passe à 19 obligatoires + 5 bonus ; total **179** nœuds.
- `calcination` a maintenant pour parent `pu_purified` (avant : `nitrate`), `mox` a pour parents `mox_pellet` + `fuelrod`. Colonnes du système : 12 à 23, rangées 7 à 13 ; Rufus et ses récompenses décalés de 2 colonnes.
- 3 guides « How it works » : `puPurifierScene`, `moxFabScene`, `puFoundryScene` ; retraitement et calcination mis à jour.
- Mondes existants : un joueur qui avait fini Plutonium a de nouveau 8 nœuds à découvrir (rien ne vient après, donc rien ne se bloque).
- Compilé dans MCreator, onglet vu en jeu. Guides et parents définitifs de `uo2` (`po_ingot` + `depleted`, changés après l'essai) : compilés, pas revus en jeu.

## 2026-12-23 : Orlogar garde la fin du Radium
- `gate_radium` demande maintenant de tuer Orlogar (avant : cerf cristallin), avec le même id : la progression des joueurs est gardée. Trois nœuds bonus : `winding_key`, `minute_hand`, `stopped_watch`. Le compteur affiche 170 nœuds en jeu.
- Tous les joueurs à moins de 48 blocs sont crédités, comme pour les autres boss. Almanach à 6 mobs.
- Compilé dans MCreator, nœud et recherche vus en jeu. Crédit du nœud après un vrai combat : pas testé (l'arbre était débloqué par commande).

## État actuel (2026-12-24)
| Point | Valeur |
|---|---|
| Fichiers | `UraniumTechTree.java`, `UraniumPonderPip.java`, `UraniumWindTurbineRenderer.java` ; `UraniumStorage.java` est le code du stockage, hors arbre |
| Systèmes | Metals → Thorium → Uranium → Plastics → Radium → Polonium → Plutonium (chaîne stricte) |
| Nœuds | 179 après la fin de la chaîne plutonium (2026-12-23), puis 5 nœuds bonus ajoutés avec Donar et Vesper, soit 184 d'après les entrées de ce journal (non recompté dans le code) ; compteur en haut de l'arbre |
| Touches | **Techtree key** (élément MCreator `Techtreekey`, configurable dans Options → Contrôles, **K** par défaut) pour ouvrir/fermer l'arbre, **F** recherche, **N** prochaine étape, **O** vue d'ensemble, **C** recette, **P** guide, **M** almanach, **Retour arrière** nœud précédent |
| Équipement | Ordre de puissance = ordre de l'arbre (2026-12-23) : Thorium 17 déf. (25 dur., rob. 1,0) → Uranium 20 déf. (3/8/6/3, 35 dur., rob. 2,5 ; outils eff. 18, dur. 4200, ench. 30, dég. 9/7/11/7/1 depuis le 2026-12-24, tier NETHERITE) → Vaelkor 12 dég., 1,3 vit. (eff. 20, dur. 5000, ench. 35) → Polonium 24 déf. (4/9/7/4, 45 dur., rob. 4,0, KB 0,1 ; outils eff. 24, dur. 6000, ench. 40, dég. 11/8/13/8/1, tier NETHERITE) → Slotin 15 dég., 1,5 vit. (eff. 36, dur. 8192, ench. 84, tier NETHERITE) ; Hazmat 7 déf. (inchangée) ; outils ≥ 2× netherite sauf les dégâts |
| Verrouillage | crafts (table + grille 2×2) et clic droit machines tant que le nœud n'est pas découvert |
| Chasses | `gate_uranium` = Vaelkor depuis le 2026-12-22 (avant : poisson-chat muté), `gate_radium` = Orlogar depuis le 2026-12-23 (avant : cerf cristallin) |
| Compilation | compilé dans MCreator le 2026-12-24 (40 mobs dans l'almanach) |
| Test en jeu | fait en solo le 2026-12-22 (écran, recettes, guides) ; onglet Plutonium et nœud d'Orlogar vus le 2026-12-23 ; multijoueur non testé |

## À faire / en attente
- Fait : l'écran, le verrouillage et le Ponder ont été testés en jeu les 2026-12-08 à 10 (cadrage, cartes, labels, fluidité du Ponder à revérifier si Paul se plaint).
- Fait : Ponder 3D (`UraniumPonderPip`) compilé et testé (v4 le 2026-12-08, v5 le 2026-12-09) ; sources dans `mcreator_true\ref`.
- Ajouter à l'arbre les éléments créés le 2026-12-06 : Motherboard, DRAM, Engravedsilicon, Engravingtool, Central unit (absents de l'arbre ; l'arbre ne contient que `silicon`, `ram`, `processor`). **Non revérifié dans le code le 2026-12-11** : le journal du 2026-12-09 ne cite que la mise à jour de `RecipeIndex` pour ces recettes, pas l'ajout de nœuds.
- Réglé le 2026-12-09 : recettes `Craft*` (capsule vide, Encapsulating unit, analyseur XRF, etc.), `Steelrecipe` et `SteelHammerRecipe`. Silicium gravé et outil de gravure : pas de recette connue (non revérifié).
- Fait le 2026-12-08 : `drop(...)` ajoutés dans l'almanach pour les trois mobs.
- Confirmer `pitch_ore` (pointe sur `rawradiumore`) et les attributions des chasses.
- Boss Thorium : butin ajouté le 2026-12-08 (uranium enrichi ×4, lâché 3 s après la mort) ; toujours pas de spawn naturel, reste un nœud bonus.
- Rufus : le texte « Defeat this creature to unlock the next tier » s'affiche sur son nœud alors qu'il n'y a pas de palier après lui (commun à tous les nœuds à tuer).
- Boss : à tester en multijoueur (nœud crédité à tous les joueurs dans 48 blocs).

## Historique (plus récent en haut)

### 2026-12-24 : dégâts des armes réduits (compilé, dégâts non vérifiés en survie)
- Demande de Paul : « retire ou réduis les dégâts des armes du mod, c'est trop op ». Remplace la règle « 2× netherite » pour les dégâts seulement ; l'ordre de l'arbre est gardé.
- Uranium 9/7/11/7/1, Vaelkor 12, grande aiguille 12, Polonium 11/8/13/8/1, Slotin 15. Efficacité, durabilité, enchantement et armures inchangés. Nœuds et textes de l'arbre inchangés.
- Les 10 nouvelles armes à feu ne sont **pas** dans l'arbre (les anciennes n'y sont pas non plus) : [[Armes à feu]].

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

### 2026-12-23 : boss optionnel Uriel
- 5 nœuds bonus Plutonium : `trinitite` (23,10, parent `rufus`), `halo_of_trinity` (24,10), `uriel` (25,10, à tuer), `fiat_lux` (26,9) et `wings_of_uriel` (26,11). Almanach à 6 mobs. `RECIPE_FILES` : + `halo_of_trinity_recipe`, − 16 recettes d'établi supprimées par l'équipe.
- Construit, synchronisé (0/0). **Testé en jeu** en solo le 2026-12-24 : arrivée, changements de phase, les 4 prises et leurs exécutions, mort et butin, plusieurs attaques, arènes remises à neuf dans un ancien monde. **Pas testé** : multijoueur, victoire en survie avec un équipement normal, musique à l'oreille (seulement mesurée).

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

### 2026-12-20 : arbre branché sur la Façonneuse (non compilé, non testé)
- `UraniumTechTree.java` modifié (3 endroits dans `RecipeIndex`) : `load()` appelle `addShaper(...)` pour chaque motif de `ShaperLogic.shapes()` (carte « Shaper » 5×5, station `uranium:shaper`, note avec durée et FE, ingrédients comptés, `USED_IN` alimenté) ; `parseRecipe` ignore toute recette JSON dont le résultat est `ShaperLogic.isShaperOnly(...)`. Effet : « HOW TO GET » des machines et utilitaires montre le motif de la Façonneuse, plus l'ancien craft de table.
- 10 recettes manuelles `storage_*` déplacées dans `removed_recipes_shaper/` (workspace). Les entrées correspondantes de `RECIPE_FILES` sont inoffensives.
- Le dessin de la recette utilise `cell = 17` px : une grille 5×5 fait 85 px de large, à vérifier visuellement dans le panneau de détail.
- Reste : supprimer les 32 éléments recettes dans MCreator (liste dans [[Façonneuse (Shaper)]]), puis retirer leurs noms de `RECIPE_FILES`.

### 2026-12-19 : Façonneuse v2, crafts de machines réservés
- **Arbre non modifié ce jour-là** (voir l'entrée du 2026-12-20). Effet de bord : le blocage des crafts de machines est maintenant fait par `ShaperLogic` (résultat de la table, de la grille 2×2 et de la forge vidé pour 43 objets), en plus du verrouillage de l'arbre.
- **À faire avant de supprimer les anciens crafts** : brancher `RecipeIndex` sur `ShaperLogic.shapes()` (fait le 2026-12-20, voir ci-dessus). La Façonneuse elle-même n'a pas de nœud dans l'arbre.
- Non compilé, non testé en jeu. Détails : [[Façonneuse (Shaper)]].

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
