package com.leclowndu93150.hideattributetooltip;

import com.leclowndu93150.hideattributetooltip.filter.TooltipPart;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.TooltipDisplay;

import java.util.List;
import java.util.Map;

public final class VanillaTooltipParts {
    private static final Map<TooltipPart, List<DataComponentType<?>>> COMPONENTS_BY_PART = Map.of(
        TooltipPart.ENCHANTMENTS, List.of(DataComponents.ENCHANTMENTS, DataComponents.STORED_ENCHANTMENTS),
        TooltipPart.MODIFIERS, List.of(DataComponents.ATTRIBUTE_MODIFIERS),
        TooltipPart.UNBREAKABLE, List.of(DataComponents.UNBREAKABLE),
        TooltipPart.CAN_DESTROY, List.of(DataComponents.CAN_BREAK),
        TooltipPart.CAN_PLACE, List.of(DataComponents.CAN_PLACE_ON),
        TooltipPart.DYE, List.of(DataComponents.DYED_COLOR),
        TooltipPart.UPGRADES, List.of(DataComponents.TRIM),
        TooltipPart.ADDITIONAL, List.of(
            DataComponents.BANNER_PATTERNS,
            DataComponents.BEES,
            DataComponents.BLOCK_ENTITY_DATA,
            DataComponents.BLOCK_STATE,
            DataComponents.CHARGED_PROJECTILES,
            DataComponents.CONTAINER,
            DataComponents.CONTAINER_LOOT,
            DataComponents.FIREWORK_EXPLOSION,
            DataComponents.FIREWORKS,
            DataComponents.INSTRUMENT,
            DataComponents.JUKEBOX_PLAYABLE,
            DataComponents.MAP_ID,
            DataComponents.OMINOUS_BOTTLE_AMPLIFIER,
            DataComponents.POT_DECORATIONS,
            DataComponents.POTION_CONTENTS,
            DataComponents.STORED_ENCHANTMENTS,
            DataComponents.SUSPICIOUS_STEW_EFFECTS,
            DataComponents.TROPICAL_FISH_PATTERN,
            DataComponents.WRITTEN_BOOK_CONTENT
        )
    );

    private VanillaTooltipParts() {
    }

    public static TooltipDisplay hideParts(ItemStack stack, Player viewer, TooltipDisplay display) {
        TooltipDisplay filteredDisplay = display;
        for (Map.Entry<TooltipPart, List<DataComponentType<?>>> entry : COMPONENTS_BY_PART.entrySet()) {
            if (TooltipFilter.hides(stack, viewer, entry.getKey())) {
                for (DataComponentType<?> component : entry.getValue()) {
                    filteredDisplay = filteredDisplay.withHidden(component, true);
                }
            }
        }
        return filteredDisplay;
    }
}
