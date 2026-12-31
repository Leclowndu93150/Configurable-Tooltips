# Configurable Tooltips

Client mod that removes lines from item tooltips, vanilla or modded, using text matching or tooltip categories.

| Minecraft | Loaders          |
|-----------|------------------|
| 1.20.1    | Forge, Fabric    |
| 1.21.1    | NeoForge, Fabric |
| 26.1.x    | NeoForge, Fabric |

Fabric needs [Fabric API](https://modrinth.com/mod/fabric-api) and [Forge Config API Port](https://modrinth.com/mod/forge-config-api-port).

## Config

Everything is in `config/configurable-tooltips.toml`, on every loader. The file is reloaded while the game runs. On 1.21.1 and newer it can also be edited from the mod list, which needs Mod Menu on Fabric.

Configs from older versions of the mod work as they are.

`useTextFilteringMode` and `useTooltipPartsMode` turn each half of the mod on. Both are on in new configs. Configs created before 1.1.0 usually have them off, and then the options that depend on them do nothing.

On 1.20.1 the config library sometimes misses a save. If a change does not show up, save the file again or restart the game.

### Text filtering

With `useTextFilteringMode = true`, list what to hide in `textFilters`:

| Filter              | Hides                                   |
|---------------------|-----------------------------------------|
| `"Attack Damage"`   | Every line containing the text          |
| `"regex:Attack.*"`  | Every line matching the regex           |
| `"regex:Attack.*:2"`| Only the second line matching the regex |

The item name is never hidden. Invalid regexes are ignored. Set `ignoreCase = true` to ignore upper and lower case. A regex that itself ends with a colon and a number can be written with `[:]`, like `"regex:Level[:]5"`.

`itemFilters` limits a filter to some items:

```toml
itemFilters = [
    "minecraft:diamond_sword -> Sharpness",
    "*:*_sword -> regex:^When in .*",
    "#minecraft:swords -> Attack Speed",
    "@create -> regex:Hold \\[.*\\]"
]
```

### Tooltip parts

With `useTooltipPartsMode = true`, pick what to hide. These work in every language.

| Option             | Hides                                                  |
|--------------------|--------------------------------------------------------|
| `hideEnchantments` | Enchantments, including those on enchanted books       |
| `hideModifiers`    | Attribute modifiers and their "When in Main Hand:" titles |
| `hideUnbreakable`  | Unbreakable                                            |
| `hideCanDestroy`   | "Can break:" and its blocks                            |
| `hideCanPlace`     | "Can be placed on:" and its blocks                     |
| `hideAdditional`   | Lines added by the item itself, like potion effects    |
| `hideDye`          | Dye color                                              |
| `hideUpgrades`     | Armor trims                                            |
| `hideDurability`   | Durability in advanced tooltips (F3+H)                 |
| `hideAdvancedInfo` | Item id and NBT/component count in advanced tooltips   |

`matchPartsByText` also hides lines containing the English words that versions before 1.1.0 looked for, such as "Armor" or "Upgrade". It is on by default so existing modpacks look the same. Turn it off if it hides too much.

### Other options

- `excludedItems`: items whose tooltips are never changed, written like the items in `itemFilters`.
- `collapseBlankLines`: removes repeated blank lines and blank lines at the end.
- `revealKey`: `SHIFT`, `CONTROL` or `ALT` shows the full tooltip while held.

## Building

Built with the Prism Gradle plugin. Gradle has to run on JDK 25.

```
gradlew build
gradlew :1.21.1:neoforge:runClient
```
