package com.airplus.ae2ft.datagen;

import net.neoforged.fml.common.EventBusSubscriber;
import com.airplus.ae2ft.AE2FrameworkTech;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.minecraft.data.DataProvider;
import com.airplus.ae2ft.datagen.recipes.ModRecipeProvider;

@EventBusSubscriber(modid = AE2FrameworkTech.MODID)
public class DataGenerators {
    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        event.getGenerator().addProvider(
            event.includeServer(),
            (DataProvider.Factory<ModRecipeProvider>) output ->
                new ModRecipeProvider(output, event.getLookupProvider())
        );
    }
}
