package com.leclowndu93150.hideattributetooltip;

import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.config.ModConfigEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(Config.MOD_ID)
public class Hideattributetooltip {
    public Hideattributetooltip() {
        FMLJavaModLoadingContext.get().getModEventBus().addListener(Hideattributetooltip::onConfigChanged);
        ModLoadingContext.get().registerConfig(ModConfig.Type.CLIENT, Config.SPEC, Config.FILE_NAME);
    }

    private static void onConfigChanged(ModConfigEvent event) {
        if (!(event instanceof ModConfigEvent.Unloading)) {
            Config.apply();
        }
    }
}
