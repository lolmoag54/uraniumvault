---
tags: [projet, mod-uranium, logique, waystone]
---

# Waystones

> **Note du 2026-12-18 (renommage `uranium` → `radiocraft`) :** cette fiche décrit le travail waystone du 2026-12-14, mais aucun fichier `UraniumWaystone.java` ni ressource `waystone` n'est présent dans le workspace `mcreator_true`/`radiocraft.mcreator` lors de la vérification. Les chemins, le package et les IDs ci-dessous restent ceux d'avant le renommage ; si le système est repris, utiliser `net.mcreator.radiocraft` et `radiocraft:*` (et inscrire les fichiers dans le workspace).

Retour : [[Mod Uranium]] · [[Fiche rapide]] · Code : `UraniumWaystone.java` (voir [[Fichiers - Code Java]])

Demande de Paul (2026-12-14) : « fait un système de waystone, je m'occupe des modèles ». Claude fait la logique et les ressources de base ; **Paul fait le modèle et la texture**.

## État
- **Écrit, non compilé, non testé en jeu** (pas de shell dans la session Claude.ai). Premier build : lire les erreurs Gradle, voir « Points d'API à vérifier » plus bas.
- MCreator **ne connaît pas** ce bloc (aucune entrée dans `uranium.mcreator`, rien dans l'onglet Éléments) : tout est déclaré dans `UraniumWaystone.java`, fichier écrit à la main qui survit à « Régénérer » (comme `UraniumStorage.java`). Pas besoin de fermer MCreator pour ça.

## Fonctionnement en jeu
1. Pose du bloc `uranium:waystone` (item « Waystone », onglet vanilla *Functional Blocks*) : le joueur qui le pose en devient le **propriétaire** et il regarde dans la direction opposée (propriété `facing`, 4 sens).
2. **Clic droit** (sans sneak) : le waystone est **découvert** (ajouté à la liste du joueur) puis l'écran s'ouvre. Accroupi, le clic droit sert à poser un bloc contre lui.
3. L'écran liste les waystones découverts : ici d'abord, puis par distance, autres dimensions à la fin ; 6 par page (molette ou `<` `>`). Clic = téléportation, `x` = oublier ce waystone.
4. Le propriétaire (ou un joueur en créatif) peut **renommer** le waystone (24 caractères max, champ + bouton Rename). Sans propriétaire (posé par commande), tout le monde peut le renommer.
5. Arrivée devant le waystone (côté `facing`), sinon sur un côté libre, sinon au-dessus. Son et particules de portail au départ et à l'arrivée.

## Coût (réglages en haut de `UraniumWaystone.java`)
- Même dimension : **1 niveau d'XP par 500 blocs** (gratuit en dessous), plafonné à **5** (`BLOCKS_PER_LEVEL`, `MAX_LEVELS`).
- Autre dimension : **3 niveaux** (`CROSS_DIMENSION_LEVELS`).
- Créatif : gratuit. Le serveur recalcule le coût, le client ne fait qu'afficher.
- Autres constantes : `USE_RANGE` = 8 blocs (distance max au waystone ouvert), `NAME_MAX` = 24, `MAX_KNOWN` = 64 waystones par joueur.
- Ces valeurs sont des choix par défaut de Claude, **pas de Paul** : à ajuster librement.

## Données et réseau
- Liste des waystones connus : *attachment* joueur `uranium:waystone_known` (copié à la mort). Pas de registre global : un waystone cassé est retiré de la liste quand on essaie de s'y rendre (« That waystone no longer exists »).
- Bloc-entité : `name`, `owner` (UUID), `owner_name`.
- Paquets (registrar `waystone1`) : `waystone_open` (serveur → client : écran + lignes), `waystone_teleport`, `waystone_forget`, `waystone_rename` (client → serveur). Le serveur retient quel waystone chaque joueur a ouvert et refuse toute action si le joueur en est à plus de 8 blocs, a changé de dimension, ou si le bloc n'existe plus.
- Un joueur ne peut se téléporter que vers un waystone de **sa** liste.

## Ressources écrites (`src/main/resources`)
| Fichier | Rôle |
|---|---|
| `assets/uranium/blockstates/waystone.json` | 4 orientations (`facing`), comme `storage_drive` |
| `assets/uranium/models/block/waystone.json` | **modèle provisoire** (cube en pierre taillée vanilla) |
| `assets/uranium/items/waystone.json` | modèle d'objet = le modèle du bloc |
| `data/uranium/loot_table/blocks/waystone.json` | le bloc se récupère tel quel |
| `data/uranium/recipe/waystone.json` | recette provisoire : perle d'Ender + 2 acier (`uranium:steel`) + 5 briques de pierre |

Le nom de l'objet est fixé en code (« Waystone », composant `ITEM_NAME`) : pas de clé de langue ajoutée, parce que MCreator réécrit `lang/en_us.json` à chaque régénération.

## Ce que Paul doit faire pour son modèle
1. Faire le modèle Blockbench (`waystone.json` + `waystone.json.textures`) et le mettre dans `models/` du workspace, puis le lister dans MCreator (Ressources → Modèles 3D), comme les machines thorium et le stockage. Textures dans `textures/block/` (suivre le [[Guide modèles et textures]]).
2. Après « Régénérer le code », remplacer `assets/uranium/models/block/waystone.json` par :
```json
{
  "parent": "uranium:custom/waystone",
  "textures": {
    "all": "uranium:block/waystone",
    "particle": "uranium:block/waystone",
    "1": "uranium:block/waystone"
  }
}
```
(les clés de `textures` doivent être exactement celles du `.json.textures`, voir [[Erreurs et pièges]] §12 et §15 ; ajouter une section `display` dans le modèle, sinon l'objet s'affiche mal en main).
3. Orientation : la face « avant » du modèle doit regarder le **nord** (`facing=north` = rotation 0), le joueur arrive de ce côté.
4. Hauteur : le bloc occupe **1 case** (collision et sélection = cube plein, `noOcclusion` activé). Un modèle plus haut que 16 px dépasserait visuellement ; pour un waystone de 2 blocs de haut il faudra une moitié haute (à demander).

## Points d'API à vérifier au premier build
Code écrit sans compilation contre Minecraft 26.1.2.95 / NeoForge. Les appels les moins sûrs :
- `ServerPlayer.teleportTo(ServerLevel, x, y, z, Set<Relative>, yRot, xRot, boolean)` (téléportation, aussi entre dimensions) ;
- `Block.setPlacedBy(Level, BlockPos, BlockState, LivingEntity, ItemStack)` (propriétaire à la pose) ;
- `ValueInput.getStringOr` / `ValueOutput.putString` (nom et propriétaire du bloc-entité) ;
- `Level.RESOURCE_KEY_CODEC`, `FriendlyByteBuf.writeResourceKey` / `readResourceKey` (dimension dans les données et les paquets) ;
- `Screen.extractBackground` / `extractRenderState` pour l'écran, `Level.playSound(null, BlockPos, SoundEvent, SoundSource, float, float)`.
Les motifs d'enregistrement (`DeferredRegister.Blocks.registerBlock`, `registerItem`, `BlockEntityType`, attachment, paquets, `PlayerInteractEvent.RightClickBlock`) sont copiés du code généré par MCreator et de `UraniumStorage.java`, donc déjà compilés dans ce projet.

## Modifié dans un fichier généré
`UraniumMod.java` : une ligne `UraniumWaystone.register(modEventBus);` dans le bloc « mod init » (zone *user code*, conservée par MCreator à la régénération).

## Idées non faites (à demander)
- Arbre technologique : nœud « Waystone » + verrou de craft (aucun changement de l'arbre pour l'instant, donc rien dans [[Journal arbre technologique]]).
- Waystone de 2 blocs de haut, protection contre la casse par d'autres joueurs, recette définitive, onglet créatif du mod au lieu de *Functional Blocks*, temps de recharge, carte des waystones.
