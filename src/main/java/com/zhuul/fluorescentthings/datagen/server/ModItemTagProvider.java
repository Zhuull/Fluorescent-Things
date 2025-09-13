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
                ModItems.GREEN_FLUORITE_DUST.get(),
                ModItems.BLUE_FLUORITE_DUST.get(),
                ModItems.PINK_FLUORITE_DUST.get(),
                ModItems.YELLOW_FLUORITE_DUST.get(),
                ModItems.GREEN_FLUORITE_GEM.get(),
                ModItems.BLUE_FLUORITE_GEM.get(),
                ModItems.PINK_FLUORITE_GEM.get(),
                ModItems.YELLOW_FLUORITE_GEM.get()
        );
        tag(ModTags.Items.FLUORITE_REPAIRABLE).add(
                ModItems.GREEN_FLUORITE_GEM.get(),
                ModItems.BLUE_FLUORITE_GEM.get(),
                ModItems.PINK_FLUORITE_GEM.get(),
                ModItems.YELLOW_FLUORITE_GEM.get()
        );
        tag(ModTags.Items.FLUORITE_GEM).add(
                ModItems.GREEN_FLUORITE_GEM.get(),
                ModItems.BLUE_FLUORITE_GEM.get(),
                ModItems.PINK_FLUORITE_GEM.get(),
                ModItems.YELLOW_FLUORITE_GEM.get()
        );
        tag(ModTags.Items.FLUORITE_DUST).add(
                ModItems.GREEN_FLUORITE_DUST.get(),
                ModItems.BLUE_FLUORITE_DUST.get(),
                ModItems.PINK_FLUORITE_DUST.get(),
                ModItems.YELLOW_FLUORITE_DUST.get()
        );
        tag(ModTags.Items.FLUORITE_BLOCK).add(
                ModBlocks.GREEN_FLUORITE_BLOCK.asItem(),
                ModBlocks.BLUE_FLUORITE_BLOCK.asItem(),
                ModBlocks.PINK_FLUORITE_BLOCK.asItem(),
                ModBlocks.YELLOW_FLUORITE_BLOCK.asItem()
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
                ModBlocks.GREEN_FLUORESCENT_DOOR.asItem(),
                ModBlocks.BLUE_FLUORESCENT_DOOR.asItem(),
                ModBlocks.PINK_FLUORESCENT_DOOR.asItem(),
                ModBlocks.YELLOW_FLUORESCENT_DOOR.asItem()
        );
        tag(ItemTags.TRAPDOORS).add(
                ModBlocks.GREEN_FLUORESCENT_TRAPDOOR.asItem(),
                ModBlocks.BLUE_FLUORESCENT_TRAPDOOR.asItem(),
                ModBlocks.PINK_FLUORESCENT_TRAPDOOR.asItem(),
                ModBlocks.YELLOW_FLUORESCENT_TRAPDOOR.asItem()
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
                ModItems.FLUORITE_SWORD.get()
        );
        tag(ItemTags.PICKAXES).add(
                ModItems.FLUORITE_PICKAXE.get()
        );
        tag(ItemTags.SHOVELS).add(
                ModItems.FLUORITE_SHOVEL.get()
        );
        tag(ItemTags.AXES).add(
                ModItems.FLUORITE_AXE.get()
        );
        tag(ItemTags.HOES).add(
                ModItems.FLUORITE_HOE.get()
        );
        tag(ItemTags.BOW_ENCHANTABLE).add(
                ModItems.FLUORITE_BOW.get()
        );
        tag(ItemTags.ARMOR_ENCHANTABLE).add(
                ModItems.GREEN_FLUORITE_HELMET.get(),
                ModItems.BLUE_FLUORITE_HELMET.get(),
                ModItems.PINK_FLUORITE_HELMET.get(),
                ModItems.YELLOW_FLUORITE_HELMET.get(),
                ModItems.GREEN_FLUORITE_CHESTPLATE.get(),
                ModItems.BLUE_FLUORITE_CHESTPLATE.get(),
                ModItems.PINK_FLUORITE_CHESTPLATE.get(),
                ModItems.YELLOW_FLUORITE_CHESTPLATE.get(),
                ModItems.GREEN_FLUORITE_LEGGINGS.get(),
                ModItems.BLUE_FLUORITE_LEGGINGS.get(),
                ModItems.PINK_FLUORITE_LEGGINGS.get(),
                ModItems.YELLOW_FLUORITE_LEGGINGS.get(),
                ModItems.GREEN_FLUORITE_BOOTS.get(),
                ModItems.BLUE_FLUORITE_BOOTS.get(),
                ModItems.PINK_FLUORITE_BOOTS.get(),
                ModItems.YELLOW_FLUORITE_BOOTS.get(),
                ModItems.FLUONETHERITE_HELMET.get(),
                ModItems.FLUONETHERITE_CHESTPLATE.get(),
                ModItems.FLUONETHERITE_LEGGINGS.get(),
                ModItems.FLUONETHERITE_BOOTS.get()
        );
        tag(ItemTags.HEAD_ARMOR).add(
                ModItems.GREEN_FLUORITE_HELMET.get(),
                ModItems.BLUE_FLUORITE_HELMET.get(),
                ModItems.PINK_FLUORITE_HELMET.get(),
                ModItems.YELLOW_FLUORITE_HELMET.get(),
                ModItems.FLUONETHERITE_HELMET.get()
        );
        tag(ItemTags.CHEST_ARMOR).add(
                ModItems.GREEN_FLUORITE_CHESTPLATE.get(),
                ModItems.BLUE_FLUORITE_CHESTPLATE.get(),
                ModItems.PINK_FLUORITE_CHESTPLATE.get(),
                ModItems.YELLOW_FLUORITE_CHESTPLATE.get(),
                ModItems.FLUONETHERITE_CHESTPLATE.get()
        );
        tag(ItemTags.LEG_ARMOR).add(
                ModItems.GREEN_FLUORITE_LEGGINGS.get(),
                ModItems.BLUE_FLUORITE_LEGGINGS.get(),
                ModItems.PINK_FLUORITE_LEGGINGS.get(),
                ModItems.YELLOW_FLUORITE_LEGGINGS.get(),
                ModItems.FLUONETHERITE_LEGGINGS.get()
        );
        tag(ItemTags.FOOT_ARMOR).add(
                ModItems.GREEN_FLUORITE_BOOTS.get(),
                ModItems.BLUE_FLUORITE_BOOTS.get(),
                ModItems.PINK_FLUORITE_BOOTS.get(),
                ModItems.YELLOW_FLUORITE_BOOTS.get(),
                ModItems.FLUONETHERITE_BOOTS.get()
        );
        tag(ItemTags.TRIMMABLE_ARMOR).add(
                ModItems.GREEN_FLUORITE_HELMET.get(),
                ModItems.BLUE_FLUORITE_HELMET.get(),
                ModItems.PINK_FLUORITE_HELMET.get(),
                ModItems.YELLOW_FLUORITE_HELMET.get(),
                ModItems.GREEN_FLUORITE_CHESTPLATE.get(),
                ModItems.BLUE_FLUORITE_CHESTPLATE.get(),
                ModItems.PINK_FLUORITE_CHESTPLATE.get(),
                ModItems.YELLOW_FLUORITE_CHESTPLATE.get(),
                ModItems.GREEN_FLUORITE_LEGGINGS.get(),
                ModItems.BLUE_FLUORITE_LEGGINGS.get(),
                ModItems.PINK_FLUORITE_LEGGINGS.get(),
                ModItems.YELLOW_FLUORITE_LEGGINGS.get(),
                ModItems.GREEN_FLUORITE_BOOTS.get(),
                ModItems.BLUE_FLUORITE_BOOTS.get(),
                ModItems.PINK_FLUORITE_BOOTS.get(),
                ModItems.YELLOW_FLUORITE_BOOTS.get()
        );
        tag(ItemTags.TRIM_MATERIALS).add(
                ModItems.GREEN_FLUORITE_GEM.get(),
                ModItems.BLUE_FLUORITE_GEM.get(),
                ModItems.PINK_FLUORITE_GEM.get(),
                ModItems.YELLOW_FLUORITE_GEM.get()
        );
        tag(ItemTags.PARROT_FOOD).add(
                ModItems.FLUORESCENT_MELON_SEEDS.get()
        );
        tag(ItemTags.CHICKEN_FOOD).add(
                ModItems.FLUORESCENT_MELON_SEEDS.get()
        );
    }
}
