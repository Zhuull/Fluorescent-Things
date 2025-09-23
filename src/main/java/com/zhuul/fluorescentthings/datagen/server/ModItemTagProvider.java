package com.zhuul.fluorescentthings.datagen.server;

import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.utils.ModTags;
import com.zhuul.fluorescentthings.init.ModBlocks;
import com.zhuul.fluorescentthings.init.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends ItemTagsProvider {

    public ModItemTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, CompletableFuture<TagLookup<Block>> blockTags) {
        super(output, lookupProvider, blockTags, FluorescentThings.MOD_ID);
    }

    @Override
    protected void addTags(HolderLookup.@NotNull Provider provider) {
        tag(ModTags.Items.TRANSFORMABLE_ITEMS).add(
                ModItems.AUTUNITE_DUST.get(),
                ModItems.SCHEELITE_DUST.get(),
                ModItems.AGRELLITE_DUST.get(),
                ModItems.WERNERITE_DUST.get(),
                ModItems.AUTUNITE_GEM.get(),
                ModItems.SCHEELITE_GEM.get(),
                ModItems.AGRELLITE_GEM.get(),
                ModItems.WERNERITE_GEM.get()
        );
        tag(ModTags.Items.MINERAL_REPAIRABLE).add(
                ModItems.AUTUNITE_GEM.get(),
                ModItems.SCHEELITE_GEM.get(),
                ModItems.AGRELLITE_GEM.get(),
                ModItems.WERNERITE_GEM.get()
        );
        tag(ModTags.Items.MINERAL_GEM).add(
                ModItems.AUTUNITE_GEM.get(),
                ModItems.SCHEELITE_GEM.get(),
                ModItems.AGRELLITE_GEM.get(),
                ModItems.WERNERITE_GEM.get()
        );
        tag(ModTags.Items.MINERAL_DUST).add(
                ModItems.AUTUNITE_DUST.get(),
                ModItems.SCHEELITE_DUST.get(),
                ModItems.AGRELLITE_DUST.get(),
                ModItems.WERNERITE_DUST.get()
        );
        tag(ModTags.Items.MINERAL_BLOCK).add(
                ModBlocks.AUTUNITE_BLOCK.asItem(),
                ModBlocks.SCHEELITE_BLOCK.asItem(),
                ModBlocks.AGRELLITE_BLOCK.asItem(),
                ModBlocks.WERNERITE_BLOCK.asItem()
        );
        tag(ItemTags.LOGS).add(
                ModBlocks.FLUORESCENT_WOOD.asItem()
        );
        tag(ItemTags.PLANKS).add(
                ModBlocks.FLUORESCENT_PLANKS.asItem()
        );
        tag(ItemTags.SLABS).add(
                ModBlocks.FLUORESCENT_SLAB.asItem(),
                ModBlocks.FLUORESCENT_BRICK_SLAB.asItem(),
                ModBlocks.FLUORESCENT_COBBLESTONE_SLAB.asItem(),
                ModBlocks.FLUORESCENT_SMOOTH_STONE_SLAB.asItem(),
                ModBlocks.FLUORESCENT_WOOD_SLAB.asItem()
        );
        tag(ItemTags.WOODEN_SLABS).add(
                ModBlocks.FLUORESCENT_WOOD_SLAB.asItem()
        );
        tag(ItemTags.WOODEN_STAIRS).add(
                ModBlocks.FLUORESCENT_WOOD_STAIRS.asItem()
        );
        tag(ItemTags.STAIRS).add(
                ModBlocks.FLUORESCENT_STAIRS.asItem(),
                ModBlocks.FLUORESCENT_COBBLESTONE_STAIRS.asItem(),
                ModBlocks.FLUORESCENT_BRICK_STAIRS.asItem(),
                ModBlocks.FLUORESCENT_SMOOTH_STONE_STAIRS.asItem(),
                ModBlocks.FLUORESCENT_WOOD_STAIRS.asItem()
        );
        tag(ItemTags.DOORS).add(
                ModBlocks.AUTUNITE_DOOR.asItem(),
                ModBlocks.SCHEELITE_DOOR.asItem(),
                ModBlocks.AGRELLITE_DOOR.asItem(),
                ModBlocks.WERNERITE_DOOR.asItem()
        );
        tag(ItemTags.TRAPDOORS).add(
                ModBlocks.AUTUNITE_TRAPDOOR.asItem(),
                ModBlocks.SCHEELITE_TRAPDOOR.asItem(),
                ModBlocks.AGRELLITE_TRAPDOOR.asItem(),
                ModBlocks.WERNERITE_TRAPDOOR.asItem()
        );
        tag(ItemTags.BUTTONS).add(
                ModBlocks.FLUORESCENT_WOOD_BUTTON.asItem(),
                ModBlocks.FLUORESCENT_STONE_BUTTON.asItem()
        );
        tag(ItemTags.STONE_BUTTONS).add(
                ModBlocks.FLUORESCENT_STONE_BUTTON.asItem()
        );
        tag(ItemTags.WOODEN_BUTTONS).add(
                ModBlocks.FLUORESCENT_WOOD_BUTTON.asItem()
        );
        tag(ItemTags.WOODEN_PRESSURE_PLATES).add(
                ModBlocks.FLUORESCENT_WOOD_PRESSURE_PLATE.asItem()
        );
        tag(ItemTags.SWORDS).add(
                ModItems.AUTUNITE_SWORD.get()
        );
        tag(ItemTags.PICKAXES).add(
                ModItems.AUTUNITE_PICKAXE.get()
        );
        tag(ItemTags.SHOVELS).add(
                ModItems.AUTUNITE_SHOVEL.get()
        );
        tag(ItemTags.AXES).add(
                ModItems.AUTUNITE_AXE.get()
        );
        tag(ItemTags.HOES).add(
                ModItems.AUTUNITE_HOE.get()
        );
        tag(ItemTags.BOW_ENCHANTABLE).add(
                ModItems.FLUORESCENT_BOW.get()
        );
        tag(ItemTags.ARMOR_ENCHANTABLE).add(
                ModItems.AUTUNITE_HELMET.get(),
                ModItems.SCHEELITE_HELMET.get(),
                ModItems.AGRELLITE_HELMET.get(),
                ModItems.WERNERITE_HELMET.get(),
                ModItems.AUTUNITE_CHESTPLATE.get(),
                ModItems.SCHEELITE_CHESTPLATE.get(),
                ModItems.AGRELLITE_CHESTPLATE.get(),
                ModItems.WERNERITE_CHESTPLATE.get(),
                ModItems.AUTUNITE_LEGGINGS.get(),
                ModItems.SCHEELITE_LEGGINGS.get(),
                ModItems.AGRELLITE_LEGGINGS.get(),
                ModItems.WERNERITE_LEGGINGS.get(),
                ModItems.AUTUNITE_BOOTS.get(),
                ModItems.SCHEELITE_BOOTS.get(),
                ModItems.AGRELLITE_BOOTS.get(),
                ModItems.WERNERITE_BOOTS.get(),
                ModItems.FLUONETHERITE_HELMET.get(),
                ModItems.FLUONETHERITE_CHESTPLATE.get(),
                ModItems.FLUONETHERITE_LEGGINGS.get(),
                ModItems.FLUONETHERITE_BOOTS.get()
        );
        tag(ItemTags.HEAD_ARMOR).add(
                ModItems.AUTUNITE_HELMET.get(),
                ModItems.SCHEELITE_HELMET.get(),
                ModItems.AGRELLITE_HELMET.get(),
                ModItems.WERNERITE_HELMET.get(),
                ModItems.FLUONETHERITE_HELMET.get()
        );
        tag(ItemTags.CHEST_ARMOR).add(
                ModItems.AUTUNITE_CHESTPLATE.get(),
                ModItems.SCHEELITE_CHESTPLATE.get(),
                ModItems.AGRELLITE_CHESTPLATE.get(),
                ModItems.WERNERITE_CHESTPLATE.get(),
                ModItems.FLUONETHERITE_CHESTPLATE.get()
        );
        tag(ItemTags.LEG_ARMOR).add(
                ModItems.AUTUNITE_LEGGINGS.get(),
                ModItems.SCHEELITE_LEGGINGS.get(),
                ModItems.AGRELLITE_LEGGINGS.get(),
                ModItems.WERNERITE_LEGGINGS.get(),
                ModItems.FLUONETHERITE_LEGGINGS.get()
        );
        tag(ItemTags.FOOT_ARMOR).add(
                ModItems.AUTUNITE_BOOTS.get(),
                ModItems.SCHEELITE_BOOTS.get(),
                ModItems.AGRELLITE_BOOTS.get(),
                ModItems.WERNERITE_BOOTS.get(),
                ModItems.FLUONETHERITE_BOOTS.get()
        );
        tag(ItemTags.TRIMMABLE_ARMOR).add(
                ModItems.AUTUNITE_HELMET.get(),
                ModItems.SCHEELITE_HELMET.get(),
                ModItems.AGRELLITE_HELMET.get(),
                ModItems.WERNERITE_HELMET.get(),
                ModItems.AUTUNITE_CHESTPLATE.get(),
                ModItems.SCHEELITE_CHESTPLATE.get(),
                ModItems.AGRELLITE_CHESTPLATE.get(),
                ModItems.WERNERITE_CHESTPLATE.get(),
                ModItems.AUTUNITE_LEGGINGS.get(),
                ModItems.SCHEELITE_LEGGINGS.get(),
                ModItems.AGRELLITE_LEGGINGS.get(),
                ModItems.WERNERITE_LEGGINGS.get(),
                ModItems.AUTUNITE_BOOTS.get(),
                ModItems.SCHEELITE_BOOTS.get(),
                ModItems.AGRELLITE_BOOTS.get(),
                ModItems.WERNERITE_BOOTS.get()
        );
        tag(ItemTags.TRIM_MATERIALS).add(
                ModItems.AUTUNITE_GEM.get(),
                ModItems.SCHEELITE_GEM.get(),
                ModItems.AGRELLITE_GEM.get(),
                ModItems.WERNERITE_GEM.get()
        );
        tag(ItemTags.PARROT_FOOD).add(
                ModItems.FLUORESCENT_MELON_SEEDS.get()
        );
        tag(ItemTags.CHICKEN_FOOD).add(
                ModItems.FLUORESCENT_MELON_SEEDS.get()
        );
    }
}
