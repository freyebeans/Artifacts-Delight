package com.freyebeans.artifactdelight.datagen.tags;

import com.freyebeans.artifactdelight.ArtifactsDelight;
import com.freyebeans.artifactdelight.registry.MBlocks;
import com.freyebeans.artifactdelight.registry.busless.MTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;
import vectorwing.farmersdelight.common.tag.CompatibilityTags;
import vectorwing.farmersdelight.common.tag.ModTags;

import java.util.concurrent.CompletableFuture;

public class MBlockTagProvider extends BlockTagsProvider {
    public MBlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, ArtifactsDelight.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(BlockTags.SWORD_EFFICIENT)
                .add(MBlocks.GOLDEN_HERB_CROP.get());
        tag(BlockTags.BEE_GROWABLES)
                .add(MBlocks.GOLDEN_HERB_CROP.get());
        tag(BlockTags.MAINTAINS_FARMLAND).add(MBlocks.GOLDEN_HERB_CROP.get());
        tag(BlockTags.CROPS)
                .add(MBlocks.GOLDEN_HERB_CROP.get());
        tag(ModTags.Blocks.MINEABLE_WITH_KNIFE)
                .add(MBlocks.MEATLOAF_BLOCK.get())
                .add(MBlocks.REGENERATING_MEATLOAF_BLOCK.get());
        tag(CompatibilityTags.SERENE_SEASONS_SUMMER_CROPS_BLOCK)
                .add(MBlocks.GOLDEN_HERB_CROP.get());
        tag(CompatibilityTags.SERENE_SEASONS_SPRING_CROPS_BLOCK)
                .add(MBlocks.GOLDEN_HERB_CROP.get());
        tag(ModTags.Blocks.WILD_CROPS)
                .add(MBlocks.WILD_GOLDEN_HERB.get());
        tag(BlockTags.SMALL_FLOWERS)
                .add(MBlocks.WILD_GOLDEN_HERB.get());
        tag(BlockTags.MINEABLE_WITH_HOE)
                .add(MBlocks.GOLDEN_HERB_BLOCK.get());
        tag(Tags.Blocks.STORAGE_BLOCKS)
                .addTag(MTags.ENCHANTED_GOLDEN_HERB_STORAGE_BLOCK_WORLD);
        tag(MTags.ENCHANTED_GOLDEN_HERB_STORAGE_BLOCK_WORLD)
                .add(MBlocks.GOLDEN_HERB_BLOCK.get());
    }
}
