# 1.1.0

- Added Fabric 1.20.1, and NeoForge and Fabric for 1.21.1 and 26.1.x. Fabric needs Fabric API and Forge Config API Port.
- Configs from older versions keep working. The file is still `config/configurable-tooltips.toml` and new options are added to it with values that change nothing.
- Added regex filters: `regex:pattern` hides every matching line, `regex:pattern:N` hides only the Nth match.
- Added `itemFilters` to filter lines on specific items, tags or mods, and `excludedItems` to leave items alone.
- Added `revealKey` to show the full tooltip while holding Shift, Control or Alt.
- Added `ignoreCase`, `collapseBlankLines`, `hideDurability` and `hideAdvancedInfo`.
- Tooltip parts mode now works in every language and also hides section headers, enchantments without a level, and block lists. Set `matchPartsByText` to false to stop matching English words.
- Fixed `hideAdditional` doing nothing since 1.0.1. If your config has it set to true, those lines are now hidden.
- Lines added late by other mods, like Food Benefits, are now filtered too.
- `hideModifiers` now works with Apotheosis and other mods that rewrite the attribute lines.
- `useTooltipPartsMode` and `useTextFilteringMode` are now on in new configs, so options work as soon as they are set. Existing configs keep their value, and the comments now say which mode each option needs.
- Hidden lines can be found again in the creative search.
- Added a config screen on 1.21.1 and newer.
