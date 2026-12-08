package com.freyebeans.artifactdelight.datagen;

import com.freyebeans.artifactdelight.ArtifactsDelight;
import com.freyebeans.artifactdelight.datagen.loot.MArchaeologyLootTableProvider;
import com.freyebeans.artifactdelight.datagen.loot.MBlockLootTableProvider;
import com.freyebeans.artifactdelight.datagen.loot.MChestLootTableProvider;
import com.freyebeans.artifactdelight.datagen.loot.MGiftLootTableProvider;
import com.freyebeans.artifactdelight.datagen.tags.MBiomeTagProvider;
import com.freyebeans.artifactdelight.datagen.tags.MBlockTagProvider;
import com.freyebeans.artifactdelight.datagen.tags.MItemTagProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@EventBusSubscriber(modid = ArtifactsDelight.MODID)
public class DataGenerators {

    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput packOutput = generator.getPackOutput();
        ExistingFileHelper existingFileHelper = event.getExistingFileHelper();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();

        generator.addProvider(event.includeServer(), new LootTableProvider(packOutput, Collections.emptySet(),
                List.of(
                        new LootTableProvider.SubProviderEntry(MBlockLootTableProvider::new, LootContextParamSets.BLOCK),
                        new LootTableProvider.SubProviderEntry(MGiftLootTableProvider::new, LootContextParamSets.GIFT),
                        new LootTableProvider.SubProviderEntry(MArchaeologyLootTableProvider::new, LootContextParamSets.ARCHAEOLOGY),
                        new LootTableProvider.SubProviderEntry(MChestLootTableProvider::new, LootContextParamSets.CHEST)
                ), lookupProvider));
        generator.addProvider(event.includeServer(), new MRecipeProvider(packOutput, lookupProvider));

        BlockTagsProvider blockTagsProvider = new MBlockTagProvider(packOutput, lookupProvider, existingFileHelper);
        generator.addProvider(event.includeServer(), blockTagsProvider);
        generator.addProvider(event.includeServer(), new MItemTagProvider(packOutput, lookupProvider, blockTagsProvider.contentsGetter(), existingFileHelper));
        generator.addProvider(event.includeServer(), new MBiomeTagProvider(packOutput, lookupProvider, existingFileHelper));

        generator.addProvider(event.includeServer(), new MDataMapProvider(packOutput, lookupProvider));

        generator.addProvider(event.includeClient(), new MItemModelProvider(packOutput, existingFileHelper));
        generator.addProvider(event.includeClient(), new MBlockStateProvider(packOutput, existingFileHelper));

        generator.addProvider(event.includeServer(), new MDatapackProvider(packOutput, lookupProvider));
        generator.addProvider(event.includeServer(), new MGlobalLootModifierProvider(packOutput, lookupProvider));
    }
}
