package io.github.lzm222.mc.mylearningmod;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.*;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import static io.github.lzm222.mc.mylearningmod.MyLearningMod.MODID;

public class MyItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);

    public static final DeferredItem<BlockItem> MAGICAL_COPPER_ORE_ITEM = ITEMS.registerSimpleBlockItem("magical_copper_ore", MyBlocks.MAGICAL_COPPER_ORE);

    public static final DeferredItem<Item> RAW_MAGICAL_COPPER_ITEM = ITEMS.registerSimpleItem("raw_magical_copper");
    public static final DeferredItem<Item> MAGICAL_COPPER_INGOT_ITEM = ITEMS.registerSimpleItem("magical_copper_ingot");

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MY_TAB = CREATIVE_MODE_TABS.register("my_tab", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.mylearningmod"))
            .withTabsBefore(CreativeModeTabs.COMBAT)
            .icon(() -> RAW_MAGICAL_COPPER_ITEM.get().getDefaultInstance())
            .build());
    // Add the block items to the building blocks tab
    public static void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.NATURAL_BLOCKS) {
            event.insertAfter(
                    new ItemStack(Items.DEEPSLATE_COPPER_ORE),
                    MAGICAL_COPPER_ORE_ITEM.toStack(),
                    CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS
            );
        }
        if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            event.insertAfter(
                    new ItemStack(Items.COPPER_INGOT),
                    MAGICAL_COPPER_INGOT_ITEM.toStack(),
                    CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS
            );
            event.insertAfter(
                    new ItemStack(Items.RAW_COPPER),
                    RAW_MAGICAL_COPPER_ITEM.toStack(),
                    CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS
            );
        }
        if (event.getTabKey() == MY_TAB.getKey()) {
            event.accept(MAGICAL_COPPER_ORE_ITEM);
            event.accept(RAW_MAGICAL_COPPER_ITEM);
            event.accept(MAGICAL_COPPER_INGOT_ITEM);
        }
    }

}
