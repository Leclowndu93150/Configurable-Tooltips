package com.leclowndu93150.hideattributetooltip;

import com.leclowndu93150.hideattributetooltip.filter.RevealKey;
import com.leclowndu93150.hideattributetooltip.filter.TooltipPart;
import com.leclowndu93150.hideattributetooltip.filter.TooltipSettings;
import net.minecraftforge.common.ForgeConfigSpec;

import java.util.EnumMap;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class Config {
    public static final String MOD_ID = "hideattributetooltip";
    public static final String FILE_NAME = "configurable-tooltips.toml";

    private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();

    private static final ForgeConfigSpec.BooleanValue USE_TOOLTIP_PARTS_MODE = BUILDER
        .comment("Whether to use tooltip parts mode (hide specific tooltip categories). Every hide... option below needs this to be true")
        .define("useTooltipPartsMode", true);

    private static final ForgeConfigSpec.BooleanValue USE_TEXT_FILTERING_MODE = BUILDER
        .comment("Whether to use text filtering mode (hide lines containing specific text). textFilters and itemFilters need this to be true")
        .define("useTextFilteringMode", true);

    private static final Map<TooltipPart, ForgeConfigSpec.BooleanValue> HIDDEN_PARTS = defineHiddenParts();

    private static final ForgeConfigSpec.BooleanValue MATCH_PARTS_BY_TEXT = BUILDER
        .comment(
            "Whether tooltip parts mode also hides lines containing the matching English words, like versions before 1.1.0 did (only used if useTooltipPartsMode is true)",
            "Turn this off if it hides unrelated lines, such as any line containing 'Armor' or 'Upgrade'"
        )
        .define("matchPartsByText", true);

    private static final ForgeConfigSpec.ConfigValue<List<? extends String>> TEXT_FILTERS = defineStrings(
        "textFilters",
        "List of text strings to filter from tooltips (only used if useTextFilteringMode is true)",
        "Format: 'text' or 'regex:pattern' or 'regex:pattern:N' where N is the match number (1-based) to remove",
        "If no number is specified, all matches are removed"
    );

    private static final ForgeConfigSpec.BooleanValue IGNORE_CASE = BUILDER
        .comment("Whether textFilters and itemFilters ignore upper and lower case")
        .define("ignoreCase", false);

    private static final ForgeConfigSpec.ConfigValue<List<? extends String>> ITEM_FILTERS = defineStrings(
        "itemFilters",
        "Text filters that only apply to some items (only used if useTextFilteringMode is true)",
        "Format: 'item -> filter' where filter is written like in textFilters",
        "Items: 'minecraft:diamond_sword', '*:*_sword' (wildcard), '#minecraft:swords' (tag) or '@create' (every item of a mod)"
    );

    private static final ForgeConfigSpec.ConfigValue<List<? extends String>> EXCLUDED_ITEMS = defineStrings(
        "excludedItems",
        "Items whose tooltips are never changed, written like the items in itemFilters"
    );

    private static final ForgeConfigSpec.BooleanValue COLLAPSE_BLANK_LINES = BUILDER
        .comment("Whether to remove repeated blank lines and blank lines at the end of tooltips")
        .define("collapseBlankLines", false);

    private static final ForgeConfigSpec.EnumValue<RevealKey> REVEAL_KEY = BUILDER
        .comment("Key that shows the full tooltip while it is held")
        .defineEnum("revealKey", RevealKey.NONE);

    public static final ForgeConfigSpec SPEC = BUILDER.build();

    private Config() {
    }

    public static void apply() {
        Set<TooltipPart> hiddenParts = EnumSet.noneOf(TooltipPart.class);
        HIDDEN_PARTS.forEach((part, hidden) -> {
            if (hidden.get()) {
                hiddenParts.add(part);
            }
        });
        TooltipFilter.load(new TooltipSettings(
            USE_TOOLTIP_PARTS_MODE.get(),
            USE_TEXT_FILTERING_MODE.get(),
            hiddenParts,
            MATCH_PARTS_BY_TEXT.get(),
            List.copyOf(TEXT_FILTERS.get()),
            IGNORE_CASE.get(),
            List.copyOf(ITEM_FILTERS.get()),
            List.copyOf(EXCLUDED_ITEMS.get()),
            COLLAPSE_BLANK_LINES.get(),
            REVEAL_KEY.get()
        ));
    }

    private static Map<TooltipPart, ForgeConfigSpec.BooleanValue> defineHiddenParts() {
        Map<TooltipPart, ForgeConfigSpec.BooleanValue> hiddenParts = new EnumMap<>(TooltipPart.class);
        for (TooltipPart part : TooltipPart.values()) {
            hiddenParts.put(part, BUILDER.comment(part.comment()).define(part.configKey(), false));
        }
        return hiddenParts;
    }

    private static ForgeConfigSpec.ConfigValue<List<? extends String>> defineStrings(String key, String... comment) {
        return BUILDER.comment(comment).defineListAllowEmpty(List.of(key), List::of, String.class::isInstance);
    }
}
