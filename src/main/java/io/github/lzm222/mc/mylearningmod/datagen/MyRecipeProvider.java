package io.github.lzm222.mc.mylearningmod.datagen;

import io.github.lzm222.mc.mylearningmod.MyItems;
import io.github.lzm222.mc.mylearningmod.Utils;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.concurrent.CompletableFuture;

public class MyRecipeProvider extends RecipeProvider {

    public MyRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider);
    }

    @Override
    protected void buildRecipes(RecipeOutput output) {
        SimpleCookingRecipeBuilder
                .smelting(
                        Ingredient.of(MyItems.RAW_MAGICAL_COPPER_ITEM),
                        RecipeCategory.MISC,
                        MyItems.MAGICAL_COPPER_INGOT_ITEM,
                        0.7f,
                        200
                )
                .unlockedBy("has_raw_magical_copper", has(MyItems.RAW_MAGICAL_COPPER_ITEM))
                .save(output, getCookingId("raw_magical_copper", CookingWay.Smelting));
        SimpleCookingRecipeBuilder
                .blasting(
                        Ingredient.of(MyItems.RAW_MAGICAL_COPPER_ITEM),
                        RecipeCategory.MISC,
                        MyItems.MAGICAL_COPPER_INGOT_ITEM,
                        0.7f,
                        100
                )
                .unlockedBy("has_raw_magical_copper", has(MyItems.RAW_MAGICAL_COPPER_ITEM))
                .save(output, getCookingId("raw_magical_copper", CookingWay.Blasting));
        SimpleCookingRecipeBuilder
                .smelting(
                        Ingredient.of(MyItems.MAGICAL_COPPER_ORE_ITEM),
                        RecipeCategory.MISC,
                        MyItems.MAGICAL_COPPER_INGOT_ITEM,
                        0.7f,
                        200
                )
                .unlockedBy("has_magical_copper_ore", has(MyItems.MAGICAL_COPPER_ORE_ITEM))
                .save(output, getCookingId("magical_copper_ore", CookingWay.Smelting));
        SimpleCookingRecipeBuilder
                .blasting(
                        Ingredient.of(MyItems.MAGICAL_COPPER_ORE_ITEM),
                        RecipeCategory.MISC,
                        MyItems.MAGICAL_COPPER_INGOT_ITEM,
                        0.7f,
                        100
                )
                .unlockedBy("has_magical_copper_ore", has(MyItems.MAGICAL_COPPER_ORE_ITEM))
                .save(output, getCookingId("magical_copper_ore", CookingWay.Blasting));

    }

    private String getCookingId(String ingredient, CookingWay way) {
        String ws = "";
        switch (way) {
            case Blasting ->  ws = "blasting";
            case Smelting -> ws = "smelting";
        }
        return Utils.IDForm("%s_%s".formatted(ws, ingredient));
    }

    enum CookingWay {
        Smelting,
        Blasting
    }
}
