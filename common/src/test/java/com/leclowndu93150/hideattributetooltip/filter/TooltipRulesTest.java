package com.leclowndu93150.hideattributetooltip.filter;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TooltipRulesTest {
    private static final ItemTarget SWORD = new ItemTarget("Diamond Sword", "minecraft:diamond_sword", Set.of("minecraft:swords"));
    private static final TooltipLine NAME = text("Diamond Sword");
    private static final TooltipLine BLANK = text("");

    @Test
    void plainFiltersHideEveryLineContainingTheText() {
        assertEquals(
            List.of("Diamond Sword", "1.6 Attack Speed"),
            visible(textMode("Attack Damage"), NAME, text("7 Attack Damage"), text("1.6 Attack Speed"))
        );
    }

    @Test
    void itemNameIsNeverHidden() {
        assertEquals(List.of("Diamond Sword"), visible(textMode("Diamond", "regex:Sword"), NAME, text("Diamond tier")));
    }

    @Test
    void emptyFilterStillHidesEverythingButTheName() {
        assertEquals(List.of("Diamond Sword"), visible(textMode(""), NAME, text("Sharpness V"), BLANK));
    }

    @Test
    void numberedRegexHidesOnlyThatMatch() {
        assertEquals(
            List.of("Diamond Sword", "Attack Damage"),
            visible(textMode("regex:Attack.*:2"), NAME, text("Attack Damage"), text("Attack Speed"))
        );
    }

    @Test
    void regexMayContainColons() {
        assertEquals(
            List.of("Diamond Sword", "7 Attack Damage"),
            visible(textMode("regex:Damage: \\d+/\\d+"), NAME, text("7 Attack Damage"), text("Damage: 3/100"))
        );
        assertEquals(
            List.of("Diamond Sword", "From: B"),
            visible(textMode("regex:(?:From|To): .*:1"), NAME, text("From: A"), text("From: B"))
        );
    }

    @Test
    void invalidRegexIsIgnored() {
        assertEquals(List.of("Diamond Sword", "B"), visible(textMode("regex:[", "A"), NAME, text("A"), text("B")));
    }

    @Test
    void disabledModesLeaveTooltipsUntouched() {
        TooltipSettings settings = new TooltipSettings(
            false, false, EnumSet.allOf(TooltipPart.class), true, List.of("A"), false, List.of(), List.of(), false, RevealKey.NONE
        );
        assertFalse(new TooltipRules(settings).isActive());
        assertEquals(List.of("Diamond Sword", "A"), visible(settings, NAME, text("A")));
    }

    @Test
    void englishPartMatchingFromOldVersionsStillWorks() {
        assertEquals(
            List.of("Diamond Sword", "Lore"),
            visible(
                partsMode(true, EnumSet.allOf(TooltipPart.class)),
                NAME, text("+2 Armor"), text("+1 Knockback Resistance"), text("Sharpness V"), text("Unbreakable"),
                text("Can break:"), text("Can be placed on:"), text("Dyed"), text("Upgrade:"), text("Lore")
            )
        );
    }

    @Test
    void modifierSectionIsHiddenInAnyLanguage() {
        assertEquals(
            List.of("Diamond Sword", "Lore"),
            visible(
                partsMode(false, EnumSet.of(TooltipPart.MODIFIERS)),
                NAME, text("Lore"), BLANK, keyed("En main principale :", "item.modifiers.mainhand"),
                keyed(" 7 Dégâts d'attaque", "attribute.modifier.equals.0"), keyed("+1 Chance", "neoforge.modifier.plus")
            )
        );
    }

    @Test
    void potionEffectAttributesAreNotItemModifiers() {
        assertEquals(
            List.of("Diamond Sword", "", "When Applied:", "+20% Speed"),
            visible(
                partsMode(false, EnumSet.of(TooltipPart.MODIFIERS)),
                NAME, BLANK, keyed("When Applied:", "potion.whenDrank"), keyed("+20% Speed", "attribute.modifier.plus.2"),
                BLANK, keyed("When in Main Hand:", "item.modifiers.mainhand"), keyed("+1 Luck", "attribute.modifier.plus.0")
            )
        );
    }

    @Test
    void modifiersRewrittenByOtherModsAreHidden() {
        assertEquals(
            List.of("Diamond Sword", "+5% Crit Chance when socketed", "Socketed"),
            visible(
                partsMode(false, EnumSet.of(TooltipPart.MODIFIERS)),
                NAME, namingAttribute("+5% Crit Chance when socketed", "gem.example"), BLANK,
                keyed("When Held:", "item.modifiers.both_hands"),
                namingAttribute(" 3.5 Entity Reach", "attribute.modifier.equals.0"),
                namingAttribute("+10% Crit Chance", "attributeslib.modifier.plus"), text("Socketed")
            )
        );
    }

    @Test
    void modesWithNothingToHideAreInactive() {
        assertFalse(new TooltipRules(partsMode(true, Set.of())).isActive());
        assertFalse(new TooltipRules(textMode()).isActive());
        assertFalse(new TooltipRules(textMode("regex:[")).isActive());
        assertTrue(new TooltipRules(partsMode(true, EnumSet.of(TooltipPart.DYE))).isActive());
        assertTrue(new TooltipRules(textMode("A")).isActive());
        assertTrue(new TooltipRules(itemFilter("* -> A")).isActive());
    }

    @Test
    void enchantmentsWithoutLevelsAreHidden() {
        assertEquals(
            List.of("Diamond Sword"),
            visible(partsMode(false, EnumSet.of(TooltipPart.ENCHANTMENTS)), NAME, keyed("Mending", "enchantment.minecraft.mending"))
        );
    }

    @Test
    void blockListsAndTrimsFollowTheirHeaders() {
        assertEquals(
            List.of("Diamond Sword", "Stone"),
            visible(
                partsMode(false, EnumSet.of(TooltipPart.CAN_DESTROY, TooltipPart.UPGRADES)),
                NAME, keyed("Stone", "block.minecraft.stone"), keyed("Upgrade:", "item.minecraft.smithing_template.upgrade"),
                keyed(" Coast Armor Trim", "trim_pattern.minecraft.coast"), keyed(" Gold Material", "trim_material.minecraft.gold"),
                BLANK, keyed("Can break:", "item.canBreak"), keyed("Dirt", "block.minecraft.dirt")
            )
        );
    }

    @Test
    void advancedInfoIsHidden() {
        assertEquals(
            List.of("Diamond Sword"),
            visible(
                partsMode(false, EnumSet.of(TooltipPart.DURABILITY, TooltipPart.ADVANCED_INFO)),
                NAME, keyed("Durability: 1 / 2", "item.durability"), text("minecraft:diamond_sword"), keyed("9 component(s)", "item.components")
            )
        );
    }

    @Test
    void itemFiltersOnlyApplyToSelectedItems() {
        for (String selector : List.of("minecraft:diamond_sword", "diamond_*", "*:*_sword", "*", "@minecraft", "#swords", "#minecraft:sw*")) {
            assertEquals(List.of("Diamond Sword"), visible(itemFilter(selector + " -> Attack"), NAME, text("Attack Damage")), selector);
        }
        for (String selector : List.of("minecraft:diamond", "@create", "#minecraft:axes", "diamond.sword")) {
            assertEquals(
                List.of("Diamond Sword", "Attack Damage"),
                visible(itemFilter(selector + " -> Attack"), NAME, text("Attack Damage")),
                selector
            );
        }
    }

    @Test
    void excludedItemsAreRecognised() {
        TooltipRules rules = new TooltipRules(new TooltipSettings(
            true, true, Set.of(), true, List.of(), false, List.of(), List.of("#minecraft:swords"), false, RevealKey.NONE
        ));
        assertTrue(rules.excludes(SWORD));
        assertFalse(rules.excludes(new ItemTarget("Stone", "minecraft:stone", Set.of())));
    }

    @Test
    void ignoreCaseAppliesToTextAndRegex() {
        TooltipSettings settings = new TooltipSettings(
            false, true, Set.of(), true, List.of("attack", "regex:^sharp"), true, List.of(), List.of(), false, RevealKey.NONE
        );
        assertEquals(List.of("Diamond Sword"), visible(settings, NAME, text("Attack Damage"), text("Sharpness V")));
    }

    @Test
    void blankLinesCollapseOnlyWhenEnabled() {
        TooltipSettings settings = new TooltipSettings(
            false, true, Set.of(), true, List.of("Attack"), false, List.of(), List.of(), true, RevealKey.NONE
        );
        TooltipLine[] lines = {NAME, BLANK, text("Attack Damage"), BLANK, text("Lore"), BLANK};
        assertEquals(List.of("Diamond Sword", "", "Lore"), visible(settings, lines));
        assertEquals(List.of("Diamond Sword", "", "", "Lore", ""), visible(textMode("Attack"), lines));
    }

    private static TooltipSettings textMode(String... filters) {
        return new TooltipSettings(false, true, Set.of(), true, List.of(filters), false, List.of(), List.of(), false, RevealKey.NONE);
    }

    private static TooltipSettings itemFilter(String filter) {
        return new TooltipSettings(false, true, Set.of(), true, List.of(), false, List.of(filter), List.of(), false, RevealKey.NONE);
    }

    private static TooltipSettings partsMode(boolean matchByText, Set<TooltipPart> parts) {
        return new TooltipSettings(true, false, parts, matchByText, List.of(), false, List.of(), List.of(), false, RevealKey.NONE);
    }

    private static TooltipLine text(String text) {
        return new TooltipLine(text, List.of(), false);
    }

    private static TooltipLine keyed(String text, String key) {
        return new TooltipLine(text, List.of(key), false);
    }

    private static TooltipLine namingAttribute(String text, String key) {
        return new TooltipLine(text, List.of(key), true);
    }

    private static List<String> visible(TooltipSettings settings, TooltipLine... lines) {
        BitSet hidden = new TooltipRules(settings).hiddenLines(Arrays.asList(lines), SWORD);
        List<String> visible = new ArrayList<>();
        for (int index = 0; index < lines.length; index++) {
            if (!hidden.get(index)) {
                visible.add(lines[index].text());
            }
        }
        return visible;
    }
}
