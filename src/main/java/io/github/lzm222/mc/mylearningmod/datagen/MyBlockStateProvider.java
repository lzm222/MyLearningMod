package io.github.lzm222.mc.mylearningmod.datagen;

import io.github.lzm222.mc.mylearningmod.MyBlocks;
import io.github.lzm222.mc.mylearningmod.MyLearningMod;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class MyBlockStateProvider extends BlockStateProvider {
    MyBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, MyLearningMod.MODID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        simpleBlock(MyBlocks.MAGICAL_COPPER_ORE.get());
    }
}
