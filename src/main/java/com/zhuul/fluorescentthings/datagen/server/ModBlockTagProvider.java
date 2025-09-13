package com.zhuul.fluorescentthings.datagen.server;

import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.utils.ModTags;
import com.zhuul.fluorescentthings.init.ModBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends BlockTagsProvider {
    public ModBlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, FluorescentThings.MOD_ID);
    }

    @Override
    protected void addTags(HolderLookup.@NotNull Provider provider) {
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(
                ModBlocks.FLUORESCENT_STONE.get(),
                ModBlocks.FLUORESCENT_STAIRS.get(),
                ModBlocks.FLUORESCENT_SLAB.get(),
                ModBlocks.FLUORESCENT_STONE_PRESSURE_PLATE.get(),
                ModBlocks.FLUORESCENT_STONE_BUTTON.get(),
                ModBlocks.FLUORESCENT_COBBLESTONE.get(),
                ModBlocks.FLUORESCENT_COBBLESTONE_STAIRS.get(),
                ModBlocks.FLUORESCENT_COBBLESTONE_SLAB.get(),
                ModBlocks.FLUORESCENT_COBBLESTONE_WALL.get(),
                ModBlocks.FLUORESCENT_SMOOTH_STONE.get(),
                ModBlocks.FLUORESCENT_SMOOTH_STONE_STAIRS.get(),
                ModBlocks.FLUORESCENT_SMOOTH_STONE_SLAB.get(),
                ModBlocks.FLUORESCENT_SMOOTH_STONE_WALL.get(),
                ModBlocks.FLUORESCENT_CHISELED_BRICKS.get(),
                ModBlocks.FLUORESCENT_BRICKS.get(),
                ModBlocks.FLUORESCENT_BRICK_STAIRS.get(),
                ModBlocks.FLUORESCENT_BRICK_SLAB.get(),
                ModBlocks.FLUORESCENT_BRICK_WALL.get(),
                ModBlocks.GREEN_FLUORESCENT_DOOR.get(),
                ModBlocks.BLUE_FLUORESCENT_DOOR.get(),
                ModBlocks.PINK_FLUORESCENT_DOOR.get(),
                ModBlocks.YELLOW_FLUORESCENT_DOOR.get(),
                ModBlocks.GREEN_FLUORESCENT_TRAPDOOR.get(),
                ModBlocks.BLUE_FLUORESCENT_TRAPDOOR.get(),
                ModBlocks.PINK_FLUORESCENT_TRAPDOOR.get(),
                ModBlocks.YELLOW_FLUORESCENT_TRAPDOOR.get(),
                ModBlocks.GREEN_FLUORITE_ORE.get(),
                ModBlocks.BLUE_FLUORITE_ORE.get(),
                ModBlocks.PINK_FLUORITE_ORE.get(),
                ModBlocks.YELLOW_FLUORITE_ORE.get(),
                ModBlocks.GREEN_DEEPSLATE_FLUORITE_ORE.get(),
                ModBlocks.BLUE_DEEPSLATE_FLUORITE_ORE.get(),
                ModBlocks.PINK_DEEPSLATE_FLUORITE_ORE.get(),
                ModBlocks.YELLOW_DEEPSLATE_FLUORITE_ORE.get(),
                ModBlocks.GREEN_FLUORITE_BLOCK.get(),
                ModBlocks.BLUE_FLUORITE_BLOCK.get(),
                ModBlocks.PINK_FLUORITE_BLOCK.get(),
                ModBlocks.YELLOW_FLUORITE_BLOCK.get(),
                ModBlocks.FLUONETHERITE_BLOCK.get()
        );
        tag(BlockTags.MINEABLE_WITH_AXE).add(
                ModBlocks.FLUORESCENT_WOOD.get(),
                ModBlocks.FLUORESCENT_PLANKS.get(),
                ModBlocks.FLUORESCENT_WOODEN_FENCE.get(),
                ModBlocks.FLUORESCENT_WOODEN_FENCE_GATE.get(),
                ModBlocks.FLUORESCENT_WOOD_STAIRS.get(),
                ModBlocks.FLUORESCENT_WOOD_SLAB.get(),
                ModBlocks.FLUORESCENT_WOOD_BUTTON.get(),
                ModBlocks.FLUORESCENT_WOOD_PRESSURE_PLATE.get(),
                ModBlocks.FLUORESCENT_MELON.get()
        );
        tag(BlockTags.NEEDS_STONE_TOOL).add(
                ModBlocks.FLUORESCENT_STONE.get(),
                ModBlocks.FLUORESCENT_STAIRS.get(),
                ModBlocks.FLUORESCENT_SLAB.get(),
                ModBlocks.FLUORESCENT_STONE_PRESSURE_PLATE.get(),
                ModBlocks.FLUORESCENT_STONE_BUTTON.get(),
                ModBlocks.FLUORESCENT_COBBLESTONE.get(),
                ModBlocks.FLUORESCENT_COBBLESTONE_STAIRS.get(),
                ModBlocks.FLUORESCENT_COBBLESTONE_SLAB.get(),
                ModBlocks.FLUORESCENT_COBBLESTONE_WALL.get(),
                ModBlocks.FLUORESCENT_SMOOTH_STONE.get(),
                ModBlocks.FLUORESCENT_SMOOTH_STONE_STAIRS.get(),
                ModBlocks.FLUORESCENT_SMOOTH_STONE_SLAB.get(),
                ModBlocks.FLUORESCENT_SMOOTH_STONE_WALL.get(),
                ModBlocks.FLUORESCENT_CHISELED_BRICKS.get(),
                ModBlocks.FLUORESCENT_BRICKS.get(),
                ModBlocks.FLUORESCENT_BRICK_STAIRS.get(),
                ModBlocks.FLUORESCENT_BRICK_SLAB.get(),
                ModBlocks.FLUORESCENT_BRICK_WALL.get()
        );
        tag(BlockTags.NEEDS_IRON_TOOL).add(
                ModBlocks.GREEN_FLUORITE_ORE.get(),
                ModBlocks.BLUE_FLUORITE_ORE.get(),
                ModBlocks.PINK_FLUORITE_ORE.get(),
                ModBlocks.YELLOW_FLUORITE_ORE.get(),
                ModBlocks.GREEN_DEEPSLATE_FLUORITE_ORE.get(),
                ModBlocks.BLUE_DEEPSLATE_FLUORITE_ORE.get(),
                ModBlocks.PINK_DEEPSLATE_FLUORITE_ORE.get(),
                ModBlocks.YELLOW_DEEPSLATE_FLUORITE_ORE.get(),
                ModBlocks.GREEN_FLUORITE_BLOCK.get(),
                ModBlocks.BLUE_FLUORITE_BLOCK.get(),
                ModBlocks.PINK_FLUORITE_BLOCK.get(),
                ModBlocks.YELLOW_FLUORITE_BLOCK.get(),
                ModBlocks.GREEN_FLUORESCENT_DOOR.get(),
                ModBlocks.BLUE_FLUORESCENT_DOOR.get(),
                ModBlocks.PINK_FLUORESCENT_DOOR.get(),
                ModBlocks.YELLOW_FLUORESCENT_DOOR.get(),
                ModBlocks.GREEN_FLUORESCENT_TRAPDOOR.get(),
                ModBlocks.BLUE_FLUORESCENT_TRAPDOOR.get(),
                ModBlocks.PINK_FLUORESCENT_TRAPDOOR.get(),
                ModBlocks.YELLOW_FLUORESCENT_TRAPDOOR.get()
        );
        tag(BlockTags.NEEDS_DIAMOND_TOOL).add(
                ModBlocks.FLUONETHERITE_BLOCK.get()
        );
        tag(BlockTags.FENCE_GATES).add(ModBlocks.FLUORESCENT_WOODEN_FENCE_GATE.get());
        tag(BlockTags.FENCES).add(ModBlocks.FLUORESCENT_WOODEN_FENCE.get());
        tag(BlockTags.WOODEN_FENCES).add(ModBlocks.FLUORESCENT_WOODEN_FENCE.get());
        tag(BlockTags.PLANKS).add(ModBlocks.FLUORESCENT_PLANKS.get());
        tag(BlockTags.LOGS).add(ModBlocks.FLUORESCENT_WOOD.get());
        tag(BlockTags.WALLS).add(
                ModBlocks.FLUORESCENT_BRICK_WALL.get(),
                ModBlocks.FLUORESCENT_COBBLESTONE_WALL.get(),
                ModBlocks.FLUORESCENT_SMOOTH_STONE_WALL.get()
        );
        tag(ModTags.Blocks.TRANSFORMABLE_BLOCKS).add(
                ModBlocks.FLUORESCENT_SMOOTH_STONE.get(),
                ModBlocks.FLUORESCENT_CHISELED_BRICKS.get(),
                ModBlocks.FLUORESCENT_BRICKS.get()
        );
        tag(ModTags.Blocks.NEEDS_FLUORESCENT_TOOL)
                .addTag(BlockTags.NEEDS_IRON_TOOL)
                .add(
                        ModBlocks.FLUONETHERITE_BLOCK.get()
                );
        tag(ModTags.Blocks.INCORRECT_FOR_FLUORESCENT_TOOL)
                .addTag(BlockTags.INCORRECT_FOR_IRON_TOOL)
                .remove(ModTags.Blocks.NEEDS_FLUORESCENT_TOOL);

        tag(BlockTags.ENDERMAN_HOLDABLE).add(
                ModBlocks.FLUORESCENT_MELON.get()
        );
        tag(BlockTags.SWORD_EFFICIENT).add(
                ModBlocks.FLUORESCENT_MELON.get()
        );
    }
}
