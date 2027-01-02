package com.airplus.ae2ft.datagen.recipes;

import appeng.core.definitions.AEBlocks;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.PackOutput;
import net.minecraft.core.HolderLookup;
import com.airplus.ae2ft.registry.ModItems;
import com.airplus.ae2ft.registry.ModBlocks;

import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

public class ModShapedRecipeProvider extends RecipeProvider {
    public ModShapedRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    public @NotNull String getName() {
        return "AE2FT Shapeless Recipes";
    }

    @Override
    protected void buildRecipes(RecipeOutput recipeOutput) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.EXTENDED_PATTERN_PROVIDER.asItem())
            .pattern("AAA")
            .pattern("ABA")
            .pattern("AAA")
            .define('A', ModItems.LAMBDA_CRYSTAL)
            .define('B', AEBlocks.PATTERN_PROVIDER.asItem())
            .save(recipeOutput, "crafting/extended_pattern_provider");
    }
}
