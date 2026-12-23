---
tags: [projet, mod-uranium, ponder, ui, rendu-3d, handoff]
---

# Ponder : animations explicatives façon Create (arbre technologique)

Retour : [[Mod Uranium]] · [[Arbre technologique]] · [[Journal]] · [[Erreurs et pièges]]

## 0quater. Version 6 (2026-12-22, Claude, demande de Frivolus) — À LIRE EN PREMIER
- **Cadrage par étape** : `ext[k]` = emprise de la scène à l'étape k ; la caméra et la plateforme suivent en douceur. La hauteur est mesurée en haut et en bas selon l'angle, la scène remplit la zone.
- **Fin de guide** : `Scene.to("machine_suivante", "objet", n)` pose la machine suivante et y envoie l'objet (avant, il partait dans le vide). À utiliser pour toute nouvelle machine.
- Les objets (`flow`) ne circulent que pendant leur étape. Utiliser `minecraft:barrel` et pas `minecraft:chest` : le coffre n'a pas de modèle de bloc, il est invisible.
- **Interface** : `GuiSpec.view(x0, y0, x1, y1)` = partie montrée de la texture (réglée toute seule pour les GUI 176×166 avec `over`). Donner la **vraie taille** de la texture : la table de plomb fait 201×166. Titre de la machine écrit dans son bandeau.
- Petite flèche au-dessus du bloc dont on parle ; un seul compteur d'étapes ; boutons Prev / Pause / Next / Replay / Turn, Recipe, Previous guide / Next guide (**Page préc. / suiv.**). Ancien rendu 2D (touche T) supprimé.
- Nouveau guide : `shaperScene()`.

## 0ter. Stockage (2026-12-17, Claude, retour de Paul)
- Les blocs du stockage (`st_controller`, `st_cable`, `st_drive`, `st_cell`, `st_terminal`, `st_bus`, `st_workbench`, `st_wireless`, `st_pattern`, `st_encoder`, `st_assembler`) ont un guide, alors qu'ils n'ont pas de texture de GUI : leurs scènes n'ont que des étapes 3D (`put`, `flow`, `powered`) et du texte, pas d'étape `gui(...)`. Méthodes `st*Scene()` juste avant `crusherScene()`.
- Les clés de `put`/`flow` peuvent être un id de nœud (`st_drive`) ou un id d'objet (`item_cell_1k`, `minecraft:chest`).

## 0bis. Version 5 (2026-12-09, Claude, ticket UM-2)
Demande de Frivolus : « refais bien les animations, fais attention au placage et aux dimensions en fonction de la taille de la fenêtre ». **Compilé et testé en jeu** (broyeur à thorium).
- **Mise en page** (`extractRenderState`) : `sideText = width >= 520 || (width >= 330 && width > height × 1,3)`. Colonne de texte à droite (`txtW` = 30 % de la largeur, 150–230) ou bandeau en bas (`capH`). La scène 3D est cadrée dans la zone restante (`areaX0..areaY1`), la bulle ne la recouvre plus.
- **Cadrage** : hauteur réelle de la scène (`hMax` = plus haut objet / trajet d'objet) au lieu d'une marge fixe de 3 blocs, remplissage 90 %, centre caméra `pcy = hMax / 2`.
- **Caméra rendue** `camYaw` / `camPitch` : balayage de 38° et +16° d'inclinaison qui se pose en 1,3 s à l'ouverture et au Replay ; zoom lissé (`zoomS`). `project()` et le PiP utilisent la même caméra.
- **Apparition des blocs** (`appearT`) : chute accélérée 0,32 s, écrasement 0,3 s, 8 grains de poussière projetés en 3D.
- **Objets qui circulent** : trajet adouci (`smooth`), grossissent au départ / rétrécissent à l'arrivée, flottent légèrement, apparaissent 0,4 s après le début de l'étape.
- **Texte** (`drawCaption`, remplace `drawBubble3D`) : en-tête « Step i/n », glisse depuis la droite (ou le bas), lignes en cascade, trait vers la cible et repère carré pulsant.
- **Scènes thorium** : `thGrinderScene`, `thVatScene`, `thDryerScene`, `thFurnaceScene` ; `thStd(tex, over, twoInputs)` = GUI sans barre FE. `MACHINES` contient `th_grinder`, `th_vat`, `th_dryer`, `th_furnace` (16 machines).

## 0. Version 4 (2026-12-08, Claude, demande de Frivolus)
Ticket Root de Frivolus : « la vue parallax comme Create ne marche pas et n'est pas assez détaillée ; pas besoin pour les blocs de minerais et les items, seulement les blocs à GUI et comment ils marchent ; pour le reste montre juste les crafts ; on voit en dessous, c'est vraiment bugué ».

**Compilé (BUILD SUCCESSFUL) et testé en jeu par Claude** (concasseur ouvert de bout en bout, captures d'écran).

### 0.1 Bug « on voit en dessous » : corrigé
- Cause : dans `UraniumPonderPip.cameraRotation`, le pitch était **positif**. Avec `rotateZ(π)` + le `scale(s, s, -s)` du PiP, l'observateur est du côté −Z : un pitch positif fait regarder la scène **par en dessous** (on voyait le dessous de la plateforme, la machine posée dessus était cachée derrière).
- Correction : `rotateX(-pitch)`. Les overlays 2D utilisent la même fonction, donc ils restent alignés.

### 0.2 Ponder seulement pour les machines à interface
- `PonderScreen.MACHINES` = `crusher, centrifuge, splitter, closed, crystallizer, encapsulating, xrf, cooling_pool, reprocessing, calcination, lead_table, reactor` ; `PonderScreen.hasPonder(n)` décide si le bouton **How it works (P)** et la touche **P** existent.
- Les autres nœuds (minerais, objets, énergie…) : plus de Ponder, le panneau de détail montre leurs crafts (HOW TO GET).
- Supprimé : scènes automatiques (`stationScene`, `mine`, `hunt`, `energy`, `coolant`…), le raccourci **T** (repli 2D, le code `extractLegacy2D` reste mais n'est plus accessible).

### 0.3 Scènes écrites à la main (une méthode par machine : `crusherScene()`, `reactorScene()`…)
Toutes suivent le même plan : 1) poser la machine (3D) ; 2) énergie : panneau solaire → câble → machine + batterie (`powered(...)`) ; 3) eau si besoin : pompe + tuyaux (`cooled(...)`, séparateur, bassin, réacteur) ; 4) **étape interface** ; 5) cycle / chances / où vont les sorties. Chiffres repris de [[Recettes des machines]], [[Machines]] et [[Réacteur]].

### 0.4 Étape « interface » (nouveau)
- DSL : `.step("texte").gui(spec)` ; `GuiSpec` = texture du GUI (`textures/screens/<nom>.png`), taille (176×166 ou 331×240 pour le réacteur), **hauteur montrée** (`crop` = 82 px pour couper l'inventaire du joueur, 158 pour le réacteur), sprite de cadre `rc_m_*`, flèche `rc_arrow` (9 images de 38×38, image 8 = pleine), sprites animés `GSprite` (barres 50×50 sur 21 images, image 20 = pleine ; jauges du réacteur 44×44 sur 41 images ; statut, évent, profondeur), slots `in(x, y, clé, légende)` / `out(...)` / `outChance(..., chance, ...)`, boutons dessinés `btn(...)` (le réacteur a de vrais widgets), notes.
- Les coordonnées de slots sont **celles des Menu générés** (`world/inventory/*Menu.java`, `ResourceHandlerSlot(..., index, x, y)`) et celles des sprites viennent des `client/gui/*Screen.java`. Si Paul déplace un slot dans MCreator, mettre à jour la scène.
- Rendu (`drawGuiStep`) : voile sombre sur la 3D, GUI agrandi (multiples de 0,5), cycle animé (chargement → flèche qui se remplit, énergie qui baisse → sortie), piles d'entrée qui diminuent, sorties qui s'accumulent (sorties à chance tirées de façon déterministe par cycle), slot actif entouré (or = entrée, vert = sortie), **repères numérotés** + légende à droite, barre de cycle « Loading / Processing x % / Output! », texte de l'étape en bas. La légende ne déborde plus sur le texte (notes masquées s'il n'y a pas la place, ex. grande échelle d'interface).
- Durée d'une étape interface : au moins 8 s ou 3 cycles.

### 0.5 Ouverture / fermeture
- Ouverture : fond qui apparaît, scène 3D qui grandit (0,6 → 1). Fermeture (Échap, P, K, bouton Close) : 0,2 s de repli puis retour à l'arbre.

### 0.6 Ajouter une machine
1. Ajouter son id de nœud dans `MACHINES`. 2. Écrire `xxxScene()` sur le modèle des autres et l'ajouter au `switch` de `sceneFor`. 3. Pour l'interface : relever les slots dans le `*Menu.java` et les sprites dans le `*Screen.java` générés.

---

> **But de cette note** : permettre à une autre IA (ou à Paul) de comprendre ce qui a été fait, pourquoi, avec quelles contraintes, et de l'améliorer sans tout redécouvrir. Rédigée le 2026-12-06 par Claude. **Rien de ce qui suit n'a été compilé ni testé en jeu par Claude** (pas de shell dans la session) : Paul teste. Les erreurs de compilation éventuelles sont à corriger avec ce document + le dossier `mcreator\ref` (sources Minecraft/NeoForge).

## 1. Demande de Paul (historique)
1. Paul veut, dans l'arbre technologique, une animation **comme le Ponder du mod Create** (capture jointe : écran sombre, titre « Réflexion à propos de… », petite plateforme isométrique, blocs qui apparaissent, bulles de texte avec trait, barre d'étapes et boutons fermer/rejouer/suivant en bas) pour montrer **comment construire** et **à quoi sert** chaque élément.
2. v1 (pseudo-3D, icônes d'objets) livrée → Paul : « c'est moche, je veux plusieurs points de vue comme dans Create », « pas de substitut, qualité, fais au plus beau ».
3. v2 (icônes + sol plat + 4 vues par rotation de layout) → toujours des icônes.
4. **v3 (actuelle) : vrai rendu 3D** (blocs réels avec modèles/éclairage, caméra orbitale libre) via un *picture-in-picture* NeoForge. Fournie après que Paul a copié les sources Minecraft/NeoForge dans `ref`.
5. Paul a demandé de **tout documenter dans le vault** pour que d'autres IA puissent améliorer le travail (cette note).

## 2. Fichiers concernés
| Fichier | Rôle |
|---|---|
| `src/main/java/net/mcreator/radiocraft/UraniumPonderPip.java` (**nouveau**) | PiP 3D : enregistrement, `State`, `Box`, `Renderer`, `cameraRotation()` |
| `src/main/java/net/mcreator/radiocraft/UraniumTechTree.java` | classe imbriquée `PonderScreen` (écran, DSL de scènes, UI, overlays, repli 2D) + bouton/touche dans le panneau de l'arbre |
| `mcreator\ref\...` | **sources lues** de Minecraft 26.1.2.95 (jar `minecraft-patched-26.1.2.95-sources.jar` du workspace) et NeoForge 26.1.2.95 ; `ref\_sources.txt` liste le jar d'origine de chaque fichier |

Ces deux fichiers sont du **code custom** (pas régénéré par MCreator, contrairement à `init/*.java` qui porte « REGENERATED on each build »).

## 3. Versions et pièges de sources
- Projet : **NeoForge 26.1.2.95** (`gradle.properties` / `build.gradle`), Minecraft 26.1 « unobfusqué » (noms Mojang, `GuiGraphicsExtractor` au lieu de `GuiGraphics`, `extractRenderState` au lieu de `render`, `Identifier` au lieu de `ResourceLocation`).
- **Piège rencontré** : le cache Gradle contient plusieurs versions de NeoForge ; une première extraction a mélangé des fichiers de versions différentes (ex. `PictureInPictureRendererPool.createPools(List)` vs `createPools(bufferSource, List)`). La deuxième extraction est filtrée sur `26.1.2.95`. Toujours vérifier `ref\_sources.txt` (tous les chemins doivent contenir 26.1.2.95).
- Les sources Minecraft sont dans `Documents\mcreator\build\moddev\artifacts\minecraft-patched-26.1.2.95-sources.jar` ; celles de NeoForge dans `.gradle\caches\modules-2\files-2.1\net.neoforged\neoforge\26.1.2.95\...\neoforge-26.1.2.95-sources.jar` (et copie sous `.mcreator\gradle\...`).

### Script PowerShell d'extraction (à relancer si besoin d'autres classes)
```powershell
$out = "C:\Users\lolmo\Documents\mcreator\ref"
Remove-Item "$out\*" -Recurse -Force -ErrorAction SilentlyContinue
New-Item -ItemType Directory -Force $out | Out-Null
Add-Type -AssemblyName System.IO.Compression.FileSystem
$pat = 'GuiGraphicsExtractor|PictureInPicture|GuiEntityRender|GuiRenderState|GuiRenderer|GuiItemRenderState|ItemStackRenderState|OversizedItem|ModelBlockRenderer|BlockStateModel|BlockModelRenderState|BlockModelResolver|BlockDisplayContext|BlockAndTintGetter|BlockDisplayRenderer|DisplayRenderer|SubmitNodeCollector|SubmitNodeStorage|FeatureRenderDispatcher|BlockFeatureRenderer|RenderBuffers|MultiBufferSource|Lighting|CameraRenderState|ItemBlockRenderTypes|BlockRenderTypes|RenderType|^Minecraft\.java|^GameRenderer|ModelManager|^PoseStack|RegisterPictureInPicture|RegisterBlockStateModels|ClientHooks'
$roots = @("$env:USERPROFILE\.gradle", "$env:USERPROFILE\.mcreator", "C:\Users\lolmo\Documents\mcreator\.gradle", "C:\Users\lolmo\Documents\mcreator\build") | Where-Object { Test-Path $_ }
$all = $roots | ForEach-Object { Get-ChildItem $_ -Recurse -Filter *.jar -ErrorAction SilentlyContinue } | Where-Object { $_.Name -match 'sources' } | Sort-Object FullName -Unique
$jars = $all | Where-Object { $_.FullName -match '26\.1\.2\.95' }
$log = @(); $n = 0
foreach ($j in $jars) {
  $zip = [IO.Compression.ZipFile]::OpenRead($j.FullName)
  foreach ($e in $zip.Entries) {
    if ($e.Name -like '*.java' -and $e.Name -match $pat) {
      $dest = Join-Path $out ($e.FullName -replace '/', '\')
      New-Item -ItemType Directory -Force (Split-Path $dest) | Out-Null
      [IO.Compression.ZipFileExtensions]::ExtractToFile($e, $dest, $true)
      $log += "$($e.FullName)  <=  $($j.FullName)"; $n++
    }
  }
  $zip.Dispose()
}
$log | Set-Content "$out\_sources.txt"
```
(Le script initial contenait une ligne parasite `[IO.Compression.ZipFile]::ExtractToFile | Out-Null` sans effet ; supprimée ici.)

## 4. Architecture du rendu 3D (v3)

### 4.1 Principe : picture-in-picture (PiP)
Dans MC 26.1 le GUI ne dessine plus de 3D directement. Un **PiP** = une sous-scène 3D rendue dans une **texture hors écran** puis collée dans le GUI (c'est ainsi que l'entité du joueur est affichée dans l'inventaire : `GuiEntityRenderer`). NeoForge permet d'enregistrer ses propres PiP.
- Enregistrement : `RegisterPictureInPictureRenderersEvent` (bus du mod, client) → `event.register(Class<T> stateClass, Function<MultiBufferSource.BufferSource, PictureInPictureRenderer<T>> factory)`. (Source : `ref\net\neoforged\neoforge\client\event\RegisterPictureInPictureRenderersEvent.java`.) Chez nous : `@EventBusSubscriber(Dist.CLIENT)` + `@SubscribeEvent` comme `RadiocraftModEntityRenderers`.
- Envoi par l'écran : `GuiGraphicsExtractor#submitPictureInPictureRenderState(PictureInPictureRenderState)` (une fois par image).
- NeoForge **pool** les renderers par état (`PictureInPictureRendererPool`) : on peut soumettre plusieurs états/frame sans conflit.
- `PictureInPictureRenderer<T>` : à implémenter `getRenderStateClass()`, `renderToTexture(T, PoseStack)`, `getTextureLabel()`, optionnel `getTranslateY(height, guiScale)` (on renvoie `height/2` pour centrer comme `GuiEntityRenderer`). Le PoseStack reçu est déjà translaté au centre et mis à l'échelle `guiScale * state.scale()` avec `scale(s, s, -s)` ; **1 unité monde = `state.scale()` pixels GUI**.

### 4.2 Données envoyées : `UraniumPonderPip.State`
Record implémentant `PictureInPictureRenderState` (champs obligatoires `x0,y0,x1,y1,scale,scissorArea` + `bounds` calculé par `PictureInPictureRenderState.getBounds`). Contenu : `List<Box> boxes`, `yaw`, `pitch` (degrés), centre caméra `cx,cy,cz`.
`Box(BlockState state, x, y, z, sx, sy, sz)` = un bloc dessiné au **coin min** `(x,y,z)` avec échelle par axe (les modèles de bloc occupent 0..1).

### 4.3 Rendu : `UraniumPonderPip.Renderer.renderToTexture`
1. `mc.gameRenderer.getLighting().setupFor(Lighting.Entry.ENTITY_IN_UI)` (éclairage à directions fixes dans le repère écran ; à régler si les ombrages semblent faux, essayer `ITEMS_3D`).
2. `pose.mulPose(cameraRotation(yaw, pitch))` puis `pose.translate(-cx,-cy,-cz)`.
3. Pour chaque `Box` : `BlockModelResolver.update(BlockModelRenderState, BlockState, BlockDisplayContext.create())` puis `translate`/`scale` et `blockRenderState.submitMultiLayer(pose, collector, FULL_BRIGHT=0xF000F0, NO_OVERLAY=0xA0000, 0)` (méthode NeoForge qui gère les types de rendu par quad). C'est exactement la voie des « block displays » (`DisplayRenderer`).
4. `featureRenderDispatcher.renderAllFeatures()` (comme `GuiEntityRenderer`). `collector = featureRenderDispatcher.getSubmitNodeStorage()`.
- `new BlockModelResolver(Minecraft.getInstance().getModelManager())` est créé une fois par renderer. ⚠️ **`Minecraft#getModelManager()` n'a pas été vérifié dans les sources** (supposé car `GameRenderer` reçoit un `ModelManager`) : si erreur de compilation, chercher le bon accesseur dans `ref\net\minecraft\client\Minecraft.java`.

### 4.4 Caméra partagée (important)
`UraniumPonderPip.cameraRotation(yaw, pitch) = Quaternionf().rotateZ(π).rotateX(pitch).rotateY(yaw)`.
- `rotateZ(π)` : remet le Y vers le haut dans le repère GUI (même astuce que `InventoryScreen`).
- Utilisée **à la fois** par le PiP et par `PonderScreen.project(...)` qui projette en 2D les overlays (objets qui circulent, bulle de texte) : `écran = centreZone + R·(p − centre)·scale`. Hypothèse : dans le repère du PoseStack, +y = vers le bas de l'écran (validée indirectement par l'usage vanilla avec `rotateZ(π)`). **Si les overlays sont décalés/inversés par rapport aux blocs, c'est ici qu'il faut corriger** (signe de y ou de x dans `project`).
- Valeurs de départ : `yaw = 45°`, `pitch = 30°` (iso classique). `pitch` borné 12°–75°.

### 4.5 Ce qui est en 3D et ce qui est en overlay 2D
| Élément | Rendu |
|---|---|
| Plateforme | dalles `WHITE_CONCRETE` / `LIGHT_GRAY_CONCRETE` (damier), boîtes 1×0,5×1, chute à l'apparition |
| Machines, panneaux, batterie, etc. | **vrai bloc du mod** (`BlockItem.getBlock().defaultBlockState()`), modèle Blockbench inclus |
| Câbles / tuyaux | **barres 3D fines** `GRAY_CONCRETE` (câble, 0,24) / `LIGHT_BLUE_CONCRETE` (tuyau, 0,32) + billes jaunes/blanches qui circulent |
| Objets qui circulent (ingrédients, résultats) | icônes d'objet 2D (`g.item`) projetées avec la même caméra, taille ≈ 0,5 bloc |
| Objets non-blocs posés dans la scène (œuf, etc.) | icône 2D projetée |
| Bulles, titre, boutons, barre d'étapes | GUI 2D |

### 4.6 Contrôles
Glisser = orbite (yaw) + inclinaison (pitch) ; **Q/E** (ou boutons View < / >) = rotation de 90° animée ; **↑/↓** = inclinaison ; **molette** = zoom (0,55–1,7) ; **←/→ (A/D)** = étape précédente/suivante ; **R** rejouer ; **Espace** pause ; **Esc/P/K** fermer ; **T** = bascule vers le **rendu 2D de repli**.
- `mouseDragged(MouseButtonEvent, double, double)` est volontairement **sans `@Override`** : la signature n'a pas pu être vérifiée dans `Screen` ; si elle diffère, le drag est ignoré silencieusement (Q/E restent). À vérifier en jeu ; si le drag ne marche pas, extraire `Screen.java` dans `ref` et corriger.

## 5. `PonderScreen` : structure et DSL de scènes
Dans `UraniumTechTree.java` (classe imbriquée, avant `Draw`). Accès à `TechTree`, `TechNode`, `Recipe`, `Draw`, `TechTreeScreen.TXT/BG_*` (privé/package de la classe englobante).
- **Entrée** : bouton « How it works (P) » dans le panneau de détail de `TechTreeScreen` (visible pour nœuds débloqués ou « prochaine étape », sinon grisé) + touche P ; méthode `openPonder(TechNode)`.
- **Scène** = `Scene` (objs, flows, conds, steps) construite par `sceneFor(TechNode)` :
  - **écrites à la main** (par id de nœud) : `solar`/`cable`/`battery` → `energy(false)`, `wind` → `energy(true)`, `coolantpipe`/`waterpump` → `coolant()`, `reactor`/`spent` → `reactor()`, `centrifuge`/`enriched`/`depleted` → `centrifuge()`.
  - **automatiques** : `kill != null` → `hunt` ; machine (une recette d'un autre nœud l'utilise comme station → `findUse`) → `stationScene(..., machine=true)` ; recette de craft → `stationScene(..., false)` (table de craft ou station) ; minerai/Mining → `mine` ; sinon icône + description. Câble + panneau solaire ajoutés si la note de la recette contient « FE ».
- **DSL** (fluent) :
  ```java
  new Scene()
    .step("Texte de la bulle")            // nouvelle étape (durée auto selon la longueur)
    .at(x, y, z)                          // cible de la bulle (cellule)
    .put("id_noeud_ou_minecraft:item", x, y, z [, delai])  // bloc posé (tombe à l'apparition)
    .cable(x0,y0,z0, x1,y1,z1, ...)       // polyligne de câble (pousse puis billes)
    .pipe(...)                            // idem tuyau
    .flow("id", nbCopies, x0,y0,z0, x1,y1,z1, ...) // objet qui circule sur un chemin
  ```
  Coordonnées = **cellules entières** ; sol = y 0 (dalle dessus à y 1), blocs posés au sol = **y 1**, empilé = y 2. Les clés sont des ids de nœud (`TechTree.BY_ID`) ou d'objets (`minecraft:...`) ; id inconnu → barrière. La plateforme se dimensionne toute seule autour des objets et conduits (+1 case de marge).
- **Échelle** : `s3` (px GUI par bloc) calculée pour que la plateforme tienne dans la zone libre à 45° (stable pendant les rotations) × zoom.
- **Repli 2D** : l'ancien rendu isométrique en icônes est conservé dans `extractLegacy2D` (touche T). C'est du code mort fonctionnel : le supprimer quand la 3D est validée (méthodes `proj`, `diamond`, `face`, `drawCond`, `drawBubble`, champs `sc, ox, oy, rise, view, pendingView, fade`, et le corps de `extractLegacy2D`).

## 6. Décisions et pourquoi
- **Pas de rendu 3D tant que les sources n'étaient pas lues** : l'API de GUI 3D a changé en 26.1 ; écrire à l'aveugle aurait cassé la compilation de tout l'arbre. D'où les versions 2D intermédiaires.
- **Câbles/tuyaux en barres génériques plutôt que les vrais blocs du mod** : les câbles du mod sont ~18 blocs séparés par forme (`Cable`, `CableI`, `CableL`, `CableT`, `CableX`… + `CableModelUpdater*`, voir [[Éléments - Câbles et tuyaux]]) dont l'orientation/propriétés ne sont pas connues → substitut volontaire, **à remplacer** (voir §8).
- **Béton uni** (`*_CONCRETE`) pour les barres/dalles : couleur franche sans texture bruitée quand on étire un modèle de bloc.
- **Overlays 2D** pour les objets qui circulent : rendre des `ItemStack` en 3D passe par `ItemStackRenderState`/`ItemModelResolver` (API non lue). Option d'amélioration §8.
- **Pas d'ombres portées 3D** : le PiP n'a pas de passe d'ombres ; l'éclairage directionnel donne le volume.

## 7. Checklist de test en jeu (pour Paul ou une IA avec accès au jeu)
1. Le jeu démarre (sinon : erreur de compilation → voir §9).
2. Ouvrir l'arbre (K) → sélectionner un nœud découvert → **How it works (P)**.
3. La plateforme et les blocs apparaissent en 3D (pas d'écran noir). Si la zone est vide/noire : vérifier que `UraniumPonderPip` est bien enregistré (log « RegisterPictureInPictureRenderersEvent ») et que `getModelManager()` a compilé.
4. Les blocs sont **à l'endroit** (pas à l'envers/miroir). Sinon ajuster `cameraRotation` (essayer sans `rotateZ(π)` ou avec `rotateY(yaw+180)`).
5. Les icônes qui circulent et la bulle sont **alignées** sur les blocs (§4.4).
6. Q/E, drag, ↑/↓, molette fonctionnent ; T bascule en 2D.
7. Éclairage correct (essayer `ITEMS_3D` si faces trop sombres/plates).
8. Performance : ~25 dalles + objets + barres par image dans une seule texture PiP ; vérifier absence de lag.

## 8. Pistes d'amélioration (pour une autre IA)
- **Vrais blocs câbles/tuyaux** : lire les `.mod.json`/blockstates des `Cable*`/`Coolantpipe*` (workspace) pour connaître orientation/propriétés, puis poser le bon bloc par cellule (I = droit, L = coude, T, X…) au lieu des barres.
- **Objets 3D qui circulent** : utiliser `ItemStackRenderState` + `ItemModelResolver` (lire les sources, non extraites) ou à défaut des cubes miniatures de leur bloc.
- **Orientation des machines** : `defaultBlockState()` ; si une propriété `FACING` existe, la régler pour montrer la face avant à l'angle de départ.
- **Éclairage / ombres** : tester `ITEMS_3D`, ajouter des ombres au sol (quads sombres sous les blocs).
- **Scènes plus riches** : une scène écrite à la main par nœud important (concasseur, séparateur, cristalliseur, piscine de refroidissement, retraitement, MOX…), textes en français si Paul le souhaite (les textes de l'arbre sont en anglais).
- **Traductions / config** : séparer les textes dans un fichier de langue.
- **Nettoyage** : supprimer le repli 2D une fois la 3D validée.
- **Transitions** : fondu à la rotation 90° (existait en 2D), ralenti, caméra qui se recentre sur la cible de l'étape comme Create.

## 9. Dépannage compilation (erreurs probables et où regarder)
| Symptôme | Cause probable | Où regarder |
|---|---|---|
| `cannot find symbol getModelManager()` | accesseur différent | `ref\net\minecraft\client\Minecraft.java` |
| `cannot find symbol submitMultiLayer` | signature changée | `ref\...\block\BlockModelRenderState.java` |
| `BlockDisplayContext`/`BlockModelResolver` introuvables | package différent | `ref\_sources.txt` |
| `getLighting`/`getFeatureRenderDispatcher` | accesseurs de `GameRenderer` | `ref\...\renderer\GameRenderer.java` (vus : `getFeatureRenderDispatcher()`, champ public `gameRenderer`) |
| `State does not implement ... ScreenArea` | méthode manquante | `ref\...\state\gui\ScreenArea.java` (non extrait) |
| `@EventBusSubscriber` ne reçoit pas l'événement | mauvais bus | doit être `Dist.CLIENT` seul (événement `IModBusEvent`) comme `RadiocraftModEntityRenderers` |
Les erreurs de compilation sont visibles via `gradlew compileJava` ou la console MCreator ; coller le message à l'IA avec le numéro de ligne.

## 10. Références (sources lues dans `ref`)
`net/minecraft/client/gui/GuiGraphicsExtractor.java` (`submitPictureInPictureRenderState`, `peekScissorStack`), `gui/render/pip/PictureInPictureRenderer.java`, `gui/render/pip/GuiEntityRenderer.java` (modèle suivi), `renderer/state/gui/pip/GuiEntityRenderState.java` + `PictureInPictureRenderState.java`, `renderer/block/BlockModelRenderState.java` (`submitMultiLayer`), `renderer/block/BlockModelResolver.java`, `renderer/block/model/BlockDisplayContext.java`, `renderer/SubmitNodeStorage.java` + `OrderedSubmitNodeCollector.java`, `renderer/feature/FeatureRenderDispatcher.java`, `com/mojang/blaze3d/platform/Lighting.java` (`Lighting.Entry`), `renderer/GameRenderer.java` (construction des PiP vanilla), `net/neoforged/neoforge/client/event/RegisterPictureInPictureRenderersEvent.java`, `client/gui/PictureInPictureRendererPool.java`, `client/gui/PictureInPictureRendererRegistration.java`.
