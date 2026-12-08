package com.freyebeans.artifactdelight.datagen;

import artifacts.neoforge.loot.RollLootTableModifier;
import com.freyebeans.artifactdelight.ArtifactsDelight;
import com.freyebeans.artifactdelight.registry.busless.MLootTables;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.neoforged.neoforge.common.data.GlobalLootModifierProvider;
import net.neoforged.neoforge.common.loot.AddTableLootModifier;
import net.neoforged.neoforge.common.loot.LootTableIdCondition;

import java.util.concurrent.CompletableFuture;

public class MGlobalLootModifierProvider extends GlobalLootModifierProvider {
    public MGlobalLootModifierProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, ArtifactsDelight.MODID);
    }

    @Override
    protected void start() {
        add("golden_seeds_from_sniffer_digging", mergeLootPool(BuiltInLootTables.SNIFFER_DIGGING, MLootTables.SNIFFER_GIFT,0.1f));
        add("golden_seeds_from_trail_ruins", mergeLootPool(BuiltInLootTables.TRAIL_RUINS_ARCHAEOLOGY_RARE, MLootTables.RARE_RUINS,0.05f));
        add("herbs_from_dungeons", addNewLootPool(BuiltInLootTables.SIMPLE_DUNGEON, MLootTables.DUNGEON_CHEST));
    }

    private AddTableLootModifier addNewLootPool(ResourceKey<LootTable> lootToAddTo, ResourceKey<LootTable> newPool) {
        return new AddTableLootModifier(new LootItemCondition[]{LootTableIdCondition.builder(lootToAddTo.location()).build()}, newPool);
    }

    private RollLootTableModifier mergeLootPool(ResourceKey<LootTable> lootToAddTo, ResourceKey<LootTable> newPool, float chance) {
        LootItemCondition[] conditions;
        if (chance < 1) {
            conditions = new LootItemCondition[]{
                    LootTableIdCondition.builder(lootToAddTo.location()).build(),
                    LootItemRandomChanceCondition.randomChance(chance).build()
            };
        }
        else {
            conditions = new LootItemCondition[]{LootTableIdCondition.builder(lootToAddTo.location()).build()};
        }

        return new RollLootTableModifier(conditions, newPool, true);

    }
}
