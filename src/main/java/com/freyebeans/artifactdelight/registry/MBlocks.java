package com.freyebeans.artifactdelight.registry;

import com.freyebeans.artifactdelight.ArtifactsDelight;
import com.freyebeans.artifactdelight.block.GoldHerbBlock;
import com.freyebeans.artifactdelight.block.MeatloafBlock;
import com.freyebeans.artifactdelight.block.RegeneratingMeatloafBlock;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.HayBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import vectorwing.farmersdelight.common.BlockShapes;
import vectorwing.farmersdelight.common.block.WildCropBlock;

public class MBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(ArtifactsDelight.MODID);

    public static final DeferredBlock<Block> GOLDEN_HERB_CROP = BLOCKS.register("golden_herbs", () -> new GoldHerbBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHEAT)
            .lightLevel((state) -> state.getValue(BlockStateProperties.AGE_5) + 1)));

    public static final DeferredBlock<Block> WILD_GOLDEN_HERB = BLOCKS.register("wild_golden_herbs", () -> new WildCropBlock(MobEffects.ABSORPTION,10,BlockBehaviour.Properties.ofFullCopy(Blocks.TALL_GRASS)
            .lightLevel((state) -> 4)));

    public static final DeferredBlock<Block> MEATLOAF_BLOCK = BLOCKS.register("meatloaf", () -> new MeatloafBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CAKE), MItems.MEATLOAF_PLATE,
            MeatloafBlock.MEATLOAF_SHAPES, BlockShapes.TRAY_SHAPE
    ));

    public static final DeferredBlock<Block> REGENERATING_MEATLOAF_BLOCK = BLOCKS.register("regenerating_meatloaf", () -> new RegeneratingMeatloafBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CAKE), MItems.MEATLOAF_PLATE,
            MeatloafBlock.MEATLOAF_SHAPES, BlockShapes.TRAY_SHAPE
    ));

    public static final DeferredBlock<RotatedPillarBlock> GOLDEN_HERB_BLOCK = BLOCKS.register("golden_herb_block", ()-> new HayBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.HAY_BLOCK)
            .lightLevel((state) -> 9)));

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
