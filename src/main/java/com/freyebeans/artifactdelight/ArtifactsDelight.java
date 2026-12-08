package com.freyebeans.artifactdelight;

import artifacts.registry.ModItems;
import com.freyebeans.artifactdelight.registry.MBlocks;
import com.freyebeans.artifactdelight.registry.MItems;
import com.freyebeans.artifactdelight.registry.MLootModifiers;
import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import org.slf4j.Logger;
import vectorwing.farmersdelight.common.registry.ModCreativeTabs;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(ArtifactsDelight.MODID)
public class ArtifactsDelight {
    // Define mod id in a common place for everything to reference
    public static final String MODID = "artifactdelight";
    // Directly reference a slf4j logger
    public static final Logger LOGGER = LogUtils.getLogger();



    // The constructor for the mod class is the first code that is run when your mod is loaded.
    // FML will recognize some parameter types like IEventBus or ModContainer and pass them in automatically.
    public ArtifactsDelight(IEventBus modEventBus, ModContainer modContainer) {
        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);

        // Register ourselves for server and other game events we are interested in.
        // Note that this is necessary if and only if we want *this* class (ArtifactsDelight) to respond directly to events.
        // Do not add this line if there are no @SubscribeEvent-annotated functions in this class, like onServerStarting() below.
        NeoForge.EVENT_BUS.register(this);

        MBlocks.register(modEventBus);
        MItems.register(modEventBus);
        MLootModifiers.register(modEventBus);

        // Register the item to a creative tab
        modEventBus.addListener(this::addCreative);

        // Register our mod's ModConfigSpec so that FML can create and load the config file for us
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(FMLCommonSetupEvent event) {

    }

    // Add the example block item to the building blocks tab
    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == ModItems.CREATIVE_TAB.getKey()) {
            event.accept(MItems.ENDLESS_MINCED_BEEF);
            event.accept(MItems.BOUNDLESS_BEEF_PATTY);
            event.accept(MItems.GOLDEN_HERB);
            event.accept(MItems.GOLDEN_SEEDS);
            event.accept(MItems.REGENERATING_MEATLOAF);
            event.accept(MItems.EMPTY_REGENERATING_MEATLOAF);
            event.accept(MItems.NEVER_ENDING_PASTA_WITH_MEATBALLS);
        }
        if (event.getTab() == ModCreativeTabs.TAB_FARMERS_DELIGHT.get()) {
            event.accept(MItems.ENDLESS_MINCED_BEEF);
            event.accept(MItems.BOUNDLESS_BEEF_PATTY);
            event.accept(MItems.INFINITY_SAUCE);
            event.accept(MItems.GOLDEN_SEEDS);
            event.accept(MItems.GOLDEN_HERB);
            event.accept(MItems.GOLDEN_HERB_BLOCK);
            event.accept(MItems.CHOPPED_GOLD_LEAF);
            event.accept(MItems.REGENERATING_MEATLOAF);
            event.accept(MItems.EMPTY_REGENERATING_MEATLOAF);
            event.accept(MItems.MEATLOAF);
            event.accept(MItems.MEATLOAF_PLATE);
            event.accept(MItems.NEVER_ENDING_PASTA_WITH_MEATBALLS);
            event.accept(MItems.WILD_GOLDEN_HERBS);
        }
    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        // Do something when the server starts
    }
}
