---
tags: [projet, mod-uranium, contenu]
---

# Inventaire des éléments

Retour : [[Mod Uranium]]

Liste des éléments MCreator du dossier `elements/` (≈ 300 fichiers `.mod.json`), regroupés par rôle. Les noms sont ceux des fichiers.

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
- GUI : `Crushergui`, `Centrifugegui`, `Splittergui`, `Cipugui`, `Crystallizergui`, `Encapsulatingunitgui`, `XRFanalysergui`, `Coolingpoolgui`, `Reprocessingplantgui`, `Calcinationfurnacegui`, `Reactorcontrolgui`, `LeadcraftingtableGui`
- Barres : `Crusherpowerbar`, `Crusherprogressbar`, `Progressbarcentrifugegui`, `Reactorprogressbar`, `Reactorenergyoutput`, et la famille `Rcbar*` / `Rcgauge*`

## Procédures « Rc » (reactor control)
Plus de 70 procédures `Rc*` : réacteur (`Rcreactorlogic`, `Rcmeltdown`, `Rcscram`, `Rcdismantle`, `Rcstatus`, `Rcdepth*`, `Rcvent*`, `Rcfueld*`, `Rcheatd*`, `Rcsteamd*`), machines (`Rcsplit*`, `Rcrep*`, `Rcpool*`, `Rcxtal*`, `Rcencap*`, `Rcxrf*`, `Rcciput*`, `Rccalc*`, `Rcthermal*`, `Rcmachinethermal`), tuyaux (`Rcpipetick`, `Rcpipeshape`, `Rcpipeupdate`, `Rcpumptick`, `Rcwaterintake`). Voir [[Réacteur]] et [[Fluides et tuyaux]].

## Mobs, monde, onglets, advancements
- Mobs : `Crystalstag` (+ œuf `crystalstag_spawn_egg`), `Poissonchatte` (+ 3 éléments de conditions/ticks), `Thoriumboss` (+ procédures de mort, tick, dégâts et conditions d'animation)
- Dimension et biome : `Radioactivewasteland`, `Sulfuricwasteland`
- Onglets créatifs : `Radiumcreativetab`, `Uraniumcreativetab`, `Polonium` (onglet, icône `Plutoniumcore`)
- Advancements : `Welcometo`, `Beginrenewableenergie`, `Letthesunshine`, `Letscentrifuge`, `Weneeareactornow`
- Événements divers : `AlleffectLorsqueVousCliquezAvecLeBoutonDroitDeLaSourisSurUnBloc`, `EmptyvialEvenementAuClicDroitDansLair`, `ForgeFlowTimer`

## Éléments divers
`Dildo` (objet avec modèle `dildo.json`)

## Fichiers du workspace
- `uranium.mcreator` (workspace) + une sauvegarde `uranium.mcreator.bak_*`
- `.mcreator/` : paramètres, historique local, sauvegardes du workspace, miniatures d'éléments
- `build.gradle`, `mcreator.gradle`, `settings.gradle`, `gradle.properties` (démon, parallèle, cache activés)
