package com.leclowndu93150.hideattributetooltip.mixin;

import com.leclowndu93150.hideattributetooltip.TooltipFilter;
import com.leclowndu93150.hideattributetooltip.VanillaTooltipParts;
import com.leclowndu93150.hideattributetooltip.filter.TooltipPart;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;
import java.util.function.Consumer;

@Mixin(value = ItemStack.class, priority = 2000)
public abstract class ItemStackMixin {
    @WrapWithCondition(
        method = "getTooltipLines",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/item/Item;appendHoverText(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/Item$TooltipContext;Ljava/util/List;Lnet/minecraft/world/item/TooltipFlag;)V"
        )
    )
    private boolean showAdditionalLines(
        Item item, ItemStack stack, Item.TooltipContext context, List<Component> lines, TooltipFlag tooltipFlag,
        @Local(argsOnly = true) Player player
    ) {
        return !TooltipFilter.hides(stack, player, TooltipPart.ADDITIONAL);
    }

    @WrapWithCondition(
        method = "getTooltipLines",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/item/ItemStack;addToTooltip(Lnet/minecraft/core/component/DataComponentType;Lnet/minecraft/world/item/Item$TooltipContext;Ljava/util/function/Consumer;Lnet/minecraft/world/item/TooltipFlag;)V"
        )
    )
    private boolean showComponentLines(
        ItemStack stack, DataComponentType<?> component, Item.TooltipContext context, Consumer<Component> lines, TooltipFlag tooltipFlag,
        @Local(argsOnly = true) Player player
    ) {
        return VanillaTooltipParts.shows(stack, player, component);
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
