package com.pixelmonaddon.hostile;

import com.pixelmonaddon.hostile.events.AggressionEventHandler;
import com.pixelmonaddon.hostile.events.SpawnEventHandler;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import org.slf4j.Logger;
import com.mojang.logging.LogUtils;

@Mod(PixelmonHostileMod.MODID)
public class PixelmonHostileMod {

    public static final String MODID = "pixelmon_hostile";
    public static final Logger LOGGER = LogUtils.getLogger();

    public PixelmonHostileMod() {
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, HostileConfig.SPEC);

        MinecraftForge.EVENT_BUS.register(new SpawnEventHandler());
        MinecraftForge.EVENT_BUS.register(new AggressionEventHandler());

        LOGGER.info("Pixelmon Hostile Addon loaded.");
    }
}
