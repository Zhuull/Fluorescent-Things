package com.zhuul.fluorescentthings.init;

import java.util.function.Function;

import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.blocks.building.*;
import com.zhuul.fluorescentthings.blocks.fluid.FluorescentWaterSource;
import com.zhuul.fluorescentthings.blocks.food.*;
import com.zhuul.fluorescentthings.blocks.functional.*;
import com.zhuul.fluorescentthings.blocks.functional.lens.AdvancedLensBlock;
import com.zhuul.fluorescentthings.blocks.functional.lens.AutoAdvancedLensBlock;
import com.zhuul.fluorescentthings.blocks.functional.lens.LensBlock;
import com.zhuul.fluorescentthings.blocks.functional.pedestal.PedestalBlock;
import com.zhuul.fluorescentthings.blocks.functional.pulverizer.PulverizerBlock;
import com.zhuul.fluorescentthings.blocks.functional.smelter.FluoriteSmelterBlock;
import com.zhuul.fluorescentthings.blocks.ingredients.DeepslateMineralOreBlock;
import com.zhuul.fluorescentthings.blocks.ingredients.FluonetheriteBlockBlock;
import com.zhuul.fluorescentthings.blocks.ingredients.MineralBlockBlock;
import com.zhuul.fluorescentthings.blocks.ingredients.MineralOreBlock;
import com.zhuul.fluorescentthings.blocks.natural.FlammableRotatedPillarBlock;
import com.zhuul.fluorescentthings.blocks.natural.FluorescentLeavesBlock;
import com.zhuul.fluorescentthings.blocks.natural.FluorescentSaplingBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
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
    public static final DeferredBlock<Block> FLUORESCENT_WOOD = register("fluorescent_wood", FlammableRotatedPillarBlock::new);
    public static final DeferredBlock<Block> FLUORESCENT_LOG = register("fluorescent_log", FlammableRotatedPillarBlock::new);
    public static final DeferredBlock<Block> FLUORESCENT_STRIPPED_LOG = register("fluorescent_stripped_log",  FlammableRotatedPillarBlock::new);
    public static final DeferredBlock<Block> FLUORESCENT_STRIPPED_WOOD = register("fluorescent_stripped_wood", FlammableRotatedPillarBlock::new);
    public static final DeferredBlock<Block> FLUORESCENT_LEAVES = register("fluorescent_leaves", FluorescentLeavesBlock::new);
    public static final DeferredBlock<Block> FLUORESCENT_SAPLING = register("fluorescent_sapling", FluorescentSaplingBlock::new);

    public static final DeferredBlock<Block> FLUORESCENT_PLANKS = register("fluorescent_planks", FluorescentPlanksBlock::new);
    public static final DeferredBlock<PressurePlateBlock> FLUORESCENT_WOOD_PRESSURE_PLATE = register("fluorescent_wood_pressure_plate", FluorescentWoodPressurePlateBlock::new);
    public static final DeferredBlock<ButtonBlock> FLUORESCENT_WOOD_BUTTON = register("fluorescent_wood_button", FluorescentWoodButtonBlock::new);
    public static final DeferredBlock<FenceBlock> FLUORESCENT_WOODEN_FENCE = register("fluorescent_wooden_fence", FluorescentWoodenFenceBlock::new);
    public static final DeferredBlock<FenceGateBlock> FLUORESCENT_WOODEN_FENCE_GATE = register("fluorescent_wooden_fence_gate", FluorescentWoodenFenceGateBlock::new);
    public static final DeferredBlock<StairBlock> FLUORESCENT_WOOD_STAIRS = register("fluorescent_wood_stairs", FluorescentWoodStairsBlock::new);
    public static final DeferredBlock<SlabBlock> FLUORESCENT_WOOD_SLAB = register("fluorescent_wood_slab", FluorescentWoodSlabBlock::new);

    // OTHERS
    public static final DeferredBlock<Block> FLUORESCENT_LAMP = register("fluorescent_lamp", FluorescentLampBlock::new);
    // FLUIDS
    public static final DeferredBlock<LiquidBlock> FLUORESCENT_WATER = BLOCKS.registerBlock("fluorescent_water_block", FluorescentWaterSource::new, BlockBehaviour.Properties.ofFullCopy(Blocks.WATER));

    // FOOD
    public static final DeferredBlock<Block> FLUORESCENT_MELON = register("fluorescent_melon", FluorescentMelonBlock::new);
    public static final DeferredBlock<Block> FLUORESCENT_MELON_STEM = register("fluorescent_melon_stem", FluorescentMelonStemBlock::new);
    public static final DeferredBlock<Block> FLUORESCENT_ATTACHED_MELON_STEM = register("fluorescent_attached_melon_stem", FluorescentAttachedMelonStemBlock::new);
    public static final DeferredBlock<Block> FLUORESCENT_FARMLAND = register("fluorescent_farmland", FluorescentFarmlandBlock::new);
    public static final DeferredBlock<Block> AUTUNITE_FARMLAND = register("autunite_farmland", MineralFarmlandFactory.AutuniteFarmland::new);
    public static final DeferredBlock<Block> WERNERITE_FARMLAND = register("wernerite_farmland", MineralFarmlandFactory.WerneriteFarmland::new);
    public static final DeferredBlock<Block> SCHEELITE_FARMLAND = register("scheelite_farmland", MineralFarmlandFactory.ScheeliteFarmland::new);
    public static final DeferredBlock<Block> AGRELLITE_FARMLAND = register("agrellite_farmland", MineralFarmlandFactory.AgrelliteFarmland::new);
    public static final DeferredBlock<Block> FLUORESCENT_WHEAT = registerWithoutItem("fluorescent_wheat_crops", FluorescentWheatBlock::new);
    public static final DeferredBlock<Block> FLUORESCENT_BERRY_BUSH = registerWithoutItem("fluorescent_berry_bush", FluorescentBerryBushBlock::new);

    public static final DeferredBlock<DoorBlock> AUTUNITE_DOOR = register("autunite_door", FluorescentDoorBlock::new);
    public static final DeferredBlock<DoorBlock> SCHEELITE_DOOR = register("scheelite_door", FluorescentDoorBlock::new);
    public static final DeferredBlock<DoorBlock> AGRELLITE_DOOR = register("agrellite_door", FluorescentDoorBlock::new);
    public static final DeferredBlock<DoorBlock> WERNERITE_DOOR = register("wernerite_door", FluorescentDoorBlock::new);
    public static final DeferredBlock<TrapDoorBlock> AUTUNITE_TRAPDOOR = register("autunite_trapdoor", FluorescentTrapDoorBlock::new);
    public static final DeferredBlock<TrapDoorBlock> SCHEELITE_TRAPDOOR = register("scheelite_trapdoor", FluorescentTrapDoorBlock::new);
    public static final DeferredBlock<TrapDoorBlock> AGRELLITE_TRAPDOOR = register("agrellite_trapdoor", FluorescentTrapDoorBlock::new);
    public static final DeferredBlock<TrapDoorBlock> WERNERITE_TRAPDOOR = register("wernerite_trapdoor", FluorescentTrapDoorBlock::new);

    // ORE
    public static final DeferredBlock<Block> AUTUNITE_ORE = register("autunite_ore", MineralOreBlock::new);
    public static final DeferredBlock<Block> WERNERITE_ORE = register("wernerite_ore", MineralOreBlock::new);
    public static final DeferredBlock<Block> SCHEELITE_ORE = register("scheelite_ore", MineralOreBlock::new);
    public static final DeferredBlock<Block> AGRELLITE_ORE = register("agrellite_ore", MineralOreBlock::new);

    public static final DeferredBlock<Block> DEEPSLATE_AUTUNITE_ORE = register("deepslate_autunite_ore", DeepslateMineralOreBlock::new);
    public static final DeferredBlock<Block> DEEPSLATE_WERNERITE_ORE = register("deepslate_wernerite_ore", DeepslateMineralOreBlock::new);

    public static final DeferredBlock<Block> AUTUNITE_BLOCK = register("autunite_block", MineralBlockBlock::new);
    public static final DeferredBlock<Block> SCHEELITE_BLOCK = register("scheelite_block", MineralBlockBlock::new);
    public static final DeferredBlock<Block> AGRELLITE_BLOCK = register("agrellite_block", MineralBlockBlock::new);
    public static final DeferredBlock<Block> WERNERITE_BLOCK = register("wernerite_block", MineralBlockBlock::new);

    public static final DeferredBlock<Block> RAINBOW_FLUORITE_BLOCK = register("rainbow_fluorite_block", MineralBlockBlock::new);

    public static final DeferredBlock<Block> FLUONETHERITE_BLOCK = register("fluonetherite_block", FluonetheriteBlockBlock::new, true);

    // GLASS
    public static final DeferredBlock<Block> AUTUNITE_FLUORESCENT_GLASS = register("autunite_fluorescent_glass", p -> new FluorescentGlassBlock(MapColor.COLOR_GREEN, p));
    public static final DeferredBlock<Block> SCHEELITE_FLUORESCENT_GLASS = register("scheelite_fluorescent_glass", p -> new FluorescentGlassBlock(MapColor.COLOR_CYAN, p));
    public static final DeferredBlock<Block> AGRELLITE_FLUORESCENT_GLASS = register("agrellite_fluorescent_glass", p -> new FluorescentGlassBlock(MapColor.COLOR_PINK, p));
    public static final DeferredBlock<Block> WERNERITE_FLUORESCENT_GLASS = register("wernerite_fluorescent_glass", p -> new FluorescentGlassBlock(MapColor.COLOR_YELLOW, p));
    public static final DeferredBlock<IronBarsBlock> AUTUNITE_FLUORESCENT_GLASS_PANE = register("autunite_fluorescent_glass_pane", p -> new FluorescentGlassPaneBlock(MapColor.COLOR_GREEN, p));
    public static final DeferredBlock<IronBarsBlock> SCHEELITE_FLUORESCENT_GLASS_PANE = register("scheelite_fluorescent_glass_pane", p -> new FluorescentGlassPaneBlock(MapColor.COLOR_CYAN, p));
    public static final DeferredBlock<IronBarsBlock> AGRELLITE_FLUORESCENT_GLASS_PANE = register("agrellite_fluorescent_glass_pane", p -> new FluorescentGlassPaneBlock(MapColor.COLOR_PINK, p));
    public static final DeferredBlock<IronBarsBlock> WERNERITE_FLUORESCENT_GLASS_PANE = register("wernerite_fluorescent_glass_pane", p -> new FluorescentGlassPaneBlock(MapColor.COLOR_YELLOW, p));

    // FUNCTIONAL
    public static final DeferredBlock<Block> PHOTONFARM_LENS = register("photonfarm_lens", LensBlock::new);
    public static final DeferredBlock<Block> ADVANCED_PHOTONFARM_LENS = register("advanced_photonfarm_lens", AdvancedLensBlock::new);
    public static final DeferredBlock<Block> AUTO_ADVANCED_PHOTONFARM_LENS = register("auto_advanced_photonfarm_lens", AutoAdvancedLensBlock::new);
    public static final DeferredBlock<Block> PEDESTAL = register("pedestal", PedestalBlock::new);
    public static final DeferredBlock<Block> PULVERIZER = register("pulverizer", PulverizerBlock::new);
    public static final DeferredBlock<Block> FLUORITE_SMELTER = register("fluorite_smelter", FluoriteSmelterBlock::new);

    // OTHERS - Torches use StandingAndWallBlockItem, so we register blocks without items
    public static final DeferredBlock<Block> FLUORESCENT_TORCH = registerWithoutItem("fluorescent_torch", FluorescentTorchBlock::new);
    public static final DeferredBlock<Block> FLUORESCENT_WALL_TORCH = registerWithoutItem("fluorescent_wall_torch", FluorescentWallTorchBlock::new);

    // unique register function for all blocks
    private static <B extends Block> DeferredBlock<B> register(String name, Function<BlockBehaviour.Properties, ? extends B> supplier) {
        DeferredBlock<B> block = BLOCKS.registerBlock(name, supplier, BlockBehaviour.Properties.of());
        ModItems.ITEMS.registerSimpleBlockItem(name, block);
        return block;
    }
    // unique register function for all blocks
    private static <B extends Block> DeferredBlock<B> registerWithoutItem(String name, Function<BlockBehaviour.Properties, ? extends B> supplier) {
        return BLOCKS.registerBlock(name, supplier, BlockBehaviour.Properties.of());
    }

    private static <B extends Block> DeferredBlock<B> register(String name, Function<BlockBehaviour.Properties, ? extends B> supplier, Boolean isFireResistant) {
        DeferredBlock<B> block = BLOCKS.registerBlock(name, supplier, BlockBehaviour.Properties.of());
        Item.Properties properties = isFireResistant ? new Item.Properties().fireResistant() : new Item.Properties();
        ModItems.ITEMS.registerSimpleBlockItem(name, block, properties);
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
