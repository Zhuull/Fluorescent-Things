package com.zhuul.fluorescentthings.blocks.building;

import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.init.ModBlocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.material.MapColor;

public class FluorescentWoodStairsBlock extends StairBlock {
    public FluorescentWoodStairsBlock(Properties properties) {
        super(ModBlocks.FLUORESCENT_WOOD.get().defaultBlockState(), properties
                .sound(SoundType.WOOD)
                .strength(1.5f, 6.0f)
                .lightLevel(state -> FluorescentThings.DEFAULT_LIGHT_LEVEL) // For example, glowstone uses state -> 15, and torches use state -> 14
                .mapColor(MapColor.COLOR_GREEN)
                .ignitedByLava()
                .requiresCorrectToolForDrops()
        );
    }
}
