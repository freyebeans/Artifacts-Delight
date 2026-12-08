package com.freyebeans.artifactdelight.datagen;

import com.freyebeans.artifactdelight.ArtifactsDelight;
import com.freyebeans.artifactdelight.registry.MBlocks;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.client.model.generators.ConfiguredModel;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.client.model.generators.ModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;
import vectorwing.farmersdelight.common.block.FeastBlock;

import java.util.function.Function;

public class MBlockStateProvider extends BlockStateProvider {
    public MBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, ArtifactsDelight.MODID, exFileHelper);
    }

    public static final String BLOCK_FOLDER = ModelProvider.BLOCK_FOLDER+"/";

    @Override
    protected void registerStatesAndModels() {
        makeCrop((CropBlock) MBlocks.GOLDEN_HERB_CROP.get(), "golden_herbs_stage","golden_herbs_stage", BlockStateProperties.AGE_5);
        cross(MBlocks.WILD_GOLDEN_HERB);
        axisBlockWithItem(MBlocks.GOLDEN_HERB_BLOCK);
        feastBlock((FeastBlock) MBlocks.REGENERATING_MEATLOAF_BLOCK.get());
        feastBlock((FeastBlock) MBlocks.MEATLOAF_BLOCK.get());
    }

    public void makeCrop(CropBlock block, String modelName, String textureName, IntegerProperty property) {
        Function<BlockState, ConfiguredModel[]> function = state -> states(state, block, modelName, textureName, property);

        getVariantBuilder(block).forAllStates(function);
    }

    private ConfiguredModel[] states(BlockState state, CropBlock block, String modelName, String textureName, IntegerProperty property) {
        ConfiguredModel[] models = new ConfiguredModel[1];
        models[0] = new ConfiguredModel(models().crop(modelName + state.getValue(property),
                ResourceLocation.fromNamespaceAndPath(ArtifactsDelight.MODID, "block/" + textureName + state.getValue(property))).renderType("cutout"));

        return models;
    }

    private void blockWithItem(DeferredBlock<?> block) {
        simpleBlockWithItem(block.get(),cubeAll(block.get()));
    }

    private void blockWithItemExisting(DeferredBlock<?> block) {
        ModelFile model = models().getExistingFile(block.getId());
        simpleBlockWithItem(block.get(),model);
    }

    private void directionalBlockWithItem(DeferredBlock<?> block) {
        ModelFile model = models().getExistingFile(block.getId());
        simpleBlockItem(block.get(),model);
        horizontalBlock(block.get(),model,0);
    }

    private void axisBlockWithItem(DeferredBlock<RotatedPillarBlock> block) {
        var model = models().cubeColumn(block.getRegisteredName(),block.getId().withPrefix(BLOCK_FOLDER).withSuffix("_side"),block.getId().withPrefix(BLOCK_FOLDER).withSuffix("_end"));
        var modelh = models().cubeColumnHorizontal(block.getRegisteredName(),block.getId().withPrefix(BLOCK_FOLDER).withSuffix("_side"),block.getId().withPrefix(BLOCK_FOLDER).withSuffix("_end"));
        axisBlock(block.get(),model,modelh);
        simpleBlockItem(block.get(),model);
    }


    public void feastBlock(FeastBlock block) {
        String blockname = BuiltInRegistries.BLOCK.getKey(block).getPath();
        getVariantBuilder(block)
                .forAllStates(state -> {
                    IntegerProperty servingsProperty = block.getServingsProperty();
                    int servings = state.getValue(servingsProperty);

                    String suffix = "_stage" + (block.getMaxServings() - servings);

                    if (servings == 0) {
                        suffix = block.hasLeftovers ? "_leftover" : "_stage" + (servingsProperty.getPossibleValues().toArray().length - 2);
                    }

                    return ConfiguredModel.builder()
                            .modelFile(models().getExistingFile(ResourceLocation.fromNamespaceAndPath(ArtifactsDelight.MODID,blockname + suffix)))
                            .rotationY(((int) state.getValue(FeastBlock.FACING).toYRot() + 180) % 360)
                            .build();
                });
    }

    private void cross(DeferredBlock<?> block) {
        simpleBlock(block.get(), models().cross(block.getRegisteredName(),block.getId().withPrefix(BLOCK_FOLDER)).renderType("cutout"));

    }
}
