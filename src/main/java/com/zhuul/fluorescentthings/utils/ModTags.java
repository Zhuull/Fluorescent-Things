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
        public static final TagKey<Block> NEEDS_FLUORESCENT_TOOL_IRON_TIER = createTag("needs_fluorescent_tool_iron_tier");
        public static final TagKey<Block> NEEDS_FLUORESCENT_TOOL_DIAMOND_TIER = createTag("needs_fluorescent_tool_diamond_tier");
        public static final TagKey<Block> INCORRECT_FOR_FLUORESCENT_TOOL_IRON_TIER = createTag("incorrect_for_fluorescent_tool_iron_tier");
        public static final TagKey<Block> INCORRECT_FOR_FLUORESCENT_TOOL_DIAMOND_TIER = createTag("incorrect_for_fluorescent_tool_diamond_tier");
        public static final TagKey<Block> FLUORESCENT_LOGS = createTag("fluorescent_logs");
        public static final TagKey<Block> LENS = createTag("lens");
        public static final TagKey<Block> PEDESTALS = createTag("pedestals");
        public static final TagKey<Block> MACHINES = createTag("machines");

        private static TagKey<Block> createTag(String name) {
            return BlockTags.create(ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, name));
        }
    }

    public static class Items {
        public static final TagKey<Item> TRANSFORMABLE_ITEMS = createTag("transformable_items");
        public static final TagKey<Item> MINERAL_REPAIRABLE = createTag("mineral_repairable");
        public static final TagKey<Item> AUTUNITE_TOOL_MATERIALS = createTag("autunite_tool_materials");
        public static final TagKey<Item> SCHEELITE_TOOL_MATERIALS = createTag("scheelite_tool_materials");
        public static final TagKey<Item> AGRELLITE_TOOL_MATERIALS = createTag("agrellite_tool_materials");
        public static final TagKey<Item> WERNERITE_TOOL_MATERIALS = createTag("warnerite_tool_materials");
        public static final TagKey<Item> FLUONETHERITE_TOOL_MATERIALS = createTag("fluonetherite_tool_materials");
        public static final TagKey<Item> MINERAL_GEM = createTag("mineral_gem");
        public static final TagKey<Item> MINERAL_DUST = createTag("mineral_dust");
        public static final TagKey<Item> MINERAL_BLOCK = createTag("mineral_block");
        public static final TagKey<Item> MINERAL_KNIFE = createTag("mineral_knife");
        public static final TagKey<Item> FLUORESCENT_GLASS = createTag("fluorescent_glass");
        public static final TagKey<Item> FLUORESCENT_GLASS_PANE = createTag("fluorescent_glass_pane");
        public static final TagKey<Item> FLUORESCENT_LOGS = createTag("fluorescent_logs");
        public static final TagKey<Item> QUOLL_FOOD = createTag("quoll_food");
        public static final TagKey<Item> SKILLFUL_ENCHANTABLE = createTag("skillful_enchantable");
        public static final TagKey<Item> VELOCITY_ENCHANTABLE = createTag("velocity_enchantable");

        public static final TagKey<Item> COMBINED_TOOLS = createTag("combined_tools");
        public static final TagKey<Item> PAXELS = createTag("paxels");
        public static final TagKey<Item> SHAXES = createTag("shaxes");
        public static final TagKey<Item> PICKAXE_PLUS = createTag("pickaxe_plus");
        public static final TagKey<Item> PICKOVELS = createTag("pickovels");
        public static final TagKey<Item> HAMMERS = createTag("hammers");
        public static final TagKey<Item> LENS = createTag("lens");
        public static final TagKey<Item> PEDESTALS = createTag("pedestals");
        public static final TagKey<Item> MACHINES = createTag("machines");
        public static final TagKey<Item> UPGRADE = createTag("upgrade");

        public static final TagKey<Item> SMELTER_MULTIPLIABLE = createTag("smelter_multipliable");

        private static TagKey<Item> createTag(String name) {
            return ItemTags.create(ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, name));
        }
    }

}
