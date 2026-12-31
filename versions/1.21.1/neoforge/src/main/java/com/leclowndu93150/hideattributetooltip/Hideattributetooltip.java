package com.leclowndu93150.hideattributetooltip;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

@Mod(value = Config.MOD_ID, dist = Dist.CLIENT)
public class Hideattributetooltip {
    public Hideattributetooltip(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(ModConfigEvent.Loading.class, event -> Config.apply());
        modEventBus.addListener(ModConfigEvent.Reloading.class, event -> Config.apply());
        modContainer.registerConfig(ModConfig.Type.CLIENT, Config.SPEC, Config.FILE_NAME);
        modContainer.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }
}
