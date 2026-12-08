package com.freyebeans.artifactdelight.datagen.loot;

import com.freyebeans.artifactdelight.registry.MItems;
import com.freyebeans.artifactdelight.registry.busless.MLootTables;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.EmptyLootItem;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

import java.util.function.BiConsumer;

public class MChestLootTableProvider implements LootTableSubProvider {

    protected final HolderLookup.Provider registries;

    public MChestLootTableProvider(HolderLookup.Provider registries) {
        this.registries = registries;
    }

    @Override
    public void generate(BiConsumer<ResourceKey<LootTable>, LootTable.Builder> consumer) {
        consumer.accept(MLootTables.DUNGEON_CHEST, LootTable.lootTable()
                .withPool(LootPool.lootPool()
                        .setRolls(UniformGenerator.between(1,2))
                        .add(LootItem.lootTableItem(MItems.GOLDEN_SEEDS)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(1,3))))
                        .add(LootItem.lootTableItem(MItems.GOLDEN_HERB)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(1,3))))
                        .add(EmptyLootItem.emptyItem().setWeight(78))
                ));
    }
}