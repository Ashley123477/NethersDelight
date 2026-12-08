# Changelog

Releases of the unofficial NeoForge 1.21.1 port of [Nether's Delight](https://www.curseforge.com/minecraft/mc-mods/nethers-delight), newest first. Each section matches the notes published with that file on CurseForge.

## 1.21.1-4.0
- First NeoForge 1.21.1 release, ported from the Forge 1.20.1 version with the same content.
- Updated recipes, loot tables, tags and loot modifiers to the 1.21.1 data formats.
- Fixed spiders not dropping extra string when killed with a machete.
- Fixed the hoglin loot modifier list pointing at a missing modifier.
- Fixed machetes not accepting sword enchantments such as Sharpness and Looting (they are now in `minecraft:swords`).
- Added Nether's Delight items to the shared `c:` tags (raw and cooked meat, soup, foods, food poisoning, melee weapons, furnaces) and to Farmer's Delight's meals, feasts, snacks and sweets tags, so other mods' recipes and features pick them up.
- Knives from any mod in `c:tools/knife` now count as hunting tools.
