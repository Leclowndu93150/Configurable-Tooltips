package com.leclowndu93150.hideattributetooltip.mixin;

import com.leclowndu93150.hideattributetooltip.TooltipFilter;
import com.leclowndu93150.hideattributetooltip.VanillaTooltipParts;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

@Mixin(value = ItemStack.class, priority = 2000)
public abstract class ItemStackMixin {
    @ModifyVariable(method = "getTooltipLines", at = @At("STORE"), ordinal = 0)
    private int hideVanillaParts(int hideFlags, Player player, TooltipFlag tooltipFlag) {
        return hideFlags | VanillaTooltipParts.hideFlags((ItemStack) (Object) this, player);
    }

    @Inject(method = "getTooltipLines", at = @At("RETURN"), cancellable = true)
    private void filterTooltipLines(Player player, TooltipFlag tooltipFlag, CallbackInfoReturnable<List<Component>> cir) {
        List<Component> lines = cir.getReturnValue();
        List<Component> visibleLines = TooltipFilter.filter((ItemStack) (Object) this, player, lines);
        if (visibleLines != lines) {
            cir.setReturnValue(visibleLines);
        }
    }
}
