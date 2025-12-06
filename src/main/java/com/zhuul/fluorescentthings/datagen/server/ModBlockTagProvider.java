package com.zhuul.fluorescentthings.datagen.server;

import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.utils.ModTags;
import com.zhuul.fluorescentthings.init.ModBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.Tags;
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
                ModBlocks.AUTUNITE_DOOR.get(),
                ModBlocks.SCHEELITE_DOOR.get(),
                ModBlocks.AGRELLITE_DOOR.get(),
                ModBlocks.WERNERITE_DOOR.get(),
                ModBlocks.AUTUNITE_TRAPDOOR.get(),
                ModBlocks.SCHEELITE_TRAPDOOR.get(),
                ModBlocks.AGRELLITE_TRAPDOOR.get(),
                ModBlocks.WERNERITE_TRAPDOOR.get(),
                ModBlocks.AUTUNITE_ORE.get(),
                ModBlocks.SCHEELITE_ORE.get(),
                ModBlocks.AGRELLITE_ORE.get(),
                ModBlocks.WERNERITE_ORE.get(),
                ModBlocks.DEEPSLATE_AUTUNITE_ORE.get(),
                ModBlocks.DEEPSLATE_SCHEELITE_ORE.get(),
                ModBlocks.DEEPSLATE_AGRELLITE_ORE.get(),
                ModBlocks.DEEPSLATE_WERNERITE_ORE.get(),
                ModBlocks.AUTUNITE_BLOCK.get(),
                ModBlocks.SCHEELITE_BLOCK.get(),
                ModBlocks.AGRELLITE_BLOCK.get(),
                ModBlocks.WERNERITE_BLOCK.get(),
                ModBlocks.RAINBOW_FLUORITE_BLOCK.get(),
                ModBlocks.FLUONETHERITE_BLOCK.get(),
                ModBlocks.FLUORESCENT_BERRY_BUSH.get()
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
        tag(BlockTags.MINEABLE_WITH_SHOVEL).add(
                ModBlocks.FLUORESCENT_FARMLAND.get()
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
                ModBlocks.AUTUNITE_ORE.get(),
                ModBlocks.SCHEELITE_ORE.get(),
                ModBlocks.AGRELLITE_ORE.get(),
                ModBlocks.WERNERITE_ORE.get(),
                ModBlocks.DEEPSLATE_AUTUNITE_ORE.get(),
                ModBlocks.DEEPSLATE_SCHEELITE_ORE.get(),
                ModBlocks.DEEPSLATE_AGRELLITE_ORE.get(),
                ModBlocks.DEEPSLATE_WERNERITE_ORE.get(),
                ModBlocks.AUTUNITE_BLOCK.get(),
                ModBlocks.SCHEELITE_BLOCK.get(),
                ModBlocks.AGRELLITE_BLOCK.get(),
                ModBlocks.WERNERITE_BLOCK.get(),
                ModBlocks.AUTUNITE_DOOR.get(),
                ModBlocks.SCHEELITE_DOOR.get(),
                ModBlocks.AGRELLITE_DOOR.get(),
                ModBlocks.WERNERITE_DOOR.get(),
                ModBlocks.AUTUNITE_TRAPDOOR.get(),
                ModBlocks.SCHEELITE_TRAPDOOR.get(),
                ModBlocks.AGRELLITE_TRAPDOOR.get(),
                ModBlocks.WERNERITE_TRAPDOOR.get()
        );
        tag(BlockTags.NEEDS_DIAMOND_TOOL).add(
                ModBlocks.FLUONETHERITE_BLOCK.get(),
                ModBlocks.RAINBOW_FLUORITE_BLOCK.get()
        );
        tag(BlockTags.BEACON_BASE_BLOCKS).add(
                ModBlocks.AUTUNITE_BLOCK.get(),
                ModBlocks.SCHEELITE_BLOCK.get(),
                ModBlocks.AGRELLITE_BLOCK.get(),
                ModBlocks.WERNERITE_BLOCK.get(),
                ModBlocks.FLUONETHERITE_BLOCK.get(),
                ModBlocks.RAINBOW_FLUORITE_BLOCK.get()
        );
        tag(Tags.Blocks.STORAGE_BLOCKS).add(
                ModBlocks.AUTUNITE_BLOCK.get(),
                ModBlocks.SCHEELITE_BLOCK.get(),
                ModBlocks.AGRELLITE_BLOCK.get(),
                ModBlocks.WERNERITE_BLOCK.get(),
                ModBlocks.RAINBOW_FLUORITE_BLOCK.get()
        );
        tag(BlockTags.FENCE_GATES).add(ModBlocks.FLUORESCENT_WOODEN_FENCE_GATE.get());
        tag(BlockTags.FENCES).add(ModBlocks.FLUORESCENT_WOODEN_FENCE.get());
        tag(BlockTags.WOODEN_FENCES).add(ModBlocks.FLUORESCENT_WOODEN_FENCE.get());
        tag(BlockTags.PLANKS).add(ModBlocks.FLUORESCENT_PLANKS.get());
        tag(BlockTags.LOGS).add(ModBlocks.FLUORESCENT_WOOD.get());
        tag(Tags.Blocks.GLASS_BLOCKS).add(
                ModBlocks.AUTUNITE_FLUORESCENT_GLASS.get(),
                ModBlocks.SCHEELITE_FLUORESCENT_GLASS.get(),
                ModBlocks.AGRELLITE_FLUORESCENT_GLASS.get(),
                ModBlocks.WERNERITE_FLUORESCENT_GLASS.get()
        );
        tag(Tags.Blocks.GLASS_BLOCKS_CHEAP).add(
                ModBlocks.AUTUNITE_FLUORESCENT_GLASS.get(),
                ModBlocks.SCHEELITE_FLUORESCENT_GLASS.get(),
                ModBlocks.AGRELLITE_FLUORESCENT_GLASS.get(),
                ModBlocks.WERNERITE_FLUORESCENT_GLASS.get()
        );
        tag(Tags.Blocks.VILLAGER_FARMLANDS).add(
                ModBlocks.FLUORESCENT_FARMLAND.get()
        );
        tag(BlockTags.BIG_DRIPLEAF_PLACEABLE).add(
                ModBlocks.FLUORESCENT_FARMLAND.get()
        );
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
                .add(ModBlocks.FLUONETHERITE_BLOCK.get())
                .add(ModBlocks.RAINBOW_FLUORITE_BLOCK.get());
        tag(ModTags.Blocks.INCORRECT_FOR_FLUORESCENT_TOOL)
                .addTag(BlockTags.INCORRECT_FOR_IRON_TOOL)
                .remove(ModTags.Blocks.NEEDS_FLUORESCENT_TOOL);

        tag(BlockTags.ENDERMAN_HOLDABLE).add(
                ModBlocks.FLUORESCENT_MELON.get()
        );
        tag(BlockTags.SWORD_EFFICIENT).add(
                ModBlocks.FLUORESCENT_MELON.get(),
                ModBlocks.FLUORESCENT_BERRY_BUSH.get()
        );
        tag(BlockTags.FALL_DAMAGE_RESETTING).add(
                ModBlocks.FLUORESCENT_BERRY_BUSH.get()
        );
        tag(BlockTags.BEE_GROWABLES).add(
                ModBlocks.FLUORESCENT_BERRY_BUSH.get()
        );
    }
}
