package com.freyebeans.artifactdelight.datagen;

import com.freyebeans.artifactdelight.registry.MItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.DataMapProvider;
import net.neoforged.neoforge.registries.datamaps.builtin.Compostable;
import net.neoforged.neoforge.registries.datamaps.builtin.NeoForgeDataMaps;

import java.util.concurrent.CompletableFuture;

@SuppressWarnings("deprecation")
public class MDataMapProvider extends DataMapProvider {
    protected MDataMapProvider(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(packOutput, lookupProvider);
    }

    @Override
    protected void gather() {
        builder(NeoForgeDataMaps.COMPOSTABLES)
                .add(MItems.GOLDEN_HERB.getId(), new Compostable(0.95f), false)
                .add(MItems.GOLDEN_HERB_BLOCK.getId(), new Compostable(1), false)
                .add(MItems.GOLDEN_SEEDS.getId(), new Compostable(0.5f), false)
                .add(MItems.CHOPPED_GOLD_LEAF.getId(), new Compostable(0.85f), false)
                .add(MItems.WILD_GOLDEN_HERBS.getId(), new Compostable(0.65f),false);
    }
}
