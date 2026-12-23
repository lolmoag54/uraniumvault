---
tags: [projet, mod-uranium, items, recettes]
---

# Composants intermédiaires

Retour : [[Mod Uranium]] · [[Fiche rapide]] · Liens : [[Façonneuse (Shaper)]], [[Recettes de craft]], [[Textures - Objets]]

Créés le 2026-12-20 à la demande de Paul pour **complexifier les crafts de machines** : 12 items intermédiaires, fabriqués à la **table de craft** (recettes JSON manuelles `data/uranium/recipe/comp_*.json`), puis utilisés dans les motifs de la Façonneuse. Non compilé, non testé en jeu.

## Items (éléments MCreator, dossier `~/computing`, onglet `Uraniumcreativetab`)
Chaque item est un clone de l'élément `Prossesor` (pile 64, rareté commune). Déclarés dans `uranium.mcreator` et dans `language_map` (anglais).

| Élément | Registre | Nom affiché | Texture à dessiner (`textures/item/`) | Recette (table de craft) |
|---|---|---|---|---|
| `SteelPlate` | `steel_plate` | Steel Plate | `steel_plate.png` | 2 steel l'un sur l'autre → 2 |
| `LeadPlate` | `lead_plate` | Lead Plate | `lead_plate.png` | 2 `lingotdeplomb` l'un sur l'autre → 2 |
| `SteelGear` | `steel_gear` | Steel Gear | `steel_gear.png` | 4 steel plate en croix + 1 lingot de fer au centre |
| `CopperCoil` | `copper_coil` | Copper Coil | `copper_coil.png` | 8 lingots de cuivre autour d'1 lingot de fer → 2 |
| `CircuitBoard` | `circuit_board` | Circuit Board | `circuit_board.png` | `CRC / PPP / CRC` (C cuivre, R redstone, P `plasticsheet`) → 2 |
| `Capacitor` | `capacitor` | Capacitor | `capacitor.png` | ` C / RPR / C ` (cuivre, redstone, `plasticsheet`) → 2 |
| `MachineCasing` | `machine_casing` | Machine Casing | `machine_casing.png` | 8 steel plate autour d'1 steel gear |
| `ElectricMotor` | `electric_motor` | Electric Motor | `electric_motor.png` | ` P / OGO / P ` (P steel plate, O copper coil, G steel gear) |
| `HeatSink` | `heat_sink` | Heat Sink | `heat_sink.png` | `CPC / PYP / CPC` (C cuivre, P steel plate, Y `coolantpipe`) |
| `RadiationShield` | `radiation_shield` | Radiation Shield | `radiation_shield.png` | `LBL / BLB / LBL` (L lead plate, B `reinforcedconcrete`) |
| `HydraulicPiston` | `hydraulic_piston` | Hydraulic Piston | `hydraulic_piston.png` | ` Y / PNP / P ` (Y `coolantpipe`, P steel plate, N piston) |
| `ControlUnit` | `control_unit` | Control Unit | `control_unit.png` | `BRB / XKX / BRB` (B circuit board, R redstone, X `prossesor`, K capacitor) |

**Textures provisoires** : les 12 fichiers `.png` ci-dessus sont des **copies de `processor.png`** posées pour que les éléments chargent. À remplacer par les vraies textures de Paul (même nom de fichier, on écrase).

## Usage dans la Façonneuse
Lettres ajoutées à la légende de `ShaperLogic` : `a` steel plate, `l` lead plate, `k` steel gear, `o` copper coil, `i` circuit board, `n` capacitor, `f` machine casing, `x` electric motor, `s` heat sink, `t` radiation shield, `y` hydraulic piston, `z` control unit.
- `z` control unit remplace le processeur dans la plupart des machines (22 recettes) ; `i` circuit board dans les bus, le stockage et le XRF ; `x` moteur pour les machines qui broient, pompent ou brassent ; `s` radiateur pour les machines chaudes ; `t` bouclier pour les machines radioactives (réacteur, retraitement, polonium, irradiation, XRF) ; `y` piston hydraulique à la place du piston vanilla ; `f` carter pour les unités de traitement et de stockage.
- `steel_gear` n'apparaît dans aucun motif de la Façonneuse : il sert au carter et au moteur (craft intermédiaire).
- Le coût en FE et la durée des recettes sont inchangés.

## Recettes de la Façonneuse après ajout des composants (43)
Légende complète : voir [[Façonneuse (Shaper)]] (lettres majuscules d'origine) + les lettres ci-dessus. `.` = case vide.

| Sortie | Qté | FE/tick | Durée | FE/cycle | Motif |
|---|---:|---:|---|---:|---|
| `uranium:cable` | 6 | 20 | 20 ticks (1 s) | 400 | `.CCC.` / `CRCRC` / `CCRCC` / `CRCRC` / `.CCC.` |
| `uranium:coolantpipe` | 6 | 20 | 20 ticks (1 s) | 400 | `.aCa.` / `AIAIA` / `CARAC` / `AIAIA` / `.aCa.` |
| `uranium:storage_cable` | 8 | 32 | 20 ticks (1 s) | 640 | `..P..` / `.PCP.` / `PCiCP` / `.PCP.` / `..P..` |
| `uranium:grossebatterie` | 1 | 40 | 50 ticks (2.5 s) | 2000 | `ACPCA` / `CAPAC` / `PnbnP` / `CAPAC` / `ACPCA` |
| `uranium:leadcraftingtable` | 1 | 40 | 50 ticks (2.5 s) | 2000 | `PAPAP` / `AlAlA` / `PAMAP` / `AlAlA` / `PAPAP` |
| `uranium:solarpanel` | 1 | 40 | 50 ticks (2.5 s) | 2000 | `ACACA` / `CGGGC` / `AqiqA` / `CAnAC` / `ACACA` |
| `uranium:waterpump` | 1 | 40 | 50 ticks (2.5 s) | 2000 | `ACACA` / `CIxIC` / `AAYAA` / `CIRIC` / `ACACA` |
| `uranium:windturbine` | 1 | 40 | 50 ticks (2.5 s) | 2000 | `ACACA` / `CoAoC` / `AAxAA` / `C.T.C` / `ACACA` |
| `uranium:cell_workbench` | 1 | 64 | 100 ticks (5 s) | 6400 | `ACiCA` / `CAAAC` / `XAMAX` / `CAAAC` / `ACiCA` |
| `uranium:closedindustrialprocessingunit` | 1 | 64 | 100 ticks (5 s) | 6400 | `ACACA` / `CAzAC` / `AGFGA` / `CAfAC` / `ACACA` |
| `uranium:crusher` | 1 | 64 | 100 ticks (5 s) | 6400 | `ABABA` / `BAyAB` / `ATUTA` / `BAxAB` / `ABABA` |
| `uranium:crystallizer` | 1 | 64 | 100 ticks (5 s) | 6400 | `AGlGA` / `GGGGG` / `PAWAP` / `GAsAG` / `AGPGA` |
| `uranium:hotwaterextractor` | 1 | 64 | 100 ticks (5 s) | 6400 | `AIAIA` / `IAQAI` / `AYFYA` / `IAzAI` / `AIsIA` |
| `uranium:leachingvat` | 1 | 64 | 100 ticks (5 s) | 6400 | `IPIPI` / `PIGIP` / `IIWII` / `PIxIP` / `IPlPI` |
| `uranium:precipitationdryer` | 1 | 64 | 100 ticks (5 s) | 6400 | `KIKIK` / `IIsII` / `KGFGK` / `IKfKI` / `KIKIK` |
| `uranium:splitter` | 1 | 64 | 100 ticks (5 s) | 6400 | `APAPA` / `PAxAP` / `ATyTA` / `PAWAP` / `APAPA` |
| `uranium:thoriumgrinder` | 1 | 64 | 100 ticks (5 s) | 6400 | `IAIAI` / `AIyIA` / `ILULI` / `AIxIA` / `IAIAI` |
| `uranium:calcinationfurnace` | 1 | 80 | 100 ticks (5 s) | 8000 | `BABAB` / `AsBsA` / `BAHAB` / `AsBsA` / `BABAB` |
| `uranium:centrifuge` | 1 | 80 | 100 ticks (5 s) | 8000 | `ACACA` / `CAxAC` / `ATzTA` / `CABAC` / `ACACA` |
| `uranium:coolingpool` | 1 | 80 | 100 ticks (5 s) | 8000 | `BIBIB` / `IBsBI` / `BBOBB` / `IBxBI` / `BIBIB` |
| `uranium:depositioncell` | 1 | 80 | 100 ticks (5 s) | 8000 | `ABABA` / `BAoAB` / `AGzGA` / `BACAB` / `ABABA` |
| `uranium:distillationcolumn` | 1 | 80 | 100 ticks (5 s) | 8000 | `AGAGA` / `GAYAG` / `AAWAA` / `GAzAG` / `AGsGA` |
| `uranium:encapsulatingunit` | 1 | 80 | 100 ticks (5 s) | 8000 | `APAPA` / `PAyAP` / `AGzGA` / `PAfAP` / `APAPA` |
| `uranium:export_bus` | 1 | 80 | 100 ticks (5 s) | 8000 | `ACzCA` / `CADAC` / `XDNDX` / `CAiAC` / `ACXCA` |
| `uranium:import_bus` | 1 | 80 | 100 ticks (5 s) | 8000 | `ACzCA` / `CADAC` / `XDSDX` / `CAiAC` / `ACXCA` |
| `uranium:io_port` | 1 | 80 | 100 ticks (5 s) | 8000 | `ACzCA` / `CADAC` / `AdmdA` / `CADAC` / `ACACA` |
| `uranium:irradiationchannel` | 1 | 80 | 100 ticks (5 s) | 8000 | `BABAB` / `ABtBA` / `BPZPB` / `ABtBA` / `BABAB` |
| `uranium:metallurgicalfurnace` | 1 | 80 | 100 ticks (5 s) | 8000 | `KAKAK` / `AKsKA` / `KKHKK` / `AKEKA` / `KAfAK` |
| `uranium:poloniumdissolver` | 1 | 80 | 100 ticks (5 s) | 8000 | `AlAlA` / `PAtAP` / `AGWGA` / `PAzAP` / `APAPA` |
| `uranium:polymerizationreactor` | 1 | 80 | 100 ticks (5 s) | 8000 | `AIAIA` / `IAGAI` / `AYyYA` / `IAzAI` / `AIAIA` |
| `uranium:steamcracker` | 1 | 80 | 100 ticks (5 s) | 8000 | `ACsCA` / `CAYAC` / `AKHKA` / `CAzAC` / `ACACA` |
| `uranium:storage_bus` | 1 | 80 | 100 ticks (5 s) | 8000 | `ACzCA` / `CAJAC` / `XJyJX` / `CAiAC` / `ACXCA` |
| `uranium:storage_drive` | 1 | 80 | 100 ticks (5 s) | 8000 | `ACiCA` / `CAdAC` / `AcmcA` / `CAdAC` / `ACfCA` |
| `uranium:storage_terminal` | 1 | 80 | 100 ticks (5 s) | 8000 | `ACiCA` / `CAgAC` / `AXrXA` / `CAcAC` / `ACfCA` |
| `uranium:sublimationfurnace` | 1 | 80 | 100 ticks (5 s) | 8000 | `ABABA` / `BAsAB` / `APHPA` / `BAzAB` / `ABABA` |
| `uranium:wireless_access_point` | 1 | 80 | 100 ticks (5 s) | 8000 | `ACeCA` / `CAzAC` / `AXcXA` / `CAiAC` / `ACeCA` |
| `uranium:xr_fanalyser` | 1 | 80 | 100 ticks (5 s) | 8000 | `ACtCA` / `CAGAC` / `APzPA` / `CAiAC` / `ACACA` |
| `uranium:reactor` | 1 | 128 | 100 ticks (5 s) | 12800 | `BAzAB` / `ABtBA` / `BPZPB` / `ABYBA` / `BAtAB` |
| `uranium:reprocessingplant` | 1 | 128 | 100 ticks (5 s) | 12800 | `AlAlA` / `PAtAP` / `AZVZA` / `PAzAP` / `APAPA` |
| `uranium:storage_controller` | 1 | 128 | 100 ticks (5 s) | 12800 | `ACACA` / `CAzAC` / `AmumA` / `CAzAC` / `ACfCA` |
| `uranium:teleporteur` | 1 | 128 | 100 ticks (5 s) | 12800 | `AdzdA` / `dAeAd` / `AeueA` / `dArAd` / `AdndA` |
| `uranium:crafting_assembler` | 1 | 128 | 100 ticks (5 s) | 12800 | `.....` / `.AGA.` / `.zMz.` / `.AcA.` / `.....` |
| `uranium:pattern_encoder` | 1 | 80 | 100 ticks (5 s) | 8000 | `.....` / `.AMA.` / `.pzp.` / `.AcA.` / `.....` |

## À faire
1. Dessiner les 12 textures (écraser les copies provisoires).
2. Régénérer MCreator, vérifier que les 12 items apparaissent dans l'onglet Uranium et que leurs modèles sont générés.
3. Ces items n'ont pas de nœud dans l'arbre technologique ; leurs recettes de table sont des JSON manuels, non listés dans `RECIPE_FILES` (donc absents de « HOW TO GET »). Leur affichage comme ingrédients des motifs de la Façonneuse reste à vérifier.
4. Équilibrage : coût en lingots (cuivre 8 par bobine, 2 bobines par machine, etc.) non testé.
