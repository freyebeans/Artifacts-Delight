package com.freyebeans.artifactdelight.worldgen;

import com.freyebeans.artifactdelight.ArtifactsDelight;
import com.freyebeans.artifactdelight.registry.busless.MTags;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.common.world.BiomeModifiers;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public class MBiomeModifiers {

    public static final ResourceKey<BiomeModifier> ADD_WILD_GOLD = registerKey("add_wild_golden_herb");

    public static void bootstrap(BootstrapContext<BiomeModifier> context) {
        var placedFeatures = context.lookup(Registries.PLACED_FEATURE);
        var biomes = context.lookup(Registries.BIOME);

        context.register(ADD_WILD_GOLD, new BiomeModifiers.AddFeaturesBiomeModifier(
                biomes.getOrThrow(MTags.GOLDEN_HERB_BIOMES),
                HolderSet.direct(placedFeatures.getOrThrow(MPlacedFeatures.WILD_GOLD_PLACED_KEY)),
                GenerationStep.Decoration.VEGETAL_DECORATION
        ));
    }

    private static ResourceKey<BiomeModifier> registerKey(String name) {
        return ResourceKey.create(NeoForgeRegistries.Keys.BIOME_MODIFIERS, ResourceLocation.fromNamespaceAndPath(ArtifactsDelight.MODID, name));
    }
}
