package com.leclowndu93150.hideattributetooltip.mixin;

import com.leclowndu93150.hideattributetooltip.TooltipFilter;
import com.leclowndu93150.hideattributetooltip.VanillaTooltipParts;
import com.leclowndu93150.hideattributetooltip.filter.TooltipPart;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;
import java.util.function.Consumer;

@Mixin(value = ItemStack.class, priority = 2000)
public abstract class ItemStackMixin {
    @ModifyVariable(method = "addDetailsToTooltip", at = @At("HEAD"), argsOnly = true)
    private TooltipDisplay hideVanillaParts(
        TooltipDisplay display, Item.TooltipContext context, TooltipDisplay originalDisplay, Player player, TooltipFlag tooltipFlag,
        Consumer<Component> lines
    ) {
        return VanillaTooltipParts.hideParts((ItemStack) (Object) this, player, display);
    }

    @WrapWithCondition(
        method = "addDetailsToTooltip",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/item/Item;appendHoverText(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/Item$TooltipContext;Lnet/minecraft/world/item/component/TooltipDisplay;Ljava/util/function/Consumer;Lnet/minecraft/world/item/TooltipFlag;)V"
        )
    )
    private boolean showAdditionalLines(
        Item item, ItemStack stack, Item.TooltipContext context, TooltipDisplay display, Consumer<Component> lines, TooltipFlag tooltipFlag,
        @Local(argsOnly = true) Player player
    ) {
        return !TooltipFilter.hides(stack, player, TooltipPart.ADDITIONAL);
    }

    @Inject(method = "getTooltipLines", at = @At("RETURN"), cancellable = true)
    private void filterTooltipLines(
        Item.TooltipContext context, Player player, TooltipFlag tooltipFlag, CallbackInfoReturnable<List<Component>> cir
    ) {
        List<Component> lines = cir.getReturnValue();
        List<Component> visibleLines = TooltipFilter.filter((ItemStack) (Object) this, player, lines);
        if (visibleLines != lines) {
            cir.setReturnValue(visibleLines);
        }
    }
}
