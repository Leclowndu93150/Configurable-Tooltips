package com.leclowndu93150.hideattributetooltip;

import com.leclowndu93150.hideattributetooltip.filter.TooltipPart;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

import java.util.Map;

public final class VanillaTooltipParts {
    private static final Map<TooltipPart, ItemStack.TooltipPart> VANILLA_PARTS = Map.of(
        TooltipPart.ENCHANTMENTS, ItemStack.TooltipPart.ENCHANTMENTS,
        TooltipPart.MODIFIERS, ItemStack.TooltipPart.MODIFIERS,
        TooltipPart.UNBREAKABLE, ItemStack.TooltipPart.UNBREAKABLE,
        TooltipPart.CAN_DESTROY, ItemStack.TooltipPart.CAN_DESTROY,
        TooltipPart.CAN_PLACE, ItemStack.TooltipPart.CAN_PLACE,
        TooltipPart.ADDITIONAL, ItemStack.TooltipPart.ADDITIONAL,
        TooltipPart.DYE, ItemStack.TooltipPart.DYE,
        TooltipPart.UPGRADES, ItemStack.TooltipPart.UPGRADES
    );

    private VanillaTooltipParts() {
    }

    public static int hideFlags(ItemStack stack, Player viewer) {
        return VANILLA_PARTS.entrySet().stream()
            .filter(entry -> TooltipFilter.hides(stack, viewer, entry.getKey()))
            .mapToInt(entry -> entry.getValue().getMask())
            .reduce(0, (flags, mask) -> flags | mask);
    }
}
