package com.freyebeans.artifactdelight.datagen.tags;

import com.freyebeans.artifactdelight.ArtifactsDelight;
import com.freyebeans.artifactdelight.registry.busless.MTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.BiomeTagsProvider;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class MBiomeTagProvider extends BiomeTagsProvider {
    public MBiomeTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> provider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, provider, ArtifactsDelight.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(MTags.GOLDEN_HERB_BIOMES)
                .addTag(Tags.Biomes.IS_JUNGLE)
                .addTag(Tags.Biomes.IS_LUSH)
                .addTag(Tags.Biomes.IS_SWAMP);
    }
}
