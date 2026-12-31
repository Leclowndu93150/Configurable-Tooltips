package com.leclowndu93150.hideattributetooltip;

import fuzs.forgeconfigapiport.api.config.v2.ForgeConfigRegistry;
import fuzs.forgeconfigapiport.api.config.v2.ModConfigEvents;
import net.fabricmc.api.ClientModInitializer;
import net.minecraftforge.fml.config.ModConfig;

public class Hideattributetooltip implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ModConfigEvents.loading(Config.MOD_ID).register(config -> Config.apply());
        ModConfigEvents.reloading(Config.MOD_ID).register(config -> Config.apply());
        ForgeConfigRegistry.INSTANCE.register(Config.MOD_ID, ModConfig.Type.CLIENT, Config.SPEC, Config.FILE_NAME);
    }
}
