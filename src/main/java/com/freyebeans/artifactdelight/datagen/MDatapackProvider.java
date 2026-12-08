package com.freyebeans.artifactdelight.datagen;

import com.freyebeans.artifactdelight.ArtifactsDelight;
import com.freyebeans.artifactdelight.worldgen.MBiomeModifiers;
import com.freyebeans.artifactdelight.worldgen.MConfiguredFeatures;
import com.freyebeans.artifactdelight.worldgen.MPlacedFeatures;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class MDatapackProvider extends DatapackBuiltinEntriesProvider {
    public static final RegistrySetBuilder BUILDER = new RegistrySetBuilder()
            .add(Registries.CONFIGURED_FEATURE, MConfiguredFeatures::bootstrap)
            .add(Registries.PLACED_FEATURE, MPlacedFeatures::bootstrap)
            .add(NeoForgeRegistries.Keys.BIOME_MODIFIERS, MBiomeModifiers::bootstrap);

    public MDatapackProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, BUILDER, Set.of(ArtifactsDelight.MODID));
    }
}
