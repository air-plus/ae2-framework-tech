package com.airplus.ae2ft.datagen.recipes;

import appeng.core.definitions.AEItems;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.PackOutput;
import net.minecraft.core.HolderLookup;
import com.airplus.ae2ft.registry.ModItems;

import java.util.concurrent.CompletableFuture;

public class ModShapedRecipeProvider extends RecipeProvider {
    public ModShapedRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput recipeOutput) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.EXTENDED_PATTERN_PROVIDER)
            .pattern("AAA")
            .pattern("ABA")
            .pattern("AAA")
            .define('A', ModItems.LAMBDA_CRYSTAL)
            .define('B', AEItems.PATTERN_PROVIDER)
            .save(recipeOutput, "crafting/extended_pattern_provider");
    }
}
