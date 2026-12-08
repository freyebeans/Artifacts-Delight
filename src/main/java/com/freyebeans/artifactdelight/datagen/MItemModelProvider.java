package com.freyebeans.artifactdelight.datagen;

import com.freyebeans.artifactdelight.ArtifactsDelight;
import com.freyebeans.artifactdelight.registry.MBlocks;
import com.freyebeans.artifactdelight.registry.MItems;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class MItemModelProvider extends ItemModelProvider {
    public MItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, ArtifactsDelight.MODID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        basicItem(MItems.BOUNDLESS_BEEF_PATTY.get());
        basicItem(MItems.ENDLESS_MINCED_BEEF.get());
        basicItem(MItems.INFINITY_SAUCE.get());
        basicItem(MItems.GOLDEN_HERB.get());
        basicItem(MItems.GOLDEN_SEEDS.get());
        basicItem(MItems.CHOPPED_GOLD_LEAF.get());
        basicItem(MItems.MEATLOAF.get());
        basicItem(MItems.MEATLOAF_PLATE.get());
        basicItem(MItems.REGENERATING_MEATLOAF.get());
        basicItem(MItems.NEVER_ENDING_PASTA_WITH_MEATBALLS.get());
        basicItem(MItems.EMPTY_REGENERATING_MEATLOAF.get());
        withExistingParent(MItems.WILD_GOLDEN_HERBS.getRegisteredName(),"item/generated").texture("layer0", MBlocks.WILD_GOLDEN_HERB.getId().withPrefix(BLOCK_FOLDER+"/"));
    }
}
