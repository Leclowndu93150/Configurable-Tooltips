package com.leclowndu93150.hideattributetooltip.mixin;

import com.leclowndu93150.hideattributetooltip.Config;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(ItemStack.class)
public class ItemStackMixin {

    @Redirect(method = "getTooltipLines", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;shouldShowInTooltip(ILnet/minecraft/world/item/ItemStack$TooltipPart;)Z"))
    private boolean hideTooltipParts(int hideFlags, ItemStack.TooltipPart tooltipPart) {
        // Only apply tooltip parts mode if enabled
        if (!Config.useTooltipPartsMode) {
            return (hideFlags & tooltipPart.getMask()) == 0;
        }

        // Check each tooltip part based on config
        switch (tooltipPart) {
            case ENCHANTMENTS:
                if (Config.hideEnchantments) return false;
                break;
            case MODIFIERS:
                if (Config.hideModifiers) return false;
                break;
            case UNBREAKABLE:
                if (Config.hideUnbreakable) return false;
                break;
            case CAN_DESTROY:
                if (Config.hideCanDestroy) return false;
                break;
            case CAN_PLACE:
                if (Config.hideCanPlace) return false;
                break;
            case ADDITIONAL:
                if (Config.hideAdditional) return false;
                break;
            case DYE:
                if (Config.hideDye) return false;
                break;
            case UPGRADES:
                if (Config.hideUpgrades) return false;
                break;
        }

        return (hideFlags & tooltipPart.getMask()) == 0;
    }
}