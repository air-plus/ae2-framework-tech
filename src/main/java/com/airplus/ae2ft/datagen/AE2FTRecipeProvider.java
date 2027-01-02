package com.airplus.ae2ft.datagen;

import appeng.core.definitions.AEItems;
import appeng.core.definitions.AEBlocks;
import appeng.recipes.transform.TransformCircumstance;
import appeng.recipes.transform.TransformRecipeBuilder;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.data.PackOutput;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.Items;
import net.minecraft.tags.FluidTags;
import net.minecraft.resources.ResourceLocation;
import com.airplus.ae2ft.registry.ModItems;
import com.airplus.ae2ft.registry.ModBlocks;

import java.util.concurrent.CompletableFuture;

public class AE2FTRecipeProvider extends RecipeProvider {
    public AE2FTRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput recipeOutput) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.EXTENDED_PATTERN_PROVIDER.asItem())
            .pattern("AAA")
            .pattern("ABA")
            .pattern("AAA")
            .define('A', ModItems.LAMBDA_CRYSTAL)
            .define('B', AEBlocks.PATTERN_PROVIDER.asItem())
            .unlockedBy("has_lambda_crystal", has(ModItems.LAMBDA_CRYSTAL))
            .save(recipeOutput, ResourceLocation.fromNamespaceAndPath("ae2ft", "crafting/extended_pattern_provider"));

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.LAMBDA_CRYSTAL_DUST, 2)
            .requires(ModItems.LAMBDA_CRYSTAL, 1)
            .unlockedBy("has_lambda_crystal", has(ModItems.LAMBDA_CRYSTAL))
            .save(recipeOutput, ResourceLocation.fromNamespaceAndPath("ae2ft", "crafting/lambda_crystal_dust"));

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
