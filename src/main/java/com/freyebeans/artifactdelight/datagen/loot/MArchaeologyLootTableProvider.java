package com.freyebeans.artifactdelight.datagen.loot;

import com.freyebeans.artifactdelight.registry.MItems;
import com.freyebeans.artifactdelight.registry.busless.MLootTables;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;

import java.util.function.BiConsumer;

public class MArchaeologyLootTableProvider implements LootTableSubProvider {

    protected final HolderLookup.Provider registries;

    public MArchaeologyLootTableProvider(HolderLookup.Provider registries) {
        this.registries = registries;
    }

    @Override
    public void generate(BiConsumer<ResourceKey<LootTable>, LootTable.Builder> consumer) {
        consumer.accept(MLootTables.RARE_RUINS, LootTable.lootTable()
                .withPool(LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1))
                        .add(LootItem.lootTableItem(MItems.GOLDEN_SEEDS))
                ));
    }
}
