package com.freyebeans.artifactdelight.worldgen;

import com.freyebeans.artifactdelight.ArtifactsDelight;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.*;

import java.util.List;

public class MPlacedFeatures {

    public static final ResourceKey<PlacedFeature> WILD_GOLD_PLACED_KEY = registerKey("wild_golden_herb_placed");

    public static void bootstrap(BootstrapContext<PlacedFeature> context) {
        var configuredFeatured = context.lookup(Registries.CONFIGURED_FEATURE);

        register(context, WILD_GOLD_PLACED_KEY, configuredFeatured.getOrThrow(MConfiguredFeatures.WILD_GOLD_HERB_KEY),
                List.of(RarityFilter.onAverageOnceEvery(3072), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome()));
    }

    private static ResourceKey<PlacedFeature> registerKey(String name) {
        return ResourceKey.create(Registries.PLACED_FEATURE, ResourceLocation.fromNamespaceAndPath(ArtifactsDelight.MODID, name));
    }

    private static void register(BootstrapContext<PlacedFeature> context, ResourceKey<PlacedFeature> key, Holder<ConfiguredFeature<?, ?>> configuration,
                                 List<PlacementModifier> modifiers) {
        context.register(key, new PlacedFeature(configuration, List.copyOf(modifiers)));
    }
}
