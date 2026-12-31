package com.leclowndu93150.hideattributetooltip.filter;

public enum TooltipPart {
    ENCHANTMENTS("hideEnchantments", "Whether to hide enchantment tooltips"),
    MODIFIERS("hideModifiers", "Whether to hide attribute modifier tooltips (Attack Damage, Attack Speed, etc.)"),
    UNBREAKABLE("hideUnbreakable", "Whether to hide unbreakable tooltips"),
    CAN_DESTROY("hideCanDestroy", "Whether to hide 'Can Destroy' tooltips"),
    CAN_PLACE("hideCanPlace", "Whether to hide 'Can Place On' tooltips"),
    ADDITIONAL("hideAdditional", "Whether to hide additional item tooltips"),
    DYE("hideDye", "Whether to hide dye color tooltips"),
    UPGRADES("hideUpgrades", "Whether to hide upgrade tooltips (armor trims, etc.)"),
    DURABILITY("hideDurability", "Whether to hide the durability line shown by advanced tooltips (F3+H)"),
    ADVANCED_INFO("hideAdvancedInfo", "Whether to hide the item id and the NBT/component count shown by advanced tooltips (F3+H)");

    private final String configKey;
    private final String comment;

    TooltipPart(String configKey, String comment) {
        this.configKey = configKey;
        this.comment = comment + " (only used if useTooltipPartsMode is true)";
    }

    public String configKey() {
        return configKey;
    }

    public String comment() {
        return comment;
    }
}
