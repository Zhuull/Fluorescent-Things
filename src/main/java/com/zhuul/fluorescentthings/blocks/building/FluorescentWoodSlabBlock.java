package com.zhuul.fluorescentthings.blocks.building;

import com.zhuul.fluorescentthings.FluorescentThings;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.material.MapColor;

public class FluorescentWoodSlabBlock extends SlabBlock {
    public FluorescentWoodSlabBlock(Properties properties) {
        super(properties
                .sound(SoundType.WOOD)
                .strength(1.5f, 6.0f)
                .lightLevel(state -> FluorescentThings.DEFAULT_LIGHT_LEVEL) // For example, glowstone uses state -> 15, and torches use state -> 14
                .mapColor(MapColor.COLOR_GREEN)
                .ignitedByLava()
                .requiresCorrectToolForDrops()
        );
    }
}
