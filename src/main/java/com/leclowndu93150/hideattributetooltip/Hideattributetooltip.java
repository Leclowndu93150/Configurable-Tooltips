package com.leclowndu93150.hideattributetooltip;

import com.mojang.logging.LogUtils;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import org.slf4j.Logger;

@Mod(Hideattributetooltip.MODID)
public class Hideattributetooltip {

    public static final String MODID = "hideattributetooltip";
    private static final Logger LOGGER = LogUtils.getLogger();

    public Hideattributetooltip() {
        ModLoadingContext.get().registerConfig(ModConfig.Type.CLIENT, Config.SPEC, "configurable-tooltips.toml");
    }
}
