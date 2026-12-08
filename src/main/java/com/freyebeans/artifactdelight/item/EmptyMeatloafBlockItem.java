package com.freyebeans.artifactdelight.item;

import artifacts.Artifacts;
import com.freyebeans.artifactdelight.block.RegeneratingMeatloafBlock;
import net.minecraft.ChatFormatting;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemNameBlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import vectorwing.farmersdelight.common.utility.TextUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class EmptyMeatloafBlockItem extends ItemNameBlockItem {
    public EmptyMeatloafBlockItem(Block block, Properties properties) {
        super(block, properties);
    }

    @Override
    protected BlockState getPlacementState(BlockPlaceContext context) {
        BlockState blockstate = this.getBlock().getStateForPlacement(context).setValue(RegeneratingMeatloafBlock.LOAF_SERVINGS,0);
        return blockstate != null && this.canPlace(context, blockstate) ? blockstate : null;
    }

    public void appendHoverText(ItemStack stack, TooltipContext tooltipContext, List<Component> tooltipList, TooltipFlag tooltipFlag) {
        tooltipList.add(TextUtils.PLACEABLE);
        if ((Boolean) Artifacts.CONFIG.client.showTooltips.get()) {
            List<MutableComponent> tooltip = new ArrayList();
            this.addTooltip(tooltip);
            tooltip.forEach((line) -> tooltipList.add(line.withStyle(ChatFormatting.GRAY)));
        }

    }

    protected void addTooltip(List<MutableComponent> tooltip) {
        this.addEffectsTooltip(tooltip);
    }

    protected void addEffectsTooltip(List<MutableComponent> tooltip) {
        tooltip.add(Component.translatable("%s.tooltip.item.%s".formatted("artifactdelight", this.getTooltipItemName())));
    }

    protected String getTooltipItemName() {
        return BuiltInRegistries.ITEM.getKey(this).getPath();
    }

    @Override
    public void registerBlocks(Map<Block, Item> blockToItemMap, Item item) {
        if (blockToItemMap.containsKey(getBlock())) {
            return;
        }
        super.registerBlocks(blockToItemMap,item);
    }

}
