package com.airplus.ae2ft.datagen.recipes;

import appeng.core.definitions.AEItems;
import appeng.recipes.transform.TransformCircumstance;
import appeng.recipes.transform.TransformRecipeBuilder;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.item.Items;
import net.minecraft.core.HolderLookup;
import net.neoforged.neoforge.common.conditions.IConditionBuilder;
import com.airplus.ae2ft.registry.ModItems;

import java.util.function.Consumer;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider implements IConditionBuilder {
    public ModRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput recipeOutput) {
        TransformRecipeBuilder.transform(
                recipeOutput,
                ResourceLocation.fromNamespaceAndPath("ae2ft", "fluix_to_lambda_in_water"),
                ModItems.LAMBDA_CRYSTAL,
                2,
                TransformCircumstance.fluid(Fluids.WATER),
                AEItems.FLUIX_CRYSTAL,
                Items.REDSTONE
        );
    }
}
