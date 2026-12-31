package com.leclowndu93150.hideattributetooltip.filter;

import java.util.BitSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.regex.Pattern;

final class PartMatcher {
    private static final Pattern ENDS_WITH_ROMAN_NUMERAL = Pattern.compile(".*\\s+[IVXLCDM]+$");

    private final Set<TooltipPart> hiddenParts;
    private final boolean matchByText;

    PartMatcher(Set<TooltipPart> hiddenParts, boolean matchByText) {
        this.hiddenParts = hiddenParts;
        this.matchByText = matchByText;
    }

    BitSet match(List<TooltipLine> lines, ItemTarget item) {
        BitSet matches = new BitSet(lines.size());
        Section section = Section.NONE;
        for (int index = 0; index < lines.size(); index++) {
            TooltipLine line = lines.get(index);
            Section startedSection = Section.startedBy(line);
            if (startedSection != Section.NONE || line.isBlank()) {
                section = startedSection;
            }
            if (isHidden(line, section, item)) {
                matches.set(index);
                if (startedSection != Section.NONE && index > 0 && lines.get(index - 1).isBlank()) {
                    matches.set(index - 1);
                }
            }
        }
        return matches;
    }

    private boolean isHidden(TooltipLine line, Section section, ItemTarget item) {
        return partOf(line, section, item).filter(hiddenParts::contains).isPresent()
            || matchByText && hiddenParts.stream().anyMatch(part -> matchesEnglishText(part, line.text()));
    }

    private static Optional<TooltipPart> partOf(TooltipLine line, Section section, ItemTarget item) {
        if (section.contains(line)) {
            return Optional.ofNullable(section.part);
        }
        if (line.hasKeyStartingWith("attribute.modifier.") || line.hasKeyStartingWith("neoforge.modifier.")) {
            return Optional.of(TooltipPart.MODIFIERS);
        }
        if (line.hasKeyStartingWith("enchantment.")) {
            return Optional.of(TooltipPart.ENCHANTMENTS);
        }
        if (line.hasKey("item.unbreakable")) {
            return Optional.of(TooltipPart.UNBREAKABLE);
        }
        if (line.hasKey("item.dyed") || line.hasKey("item.color")) {
            return Optional.of(TooltipPart.DYE);
        }
        if (line.hasKey("item.durability")) {
            return Optional.of(TooltipPart.DURABILITY);
        }
        if (line.hasKey("item.nbt_tags") || line.hasKey("item.components") || line.text().equals(item.id())) {
            return Optional.of(TooltipPart.ADVANCED_INFO);
        }
        return Optional.empty();
    }

    private static boolean matchesEnglishText(TooltipPart part, String text) {
        return switch (part) {
            case MODIFIERS -> text.contains("Attack Damage") || text.contains("Attack Speed")
                || text.contains("Armor") || text.contains("Knockback Resistance");
            case ENCHANTMENTS -> ENDS_WITH_ROMAN_NUMERAL.matcher(text).matches();
            case UNBREAKABLE -> text.contains("Unbreakable");
            case CAN_DESTROY -> text.contains("Can break");
            case CAN_PLACE -> text.contains("Can be placed on");
            case DYE -> text.contains("Dyed");
            case UPGRADES -> text.contains("Upgrade");
            case ADDITIONAL, DURABILITY, ADVANCED_INFO -> false;
        };
    }

    private enum Section {
        NONE(null, ""),
        MODIFIERS(TooltipPart.MODIFIERS, "item.modifiers.", "attribute.modifier.", "neoforge.modifier."),
        POTION_EFFECTS(null, "potion.whenDrank", "attribute.modifier.", "neoforge.modifier."),
        CAN_DESTROY(TooltipPart.CAN_DESTROY, "item.canBreak", "block.", "item.canUse."),
        CAN_PLACE(TooltipPart.CAN_PLACE, "item.canPlace", "block.", "item.canUse."),
        UPGRADES(TooltipPart.UPGRADES, "item.minecraft.smithing_template.upgrade", "trim_pattern.", "trim_material.");

        private final TooltipPart part;
        private final String headerKey;
        private final List<String> memberKeys;

        Section(TooltipPart part, String headerKey, String... memberKeys) {
            this.part = part;
            this.headerKey = headerKey;
            this.memberKeys = List.of(memberKeys);
        }

        private static Section startedBy(TooltipLine line) {
            for (Section section : values()) {
                if (section != NONE && line.hasKeyStartingWith(section.headerKey)) {
                    return section;
                }
            }
            return NONE;
        }

        private boolean contains(TooltipLine line) {
            return this != NONE
                && (line.hasKeyStartingWith(headerKey)
                || memberKeys.stream().anyMatch(line::hasKeyStartingWith)
                || this == MODIFIERS && line.namesAttribute());
        }
    }
}
