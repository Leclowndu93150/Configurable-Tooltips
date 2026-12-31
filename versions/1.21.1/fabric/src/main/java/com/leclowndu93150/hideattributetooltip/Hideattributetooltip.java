package com.leclowndu93150.hideattributetooltip;

import fuzs.forgeconfigapiport.fabric.api.neoforge.v4.NeoForgeConfigRegistry;
import fuzs.forgeconfigapiport.fabric.api.neoforge.v4.NeoForgeModConfigEvents;
import fuzs.forgeconfigapiport.fabric.api.neoforge.v4.client.ConfigScreenFactoryRegistry;
import net.fabricmc.api.ClientModInitializer;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;

public class Hideattributetooltip implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        NeoForgeModConfigEvents.loading(Config.MOD_ID).register(config -> Config.apply());
        NeoForgeModConfigEvents.reloading(Config.MOD_ID).register(config -> Config.apply());
        NeoForgeConfigRegistry.INSTANCE.register(Config.MOD_ID, ModConfig.Type.CLIENT, Config.SPEC, Config.FILE_NAME);
        ConfigScreenFactoryRegistry.INSTANCE.register(Config.MOD_ID, ConfigurationScreen::new);
    }
}
