package com.airplus.ae2ft.datagen;

import net.neoforged.fml.common.EventBusSubscriber;
import com.airplus.ae2ft.AE2FrameworkTech;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.minecraft.data.DataProvider;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.core.HolderLookup;
import com.airplus.ae2ft.datagen.recipes.ModShapedRecipeProvider;
import com.airplus.ae2ft.datagen.recipes.ModShapelessRecipeProvider;
import com.airplus.ae2ft.datagen.recipes.ModTransformRecipeProvider;

import java.util.concurrent.CompletableFuture;

@EventBusSubscriber(modid = AE2FrameworkTech.MODID)
public class DataGenerators {
    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput packOutput = generator.getPackOutput();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();

        generator.addProvider(event.includeServer(), new ModShapedRecipeProvider(packOutput, lookupProvider));
        generator.addProvider(event.includeServer(), new ModShapelessRecipeProvider(packOutput, lookupProvider));
        generator.addProvider(event.includeServer(), new ModTransformRecipeProvider(packOutput, lookupProvider));
    }
}
