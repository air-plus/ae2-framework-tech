package com.airplus.ae2ft.datagen.recipes;

import appeng.core.definitions.AEItems;
import appeng.recipes.transform.TransformCircumstance;
import appeng.recipes.transform.TransformRecipeBuilder;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.item.Items;
import net.minecraft.core.HolderLookup;
import com.airplus.ae2ft.registry.ModItems;

import org.jetbrains.annotations.NotNull;

import java.util.function.Consumer;
import java.util.concurrent.CompletableFuture;

public class ModTransformRecipeProvider extends RecipeProvider {
    public ModTransformRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    public @NotNull String getName() {
        return "AE2FT Shapeless Recipes";
    }

    @Override
    protected void buildRecipes(RecipeOutput recipeOutput) {
        TransformRecipeBuilder.transform(
            recipeOutput,
            ResourceLocation.fromNamespaceAndPath("ae2ft", "transform/lambda_crystal"),
            ModItems.LAMBDA_CRYSTAL,
            1,
            TransformCircumstance.fluid(FluidTags.WATER),
            AEItems.FLUIX_CRYSTAL,
            Items.REDSTONE
        );
    }
}
