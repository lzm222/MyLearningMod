package io.github.lzm222.mc.mylearningmod.datagen;

import io.github.lzm222.mc.mylearningmod.MyLearningMod;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.concurrent.CompletableFuture;

@EventBusSubscriber(modid= MyLearningMod.MODID)
public class DataGen {
    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput output = generator.getPackOutput();
        ExistingFileHelper existingFileHelper = event.getExistingFileHelper();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();

        generator.addProvider(
                event.includeServer(),
                new MyRecipeProvider(output, lookupProvider)
        );

        generator.addProvider(
                event.includeClient(),
                new MyBlockStateProvider(output, existingFileHelper)
        );

        generator.addProvider(
                event.includeClient(),
                new MyItemModelProvider(output, existingFileHelper)
        );

        generator.addProvider(
                event.includeClient(),
                new MyLanguageProvider(output)
        );

        // TODO 编写其他datagen
    }
}
