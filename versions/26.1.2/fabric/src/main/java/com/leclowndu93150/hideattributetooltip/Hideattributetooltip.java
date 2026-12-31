package com.leclowndu93150.hideattributetooltip;

import fuzs.forgeconfigapiport.fabric.api.v5.ConfigRegistry;
import fuzs.forgeconfigapiport.fabric.api.v5.ModConfigEvents;
import fuzs.forgeconfigapiport.fabric.api.v5.client.ConfigScreenFactoryRegistry;
import net.fabricmc.api.ClientModInitializer;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;

public class Hideattributetooltip implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ModConfigEvents.loading(Config.MOD_ID).register(config -> Config.apply());
        ModConfigEvents.reloading(Config.MOD_ID).register(config -> Config.apply());
        ConfigRegistry.INSTANCE.register(Config.MOD_ID, ModConfig.Type.CLIENT, Config.SPEC, Config.FILE_NAME);
        ConfigScreenFactoryRegistry.INSTANCE.register(Config.MOD_ID, ConfigurationScreen::new);
    }
}
