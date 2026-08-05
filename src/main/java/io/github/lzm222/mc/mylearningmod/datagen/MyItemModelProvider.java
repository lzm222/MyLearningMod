package io.github.lzm222.mc.mylearningmod.datagen;

import io.github.lzm222.mc.mylearningmod.MyItems;
import io.github.lzm222.mc.mylearningmod.MyLearningMod;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class MyItemModelProvider extends ItemModelProvider {
    public MyItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, MyLearningMod.MODID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        withExistingParent(MyItems.MAGICAL_COPPER_ORE_ITEM.getId().toString(), modLoc("block/magical_copper_ore"));
        basicItem(MyItems.RAW_MAGICAL_COPPER_ITEM.get());
        basicItem(MyItems.MAGICAL_COPPER_INGOT_ITEM.get());
    }
}
