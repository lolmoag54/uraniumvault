---
tags: [projet, mod-uranium, logique]
---

# Recettes de craft

Retour : [[Mod Uranium]] · [[Fiche rapide]] · Contexte : [[Recettes des machines]], [[Chaîne uranium]]

Source : `data/radiocraft/recipe/*.json` (37 fichiers) et éléments de type recette (alambic). Les machines (concasseur, centrifugeuse…) sont dans [[Recettes des machines]].

## Matières
| Résultat | Recette |
|---|---|
| Lingot de plomb | 9 pépites de plomb (grille 3×3 ou sans forme) ; ou 1 bloc de plomb → 9 lingots |
| Bloc de plomb | 9 lingots de plomb |
| Béton armé ×1 | 8 barreaux de fer autour de 1 béton gris |
| Zicronium | four : 1 zicron → 1 zicronium (200 ticks) |
| Acide nitrique ×2 | 2 poudre à canon + 1 seau d'acide sulfurique + 1 bouteille en verre (sans forme) |
| Acide oxalique ×2 | 2 sucre + 1 acide nitrique + 1 bouteille en verre (sans forme) |
| Solvant TBP ×2 | 4 acide nitrique (carré 2×2) + 1 bouteille en verre (en bas à droite) |
| Yellowcake ×1 | 8 uranium brut concassé autour de 1 seau d'acide sulfurique |
| Uranium enrichi ×1 | **9 uranium appauvri** (3×3) |
| Uranium isolé | forge : modèle = lingot de plomb, base = uranium enrichi, ajout = lingot de plomb |
| Pastille d'uranium ×3 | **7 lingots de plomb** + marteau en acier + 1 uranium enrichi (enrichi au centre, marteau à gauche) |
| Barre de combustible ×1 | 3 pastilles (rangée du milieu) + 2 zicronium (haut et bas du centre) |
| Barre MOX ×1 | **2 dioxyde de plutonium** (milieu gauche et droite) + 1 uranium appauvri (centre) + 2 zicronium (haut et bas du centre) |
| Cœur de plutonium ×1 | 4 acier (coins) + 4 lingots de plomb (côtés) + 1 dioxyde de plutonium (centre) |

## Thorium et acier (ajoutés le 2026-12-09)
| Résultat | Recette |
|---|---|
| Acier ×2 | 2 lingots de fer + 1 charbon (sans forme) |
| Marteau en acier | 3 acier (haut) + 2 bâtons (colonne du milieu) |
| Réactif de lixiviation | bouteille en verre + poudre à canon + poudre d'os + charbon (sans forme) |
| Bloc de thorium | 9 lingots de thorium ; et 1 bloc → 9 lingots |
| Armure thorium | forme vanilla (casque, plastron, jambières, bottes) en lingots de thorium |
| Broyeur à thorium | fer / piston / fer, silex / tailleur de pierre / silex, 3 fer |
| Cuve de lixiviation | fer / verre / fer, fer / chaudron / fer, fer / lingot de cuivre / fer |
| Séchoir de précipitation | fer / verre / fer, verre / fourneau / verre, 3 briques |
| Four métallurgique | briques / fer / briques, briques / haut fourneau / briques, briques / seau de lave / briques |

## Machines et objets sans recette jusqu'ici (ajoutés le 2026-12-09, éléments `Craft*`)
| Résultat | Recette |
|---|---|
| Panneau solaire | 3 verre / quartz, redstone, quartz / 3 acier |
| Câble ×6 | cuivre, redstone, cuivre (rangée du milieu) |
| Grosse batterie | acier, plomb, acier / cuivre, bloc de redstone, cuivre / acier, plomb, acier |
| Éolienne | acier en croix autour d'un lingot de cuivre, lingot de thorium en bas |
| Concasseur | acier, piston, acier / thorium, tailleur de pierre, thorium / 3 acier |
| Centrifugeuse | acier, verre, acier / thorium, redstone, thorium / acier, béton armé, acier |
| Réacteur | béton armé aux coins, plomb sur les côtés, zicronium au centre, tuyau de refroidissement en bas |
| Séparateur | acier, verre, acier / thorium, piston, thorium / acier, chaudron, acier |
| Unité de traitement (CIPU) | acier, processeur, acier / verre, fourneau, verre / 3 acier |
| Cristalliseur | 3 verre / acier, chaudron, acier / acier, redstone, acier |
| Encapsulating unit | acier, piston, acier / verre, processeur, verre / 3 acier |
| Analyseur XRF | acier, verre, acier / plomb, processeur, plomb / acier, redstone, acier |
| Capsule vide ×4 | verre en haut et en bas, plomb à gauche et à droite |
| Fiole vide ×2 | bâton au-dessus de 2 verres (colonne du milieu) |
| Seau d'acide sulfurique | seau d'eau + 2 poudre à canon (sans forme) |
- Outils et armure en uranium **réparés** : la pioche et les 4 pièces d'armure utilisaient `UraniumIngot` (élément supprimé) ; ils utilisent maintenant l'**uranium isolé**, comme l'épée, la hache, la pelle et la houe.

## Autocraft du stockage (ajoutés le 2026-12-17)
| Résultat | Recette | Élément |
|---|---|---|
| Motif vierge ×2 | redstone aux coins, feuilles de plastique sur les côtés, quartz au centre | `BlankPatternRecipe` |
| Encodeur de motifs | acier aux coins, établi en haut, feuilles de plastique, processeur au centre, câble de stockage en bas | `PatternEncoderRecipe` |
| Assembleur | acier aux coins, verre en haut, processeurs à gauche/droite, établi au centre, câble de stockage en bas | `CraftingAssemblerRecipe` |

## Plastique (ajoutés le 2026-12-14, ticket UM-8)
| Résultat | Recette | Élément |
|---|---|---|
| Feuille de plastique | four : granulés de polyéthylène (0,2 XP) | `PlasticsheetSmelting` |
| Catalyseur Ziegler-Natta ×2 | lingot de fer + redstone + quartz + charbon (sans forme) | `CatalystRecipe` |
| Asphalte ×8 | 4 résidus lourds + 4 gravier + 1 sable (sans forme) | `AsphaltRecipe` |
| Bloc de plastique | 4 feuilles en carré ; ↔ 4 feuilles | `PlasticblockRecipe`, `PlasticblocktosheetRecipe` |
| Compteur Geiger | feuilles autour, vitre en haut, processeur au centre, redstone en bas | `GeigercounterRecipe` |
| Combinaison | masque : 5 feuilles + vitre (visière) ; combinaison : 7 feuilles + lingot de plomb au centre ; pantalon et bottes : formes vanilla en feuilles | `HazmatSuit*Recipe` |
| Extracteur à eau chaude | acier aux coins, seau, tuyaux de refroidissement, four au centre, processeur | `HotwaterextractorRecipe` |
| Colonne de distillation | acier, tuyau en haut, chaudron au centre, processeur | `DistillationcolumnRecipe` |
| Vapocraqueur | acier, tuyau, briques, haut fourneau au centre, processeur | `SteamcrackerRecipe` |
| Réacteur de polymérisation | acier, verre, tuyaux, piston au centre, processeur | `PolymerizationreactorRecipe` |

## Polonium (ajoutés le 2026-12-13, ticket UM-7)
| Résultat | Recette | Élément |
|---|---|---|
| Lingot de bismuth | four : bismuth brut (0,7 XP) | `BismuthingotSmelting` |
| Cible de bismuth ×2 | acier aux 4 coins et au centre, bismuth sur les 4 bords | `BismuthtargetRecipe` |
| Bloc de polonium | 9 lingots de polonium ; ↔ 9 lingots (sans forme) | `PoloniumingottoblockRecipe`, `PoloniumblocktoingotRecipe` |
| Armure polonium | formes vanilla avec lingots de polonium | `PoloniumArmor*Recipe` |
| Outils polonium | formes vanilla, lingots de polonium + bâtons | `Polonium<Outil>Recipe` |
| Canal d'irradiation | béton renforcé aux coins, plomb sur les bords, zicronium au centre | `IrradiationchannelRecipe` |
| Dissolveur de cibles | acier aux coins, verre, chaudron au centre, processeur en bas | `PoloniumdissolverRecipe` |
| Cellule de dépôt | acier aux coins, cuivre haut/bas, verre gauche/droite, processeur au centre | `DepositioncellRecipe` |
| Four de sublimation | acier aux coins, plomb, haut fourneau au centre, processeur en bas | `SublimationfurnaceRecipe` |

## Invocation des boss (2026-12-22)
| Résultat | Grille | Élément |
|---|---|---|
| Sceau de fusion (Vaelkor) | acier / barre usagée / acier — appauvri / enrichi / appauvri — acier / barre usagée / acier | `MeltdownSigilRecipe` |
| Auréole de Trinity (Uriel) | trinitite / or / trinitite — or / cœur de plutonium / or — trinitite / or / trinitite | `HaloOfTrinityRecipe` |
| Assemblage critique (Rufus) | acier / bloc de plomb / acier — appauvri / cœur de plutonium / appauvri — acier / bloc de plomb / acier | `CriticalAssemblyRecipe` |
| Balise de fusion (boss Thorium) | lingot de thorium / bloc de redstone / lingot — diamant / bloc de thorium / diamant — lingot / pierre lumineuse / lingot | `FusionBeaconRecipe` |

## Alambic (brewing, 200 ticks)
| Résultat | Fiole / base | Ingrédient |
|---|---|---|
| Fluor | fiole vide | fluorure |
| Hexafluorure d'uranium | yellowcake | fluor |
| Concentré radiférent liquéfié | fiole d'eau | concentré radiférent |

## Façonneuse et composants (2026-12-22)
> **Recettes d'établi supprimées par l'équipe** (constaté le 2026-12-23) : concasseur, centrifugeuse, réacteur, séparateur, unité de traitement, cristalliseur, unité d'encapsulation, analyseur XRF, canal d'irradiation, dissolveur de cibles, cellule de dépôt, four de sublimation, extracteur à eau chaude, colonne de distillation, vapocraqueur, réacteur de polymérisation. Ces 16 machines se fabriquent **seulement à la Façonneuse** ; leurs lignes dans les autres tableaux de cette note ne sont plus valables.

| Objet | Où | Recette |
|---|---|---|
| Façonneuse (`ShaperRecipe`) | établi | plaque d'acier, engrenage, plaque / moteur, établi, moteur / plaque, boîtier, plaque |
| Composants (`comp_*`, 12 recettes) | établi | visibles dans l'arbre : clic sur l'ingrédient |
| Machines, câbles, tuyaux, panneau, éolienne, batterie | **Façonneuse** | motifs dans `ShaperLogic.buildRecipes` |
| Réacteur | Façonneuse | la table de plomb a été supprimée par l'équipe le 2026-12-22 |

## Machines
| Résultat | Recette |
|---|---|
| Four de calcination | 4 béton armé (coins) + 4 acier (côtés) + 1 haut fourneau (centre) |
| Bassin de refroidissement | 7 béton armé + 1 acier (haut centre) + 1 seau d'eau (centre) |
| Usine de retraitement | 4 acier (coins) + 2 béton armé (haut et bas du centre) + 2 zicronium (côtés) + 1 centrifugeuse (centre) |
| Pompe à eau | 8 acier autour de 1 tuyau de refroidissement |
| Tuyau de refroidissement ×6 | 6 acier (rangées du haut et du bas, milieu vide) |
| ~~Table de craft en plomb~~ (supprimée le 2026-12-22) | forge : modèle = lingot de plomb, base = table de craft, ajout = lingot de plomb |

## Outils et armures
- **(Corrigé le 2026-12-09, voir plus haut)** Recettes cassées : les recettes de la pioche et du casque en uranium utilisaient l'ingrédient `radiocraft:deleted_mod_element`, un élément supprimé du mod. Elles ne peuvent pas être craftées tant qu'on ne les corrige pas (vérifié sur ces deux recettes ; les autres outils et armures en uranium suivent probablement le même schéma).
- Armure isolée : forge sans modèle, base = pièce d'armure en uranium, ajout = uranium isolé (vérifié sur le casque).

## Façonneuse (Shaper) (livrée le 2026-12-18)
La Façonneuse (`Shaper`, GUI 5×5, FE) fabrique désormais toutes les machines et utilitaires avec 41 recettes à motif exact 5×5 (cases vides imposées), 20 à 128 FE/tick, 1 à 5 s (400 à 12 800 FE par cycle). Table complète des motifs dans [[Recettes des machines]] § Façonneuse. Les recettes de table `Craft*` existantes n'ont pas été supprimées (aucun outil de suppression côté Claude) et restent actives tant que Paul ne les retire pas dans MCreator.

## Recettes introuvables (à confirmer)
Aucune recette dans `data/radiocraft/recipe` ni dans les éléments pour : **acier (Steel)**, marteau en acier, concasseur, centrifugeuse, séparateur, CIPU, cristalliseur, réacteur (peut-être géré par la procédure `Reactorcraftingrecipe`), panneau solaire, éolienne, grosse batterie, câbles, seau d'acide sulfurique. L'acier est ingrédient de nombreuses recettes : si aucune recette ne le produit, la progression est bloquée en survie. À vérifier avec Paul (autre source, créatif, loot, ou recettes à écrire).
