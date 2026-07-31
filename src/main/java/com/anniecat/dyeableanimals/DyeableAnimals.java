package com.anniecat.dyeableanimals;

import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

@Mod(DyeableAnimals.MODID)
public class DyeableAnimals {
    public static final String MODID = "dyeableanimals";
    private static final Logger LOGGER = LogUtils.getLogger();

    // NeoForge hands the mod event bus and container to the constructor directly.
    public DyeableAnimals(IEventBus modEventBus, ModContainer container) {
        modEventBus.addListener(ModNetwork::register);
        LOGGER.info("Cute Dyeable Mobs ready");
    }
}
