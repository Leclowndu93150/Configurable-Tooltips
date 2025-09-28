package com.leclowndu93150.hideattributetooltip;

import net.minecraft.network.chat.Component;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.Iterator;
import java.util.List;

@Mod.EventBusSubscriber(modid = Hideattributetooltip.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
public class TooltipHandler {

    @SubscribeEvent
    public static void onItemTooltip(ItemTooltipEvent event) {
        if (!Config.useTextFilteringMode) {
            return;
        }

        List<Component> tooltip = event.getToolTip();
        Iterator<Component> iterator = tooltip.iterator();

        while (iterator.hasNext()) {
            Component line = iterator.next();
            String lineText = line.getString();

            for (String filter : Config.textFilters) {
                if (lineText.contains(filter)) {
                    iterator.remove();
                    break;
                }
            }
        }
    }
}