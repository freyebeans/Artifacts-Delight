package com.freyebeans.artifactdelight.registry.busless;

import com.freyebeans.artifactdelight.ArtifactsDelight;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.loot.LootTable;

public class MLootTables {

    public static final ResourceKey<LootTable> SNIFFER_GIFT = register("inject/gameplay/sniffer_digging");
    public static final ResourceKey<LootTable> DUNGEON_CHEST = register("inject/chests/simple_dungeon");
    public static final ResourceKey<LootTable> RARE_RUINS = register("inject/archaeology/trail_ruins_rare");

    private static ResourceKey<LootTable> register(String id) {
        return ResourceKey.create(Registries.LOOT_TABLE, ResourceLocation.fromNamespaceAndPath(ArtifactsDelight.MODID,id));
    }
}
