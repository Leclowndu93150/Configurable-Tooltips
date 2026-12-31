package com.leclowndu93150.hideattributetooltip;

import com.leclowndu93150.hideattributetooltip.filter.TooltipPart;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

import java.util.Map;
import java.util.Set;

public final class VanillaTooltipParts {
    private static final Map<DataComponentType<?>, Set<TooltipPart>> PARTS_BY_COMPONENT = Map.of(
        DataComponents.ENCHANTMENTS, Set.of(TooltipPart.ENCHANTMENTS),
        DataComponents.STORED_ENCHANTMENTS, Set.of(TooltipPart.ENCHANTMENTS, TooltipPart.ADDITIONAL),
        DataComponents.JUKEBOX_PLAYABLE, Set.of(TooltipPart.ADDITIONAL),
        DataComponents.UNBREAKABLE, Set.of(TooltipPart.UNBREAKABLE),
        DataComponents.DYED_COLOR, Set.of(TooltipPart.DYE),
        DataComponents.TRIM, Set.of(TooltipPart.UPGRADES)
    );

    private VanillaTooltipParts() {
    }

    public static boolean shows(ItemStack stack, Player viewer, DataComponentType<?> component) {
        return PARTS_BY_COMPONENT.getOrDefault(component, Set.of()).stream()
            .noneMatch(part -> TooltipFilter.hides(stack, viewer, part));
    }
}
