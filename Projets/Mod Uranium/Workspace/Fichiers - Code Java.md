---
tags: [projet, mod-uranium, workspace, logique]
---

# Fichiers - Code Java

Retour : [[Workspace]] · [[Mod Uranium]] · Contexte : [[Réacteur]], [[Énergie]], [[Fluides et tuyaux]], [[Arbre technologique]]

Dossier : `src/main/java/net/mcreator/radiocraft/`. Chaque procédure MCreator (élément) génère un fichier `<Nom>Procedure.java` dans `procedures/`.

## Classes principales
- [[RadiocraftMod.java]] : point d'entrée du mod (ex-`UraniumMod.java`)
- [[UraniumTechTree.java]] : arbre technologique et almanach (voir [[Arbre technologique]])
- [[UraniumWaystone.java]] : système de waystones (bloc, objet, écran, téléportation), écrit à la main le 2026-12-14, non compilé (fichier absent du workspace lors de la vérification du 2026-12-18, voir [[Waystones]])
- [[ShaperLogic.java]] : logique verrouillée de la Façonneuse (41 recettes 5×5, FE, propriété `shaping`, suivi des blocs), écrite à la main
- [[SulfuricacidFluid.java]] : fluide acide sulfurique (`fluid/`)

## Autres dossiers
`block/`, `client/`, `entity/`, `fluid/`, `init/`, `item/`, `network/`, `recipe/`, `world/` (inventaires et téléporteur) : code généré par MCreator, non détaillé ici.

## Procédures : élément → fichier Java

### Réacteur
- [[Reactorblockadded]] → [[ReactorblockaddedProcedure.java]]
- [[ReactorOnTickUpdate]] → [[ReactorOnTickUpdateProcedure.java]]
- [[Reactorcraftingrecipe]] → [[ReactorcraftingrecipeProcedure.java]]
- [[Reactorenergyoutput]] → [[ReactorenergyoutputProcedure.java]]
- [[Reactorprogressbar]] → [[ReactorprogressbarProcedure.java]]
- [[Rcreactorlogic]] → [[RcreactorlogicProcedure.java]]
- [[Rcmeltdown]] → [[RcmeltdownProcedure.java]]
- [[Rcscram]] → [[RcscramProcedure.java]]
- [[Rcdismantle]] → [[RcdismantleProcedure.java]]
- [[Rcstatus]] → [[RcstatusProcedure.java]]
- [[Rcwaterintake]] → [[RcwaterintakeProcedure.java]]
- [[Rcmachinethermal]] → [[RcmachinethermalProcedure.java]]
- [[Rcdepthbar]] → [[RcdepthbarProcedure.java]]
- [[Rcdepthminus]] → [[RcdepthminusProcedure.java]]
- [[Rcdepthplus]] → [[RcdepthplusProcedure.java]]
- [[Rcbarfuel]] → [[RcbarfuelProcedure.java]]
- [[Rcbarheat]] → [[RcbarheatProcedure.java]]
- [[Rcbartank]] → [[RcbartankProcedure.java]]
- [[Rcbarwater]] → [[RcbarwaterProcedure.java]]
- [[Rcgaugefuel]] → [[RcgaugefuelProcedure.java]]
- [[Rcgaugeheat]] → [[RcgaugeheatProcedure.java]]
- [[Rcgaugesteam]] → [[RcgaugesteamProcedure.java]]
- [[Rcfueld1]] → [[Rcfueld1Procedure.java]]
- [[Rcfueld2]] → [[Rcfueld2Procedure.java]]
- [[Rcfueld3]] → [[Rcfueld3Procedure.java]]
- [[Rcheatd1]] → [[Rcheatd1Procedure.java]]
- [[Rcheatd2]] → [[Rcheatd2Procedure.java]]
- [[Rcsteamd1]] → [[Rcsteamd1Procedure.java]]
- [[Rcsteamd2]] → [[Rcsteamd2Procedure.java]]
- [[Rcventauto]] → [[RcventautoProcedure.java]]
- [[Rcventclosed]] → [[RcventclosedProcedure.java]]
- [[Rcventmark]] → [[RcventmarkProcedure.java]]
- [[Rcventopen]] → [[RcventopenProcedure.java]]

### Concasseur et centrifugeuse
- [[Crusherblockadded]] → [[CrusherblockaddedProcedure.java]]
- [[CrusherOnTickUpdate]] → [[CrusherOnTickUpdateProcedure.java]]
- [[Crusherpowerbar]] → [[CrusherpowerbarProcedure.java]]
- [[Crusherprogressbar]] → [[CrusherprogressbarProcedure.java]]
- [[Crusherrecipe]] → [[CrusherrecipeProcedure.java]]
- [[Crucherrecipepitchblende]] → [[CrucherrecipepitchblendeProcedure.java]]
- [[Rcthermalcrusher]] → [[RcthermalcrusherProcedure.java]]
- [[CentrifugeBlockAdded]] → [[CentrifugeBlockAddedProcedure.java]]
- [[CentrifugeOnTickUpdate]] → [[CentrifugeOnTickUpdateProcedure.java]]
- [[Centrifugeenergyprocedure]] → [[CentrifugeenergyprocedureProcedure.java]]
- [[Progressbarcentrifugegui]] → [[ProgressbarcentrifugeguiProcedure.java]]
- [[Uraniumcentrifugerecipe]] → [[UraniumcentrifugerecipeProcedure.java]]
- [[Rcthermalcentrifuge]] → [[RcthermalcentrifugeProcedure.java]]

### Séparateur, CIPU, cristalliseur, bassin, retraitement, calcination
- [[Rcsplitheat]] → [[RcsplitheatProcedure.java]]
- [[Rcsplitpower]] → [[RcsplitpowerProcedure.java]]
- [[Rcsplitprogress]] → [[RcsplitprogressProcedure.java]]
- [[Rcsplittick]] → [[RcsplittickProcedure.java]]
- [[Rcsplitwater]] → [[RcsplitwaterProcedure.java]]
- [[Rcthermalsplit]] → [[RcthermalsplitProcedure.java]]
- [[Rcciputick]] → [[RcciputickProcedure.java]]
- [[Rcciputprogress]] → [[RcciputprogressProcedure.java]]
- [[Rcxtaltick]] → [[RcxtaltickProcedure.java]]
- [[Rcxtalprogress]] → [[RcxtalprogressProcedure.java]]
- [[Rcpooltick]] → [[RcpooltickProcedure.java]]
- [[Rcpoolprogress]] → [[RcpoolprogressProcedure.java]]
- [[Rcpoolwater]] → [[RcpoolwaterProcedure.java]]
- [[Rcreptick]] → [[RcreptickProcedure.java]]
- [[Rcrepprogress]] → [[RcrepprogressProcedure.java]]
- [[Rcreppower]] → [[RcreppowerProcedure.java]]
- [[Rccalctick]] → [[RccalctickProcedure.java]]
- [[Rccalcprogress]] → [[RccalcprogressProcedure.java]]
- [[Rccalcpower]] → [[RccalcpowerProcedure.java]]
- [[Poudreradiferecraft]] → [[PoudreradiferecraftProcedure.java]]
- [[Siliciumcraft]] → [[SiliciumcraftProcedure.java]]
- [[LeadcraftingtableOnTickUpdate]] → [[LeadcraftingtableOnTickUpdateProcedure.java]]

### Tuyaux et pompe
- [[Rcpipetick]] → [[RcpipetickProcedure.java]]
- [[Rcpipeshape]] → [[RcpipeshapeProcedure.java]]
- [[Rcpipeupdate]] → [[RcpipeupdateProcedure.java]]
- [[Rcpumptick]] → [[RcpumptickProcedure.java]]

### Énergie et câbles
- [[CableForgeEnergyMain]] → [[CableForgeEnergyMainProcedure.java]]
- [[CableOnTickUpdate]] → [[CableOnTickUpdateProcedure.java]]
- [[CableModelUpdaterMain]] → [[CableModelUpdaterMainProcedure.java]]
- [[CableModelUpdaterE]] → [[CableModelUpdaterEProcedure.java]]
- [[CableModelUpdaterF]] → [[CableModelUpdaterFProcedure.java]]
- [[CableModelUpdaterI]] → [[CableModelUpdaterIProcedure.java]]
- [[CableModelUpdaterL]] → [[CableModelUpdaterLProcedure.java]]
- [[CableModelUpdaterLC]] → [[CableModelUpdaterLCProcedure.java]]
- [[CableModelUpdaterLCC]] → [[CableModelUpdaterLCCProcedure.java]]
- [[CableModelUpdaterLT]] → [[CableModelUpdaterLTProcedure.java]]
- [[CableModelUpdaterLTC]] → [[CableModelUpdaterLTCProcedure.java]]
- [[CableModelUpdaterN]] → [[CableModelUpdaterNProcedure.java]]
- [[CableModelUpdaterS]] → [[CableModelUpdaterSProcedure.java]]
- [[CableModelUpdaterT]] → [[CableModelUpdaterTProcedure.java]]
- [[CableModelUpdaterTC]] → [[CableModelUpdaterTCProcedure.java]]
- [[CableModelUpdaterTX]] → [[CableModelUpdaterTXProcedure.java]]
- [[CableModelUpdaterTXC]] → [[CableModelUpdaterTXCProcedure.java]]
- [[CableModelUpdaterTXCC]] → [[CableModelUpdaterTXCCProcedure.java]]
- [[CableModelUpdaterX]] → [[CableModelUpdaterXProcedure.java]]
- [[CableModelUpdaterXC]] → [[CableModelUpdaterXCProcedure.java]]
- [[ForgeFlowTimer]] → [[ForgeFlowTimerProcedure.java]]
- [[GrossebatterieBlockAdded]] → [[GrossebatterieBlockAddedProcedure.java]]
- [[GrossebatterieOnTickUpdate]] → [[GrossebatterieOnTickUpdateProcedure.java]]
- [[SolarpanelBlockAdded]] → [[SolarpanelBlockAddedProcedure.java]]
- [[SolarpanelOnTickUpdate]] → [[SolarpanelOnTickUpdateProcedure.java]]
- [[Windpower]] → [[WindpowerProcedure.java]]
- [[WindturbineConditionDeLectureFast]] → [[WindturbineConditionDeLectureFastProcedure.java]]
- [[WindturbineConditionDeLectureMedium]] → [[WindturbineConditionDeLectureMediumProcedure.java]]
- [[WindturbineConditionDeLectureSlow]] → [[WindturbineConditionDeLectureSlowProcedure.java]]
- [[WindturbineLorsDeLaMiseAJourDuTick]] → [[WindturbineLorsDeLaMiseAJourDuTickProcedure.java]]
- [[WindturbineQuandLeBlocEstAjoute]] → [[WindturbineQuandLeBlocEstAjouteProcedure.java]]

### Façonneuse
- [[Rcshaperprogress]] → [[RcshaperprogressProcedure.java]]

### Mobs, armures, événements
- [[PoissonchatteOnEntityTickUpdate]] → [[PoissonchatteOnEntityTickUpdateProcedure.java]]
- [[PoissonchattePlaybackCondition]] → [[PoissonchattePlaybackConditionProcedure.java]]
- [[PoissonchattePlaybackCondition_swim]] → [[PoissonchattePlaybackCondition_swimProcedure.java]]
- [[CrystalstagConditionDeLecture_run]] → [[CrystalstagConditionDeLecture_runProcedure.java]]
- [[Thoriumbossmort]] → [[ThoriumbossmortProcedure.java]]
- [[ThoriumbossChaqueMiseAJourDeTickDeLentite]] → [[ThoriumbossChaqueMiseAJourDeTickDeLentiteProcedure.java]]
- [[ThoriumbossQuandLentiteEstBlessee]] → [[ThoriumbossQuandLentiteEstBlesseeProcedure.java]]
- [[ThoriumbossConditionDeLecture]] → [[ThoriumbossConditionDeLectureProcedure.java]]
- [[ThoriumbossConditionDeLecture_death]] → [[ThoriumbossConditionDeLecture_deathProcedure.java]]
- [[AlleffectLorsqueVousCliquezAvecLeBoutonDroitDeLaSourisSurUnBloc]] → [[AlleffectLorsqueVousCliquezAvecLeBoutonDroitDeLaSourisSurUnBlocProcedure.java]]
- [[EmptyvialEvenementAuClicDroitDansLair]] → [[EmptyvialEvenementAuClicDroitDansLairProcedure.java]]
- [[UraniumArmorEvenementDeTick]] → [[UraniumArmorEvenementDeTickProcedure.java]]
- [[EnricheduraniumarmorArmorEvenementDeTickDuCasque]] → [[EnricheduraniumarmorArmorEvenementDeTickDuCasqueProcedure.java]]
- [[EnricheduraniumarmorArmorEvenementDeTickDuPlastron]] → [[EnricheduraniumarmorArmorEvenementDeTickDuPlastronProcedure.java]]
- [[EnricheduraniumarmorArmorEvenementDeTickDesJambieres]] → [[EnricheduraniumarmorArmorEvenementDeTickDesJambieresProcedure.java]]
- [[EnricheduraniumarmorArmorEvenementDeTickDesBottes]] → [[EnricheduraniumarmorArmorEvenementDeTickDesBottesProcedure.java]]
