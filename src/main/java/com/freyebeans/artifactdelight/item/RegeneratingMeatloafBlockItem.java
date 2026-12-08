package com.freyebeans.artifactdelight.item;

import artifacts.Artifacts;
import net.minecraft.ChatFormatting;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.block.Block;
import vectorwing.farmersdelight.common.item.PlaceableItem;

import java.util.ArrayList;
import java.util.List;

public class RegeneratingMeatloafBlockItem extends PlaceableItem {
    public RegeneratingMeatloafBlockItem(Block block, Properties properties) {
        super(block, properties);
    }

    public void appendHoverText(ItemStack stack, TooltipContext tooltipContext, List<Component> tooltipList, TooltipFlag tooltipFlag) {
        super.appendHoverText(stack, tooltipContext, tooltipList, tooltipFlag);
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
}
