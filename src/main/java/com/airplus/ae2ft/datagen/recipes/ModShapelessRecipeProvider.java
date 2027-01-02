package com.airplus.ae2ft.datagen.recipes;

import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.data.PackOutput;
import net.minecraft.core.HolderLookup;
import com.airplus.ae2ft.registry.ModItems;

import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

public class ModShapelessRecipeProvider extends RecipeProvider {
    public ModShapelessRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    public @NotNull String getName() {
        return "AE2FT Shapeless Recipes";
    }

    // @Override
    // protected void buildRecipes(RecipeOutput recipeOutput) {
        // ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.LAMBDA_CRYSTAL_DUST)
            // .requires(ModItems.LAMBDA_CRYSTAL, 1)
            // .save(recipeOutput, "crafting/lambda_crystal_dust");
    // }
}
