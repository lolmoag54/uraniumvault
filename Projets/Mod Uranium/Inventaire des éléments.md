---
tags: [projet, mod-uranium, contenu]
---

# Inventaire des éléments

Retour : [[Mod Uranium]]

Liste des éléments MCreator du dossier `elements/` (536 fichiers `.mod.json` dans `mcreator_true` le 2026-12-18 ; ≈ 420 le 2026-12-11, ≈ 300 avant le 2026-12-09), regroupés par rôle. Les noms sont ceux des fichiers.

## Minerais et matières premières
- Minerais : `Rawradiumore` (objet « Raw radium ore », texture provisoire ; l'ancien bloc `Penchblendeore` n'existe plus dans `elements/`), `Rawuranium`, `RawuraniumDeepslate`, `FluoriteOre`, `DeepslateFluoriteOre`, `Leadore`, `ZicronOre`
- Matières : `Penchblende`, `Powderedfertilizedsoil` (poudre de pitchblende), `Pitchblendeconcentrate`, `Rochesteril`, `CruchedRawuranium`, `Yellowcake`, `Fluoride`, `Fluor`, `Zicron`, `Zicronium`, `Silicon`
- Plomb : `Lingotdeplomb`, `Pepitedeplomb`, `Blockdeplomb`, `IngottoblockLead`, `NuggettoingotLead`
- Autre lingot : `Lingoblock`, `Blocklingo`, `Lingopepite`, `Pepitelingo`
- Métal / construction : `Steel`, `Reinforcedconcrete`

## Chaîne nucléaire
`Uraniumhexafluoride`, `Enricheduranium`, `Depleteduranium`, `Insulateduranium`, `Uraniumpellet`, `Fuelrod`, `Moxfuelrod`, `Spentfuelrod`, `Cooledspentfuelrod`, `Fissionwaste`, `Plutoniumnitrate`, `Plutoniumdioxide`, `Plutoniumcore`

## Branche Radium
`Radiferousconcentrate`, `LiquifiedRadiferouscencentrate`, `Radiferouscrystal`, `Crystaliserbase`, `Emptyvial`, `Watervial`, `SterilizedWaterVial`, `Prossesor` (processeur), `RandomAccesMemory`
- Capsules : `Emptycapsule`, `Rdiderouscapsule` (capsule radiférente, nom abrégé par erreur), `Radiferouscapsuleanalysed` (capsule valide), `Invalidradiferouscapsule`

## Produits chimiques et fluides
`Sulfuricacid`, `Nitricacid`, `Oxalicacid`, `Tbpsolvent`

## Machines et blocs fonctionnels
`Crusher`, `Centrifuge`, `Splitter`, `Closedindustrialprocessingunit`, `Crystallizer`, `Coolingpool`, `Encapsulatingunit`, `XRFanalyser`, `Reprocessingplant`, `Calcinationfurnace`, `Leadcraftingtable`, `Waterpump`, `Reactor`, `Solarpanel`, `Windturbine`, `Grossebatterie`
- Façonneuse : `Shaper` (bloc, modèle `faconneuse`), `Shapergui`, `Rcshaperprogress`, code verrouillé `ShaperLogic` — 41 recettes 5×5, 20 000 FE max (livrée le 2026-12-18, voir [[Machines]])

## Câbles et tuyaux
- `Cable`, `CableForgeEnergyMain`, formes `CableE/F/I/L/LC/LCC/LT/LTC/S/T/TC/TX/TXC/TXCC/X/XC`, `CableModelUpdater*` (une par forme + `Main`, `N`), `CableOnTickUpdate`
- `Coolantpipe` et les mêmes formes `CoolantpipeE…XC`, `Coolantpiperecipe`
- Rappel : [[Énergie]], [[Fluides et tuyaux]]

## Outils et armures
- Outils en uranium : `UraniumPickaxe`, `UraniumAxe`, `UraniumSword`, `UraniumShovel`, `UraniumHoe` (+ une recette chacun), `SteelHammer`
- Armure en uranium : `UraniumArmor` (+ 4 recettes, événement de tick)
- Armure isolée : `Enriched_uranium_armorArmor` (+ 4 recettes, 4 événements de tick par pièce)

## Recettes
`Crusherrecipe`, `Crucherrecipepitchblende`, `Uraniumcentrifugerecipe`, `UraniumhexafluorideRecipe`, `Enricheduraniumrecipe`, `Insulateduraniumrecipe`, `UraniumPelletRecipe`, `Fuelrodrecipe`, `Moxfuelrodrecipe`, `Plutoniumcorerecipe`, `Coolingpoolrecipe`, `Reprocessingplantrecipe`, `Calcinationfurnacerecipe`, `Reactorcraftingrecipe`, `Reinforcedconcreterecipe`, `Leadcraftingtablerecipe`, `Waterpumprecipe`, `Yellowcakerecipe`, `Fluorrecipe`, `Nitricacidrecipe`, `Oxalicacidrecipe`, `Tbpsolventrecipe`, `Liquifiedradiferousrecipe`, `Poudreradiferecraft`, `Siliciumcraft`, `Zicroniumrecipe`

## GUI et barres
- GUI : `Crushergui`, `Centrifugegui`, `Splittergui`, `Cipugui`, `Crystallizergui`, `Encapsulatingunitgui`, `XRFanalysergui`, `Coolingpoolgui`, `Reprocessingplantgui`, `Calcinationfurnacegui`, `Reactorcontrolgui`, `LeadcraftingtableGui`, `Shapergui`
- Barres : `Crusherpowerbar`, `Crusherprogressbar`, `Progressbarcentrifugegui`, `Reactorprogressbar`, `Reactorenergyoutput`, et la famille `Rcbar*` / `Rcgauge*`

## Procédures « Rc » (reactor control)
Plus de 70 procédures `Rc*` : réacteur (`Rcreactorlogic`, `Rcmeltdown`, `Rcscram`, `Rcdismantle`, `Rcstatus`, `Rcdepth*`, `Rcvent*`, `Rcfueld*`, `Rcheatd*`, `Rcsteamd*`), machines (`Rcsplit*`, `Rcrep*`, `Rcpool*`, `Rcxtal*`, `Rcencap*`, `Rcxrf*`, `Rcciput*`, `Rccalc*`, `Rcthermal*`, `Rcmachinethermal`), tuyaux (`Rcpipetick`, `Rcpipeshape`, `Rcpipeupdate`, `Rcpumptick`, `Rcwaterintake`), façonneuse (`Rcshaperprogress`). Voir [[Réacteur]] et [[Fluides et tuyaux]].

## Mobs, monde, onglets, advancements
- Mobs : `Crystalstag` (+ œuf `crystalstag_spawn_egg`), `Poissonchatte` (+ 3 éléments de conditions/ticks), `Thoriumboss` (+ procédures de mort, tick, dégâts et conditions d'animation)
- Dimension et biome : `Radioactivewasteland`, `Sulfuricwasteland`
- Onglets créatifs : `Radiumcreativetab`, `Uraniumcreativetab`, `Polonium` (onglet, icône `Plutoniumcore`)
- Advancements : `Welcometo`, `Beginrenewableenergie`, `Letthesunshine`, `Letscentrifuge`, `Weneeareactornow`
- Événements divers : `AlleffectLorsqueVousCliquezAvecLeBoutonDroitDeLaSourisSurUnBloc`, `EmptyvialEvenementAuClicDroitDansLair`, `ForgeFlowTimer`

## Thorium (ajouté le 2026-12-09, ticket UM-2)
- Minerais et matières : `Thoriumore`, `ThoriumoreDeepslate`, `Monazitesand`, `Rawthorium`, `Thoriumconcentrate`, `Leachingreagent` (+ `LeachingreagentRecipe`), `Thoriumsolution`, `Thoriumoxide`, `Thoriumingot`, `Thoriumblock` (+ `ThoriumingottoblockRecipe`, `ThoriumblocktoingotRecipe`)
- Armure : `ThoriumArmor` (+ 4 recettes `ThoriumArmor*Recipe`)
- Machines sans énergie : `Thoriumgrinder` (broyeur à boulets), `Leachingvat` (cuve de lixiviation), `Precipitationdryer` (étuve à plateaux), `Metallurgicalfurnace` (four à arc électrique), chacune avec `…gui` / `Thoriumgrindergui` et une recette (`ThoriumgrinderRecipe`, `LeachingvatRecipe`, `PrecipitationdryerRecipe`, `MetallurgicalfurnaceRecipe`)
- Procédures : `Thgrind*`, `Thleach*`, `Thdry*`, `Thsmelt*` (`…tick` et `…progress`)
- Acier : `Steelrecipe` et `SteelHammerRecipe` (ajoutées le 2026-12-09, il n'y en avait pas)

## Électronique (ajouté le 2026-12-06)
`Motherboard` (+ `Motherboardrecipe`), `DRAM` (+ `Dramrecipe`), `Centralunit` (+ `Centralunitrecipe`), `Engravedsilicon`, `Engravingtool`, avec `RandomAccesMemory` (+ `Ramrecipe`), `Prossesor` (+ `Processorrecipe`) et `Silicon` (+ `Siliciumcraft`)

## Stockage en réseau (UM-5, passé en éléments MCreator le 2026-12-10)
- Blocs : `StorageController`, `StorageDrive`, `StorageTerminal`, `ImportBus`, `ExportBus`, `StorageBus`, `CellWorkbench`, `IoPort`, `WirelessAccessPoint`
- Câble : `StorageCable` + 13 formes `StorageCable` suivies de ED, EWUD, NED, NS, NSEU, NSEWUD, NSWD, S, SEW, SEWUD, SUD, SWU, WU
- Objets : `ItemCell1k` / `4k` / `16k` / `64k`, `FluidCell1k` / `4k` / `16k`, `EqualDistributionCard`, `OverflowCard`, `RangeCard`, `WirelessTerminal`, `NetworkTool`
- Onglet / code : `Uraniumstorage` ; la logique est dans `UraniumStorage.java` (code personnalisé). Le 2026-12-10 le journal annonce 37 éléments, le dossier en montre 36 : voir [[Systèmes techniques]] § Stockage

## Recettes de machines (ajoutées le 2026-12-09)
15 éléments `Craft*` : `CraftBattery`, `CraftCable`, `CraftCentrifuge`, `CraftCrusher`, `CraftCrystallizer`, `CraftEmptycapsule`, `CraftEmptyvial`, `CraftEncapsulatingunit`, `CraftProcessingunit`, `CraftReactor`, `CraftSolarpanel`, `CraftSplitter`, `CraftSulfuricacid`, `CraftWindturbine`, `CraftXrfanalyser`. Voir [[Recettes de craft]]

## Achievements `Adv*` (ajoutés le 2026-12-09)
20 éléments : `AdvSteel`, `AdvLead`, `AdvHammer`, `AdvThorium`, `AdvThoriumingot`, `AdvThoriumarmor`, `AdvGrinder`, `AdvLeach`, `AdvUranium`, `AdvPitchblende`, `AdvYellowcake`, `AdvHexafluoride`, `AdvEnriched`, `AdvFuelrod`, `AdvSpentrod`, `AdvMox`, `AdvCapsule`, `AdvCrystal`, `AdvPlutonium`, `AdvCore`. S'ajoutent aux 5 advancements du début (section « Mobs, monde… »)

## Éléments divers
`Dildo` (bloc, modèle `dildo:default`, onglet `Radiumcreativetab`) : l'audit du 2026-12-09 le décrit comme supprimé avec des restes à effacer à la main, mais son `Dildo.mod.json` est toujours dans `elements/` le 2026-12-11. À trancher avec Paul

## Fichiers du workspace
- Workspace réel : `C:\Users\lolmo\Documents\mcreator_true` (`C:\Users\lolmo\Documents\mcreator` ne contient que `.git`)
- `radiocraft.mcreator` (workspace, ex-`uranium.mcreator` renommé le 2026-12-18) + sauvegardes : `radiocraft.mcreator.bak_shaper_fix` (créée avant le correctif de renommage du 2026-12-18) et anciennes `uranium.mcreator.bak_*` (dont `bak_shaper`, créée le 2026-12-18 pour la Façonneuse) : `bak_1794661823`, `bak_achievements`, `bak_autocraft`, `bak_plastique`, `bak_polonium`, `bak_gui_xrf_encap` (+ `2`, `3`), `bak_storage`, `bak_storage_mcreator`, `bak_thorium`
- Code (généré + perso) dans `src/main/java/net/mcreator/radiocraft/` : `RadiocraftMod`, `UraniumStorage` (~104 Ko), `UraniumTechTree` (~288 Ko), `UraniumPonderPip`, `UraniumWindTurbineRenderer`, `ShaperLogic`, `TeleporteurSystem`, `UraniumRadiation`
- Dossiers : `elements/`, `models/`, `src/`, `ref/` (sources Minecraft/NeoForge), `run/`, `build/`
- `.mcreator/` : paramètres, historique local, sauvegardes du workspace, miniatures d'éléments
- `build.gradle`, `mcreator.gradle`, `settings.gradle`, `gradle.properties` (démon, parallèle, cache activés)
