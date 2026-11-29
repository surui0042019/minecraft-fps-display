package com.aaa.fpsdisplay;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;

@Mod(FpsDisplay.MOD_ID)
public final class FpsDisplay {
    public static final String MOD_ID = "fpsdisplay";

    public FpsDisplay(IEventBus modEventBus, ModContainer modContainer) {
        modContainer.registerConfig(ModConfig.Type.CLIENT, Config.SPEC);
    }
}
