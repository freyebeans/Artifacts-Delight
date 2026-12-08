package com.freyebeans.artifactdelight;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.common.ModConfigSpec;

// An example config class. This is not required, but it's a good idea to have one to keep your config organized.
// Demonstrates how to use Neo's config APIs
public class Config {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.BooleanValue ENDLESS_MINCED_BEEF_ENABLED = BUILDER
            .comment("Should the minced beef be endless?")
            .define("endlessMincedBeefEnabled", true);

    public static final ModConfigSpec.BooleanValue BOUNDLESS_BEEF_PATTY_ENABLED = BUILDER
            .comment("Should the beef patty be boundless?")
            .define("boundlessBeefPattyEnabled", true);

    public static final ModConfigSpec.BooleanValue NEVER_ENDING_PASTA_WITH_MEATBALLS_ENABLED = BUILDER
            .comment("Should the pasta bowl be Never Ending?")
            .define("neverEndingEnabled", true);

    public static final ModConfigSpec.BooleanValue INFINITE_SAUCE_ENABLED = BUILDER
            .comment("Should the sauce be infinite")
            .define("infinitySauceEnabled", true);

    public static final ModConfigSpec.IntValue ENDLESS_MINCED_BEEF_COOLDOWN = BUILDER
            .comment("How long should the cooldown on the minced beef be?")
            .defineInRange("endlessMincedBeefCooldown", 8, 0, Integer.MAX_VALUE);

    public static final ModConfigSpec.IntValue BOUNDLESS_BEEF_PATTY_COOLDOWN = BUILDER
            .comment("How long should the cooldown on the beef patty be?")
            .defineInRange("boundlessBeefPattyCooldown", 8, 0, Integer.MAX_VALUE);

    public static final ModConfigSpec.IntValue NEVER_ENDING_PASTA_WITH_MEATBALLS_COOLDOWN = BUILDER
            .comment("How long should the cooldown on the Never Ending pasta be?")
            .defineInRange("neverEndingCooldown", 22, 0, Integer.MAX_VALUE);

    public static final ModConfigSpec.IntValue INFINITE_SAUCE_COOLDOWN = BUILDER
            .comment("How long should the cooldown on the sauce of infinity be?")
            .defineInRange("infinitySauceCooldown", 4, 0, Integer.MAX_VALUE);

    static final ModConfigSpec SPEC = BUILDER.build();

    private static boolean validateItemName(final Object obj) {
        return obj instanceof String itemName && BuiltInRegistries.ITEM.containsKey(ResourceLocation.parse(itemName));
    }
}
