---
tags: [projet, mod-uranium, contenu, biomes]
---

# Biomes et structures du Wasteland

Retour : [[Monde et créatures]] · [[Créatures du Wasteland]] · [[Fiche rapide]]

Demande de Paul (2026-12-24) : « rajoute des biomes dans la dimension ainsi que des structures en rapport avec les biomes et le mod ». Idées et réglages choisis par Claude, à équilibrer. **10 nouveaux biomes, 15 structures (dont une ville assemblée au hasard), 17 blocs et 3 plantes.**

**État (2026-12-24)** : installés dans MCreator (906 éléments), **BUILD SUCCESSFUL**.
- **Vu en jeu**, dans un monde neuf (graine 4242) : Red Forest, Dead City, Mutant Grove, Nuclear Winter, Corium Badlands, Trinitite Desert, Yellowcake Flats, Coolant Marsh ; la ville, le réacteur, la tour d'essai, la tour de refroidissement, la cabane, le radar et la mine ; le titre de Dead City ; les brûlures de la croûte de corium ; les créatures qui apparaissent seules. Aucune erreur au journal.
- **Testé seulement sur un serveur d'essai** (3 graines) : les 11 biomes et les 15 structures se génèrent, les coffres ne sont jamais vides.
- **Pas testé** : l'intérieur des structures en jeu, l'irradiation de l'eau, l'équilibrage en survie, le vrai multijoueur. Pas synchronisé avec l'équipe.
- Une mine peut apparaître au bord de l'eau (vu une fois).
- Monde pour visiter : « Nouveau Essai biomes Claude » (créatif), le joueur est au-dessus de la forêt rousse. Ville : `/tp @s 370 115 -670`, réacteur : `/tp @s 1100 110 -745`.

## À savoir
- **Seuls les nouveaux morceaux de monde changent.** Pour voir les biomes : monde neuf, ou aller loin dans la dimension.
- **Les structures demandent l'option « Générer les structures »** à la création du monde. Sans elle, `/locate` cherche plusieurs minutes et ne trouve rien (sans doute le cas de « Nouveau Test Orlogar »).
- Trouver : `/execute in uranium:radioactivewasteland run locate biome uranium:red_forest`, `… locate structure uranium:dead_city_ruins`.
- **Réglage changé dans la dimension** : le bloc de remplissage était « herbe » (tout le sous-sol était en blocs d'herbe, donc sans minerais) ; c'est maintenant « pierre ». Pour revenir en arrière : élément `Radioactivewasteland`, « main filler block ».
- Avant, « lush caves » prenait près de la moitié de la surface. Il ne reste que dans quelques grottes.

## Biomes
| Biome | Élément | Décor | Créatures principales |
|---|---|---|---|
| **Sulfuric Wasteland** | `Sulfuricwasteland` | L'ancien biome, gardé tel quel | les 40, voir [[Créatures du Wasteland]] |
| **The Red Forest** | `RedForest` | Pins morts aux aiguilles rousses | Tritium Firefly, Red Pine, Isotope Hound, Wormwood Boar, Ash Bear |
| **Trinitite Desert** | `TrinititeDesert` | Sable fondu en verre, cratères, pointes de trinitite | Unstable Nucleus, Shard Roller, Glass Snail, Rod Scorpion, Twin Vulture |
| **Yellowcake Flats** | `YellowcakeFlats` | Plaines de poudre jaune, rochers avec de l'uranium | Yellowcake Slime, Slag Mole, Waste Roach, Tripod Hen, Trench Worm |
| **Mutant Grove** | `MutantGrove` | Champignons géants lumineux bleus et violets | Spore Puffer, Radshroom, Tritium Firefly, Sunflower Sentinel, Scalpel Mantis |
| **Nuclear Winter** | `NuclearWinter` | Cendre et neige, lacs gelés, troncs noirs | Bone Seeker, Iodine Goat, Ashmane, Isotope Hound, Radon Wraith |
| **Corium Badlands** | `CoriumBadlands` | Roche noire, veines de corium, petites mares de lave | Control Spider, Elephant's Foot, Unstable Nucleus, Slag Mole, Sarcophagus Tortoise |
| **Dead City** | `DeadCity` | Herbe terne, gravats, épaves, terrain plat | Lost Liquidator, Waste Roach, Sump Rat, Survey Drone, Roof Rover |
| **Coolant Marsh** | `CoolantMarsh` | Boue et roseaux lumineux au bord de la mer | Cesium Toad, Plasma Mosquito, Coolant Eel, Cherenkov Jelly, Drum Crab |
| **Coolant Sea** | `CoolantSea` | Mer turquoise, fûts coulés | Coolant Eel, Cherenkov Jelly, Drum Crab, Twin Vulture |
| **Waste Caverns** | `WasteCaverns` | Presque toutes les grottes | Drum Crab, Waste Roach, Cable Centipede, Radon Wraith, Haunted Glovebox |

- Couleurs, sol, créatures, climat : dans l'élément « Biome ». La place d'un biome dépend de ses plages de température, humidité, continentalité et érosion : **elles ne doivent pas se chevaucher**.
- Décor : code verrouillé `UraniumBiomes` (`~/dimension_biome/wasteland`), une méthode par biome (`redForest`, `desert`, `grove`…).
- Brouillard : la dimension s'arrêtait à 40 blocs, on ne voyait pas les grandes structures. Il est maintenant réglé par biome dans `UraniumBiomes.Client.FAR` (60 à 200 blocs).
- Titre du biome à la première visite de chaque joueur (`TITLES`).
- **Dangers** : marcher sur la croûte de corium brûle (1 par demi-seconde) et irradie ; nager dans l'eau du marais ou de la mer irradie un peu. La combinaison complète protège.

## Structures
| Structure | Élément | Biomes | Contenu | Gardiens |
|---|---|---|---|---|
| **Forest Cabin** | `ForestCabin` | The Red Forest | Cabane de liquidateur, cheminée allumée | 1 liquidateur |
| **Crashed Helicopter** | `CrashedHelicopter` | The Red Forest, Nuclear Winter, Sulfuric Wasteland | Épave et feu de camp | 1 drone |
| **Test Tower** | `TestTower` | Trinitite Desert | Tour d'essai avec la bombe en haut (échelle au centre) | 2 noyaux instables |
| **Doom Town House** | `DoomTownHouse` | Trinitite Desert | Maison témoin à moitié soufflée, mannequins à table | 1 chien |
| **Uranium Mine** | `UraniumMine` | Yellowcake Flats | Chevalement, puits et 3 galeries 22 blocs plus bas | cage à taupes, ver, slime |
| **Cooling Tower** | `CoolingTower` | Coolant Marsh | Grande tour éventrée, bassin dedans | méduses, crapaud |
| **Sunken Submarine** | `SunkenSubmarine` | Coolant Sea | Au fond de la mer, réacteur ouvert | 2 anguilles |
| **Radar Array** | `RadarArray` | Nuclear Winter | Mur d'antennes et poste de contrôle | drone, squelette |
| **Fallout Shelter** | `FalloutShelter` | Nuclear Winter, The Red Forest | Abri enterré : dortoir, réserve, labo, générateur | golem de plomb, boîte à gants |
| **Dead City** | `DeadCityRuins` | Dead City | Ville entière assemblée au hasard : immeubles, école, magasin, grande roue, transformateurs | cages à cafards, liquidateur, rats, spectre… |
| **Melted Reactor** | `MeltedReactor` | Corium Badlands | Réacteur explosé, cuve de corium, salle de commande, salle des machines, cheminée | cage à araignées, pied d'éléphant, tortue |
| **Overgrown Lab** | `OvergrownLab` | Mutant Grove | Deux dômes percés par un champignon | mante, puffer, boîte à gants |
| **Waste Repository** | `WasteRepository` | Waste Caverns | Dépôt souterrain, piscine et coffre au milieu | cage à crabes, spectre, mille-pattes |
| **Military Checkpoint** | `MilitaryCheckpoint` | Sulfuric Wasteland, Yellowcake Flats, Dead City | Barrage et mirador | liquidateur, robot |
| **Waste Dump** | `WasteDump` | Sulfuric Wasteland, Corium Badlands, Coolant Marsh | Cuvette pleine de fûts | cage à cafards, crabes |

- Fichiers `.nbt` : `data/uranium/structure/`, visibles dans Ressources → Structures. Fréquence : « spacing » et « separation » dans l'élément.
- **`UraniumMine`, `FalloutShelter` et `MeltedReactor` sont verrouillés exprès** : leur sous-sol demande un `start_height` négatif que MCreator ne sait pas écrire. Ne pas les déverrouiller. Si ce nombre change, changer aussi `FLOOR` dans `UraniumBiomes`.
- Ville : élément `DeadCityRuins`, départ `city_center`, listes `streets` et `buildings` (jigsaw). Pour ajouter un bâtiment : un `.nbt` avec un bloc jigsaw nommé `uranium:building` au milieu de sa façade, puis l'ajouter dans `buildings`.
- Sur une pente, le code remplit le vide sous la structure (`support`).
- Coffres : `data/uranium/loot_table/chests/wasteland_*.json` (common, military, science, mine, city, reactor), hors MCreator. Aucun objet d'invocation de boss dedans.

## Blocs
Scorched Sand (`scorched_sand`), Trinitite (`trinitite`), Fallout Ash (`fallout_ash`), Yellowcake Dust (`yellowcake_dust_block`), Corium Crust (`corium_crust`), Contaminated Dirt (`contaminated_dirt`), Mutant Mycelium (`mutant_mycelium`), Mutant Mushroom Cap (`mutant_mushroom_cap`), Violet Mushroom Cap (`violet_mushroom_cap`), Weathered Concrete (`weathered_concrete`), Hazard Concrete (`hazard_concrete`), Rusted Metal (`rusted_metal`), Waste Drum (`waste_drum`), Control Panel (`control_panel`), Warning Light (`warning_light`), Red Pine Needles (`red_pine_needles`), Irradiated Pine Log (`irradiated_pine_log`), Glow Sprout (`glow_sprout`), Coolant Reed (`coolant_reed`), Ash Shrub (`ash_shrub`).
- Éléments dans `~/dimension_biome/wasteland/blocks`, onglet créatif Uranium. Textures 16×16 de Claude, à refaire par Paul s'il veut. Le tronc irradié se transforme en planches d'épicéa.
- Pas de recette pour ces blocs : on les trouve dans la dimension.

## Fichiers hors MCreator
`worldgen/configured_feature/wasteland_decor.json`, `worldgen/placed_feature/wasteland_decor.json`, `neoforge/biome_modifier/wasteland_decor.json`, les 6 tables de coffres, et les 9 JSON des 3 structures verrouillées.
Sauvegardes : `_archives/workspace/uranium.mcreator.bak_biomes_wasteland`, `_archives/_backup_biomes_wasteland_2026-12-24/`.
