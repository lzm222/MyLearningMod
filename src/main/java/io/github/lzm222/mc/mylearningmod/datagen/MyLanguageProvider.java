package io.github.lzm222.mc.mylearningmod.datagen;

import io.github.lzm222.mc.mylearningmod.MyBlocks;
import io.github.lzm222.mc.mylearningmod.MyItems;
import io.github.lzm222.mc.mylearningmod.MyLearningMod;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

public class MyLanguageProvider extends LanguageProvider {
    public MyLanguageProvider(PackOutput output) {
        super(output, MyLearningMod.MODID, "zh_cn");
    }

    @Override
    protected void addTranslations() {
        addBlock(MyBlocks.MAGICAL_COPPER_ORE, "神秘铜矿");
        addItem(MyItems.RAW_MAGICAL_COPPER_ITEM, "神秘粗铜");
        addItem(MyItems.MAGICAL_COPPER_INGOT_ITEM, "神秘铜锭");

        add("itemGroup.mylearningmod", "My Learning Mod");

        add("mylearningmod.configuration.title", "My Learning Mod Configs");
        add("mylearningmod.configuration.section.mylearningmod.common.toml", "My Learning Mod Configs");
        add("mylearningmod.configuration.section.mylearningmod.common.toml.title", "My Learning Mod Configs");
        add("mylearningmod.configuration.enabled",  "是否启用模组(目前还没啥用...)");
    }
}
