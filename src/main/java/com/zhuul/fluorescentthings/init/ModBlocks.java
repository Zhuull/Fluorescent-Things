package com.zhuul.fluorescentthings.init;

import java.util.function.Function;

import com.zhuul.fluorescentthings.FluorescentThings;

import com.zhuul.fluorescentthings.blocks.building.*;
import com.zhuul.fluorescentthings.blocks.functional.FluorescentLampBlock;
import com.zhuul.fluorescentthings.blocks.functional.FluorescentTorchBlock;
import com.zhuul.fluorescentthings.blocks.functional.FluorescentWallTorchBlock;
import com.zhuul.fluorescentthings.blocks.ingredients.DeepslateFluoriteOreBlock;
import com.zhuul.fluorescentthings.blocks.ingredients.FluoriteBlockBlock;
import com.zhuul.fluorescentthings.blocks.ingredients.FluoriteOreBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(FluorescentThings.MOD_ID);

    // Create instances of the mod blocks
    public static final DeferredBlock<Block> FLUORESCENT_LAMP = register("fluorescent_lamp", FluorescentLampBlock::new);
    public static final DeferredBlock<Block> FLUORESCENT_STONE = register("fluorescent_stone", FluorescentStoneBlock::new);
    public static final DeferredBlock<Block> FLUORESCENT_COBBLESTONE = register("fluorescent_cobblestone", FluorescentCobblestoneBlock::new);
    public static final DeferredBlock<Block> FLUORESCENT_SMOOTH_STONE = register("fluorescent_smooth_stone", FluorescentSmoothStoneBlock::new);
    public static final DeferredBlock<Block> FLUORESCENT_CHISELED_BRICKS = register("fluorescent_chiseled_bricks", FluorescentChiseledBricksBlock::new);
    public static final DeferredBlock<Block> FLUORESCENT_BRICKS = register("fluorescent_bricks", FluorescentBricksBlock::new);
    public static final DeferredBlock<Block> FLUORITE_ORE = register("fluorite_ore", FluoriteOreBlock::new);
    public static final DeferredBlock<Block> DEEPSLATE_FLUORITE_ORE = register("deepslate_fluorite_ore", DeepslateFluoriteOreBlock::new);
    public static final DeferredBlock<Block> FLUORITE_BLOCK = register("fluorite_block", FluoriteBlockBlock::new);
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
