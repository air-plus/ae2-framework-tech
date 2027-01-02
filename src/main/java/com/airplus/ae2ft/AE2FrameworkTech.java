package com.airplus.ae2ft;

import net.neoforged.fml.common.Mod;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import com.airplus.ae2ft.registry.ModItems;
import com.airplus.ae2ft.registry.ModBlocks;
import com.airplus.ae2ft.registry.ModCreativeModeTabs;

@Mod(AE2FrameworkTech.MODID)
public class AE2FrameworkTech {
    public static final String MODID = "ae2ft";

    public AE2FrameworkTech(IEventBus modEventBus, ModContainer modContainer) {
        ModItems.ITEMS.register(modEventBus);
        ModBlocks.BLOCKS.register(modEventBus);
        ModCreativeModeTabs.CREATIVE_MODE_TABS.register(modEventBus);
    }
}
