package com.freyebeans.artifactdelight.datagen.loot;

import com.freyebeans.artifactdelight.registry.MBlocks;
import com.freyebeans.artifactdelight.registry.MItems;
import net.minecraft.advancements.critereon.StatePropertiesPredicate;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.AlternativesEntry;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.ApplyExplosionDecay;
import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.neoforged.neoforge.common.ItemAbilities;
import net.neoforged.neoforge.common.loot.CanItemPerformAbility;

import java.util.Set;

public class MBlockLootTableProvider extends BlockLootSubProvider {

    public MBlockLootTableProvider(HolderLookup.Provider registries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
    }

    @Override
    protected void generate() {
        HolderLookup.RegistryLookup<Enchantment> enchantmentRegistryLookup = registries.lookupOrThrow(Registries.ENCHANTMENT);
        LootItemCondition.Builder licbuilder = LootItemBlockStatePropertyCondition.hasBlockStateProperties(MBlocks.GOLDEN_HERB_CROP.get()).setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(BlockStateProperties.AGE_5, 5));
        add(MBlocks.GOLDEN_HERB_CROP.get(), createCropDrops(MBlocks.GOLDEN_HERB_CROP.get(),MItems.GOLDEN_HERB.get(),MItems.GOLDEN_SEEDS.get(), licbuilder));
        add(MBlocks.WILD_GOLDEN_HERB.get(), block -> wildCrop(block, MItems.GOLDEN_HERB.get(),MItems.GOLDEN_SEEDS.get(),enchantmentRegistryLookup));
        dropSelf(MBlocks.GOLDEN_HERB_BLOCK.get());
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        //return MBlocks.BLOCKS.getEntries().stream().map(Holder::value)::iterator;
        return Set.of(MBlocks.GOLDEN_HERB_CROP.get(),MBlocks.WILD_GOLDEN_HERB.get(),MBlocks.GOLDEN_HERB_BLOCK.get());
    }


    protected LootTable.Builder wildCrop(Block block, Item crop, Item seeds, HolderLookup.RegistryLookup<Enchantment> registryLookup) {
        return LootTable.lootTable()
                .withPool(LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1.0F))
                        .add(LootItem.lootTableItem(crop))
                        .when(LootItemRandomChanceCondition.randomChance(0.2F))
                        .when(CanItemPerformAbility.canItemPerformAbility(ItemAbilities.SHEARS_HARVEST).invert()))
                .withPool(LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1.0F))
                        .add(AlternativesEntry.alternatives(
                                LootItem.lootTableItem(block)
                                        .when(CanItemPerformAbility.canItemPerformAbility(ItemAbilities.SHEARS_HARVEST)),
                                LootItem.lootTableItem(seeds)
                                        .apply(ApplyExplosionDecay.explosionDecay())
                                        .apply(ApplyBonusCount.addUniformBonusCount(registryLookup.getOrThrow(Enchantments.FORTUNE), 2)))));
    }
}
