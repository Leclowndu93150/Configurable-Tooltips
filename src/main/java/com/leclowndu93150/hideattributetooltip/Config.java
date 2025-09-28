package com.leclowndu93150.hideattributetooltip;

import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.config.ModConfigEvent;

import java.util.List;

@Mod.EventBusSubscriber(modid = Hideattributetooltip.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class Config {
    private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();

    // Mode selection
    private static final ForgeConfigSpec.BooleanValue USE_TOOLTIP_PARTS_MODE = BUILDER
        .comment("Whether to use tooltip parts mode (hide specific tooltip categories)")
        .define("useTooltipPartsMode", false);

    private static final ForgeConfigSpec.BooleanValue USE_TEXT_FILTERING_MODE = BUILDER
        .comment("Whether to use text filtering mode (hide lines containing specific text)")
        .define("useTextFilteringMode", false);

    // Tooltip Part hiding options (only used if useTooltipPartsMode is true)
    private static final ForgeConfigSpec.BooleanValue HIDE_ENCHANTMENTS = BUILDER
        .comment("Whether to hide enchantment tooltips")
        .define("hideEnchantments", false);

    private static final ForgeConfigSpec.BooleanValue HIDE_MODIFIERS = BUILDER
        .comment("Whether to hide attribute modifier tooltips (Attack Damage, Attack Speed, etc.)")
        .define("hideModifiers", false);

    private static final ForgeConfigSpec.BooleanValue HIDE_UNBREAKABLE = BUILDER
        .comment("Whether to hide unbreakable tooltips")
        .define("hideUnbreakable", false);

    private static final ForgeConfigSpec.BooleanValue HIDE_CAN_DESTROY = BUILDER
        .comment("Whether to hide 'Can Destroy' tooltips")
        .define("hideCanDestroy", false);

    private static final ForgeConfigSpec.BooleanValue HIDE_CAN_PLACE = BUILDER
        .comment("Whether to hide 'Can Place On' tooltips")
        .define("hideCanPlace", false);

    private static final ForgeConfigSpec.BooleanValue HIDE_ADDITIONAL = BUILDER
        .comment("Whether to hide additional item tooltips")
        .define("hideAdditional", false);

    private static final ForgeConfigSpec.BooleanValue HIDE_DYE = BUILDER
        .comment("Whether to hide dye color tooltips")
        .define("hideDye", false);

    private static final ForgeConfigSpec.BooleanValue HIDE_UPGRADES = BUILDER
        .comment("Whether to hide upgrade tooltips (armor trims, etc.)")
        .define("hideUpgrades", false);

    // Text-based filtering (only used if useTextFilteringMode is true)
    private static final ForgeConfigSpec.ConfigValue<List<? extends String>> TEXT_FILTERS = BUILDER
        .comment("List of text strings to filter from tooltips. Any line containing these strings will be hidden.")
        .defineList("textFilters", List.of(), obj -> obj instanceof String);

    static final ForgeConfigSpec SPEC = BUILDER.build();

    // Mode selection
    public static boolean useTooltipPartsMode;
    public static boolean useTextFilteringMode;

    // Tooltip Part hiding
    public static boolean hideEnchantments;
    public static boolean hideModifiers;
    public static boolean hideUnbreakable;
    public static boolean hideCanDestroy;
    public static boolean hideCanPlace;
    public static boolean hideAdditional;
    public static boolean hideDye;
    public static boolean hideUpgrades;

    // Text filtering
    public static List<? extends String> textFilters;

    @SubscribeEvent
    static void onLoad(final ModConfigEvent event) {
        useTooltipPartsMode = USE_TOOLTIP_PARTS_MODE.get();
        useTextFilteringMode = USE_TEXT_FILTERING_MODE.get();

        hideEnchantments = HIDE_ENCHANTMENTS.get();
        hideModifiers = HIDE_MODIFIERS.get();
        hideUnbreakable = HIDE_UNBREAKABLE.get();
        hideCanDestroy = HIDE_CAN_DESTROY.get();
        hideCanPlace = HIDE_CAN_PLACE.get();
        hideAdditional = HIDE_ADDITIONAL.get();
        hideDye = HIDE_DYE.get();
        hideUpgrades = HIDE_UPGRADES.get();
        
        textFilters = TEXT_FILTERS.get();
    }
}
