package com.zhuul.fluorescentthings.utils;

import com.zhuul.fluorescentthings.FluorescentThings;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class ModTags {

    public static class Blocks {
        public static final TagKey<Block> TRANSFORMABLE_BLOCKS = createTag("transformable_blocks");
        public static final TagKey<Block> NEEDS_FLUORESCENT_TOOL = createTag("needs_fluorescent_tool");
        public static final TagKey<Block> INCORRECT_FOR_FLUORESCENT_TOOL = createTag("incorrect_for_fluorescent_tool");

        private static TagKey<Block> createTag(String name) {
            return BlockTags.create(ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, name));
        }
    }

    public static class Items {
        public static final TagKey<Item> TRANSFORMABLE_ITEMS = createTag("transformable_items");
        public static final TagKey<Item> FLUORITE_REPAIRABLE = createTag("fluorite_repairable");
        public static final TagKey<Item> FLUORITE_GEM = createTag("fluorite_gem");
        public static final TagKey<Item> FLUORITE_DUST = createTag("fluorite_dust");
        public static final TagKey<Item> FLUORITE_BLOCK = createTag("fluorite_block");

        private static TagKey<Item> createTag(String name) {
            return ItemTags.create(ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, name));
        }
    }

}
