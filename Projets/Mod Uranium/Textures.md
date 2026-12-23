---
tags: [projet, mod-uranium, modeles, textures]
---

# Textures

Retour : [[Mod Uranium]] · [[Fiche rapide]] · Contexte : [[Modèles Blockbench]]

- Source : `C:\Users\lolmo\Documents\mcreator_true\src\main\resources\assets\uranium\textures\`
- Copie dans le vault : `Projets/Mod Uranium/Textures/` (même sous-dossiers : `block/`, `entities/`, `item/`, `mob_effect/`, `models/armor/`, `screens/`)
- Les textures sont faites par Paul. Style des machines nucléaires : sombre et usé. Exception : les textures d'objets électroniques et du stockage (2026-12-13) ont été dessinées par Claude à la demande de Paul, en style réaliste et sobre.

## Notes de textures (reliées au graphe)
[[Textures - Blocs]] · [[Textures - Objets]] · [[Textures - Entités et armures]] · [[Textures - Interfaces]]
Chaque image y est liée et reliée à l'élément qu'elle habille quand l'association est évidente (déduite des noms).

## block/ (blocs et machines)
- Batterie par niveau de charge : `battery_0` à `battery_5` (un modèle, six textures)
- Machines : `crusher`, `centrifugeuse`, `centrifugeuse_off`, `cristalliseur_use`, `reacteur`, `reacteur_off`, `reacteur_inox_use`, `separateur_usee`, `pompe_usee`, `panneau_solaire`, `nuclear_machines_worn`
- Éolienne : `eolienne`, `eolienne_allumee`, `eolienne_eteinte`, `eolienne_glowmask`
- Table de craft en plomb : `lead_crafting_table_bottom`, `_front`, `_side`, `_top`
- Câbles et tuyaux : `electrical_cable`, `electrical_cable_worn`, `pipe_worn`, `tuyaut`
- Minerais et blocs : `minerai_de_plomb`, `block_de_plomb`, `zicron_ore`, `fluorite_ore_stone`, `fluorite_ore_deepslate_side`, `fluorite_ore_deepslate_top`, `fractured_uraninite`, `coal_ore`, `deepslate_coal_ore`, `reinforced_concrete`
- Fluides : `water_flow`, `water_still`
- Divers : `hewe`, `texure_a_faire` (texture à faire)

## entities/
`cerf_cristallin`, `cerf_cristallin_glowmask`, `poisson_chat`

## item/ (objets)
- Uranium : `uranium`, `uranium233`, `uranium_ingot`, `enriched_uranium`, `depleted_uranium`, `insulated_uranium`, `uranium_hexafluoride`, `yellow_cake`
- Combustible : `uranium_fuel_rod`, `uranium_fuel_rod_empty`, `boosted_fuel_rod`, `cooled_fuel_rod`
- Plutonium : `plutonium_core`, `plutonium_dioxide`, `plutonium_fission_waste`, `plutonium_nitrate`, `plutonium_nitric_acid`, `plutonium_oxalic_acid`, `plutonium_tbp_solvent`
- Radium et pitchblende : `penchblende`, `pechblende_broyer`, `concentrer_de_penchblende`, `fertilised_rock_powder`, `radiferous_concentrate`, `liquified_radiferous_cencentrate`, `radiferous_cristal`, `crystalizer_base`, `roche_steril`
- Plomb, acier, zicron, fluor : `lingo_de_plomb`, `pepite_de_plomb`, `plaque_de_plomb_`, `steel_ingot`, `hammer`, `zicron`, `fluor`, `fluorite`
- Fioles et électronique : `empty_vial`, `water_vial`, `processor`, `silicium`, `engraved_silicon`, `dram`, `random_access_memory`, `motherboard`, `central_unit`, `engraving_tool` (textures réalistes 16×16 du 2026-12-13)
- Stockage (UM-5) : `item_cell_1k`, `_4k`, `_16k`, `_64k`, `fluid_cell_1k`, `_4k`, `_16k`, `equal_distribution_card`, `overflow_card`, `range_card`, `wireless_terminal`, `network_tool` (réalistes, 2026-12-13)
- Thorium et capsules : `raw_thorium`, `thorium_ingot`, `thorium_oxide`, `thorium_concentrate`, `thorium_solution`, `leaching_reagent`, `thorium_helmet`, `thorium_chestplate`, `thorium_leggings`, `thorium_boots`, `validated_capsul`, `unvalidated_capsul`
- Outils : `uranium_pickaxe`, `uranium_axe`, `uranium_shovel`, `uranium_hoe`, `uranium_sword`
- Armures (icônes) : `uranium_head`, `uranium_body`, `uranium_leggings`, `uranium_boots`, `enriched_uranium_armor_head`, `_body`, `_leggings`, `_boots`
- Œufs de spawn : `crystalstag_spawn_egg_generated`, `poissonchatte_spawn_egg_generated`, `thoriumboss_spawn_egg_generated`, `oeuf_cristallin_aux_bois_emeraude`
- Divers : `desert_turbine`, `gray_dye`, `white-diamond`, `texure_a_faire`, cinq fichiers à nom de hash (UUID), dont trois `-removebg-preview`

## models/armor/
`uranium_layer_1`, `uranium_layer_2`, `enriched_uranium_armor_layer_1`, `enriched_uranium_armor_layer_2`

## mob_effect/
`effet`, `welcomeffect`

## screens/ (interfaces)
- Fond et divers : `background`, `public`, `code_generated_image`, `server_drive_gui`, `storage_terminal_gui`
- GUI des machines : `crushergui`, `centrifugegui`, `splittergui`, `cipugui`, `crystallizergui`, `coolingpoolgui`, `reprocessingplantgui`, `calcinationfurnacegui`, `leadcraftingtable_gui`, `reactorgui`, `reactorcontrolgui`
- Planches d'animation : `crusher_progress_sheet_72x48x9`, `centrifuge_progress_sheet_72x48x9`, `energy_bar_sheet_16x48x8`, `energy_gauge_sheet_64x64x8`
- Panneau de contrôle du réacteur : `rc_panel`, `rc_status`, `rc_arrow`, `rc_digits`, `rc_depthbar`, `rc_ventmark`, `rc_bar_energy`, `rc_bar_fuel`, `rc_bar_heat`, `rc_bar_tank`, `rc_bar_water`, `rc_gauge_heat`, `rc_gauge_normal`
- Icônes de machines du panneau : `rc_m_calc`, `rc_m_centri`, `rc_m_cipu`, `rc_m_crush`, `rc_m_pool`, `rc_m_pool2`, `rc_m_rep`, `rc_m_split`, `rc_m_xtal`
