package com.freyebeans.artifactdelight.datagen.tags;

import artifacts.registry.ModItems;
import com.freyebeans.artifactdelight.ArtifactsDelight;
import com.freyebeans.artifactdelight.registry.MItems;
import com.freyebeans.artifactdelight.registry.busless.MTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;
import vectorwing.farmersdelight.common.tag.CompatibilityTags;
import vectorwing.farmersdelight.common.tag.ModTags;

import java.util.concurrent.CompletableFuture;

public class MItemTagProvider extends ItemTagsProvider {
    public MItemTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, CompletableFuture<TagLookup<Block>> blockTags, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, blockTags, ArtifactsDelight.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(ItemTags.CHICKEN_FOOD)
                .add(MItems.GOLDEN_SEEDS.get());
        tag(ItemTags.PARROT_FOOD)
                .add(MItems.GOLDEN_SEEDS.get());
        tag(ItemTags.VILLAGER_PLANTABLE_SEEDS)
                .add(MItems.GOLDEN_SEEDS.get());
        //tag(ItemTags.MEAT).add(MItems.BOUNDLESS_BEEF_PATTY.get()).add(MItems.ENDLESS_MINCED_BEEF.get());
        tag(CompatibilityTags.SERENE_SEASONS_SUMMER_CROPS)
                .add(MItems.GOLDEN_SEEDS.get());
        tag(CompatibilityTags.SERENE_SEASONS_SPRING_CROPS)
                .add(MItems.GOLDEN_SEEDS.get());
        tag(CompatibilityTags.CREATE_UPRIGHT_ON_BELT)
                .add(MItems.INFINITY_SAUCE.get())
                .add(MItems.MEATLOAF.get())
                .add(MItems.MEATLOAF_PLATE.get())
                .add(MItems.REGENERATING_MEATLOAF.get())
                .add(MItems.EMPTY_REGENERATING_MEATLOAF.get())
                .add(MItems.NEVER_ENDING_PASTA_WITH_MEATBALLS.get());
        tag(ModTags.Items.FEASTS)
                .add(MItems.MEATLOAF.get())
                .add(MItems.REGENERATING_MEATLOAF.get())
                .add(MItems.EMPTY_REGENERATING_MEATLOAF.get());
        tag(Tags.Items.SEEDS)
                .add(MItems.GOLDEN_SEEDS.get());
        tag(Tags.Items.ANIMAL_FOODS)
                .add(MItems.GOLDEN_SEEDS.get());
        tag(Tags.Items.FOODS)
                .add(MItems.MEATLOAF_PLATE.get());
        tag(Tags.Items.CROPS)
                .add(MItems.GOLDEN_HERB.get());
        tag(ModTags.Items.WILD_CROPS)
                .add(MItems.WILD_GOLDEN_HERBS.get());
        tag(ItemTags.SMALL_FLOWERS)
                .add(MItems.WILD_GOLDEN_HERBS.get());
        tag(MTags.ARTIFACTS)
                .add(MItems.BOUNDLESS_BEEF_PATTY.get())
                .add(MItems.ENDLESS_MINCED_BEEF.get())
                .add(MItems.GOLDEN_HERB.get())
                .add(MItems.INFINITY_SAUCE.get())
                .add(MItems.EMPTY_REGENERATING_MEATLOAF.get())
                .add(MItems.REGENERATING_MEATLOAF.get())
                .add(MItems.GOLDEN_SEEDS.get())
                .add(MItems.NEVER_ENDING_PASTA_WITH_MEATBALLS.get());
        tag(MTags.EVERLASTING_MEALS)
                .add(MItems.BOUNDLESS_BEEF_PATTY.get())
                .add(MItems.ENDLESS_MINCED_BEEF.get())
                .add(MItems.INFINITY_SAUCE.get())
                .add(MItems.NEVER_ENDING_PASTA_WITH_MEATBALLS.get())
                .add(MItems.REGENERATING_MEATLOAF.get())
                .add(MItems.EMPTY_REGENERATING_MEATLOAF.get())
                .add(ModItems.ETERNAL_STEAK.value())
                .add(ModItems.EVERLASTING_BEEF.value());
        tag(MTags.GOLD_HERBS)
                .add(MItems.CHOPPED_GOLD_LEAF.get())
                .add(MItems.GOLDEN_HERB.get());
        tag(MTags.SAUCE_ARTIFACTS)
                .add(Items.TOTEM_OF_UNDYING)
                .add(Items.ENCHANTED_GOLDEN_APPLE)
                .add(ModItems.ONION_RING.value())
                .add(ModItems.PLASTIC_DRINKING_HAT.value())
                .add(ModItems.NOVELTY_DRINKING_HAT.value())
                .add(ModItems.CROSS_NECKLACE.value())
                .add(ModItems.SHOCK_PENDANT.value())
                .add(ModItems.FLAME_PENDANT.value())
                .add(ModItems.THORN_PENDANT.value())
                .add(ModItems.CHARM_OF_SINKING.value())
                .add(ModItems.CHARM_OF_SHRINKING.value())
                .add(ModItems.CLOUD_IN_A_BOTTLE.value())
                .add(ModItems.OBSIDIAN_SKULL.value())
                .add(ModItems.ANTIDOTE_VESSEL.value())
                .add(ModItems.CRYSTAL_HEART.value());
        tag(Tags.Items.STORAGE_BLOCKS)
                .addTag(MTags.ENCHANTED_GOLDEN_HERB_STORAGE_BLOCK_ITEM);
        tag(MTags.ENCHANTED_GOLDEN_HERB_STORAGE_BLOCK_ITEM)
                .add(MItems.GOLDEN_HERB_BLOCK.get());
    }
}
