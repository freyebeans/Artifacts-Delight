package com.freyebeans.artifactdelight.item;

import net.minecraft.network.chat.Component;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import vectorwing.farmersdelight.common.Configuration;
import vectorwing.farmersdelight.common.utility.TextUtils;

import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;

public class EverlastingConsumableItem extends EverlastingFoodItemAlt {

    public EverlastingConsumableItem(Item.Properties properties, Supplier<Integer> eatingCooldown, Supplier<Boolean> isEnabled) {
        super(properties, eatingCooldown, isEnabled);
    }

    public EverlastingConsumableItem(FoodProperties food, Supplier<Integer> eatingCooldown, Supplier<Boolean> isEnabled) {
        super((new Item.Properties()).food(food), eatingCooldown, isEnabled);
    }


    @Override
    public void appendHoverText(ItemStack stack, TooltipContext tooltipContext, List<Component> tooltipList, TooltipFlag tooltipFlag) {
        super.appendHoverText(stack, tooltipContext, tooltipList, tooltipFlag);
        if (Configuration.ENABLE_FOOD_EFFECT_TOOLTIP.get()) {
            Objects.requireNonNull(tooltipList);
            TextUtils.addFoodEffectTooltip(stack, tooltipList::add, 1.0F, tooltipContext.tickRate());
        }
    }

    @Override
    public boolean isCosmetic() {
        return false;
    }
}
