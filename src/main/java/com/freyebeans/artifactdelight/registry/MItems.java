package com.freyebeans.artifactdelight.registry;

import artifacts.item.EverlastingFoodItem;
import com.freyebeans.artifactdelight.ArtifactsDelight;
import com.freyebeans.artifactdelight.Config;
import com.freyebeans.artifactdelight.item.EmptyMeatloafBlockItem;
import com.freyebeans.artifactdelight.item.EverlastingConsumableItem;
import com.freyebeans.artifactdelight.item.RegeneratingMeatloafBlockItem;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.*;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import vectorwing.farmersdelight.common.FoodValues;
import vectorwing.farmersdelight.common.item.ConsumableItem;
import vectorwing.farmersdelight.common.item.PlaceableItem;

public class MItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(ArtifactsDelight.MODID);

    public static final DeferredItem<Item> ENDLESS_MINCED_BEEF = ITEMS.register("endless_minced_beef", () -> new EverlastingFoodItem(FoodValues.MINCED_BEEF, Config.ENDLESS_MINCED_BEEF_COOLDOWN, Config.ENDLESS_MINCED_BEEF_ENABLED));

    public static final DeferredItem<Item> BOUNDLESS_BEEF_PATTY = ITEMS.register("boundless_beef_patty", () -> new EverlastingFoodItem(FoodValues.BEEF_PATTY, Config.BOUNDLESS_BEEF_PATTY_COOLDOWN, Config.BOUNDLESS_BEEF_PATTY_ENABLED));

    public static final DeferredItem<Item> INFINITY_SAUCE = ITEMS.register("infinity_sauce", () -> new EverlastingConsumableItem((new Item.Properties())
            .food((new FoodProperties.Builder())
                    .nutrition(0)
                    .saturationModifier(10)
                    .alwaysEdible()
                    .effect(() -> new MobEffectInstance(MobEffects.HUNGER, 1, 0, false, false), 0.7f)
                    .build())
            .craftRemainder(Items.BOWL),
            Config.INFINITE_SAUCE_COOLDOWN, Config.INFINITE_SAUCE_ENABLED));

    public static final DeferredItem<Item> GOLDEN_SEEDS = ITEMS.register("golden_seeds", () -> new ItemNameBlockItem(MBlocks.GOLDEN_HERB_CROP.get(),(new Item.Properties())
            .rarity(Rarity.RARE)
            .fireResistant()
            .component(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true)));

    public static final DeferredItem<Item> WILD_GOLDEN_HERBS = ITEMS.register("wild_golden_herbs", () -> new BlockItem(MBlocks.WILD_GOLDEN_HERB.get(),(new Item.Properties())
            .rarity(Rarity.RARE)
            .fireResistant()));

    public static final DeferredItem<Item> GOLDEN_HERB = ITEMS.register("golden_herb", () -> new Item((new Item.Properties())
            .rarity(Rarity.RARE)
            .fireResistant()
            .component(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true)));

    public static final DeferredItem<Item> CHOPPED_GOLD_LEAF = ITEMS.register("chopped_gold_leaf", () -> new Item((new Item.Properties())
            .rarity(Rarity.RARE)
            .fireResistant()
            .component(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true)));

    public static final DeferredItem<Item> MEATLOAF = ITEMS.register("meatloaf", () -> new PlaceableItem(MBlocks.MEATLOAF_BLOCK.get(), (new Item.Properties())
            .stacksTo(1)));

    public static final DeferredItem<Item> MEATLOAF_PLATE = ITEMS.register("meatloaf_plate", () -> new ConsumableItem((new Item.Properties())
            .food((new FoodProperties.Builder())
                    .nutrition(7)
                    .saturationModifier(0.6f)
                    .effect(() -> FoodValues.nourishment(FoodValues.SHORT_DURATION), 1.0f)
                    .build())
            .craftRemainder(Items.BOWL), true));

    public static final DeferredItem<Item> REGENERATING_MEATLOAF = ITEMS.register("regenerating_meatloaf", () -> new RegeneratingMeatloafBlockItem(MBlocks.REGENERATING_MEATLOAF_BLOCK.get(), (new Item.Properties())
            .rarity(Rarity.RARE)
            .fireResistant()
            .stacksTo(1)));

    public static final DeferredItem<Item> EMPTY_REGENERATING_MEATLOAF = ITEMS.register("regenerating_meatloaf_plate", () -> new EmptyMeatloafBlockItem(MBlocks.REGENERATING_MEATLOAF_BLOCK.get(), (new Item.Properties())
            .rarity(Rarity.RARE)
            .fireResistant()
            .stacksTo(1)));

    public static final DeferredItem<Item> NEVER_ENDING_PASTA_WITH_MEATBALLS = ITEMS.register("never_ending_pasta_with_meatballs", () -> new EverlastingConsumableItem(FoodValues.PASTA_WITH_MEATBALLS, Config.NEVER_ENDING_PASTA_WITH_MEATBALLS_COOLDOWN, Config.NEVER_ENDING_PASTA_WITH_MEATBALLS_ENABLED));

    public static final DeferredItem<Item> GOLDEN_HERB_BLOCK = ITEMS.register("golden_herb_block", () -> new BlockItem(MBlocks.GOLDEN_HERB_BLOCK.get(),(new Item.Properties())
            .rarity(Rarity.RARE)
            .fireResistant()
            .component(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true)));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
