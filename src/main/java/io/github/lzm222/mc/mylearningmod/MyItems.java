package io.github.lzm222.mc.mylearningmod;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.*;
import net.neoforged.bus.api.IEventBus;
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
    public static final CreativeModeTab.TabVisibility DEFAULT_VISIBILITY = CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS;

    public static void addCreative(BuildCreativeModeTabContentsEvent event) {
        // 将物品添加到创造物品栏
        final ResourceKey<CreativeModeTab> key = event.getTabKey();
        if (key == CreativeModeTabs.NATURAL_BLOCKS) {
            event.insertAfter(
                    new ItemStack(Items.DEEPSLATE_COPPER_ORE),
                    MAGICAL_COPPER_ORE_ITEM.toStack(),
                    DEFAULT_VISIBILITY
            );
        }
        if (key == CreativeModeTabs.INGREDIENTS) {
            event.insertAfter(
                    new ItemStack(Items.COPPER_INGOT),
                    MAGICAL_COPPER_INGOT_ITEM.toStack(),
                    DEFAULT_VISIBILITY
            );
            event.insertAfter(
                    new ItemStack(Items.RAW_COPPER),
                    RAW_MAGICAL_COPPER_ITEM.toStack(),
                    DEFAULT_VISIBILITY
            );
        }
        if (key == MY_TAB.getKey()) {
            event.accept(MAGICAL_COPPER_ORE_ITEM);
            event.accept(RAW_MAGICAL_COPPER_ITEM);
            event.accept(MAGICAL_COPPER_INGOT_ITEM);
        }
    }

    public static void register(IEventBus bus) {
        // 注册到总线
        ITEMS.register(bus);
        CREATIVE_MODE_TABS.register(bus);
        bus.addListener(MyItems::addCreative);
    }
}
