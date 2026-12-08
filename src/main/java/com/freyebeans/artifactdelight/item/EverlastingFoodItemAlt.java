package com.freyebeans.artifactdelight.item;

import artifacts.item.ArtifactItem;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import java.util.function.Supplier;

public class EverlastingFoodItemAlt extends ArtifactItem {
    private final Supplier<Integer> eatingCooldown;
    private final Supplier<Boolean> isEnabled;

    public EverlastingFoodItemAlt(Item.Properties properties, Supplier<Integer> eatingCooldown, Supplier<Boolean> isEnabled) {
        super(properties);
        this.eatingCooldown = eatingCooldown;
        this.isEnabled = isEnabled;
    }

    public boolean isCosmetic() {
        return !(Boolean)this.isEnabled.get();
    }

    protected String getTooltipItemName() {
        return "everlasting_food";
    }

    public ItemStack finishUsingItem(ItemStack stack, Level world, LivingEntity entity) {
        if (stack.has(DataComponents.FOOD)) {
            entity.eat(world, stack.copy());
            if ((Integer)this.eatingCooldown.get() > 0 && !entity.level().isClientSide() && entity instanceof Player) {
                Player player = (Player)entity;
                player.getCooldowns().addCooldown(this, (Integer)this.eatingCooldown.get() * 20);
            }
        }

        return stack;
    }

    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        return !(Boolean)this.isEnabled.get() ? InteractionResultHolder.pass(player.getItemInHand(hand)) : super.use(level, player, hand);
    }
}
