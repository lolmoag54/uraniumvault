---
tags: [projet, mod-uranium, design]
---

# Chaîne uranium

Retour : [[Mod Uranium]] · Détail des nœuds : [[Arbre technologique]]

## Chaîne implémentée (d'après l'arbre technologique)
1. **Minerai** : uranium brut (`rawuranium`, version deepslate aussi)
2. **Concasseur** : minerai brut → uranium concassé (1 s par item, consomme de l'énergie)
3. **Acide sulfurique** (seau) + uranium concassé → **yellowcake**
4. **Fluorite** (minerai, version deepslate) → fluorure ; alambic : fluorure + fiole vide → **fluor**
5. Yellowcake + fluor (alambic) → **hexafluorure d'uranium**
6. **Centrifugeuse** : hexafluorure → uranium enrichi (U-235, 20 % de chance par cycle de 2 s) + uranium appauvri (U-238, 1 par cycle ; 20 % des cycles donnent aussi 1 enrichi)
7. 7 lingots de plomb + marteau en acier + 1 uranium enrichi → **3 pastilles d'uranium** (craft)
8. 3 pastilles + 2 zicronium → **barre de combustible** (craft). Zicronium = zicron cuit au four
9. **Réacteur à fission** (barres + béton armé) → **barre usagée**

## Après le réacteur (système Plutonium)
- Barre usagée → **bassin de refroidissement** (eau) → barre usagée refroidie
- **Usine de retraitement** (procédé PUREX) : barre refroidie + acide nitrique + solvant TBP → nitrate de plutonium ×1 + uranium appauvri ×2 + déchets de fission ×1 (5 s, 128 FE par tick). Voir [[Recettes des machines]]
- **Purificateur de plutonium** (2026-12-23) : nitrate de plutonium → composé de plutonium purifié + déchets de fission
- **Four de calcination** : composé purifié + acide oxalique → dioxyde de plutonium (PuO2) (avant le 2026-12-23 : nitrate directement)
- Uranium appauvri cuit au four → **dioxyde d'uranium** (UO2)
- **Fabricateur MOX** : PuO2 + UO2 → 2 pastilles MOX ; 3 pastilles MOX + 2 zicronium → **barre MOX** (craft ; +50 % de puissance, plus chaud), qui retourne au réacteur
- **Composant de plutonium endgame** (craft) : 2 PuO2 (côtés) + 1 lingot de polonium (centre) + 4 lingots de thorium (coins) + 2 plaques d'acier (haut et bas)
- **Fonderie de plutonium** : composant + poudre de blaze → **lingot de plutonium 239** (fictif) ; 9 lingots ↔ 1 bloc de plutonium
- Dioxyde de plutonium (centre) + 4 acier + 4 lingots de plomb → **cœur de plutonium** (craft)
- Toutes les recettes de craft : [[Recettes de craft]]. Particularité : 9 uranium appauvri se craftent en 1 uranium enrichi

## Utilités de l'uranium appauvri / enrichi
- Outils en uranium (pioche, hache, épée, pelle, houe) et armure en uranium : déblocage via l'uranium appauvri
- Armure « isolée » (insulated) : via l'uranium isolé, dérivé de l'uranium enrichi
- Équilibrage 2026-12-22 : uranium = palier intermédiaire (armure 20 déf. 3/8/6/3, 35 durabilité, robustesse 2,5 ; outils eff. 9, 2000 durabilité, enchant 15, dégâts 8/6/10/6,5/1) ; l'armure isolée a les mêmes stats ; le polonium (palier 5) est au-dessus (24 déf. 4/9/7/4, 45 durabilité, robustesse 4,0 ; outils eff. 12, 3000 durabilité, enchant 18, dégâts 11/8/12/8/1,5).
- Utilités voulues à l'origine : barres de combustible, munitions perforantes ou blindage lourd (appauvri)

## Branche Radium (capsules)
1. Pitchblende (`Penchblende`) → concasseur → poudre → séparateur → concentré de pitchblende → CIPU → concentré radiférent
2. Concentré liquéfié (alambic) + base de cristalliseur → **cristalliseur** → cristal radiférent
3. **Encapsulating unit** : capsule vide + cristal radiférent → capsule radiférente (`Rdiderouscapsule`)
4. **Analyseur XRF** : capsule radiférente → capsule validée (60 %) ou capsule invalide (40 %)
5. Utilité des capsules validées : pas encore définie dans le workspace

## Matériaux annexes
- Plomb : minerai → lingot → pépite / bloc ; table de craft en plomb ; béton armé (blindage du réacteur)
- Acier ; zicron (minerai) → zicronium (gaine des barres)
- Fluide d'eau en fiole, fioles stérilisées (branche Radium)

Voir aussi [[Réacteur]], [[Machines]], [[Inventaire des éléments]].
