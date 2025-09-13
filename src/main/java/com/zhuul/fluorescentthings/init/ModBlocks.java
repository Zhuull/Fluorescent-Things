package com.zhuul.fluorescentthings.init;

import java.util.function.Function;

import com.zhuul.fluorescentthings.FluorescentThings;

import com.zhuul.fluorescentthings.blocks.building.*;
import com.zhuul.fluorescentthings.blocks.food.FluorescentAttachedMelonStemBlock;
import com.zhuul.fluorescentthings.blocks.food.FluorescentMelonBlock;
import com.zhuul.fluorescentthings.blocks.food.FluorescentMelonStemBlock;
import com.zhuul.fluorescentthings.blocks.functional.FluorescentLampBlock;
import com.zhuul.fluorescentthings.blocks.functional.FluorescentTorchBlock;
import com.zhuul.fluorescentthings.blocks.functional.FluorescentWallTorchBlock;
import com.zhuul.fluorescentthings.blocks.ingredients.DeepslateFluoriteOreBlock;
import com.zhuul.fluorescentthings.blocks.ingredients.FluonetheriteBlockBlock;
import com.zhuul.fluorescentthings.blocks.ingredients.FluoriteBlockBlock;
import com.zhuul.fluorescentthings.blocks.ingredients.FluoriteOreBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(FluorescentThings.MOD_ID);

    // STONE
    public static final DeferredBlock<Block> FLUORESCENT_STONE = register("fluorescent_stone", FluorescentStoneBlock::new);
    public static final DeferredBlock<StairBlock> FLUORESCENT_STAIRS = register("fluorescent_stairs", FluorescentStairsBlock::new);
    public static final DeferredBlock<SlabBlock> FLUORESCENT_SLAB = register("fluorescent_slab", FluorescentSlabBlock::new);
    public static final DeferredBlock<PressurePlateBlock> FLUORESCENT_STONE_PRESSURE_PLATE = register("fluorescent_stone_pressure_plate", FluorescentStonePressurePlateBlock::new);
    public static final DeferredBlock<ButtonBlock> FLUORESCENT_STONE_BUTTON = register("fluorescent_stone_button", FluorescentStoneButtonBlock::new);

    // COBBLESTONE
    public static final DeferredBlock<Block> FLUORESCENT_COBBLESTONE = register("fluorescent_cobblestone", FluorescentCobblestoneBlock::new);
    public static final DeferredBlock<StairBlock> FLUORESCENT_COBBLESTONE_STAIRS = register("fluorescent_cobblestone_stairs", FluorescentCobblestoneStairsBlock::new);
    public static final DeferredBlock<SlabBlock> FLUORESCENT_COBBLESTONE_SLAB = register("fluorescent_cobblestone_slab", FluorescentCobblestoneSlabBlock::new);
    public static final DeferredBlock<WallBlock> FLUORESCENT_COBBLESTONE_WALL = register("fluorescent_cobblestone_wall", FluorescentCobblestoneWallBlock::new);

    // SMOOTH STONE
    public static final DeferredBlock<Block> FLUORESCENT_SMOOTH_STONE = register("fluorescent_smooth_stone", FluorescentSmoothStoneBlock::new);
    public static final DeferredBlock<StairBlock> FLUORESCENT_SMOOTH_STONE_STAIRS = register("fluorescent_smooth_stone_stairs", FluorescentSmoothStoneStairsBlock::new);
    public static final DeferredBlock<SlabBlock> FLUORESCENT_SMOOTH_STONE_SLAB = register("fluorescent_smooth_stone_slab", FluorescentSmoothStoneSlabBlock::new);
    public static final DeferredBlock<WallBlock> FLUORESCENT_SMOOTH_STONE_WALL = register("fluorescent_smooth_stone_wall", FluorescentSmoothStoneWallBlock::new);

    // CHISELED BRICKS
    public static final DeferredBlock<Block> FLUORESCENT_CHISELED_BRICKS = register("fluorescent_chiseled_bricks", FluorescentChiseledBricksBlock::new);

    // BRICKS
    public static final DeferredBlock<Block> FLUORESCENT_BRICKS = register("fluorescent_bricks", FluorescentBricksBlock::new);
    public static final DeferredBlock<StairBlock> FLUORESCENT_BRICK_STAIRS = register("fluorescent_brick_stairs", FluorescentBrickStairsBlock::new);
    public static final DeferredBlock<SlabBlock> FLUORESCENT_BRICK_SLAB = register("fluorescent_brick_slab", FluorescentBrickSlabBlock::new);
    public static final DeferredBlock<WallBlock> FLUORESCENT_BRICK_WALL = register("fluorescent_brick_wall", FluorescentBrickWallBlock::new);

    // WOOD
    public static final DeferredBlock<Block> FLUORESCENT_WOOD = register("fluorescent_wood", FluorescentWoodBlock::new);
    public static final DeferredBlock<Block> FLUORESCENT_PLANKS = register("fluorescent_planks", FluorescentPlanksBlock::new);
    public static final DeferredBlock<PressurePlateBlock> FLUORESCENT_WOOD_PRESSURE_PLATE = register("fluorescent_wood_pressure_plate", FluorescentWoodPressurePlateBlock::new);
    public static final DeferredBlock<ButtonBlock> FLUORESCENT_WOOD_BUTTON = register("fluorescent_wood_button", FluorescentWoodButtonBlock::new);
    public static final DeferredBlock<FenceBlock> FLUORESCENT_WOODEN_FENCE = register("fluorescent_wooden_fence", FluorescentWoodenFenceBlock::new);
    public static final DeferredBlock<FenceGateBlock> FLUORESCENT_WOODEN_FENCE_GATE = register("fluorescent_wooden_fence_gate", FluorescentWoodenFenceGateBlock::new);
    public static final DeferredBlock<StairBlock> FLUORESCENT_WOOD_STAIRS = register("fluorescent_wood_stairs", FluorescentWoodStairsBlock::new);
    public static final DeferredBlock<SlabBlock> FLUORESCENT_WOOD_SLAB = register("fluorescent_wood_slab", FluorescentWoodSlabBlock::new);

    // OTHERS
    public static final DeferredBlock<Block> FLUORESCENT_LAMP = register("fluorescent_lamp", FluorescentLampBlock::new);
    public static final DeferredBlock<Block> FLUORESCENT_MELON = register("fluorescent_melon", FluorescentMelonBlock::new);
    public static final DeferredBlock<Block> FLUORESCENT_MELON_STEM = register("fluorescent_melon_stem", FluorescentMelonStemBlock::new);
    public static final DeferredBlock<Block> FLUORESCENT_ATTACHED_MELON_STEM = register("fluorescent_attached_melon_stem", FluorescentAttachedMelonStemBlock::new);

    public static final DeferredBlock<DoorBlock> GREEN_FLUORESCENT_DOOR = register("fluorescent_door_green", FluorescentDoorBlock::new);
    public static final DeferredBlock<DoorBlock> BLUE_FLUORESCENT_DOOR = register("fluorescent_door_blue", FluorescentDoorBlock::new);
    public static final DeferredBlock<DoorBlock> PINK_FLUORESCENT_DOOR = register("fluorescent_door_pink", FluorescentDoorBlock::new);
    public static final DeferredBlock<DoorBlock> YELLOW_FLUORESCENT_DOOR = register("fluorescent_door_yellow", FluorescentDoorBlock::new);
    public static final DeferredBlock<TrapDoorBlock> GREEN_FLUORESCENT_TRAPDOOR = register("fluorescent_trapdoor_green", FluorescentTrapDoorBlock::new);
    public static final DeferredBlock<TrapDoorBlock> BLUE_FLUORESCENT_TRAPDOOR = register("fluorescent_trapdoor_blue", FluorescentTrapDoorBlock::new);
    public static final DeferredBlock<TrapDoorBlock> PINK_FLUORESCENT_TRAPDOOR = register("fluorescent_trapdoor_pink", FluorescentTrapDoorBlock::new);
    public static final DeferredBlock<TrapDoorBlock> YELLOW_FLUORESCENT_TRAPDOOR = register("fluorescent_trapdoor_yellow", FluorescentTrapDoorBlock::new);

    // ORE
    public static final DeferredBlock<Block> GREEN_FLUORITE_ORE = register("fluorite_ore_green", FluoriteOreBlock::new);
    public static final DeferredBlock<Block> BLUE_FLUORITE_ORE = register("fluorite_ore_blue", FluoriteOreBlock::new);
    public static final DeferredBlock<Block> PINK_FLUORITE_ORE = register("fluorite_ore_pink", FluoriteOreBlock::new);
    public static final DeferredBlock<Block> YELLOW_FLUORITE_ORE = register("fluorite_ore_yellow", FluoriteOreBlock::new);

    public static final DeferredBlock<Block> GREEN_DEEPSLATE_FLUORITE_ORE = register("deepslate_fluorite_ore_green", DeepslateFluoriteOreBlock::new);
    public static final DeferredBlock<Block> BLUE_DEEPSLATE_FLUORITE_ORE = register("deepslate_fluorite_ore_blue", DeepslateFluoriteOreBlock::new);
    public static final DeferredBlock<Block> PINK_DEEPSLATE_FLUORITE_ORE = register("deepslate_fluorite_ore_pink", DeepslateFluoriteOreBlock::new);
    public static final DeferredBlock<Block> YELLOW_DEEPSLATE_FLUORITE_ORE = register("deepslate_fluorite_ore_yellow", DeepslateFluoriteOreBlock::new);

    public static final DeferredBlock<Block> GREEN_FLUORITE_BLOCK = register("fluorite_block_green", FluoriteBlockBlock::new);
    public static final DeferredBlock<Block> BLUE_FLUORITE_BLOCK = register("fluorite_block_blue", FluoriteBlockBlock::new);
    public static final DeferredBlock<Block> PINK_FLUORITE_BLOCK = register("fluorite_block_pink", FluoriteBlockBlock::new);
    public static final DeferredBlock<Block> YELLOW_FLUORITE_BLOCK = register("fluorite_block_yellow", FluoriteBlockBlock::new);

    public static final DeferredBlock<Block> FLUONETHERITE_BLOCK = register("fluonetherite_block", FluonetheriteBlockBlock::new);

    // OTHERS
    public static final DeferredBlock<Block> FLUORESCENT_TORCH = register("fluorescent_torch", FluorescentTorchBlock::new);
    public static final DeferredBlock<Block> FLUORESCENT_WALL_TORCH = register("fluorescent_wall_torch", FluorescentWallTorchBlock::new);

    // unique register function for all blocks
    private static <B extends Block> DeferredBlock<B> register(String name, Function<BlockBehaviour.Properties, ? extends B> supplier) {
        DeferredBlock<B> block = BLOCKS.registerBlock(name, supplier, BlockBehaviour.Properties.of());
        ModItems.ITEMS.registerSimpleBlockItem(name, block);
        return block;
    }


    public static Boolean always(BlockState state, BlockGetter level, BlockPos pos, EntityType<?> entity) {
        return true;
    }

    public static boolean always(BlockState state, BlockGetter blockGetter, BlockPos pos) {
        return true;
    }

    public static Boolean never(BlockState state, BlockGetter level, BlockPos pos, EntityType<?> entity) {
        return false;
    }

    public static boolean never(BlockState state, BlockGetter blockGetter, BlockPos pos) {
        return false;
    }
}
