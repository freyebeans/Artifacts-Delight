package com.freyebeans.artifactdelight.datagen;

import artifacts.registry.ModItems;
import com.freyebeans.artifactdelight.ArtifactsDelight;
import com.freyebeans.artifactdelight.registry.MItems;
import com.freyebeans.artifactdelight.registry.busless.MTags;
import net.minecraft.advancements.critereon.MinMaxBounds;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.conditions.IConditionBuilder;
import vectorwing.farmersdelight.client.recipebook.CookingPotRecipeBookTab;
import vectorwing.farmersdelight.common.tag.CommonTags;
import vectorwing.farmersdelight.data.builder.CookingPotRecipeBuilder;
import vectorwing.farmersdelight.data.builder.CuttingBoardRecipeBuilder;

import java.util.concurrent.CompletableFuture;

public class MRecipeProvider extends RecipeProvider implements IConditionBuilder {
    public MRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput recipeOutput) {
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, ModItems.ETERNAL_STEAK.value())
                .requires(Items.COOKED_BEEF)
                .requires(MItems.INFINITY_SAUCE)
                .unlockedBy("has_sauce",has(MItems.INFINITY_SAUCE))
                .save(recipeOutput, ArtifactsDelight.MODID+":eternal_steak_from_sauce");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, ModItems.EVERLASTING_BEEF.value())
                .requires(Items.BEEF)
                .requires(MItems.INFINITY_SAUCE)
                .unlockedBy("has_sauce",has(MItems.INFINITY_SAUCE))
                .save(recipeOutput, ArtifactsDelight.MODID+":everlasting_beef_from_sauce");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, MItems.ENDLESS_MINCED_BEEF.get())
                .requires(vectorwing.farmersdelight.common.registry.ModItems.MINCED_BEEF.get())
                .requires(MItems.INFINITY_SAUCE)
                .unlockedBy("has_sauce",has(MItems.INFINITY_SAUCE))
                .save(recipeOutput, ArtifactsDelight.MODID+":endless_minced_beef_from_sauce");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, MItems.BOUNDLESS_BEEF_PATTY.get())
                .requires(vectorwing.farmersdelight.common.registry.ModItems.BEEF_PATTY.get())
                .requires(MItems.INFINITY_SAUCE)
                .unlockedBy("has_sauce",has(MItems.INFINITY_SAUCE))
                .save(recipeOutput, ArtifactsDelight.MODID+":boundless_beef_patty_from_sauce");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, MItems.NEVER_ENDING_PASTA_WITH_MEATBALLS.value())
                .requires(vectorwing.farmersdelight.common.registry.ModItems.PASTA_WITH_MEATBALLS.get())
                .requires(MItems.INFINITY_SAUCE)
                .requires(MItems.INFINITY_SAUCE)
                .unlockedBy("has_sauce",has(MItems.INFINITY_SAUCE))
                .save(recipeOutput, ArtifactsDelight.MODID+":never_ending_pasta_with_meatballs_from_sauce");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, MItems.REGENERATING_MEATLOAF.get())
                .requires(MItems.MEATLOAF.get())
                .requires(MItems.INFINITY_SAUCE)
                .requires(MItems.INFINITY_SAUCE)
                .requires(MItems.INFINITY_SAUCE)
                .unlockedBy("has_sauce",has(MItems.INFINITY_SAUCE))
                .save(recipeOutput, ArtifactsDelight.MODID+":regenerating_meatloaf_from_sauce");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, MItems.REGENERATING_MEATLOAF.get())
                .requires(MItems.EMPTY_REGENERATING_MEATLOAF)
                .requires(MItems.MEATLOAF_PLATE)
                .requires(MItems.MEATLOAF_PLATE)
                .requires(MItems.MEATLOAF_PLATE)
                .requires(MItems.MEATLOAF_PLATE)
                .requires(MItems.MEATLOAF_PLATE)
                .requires(MItems.MEATLOAF_PLATE)
                .unlockedBy("has_depleted_meatloaf",has(MItems.EMPTY_REGENERATING_MEATLOAF))
                .save(recipeOutput, ArtifactsDelight.MODID+":regenerating_meatloaf_replenish");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, MItems.MEATLOAF.get())
                .requires(Items.BOWL)
                .requires(MItems.MEATLOAF_PLATE)
                .requires(MItems.MEATLOAF_PLATE)
                .requires(MItems.MEATLOAF_PLATE)
                .requires(MItems.MEATLOAF_PLATE)
                .requires(MItems.MEATLOAF_PLATE)
                .requires(MItems.MEATLOAF_PLATE)
                .unlockedBy("has_meatloaf",has(MinMaxBounds.Ints.atLeast(8),MItems.MEATLOAF_PLATE))
                .save(recipeOutput, ArtifactsDelight.MODID+":regular_meatloaf");

        CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(MItems.WILD_GOLDEN_HERBS.get()), Ingredient.of(CommonTags.Items.TOOLS_KNIFE), MItems.GOLDEN_SEEDS.get(), 1)
                .addResultWithChance(MItems.GOLDEN_HERB.get(),0.2f)
                .addResultWithChance(Items.WHITE_DYE, 0.4f, 2)
                .save(recipeOutput, ArtifactsDelight.MODID+":wild_golden_herbs_cutting");

        CookingPotRecipeBuilder.cookingPotRecipe(MItems.MEATLOAF, 1, 600, 0.4f, Items.BOWL)
                .addIngredient(vectorwing.farmersdelight.common.registry.ModItems.MINCED_BEEF.get())
                .addIngredient(vectorwing.farmersdelight.common.registry.ModItems.MINCED_BEEF.get())
                .addIngredient(vectorwing.farmersdelight.common.registry.ModItems.TOMATO_SAUCE.get())
                .addIngredient(Tags.Items.EGGS)
                .addIngredient(Ingredient.of(Items.CARROT,vectorwing.farmersdelight.common.registry.ModItems.ONION.get()))
                .addIngredient(Tags.Items.DRINKS_MILK)
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .unlockedByItems("has_beef", Items.BEEF)
                .save(recipeOutput);

        CookingPotRecipeBuilder.cookingPotRecipe(MItems.REGENERATING_MEATLOAF, 1, 600, 0.4f, Items.BOWL)
                .addIngredient(MItems.ENDLESS_MINCED_BEEF)
                .addIngredient(MItems.ENDLESS_MINCED_BEEF)
                .addIngredient(vectorwing.farmersdelight.common.registry.ModItems.TOMATO_SAUCE.get())
                .addIngredient(Tags.Items.EGGS)
                .addIngredient(Ingredient.of(Items.CARROT,vectorwing.farmersdelight.common.registry.ModItems.ONION.get()))
                .addIngredient(MItems.INFINITY_SAUCE)
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .unlockedByItems("has_everlasting_beef", ModItems.EVERLASTING_BEEF.value())
                .save(recipeOutput);

        CookingPotRecipeBuilder.cookingPotRecipe(Items.GOLDEN_APPLE, 1, 140, 0.6f)
                .addIngredient(Items.APPLE)
                .addIngredient(Items.GOLD_INGOT)
                .addIngredient(Items.GOLD_INGOT)
                .addIngredient(MTags.GOLD_HERBS)
                .addIngredient(MTags.GOLD_HERBS)
                .addIngredient(Items.GHAST_TEAR)
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .unlockedByItems("has_herbs", MItems.GOLDEN_HERB.get())
                .save(recipeOutput);

        CookingPotRecipeBuilder.cookingPotRecipe(Items.ENCHANTED_GOLDEN_APPLE, 1, 200, 1.2f)
                .addIngredient(Items.GOLDEN_APPLE)
                .addIngredient(Items.GOLD_BLOCK)
                .addIngredient(Items.GOLD_BLOCK)
                .addIngredient(MItems.INFINITY_SAUCE)
                .addIngredient(MTags.GOLD_HERBS)
                .addIngredient(Items.GHAST_TEAR)
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .unlockedByItems("has_herbs", MItems.GOLDEN_HERB.get())
                .save(recipeOutput);


        compactedItemRecipe(RecipeCategory.MISC,MItems.GOLDEN_HERB_BLOCK,MItems.GOLDEN_HERB,recipeOutput);
    }

    private void compactedItemRecipe(RecipeCategory category, ItemLike compact, ItemLike item, RecipeOutput output) {
        String itemname = BuiltInRegistries.ITEM.getKey(item.asItem()).getPath();
        String compactname = BuiltInRegistries.ITEM.getKey(compact.asItem()).getPath();
        ShapedRecipeBuilder.shaped(category, compact)
                .pattern("###")
                .pattern("###")
                .pattern("###")
                .define('#', item)
                .unlockedBy("has_"+itemname,has(item))
                .save(output, ArtifactsDelight.MODID+":"+compactname+"_from_"+itemname);
        ShapelessRecipeBuilder.shapeless(category, item, 9)
                .requires(compact)
                .unlockedBy("has_"+compactname,has(compact))
                .save(output, ArtifactsDelight.MODID+":"+itemname+"_from_"+compactname);
    }
}
