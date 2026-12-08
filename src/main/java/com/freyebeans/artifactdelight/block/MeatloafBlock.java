package com.freyebeans.artifactdelight.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;
import vectorwing.farmersdelight.common.block.RotatedFeastBlock;
import vectorwing.farmersdelight.common.utility.ShapeUtils;

import java.util.function.Supplier;

public class MeatloafBlock extends RotatedFeastBlock {
    public static final VoxelShape[] MEATLOAF_SHAPES = new VoxelShape[] {
            box(4,1,6,12,3,12),
            box(4,1,10,12,7,14),
            box(4,1,8,12,7,14),
            box(4,1,6,12,7,14),
            box(4,1,4,12,7,14),
            box(4,1,2,12,7,14)
    };

    public static final IntegerProperty LOAF_SERVINGS = IntegerProperty.create("servings",0,6);
    protected static final VoxelShape PLATE_SHAPE = Block.box(1.0D, 0.0D, 1.0D, 15.0D, 2.0D, 15.0D);
    //protected static final VoxelShape LOAF_SHAPE_Z = Shapes.joinUnoptimized(PLATE_SHAPE, Block.box(4.0D, 2.0D, 2.0D, 12.0D, 8.0D, 14.0D), BooleanOp.OR);
    //protected static final VoxelShape LOAF_SHAPE_X = Shapes.joinUnoptimized(PLATE_SHAPE, Block.box(2.0D, 2.0D, 4.0D, 14.0D, 8.0D, 12.0D), BooleanOp.OR);
    private final VoxelShape[][] combinedShapes;

    public MeatloafBlock(Properties properties, Supplier<Item> servingItem, VoxelShape[] feastShapes, @Nullable VoxelShape containerShape) {
        super(properties, servingItem, true, feastShapes, containerShape);
        this.combinedShapes = containerShape == null ? ShapeUtils.buildRotatedFoodShapes(feastShapes) : ShapeUtils.buildPlatedFoodShapes(feastShapes, containerShape);
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return this.combinedShapes[(Integer)state.getValue(LOAF_SERVINGS)][((Direction)state.getValue(FACING)).get2DDataValue()];
    }

    @Override
    public IntegerProperty getServingsProperty() {
        return LOAF_SERVINGS;
    }

    @Override
    public int getMaxServings() {
        return 6;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, LOAF_SERVINGS);
    }
}
