package com.zhuul.fluorescentthings.blocks.building;

import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.init.ModBlocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.material.MapColor;

public class FluorescentBrickStairsBlock extends StairBlock {
    public FluorescentBrickStairsBlock(Properties properties) {
        super(ModBlocks.FLUORESCENT_BRICKS.get().defaultBlockState(), properties
                .sound(SoundType.DEEPSLATE_BRICKS)
                .strength(2f, 6.0f)
                .lightLevel(state -> FluorescentThings.DEFAULT_LIGHT_LEVEL) // For example, glowstone uses state -> 15, and torches use state -> 14
                .mapColor(MapColor.COLOR_GREEN)
                .requiresCorrectToolForDrops()
        );
    }
}
