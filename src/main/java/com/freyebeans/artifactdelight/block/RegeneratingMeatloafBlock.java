package com.freyebeans.artifactdelight.block;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

import java.util.function.Supplier;

public class RegeneratingMeatloafBlock extends MeatloafBlock {

    public RegeneratingMeatloafBlock(Properties properties, Supplier<Item> servingItem, VoxelShape[] feastShapes, @Nullable VoxelShape containerShape) {
        super(properties, servingItem, feastShapes, containerShape);
    }

    public int getServings(BlockState state) {
        return state.getValue(getServingsProperty());
    }


    public final boolean isFull(BlockState state) {
        return getServings(state) >= getMaxServings();
    }

    protected boolean isRandomlyTicking(BlockState state) {
        return !isFull(state);
    }

    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (level.isAreaLoaded(pos, 1)) {
            int i = getServings(state);
            if (i < getMaxServings()) {
                //float f = getGrowthSpeed(state, level, pos);
                //if (CommonHooks.canCropGrow(level, pos, state, random.nextInt((int)(25.0F / f) + 1) == 0)) {
                if (random.nextInt(0,7 - i) != 0) {
                    level.setBlock(pos, state.setValue(getServingsProperty(), i + 1), 2);
                    //CommonHooks.fireCropGrowPost(level, pos, state);
                }
            }
        }
    }
}
