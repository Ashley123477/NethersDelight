# Nether's Delight

<img src="https://i.imgur.com/Tn69SDR.png" width="50%">

### **[Farmer's Delight](https://github.com/vectorwing/FarmersDelight)** addon that brings culinary content to the Nether.

Unofficial NeoForge 1.21.1 port of [Nether's Delight](https://www.curseforge.com/minecraft/mc-mods/nethers-delight) by Umpaz and SoyTutta. The original Forge source is at [Chefs-Delight/NethersDelight_Forge](https://github.com/Chefs-Delight/NethersDelight_Forge).

This port is not made or endorsed by the original authors. Please report problems with it on [this repository's issue tracker](https://github.com/Ashley123477/NethersDelight/issues), not to the original mod.

Requires Java 21, NeoForge 21.1.257 or newer, and Farmer's Delight 1.3.4.

## Building

Build with `./gradlew build`. The jar is written to `build/libs`.
Run `./gradlew runData` before rebuilding after changes to the data generators.

## Changes from the Forge version

All content, recipes and gameplay are kept. Differences:

- Data uses the 1.21.1 formats (`recipe/`, `loot_table/`, `tags/item/` and NeoForge loot modifiers).
- Nether meats are in the `minecraft:meat` item tag, which replaces the old meat food flag.
- Killing spiders with a machete now drops extra string, as intended. The condition for it failed to load in the Forge version.

See `CHANGELOG.md` for release notes.

## License

MIT, see `LICENSE`. Original work by Umpaz and SoyTutta.
