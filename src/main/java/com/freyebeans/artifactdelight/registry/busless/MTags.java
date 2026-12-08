package com.freyebeans.artifactdelight.registry.busless;

import artifacts.Artifacts;
import com.freyebeans.artifactdelight.ArtifactsDelight;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;

public class MTags {

    public static final TagKey<Item> ARTIFACTS = itemTag(ResourceLocation.fromNamespaceAndPath(Artifacts.MOD_ID,"artifacts"));
    public static final TagKey<Item> SAUCE_ARTIFACTS = itemTag("sauce_artifacts");
    public static final TagKey<Item> GOLD_HERBS = itemTag("gold_herbs");
    public static final TagKey<Item> EVERLASTING_MEALS = itemTag("everlasting_meals");
    public static final TagKey<Block> ENCHANTED_GOLDEN_HERB_STORAGE_BLOCK_WORLD = blockTag(ResourceLocation.fromNamespaceAndPath("c","storage_blocks/enchanted_golden_herb"));
    public static final TagKey<Item> ENCHANTED_GOLDEN_HERB_STORAGE_BLOCK_ITEM = itemTag(ResourceLocation.fromNamespaceAndPath("c","storage_blocks/enchanted_golden_herb"));

    public static final TagKey<Biome> GOLDEN_HERB_BIOMES = biomeTag("golden_herb_native");

    private static TagKey<Item> itemTag(String path) {
        return itemTag(ResourceLocation.fromNamespaceAndPath(ArtifactsDelight.MODID,path));
    }

    private static TagKey<Item> itemTag(ResourceLocation resourceLocation) {
        return ItemTags.create(resourceLocation);
    }

    private static TagKey<Block> blockTag(String path) {
        return blockTag(ResourceLocation.fromNamespaceAndPath(ArtifactsDelight.MODID,path));
    }

    private static TagKey<Block> blockTag(ResourceLocation resourceLocation) {
        return BlockTags.create(resourceLocation);
    }

    private static TagKey<Biome> biomeTag(String path) {
        return biomeTag(ResourceLocation.fromNamespaceAndPath(ArtifactsDelight.MODID,path));
    }

    private static TagKey<Biome> biomeTag(ResourceLocation resourceLocation) {
        return TagKey.create(Registries.BIOME, resourceLocation);
    }
}
