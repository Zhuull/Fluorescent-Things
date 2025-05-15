package com.zhuul.fluorescentthings.init;

import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.blocks.FluorescentBrickBlock;
import com.zhuul.fluorescentthings.blocks.FluorescentLampBlock;
import com.zhuul.fluorescentthings.blocks.FluoriteOreBlock;
import com.zhuul.fluorescentthings.blocks.DeepslateFluoriteOreBlock;
import com.zhuul.fluorescentthings.blocks.FluoriteBlockBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Function;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(FluorescentThings.MOD_ID);

    // Create instances of the mod blocks
    public static final DeferredBlock<Block> FLUORESCENT_LAMP = register("fluorescent_lamp", FluorescentLampBlock::new);
    public static final DeferredBlock<Block> FLUORESCENT_BRICK = register("fluorescent_brick", FluorescentBrickBlock::new);
    public static final DeferredBlock<Block> FLUORITE_ORE = register("fluorite_ore", FluoriteOreBlock::new);
    public static final DeferredBlock<Block> DEEPSLATE_FLUORITE_ORE = register("deepslate_fluorite_ore", DeepslateFluoriteOreBlock::new);
    public static final DeferredBlock<Block> FLUORITE_BLOCK = register("fluorite_block", FluoriteBlockBlock::new);

    // unique register function for all blocks
    private static <B extends Block> DeferredBlock<B> register(String name, Function<BlockBehaviour.Properties, ? extends B> supplier) {
        return BLOCKS.registerBlock(name, supplier, BlockBehaviour.Properties.of());
    }
}
