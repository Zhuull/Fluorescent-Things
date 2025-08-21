package com.zhuul.fluorescentthings.blocks.building;

import com.zhuul.fluorescentthings.FluorescentThings;
import net.minecraft.world.level.block.PressurePlateBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.material.MapColor;

public class FluorescentStonePressurePlateBlock extends PressurePlateBlock {
    public FluorescentStonePressurePlateBlock(Properties properties) {
        super(BlockSetType.STONE, properties
                .sound(SoundType.STONE)
                .strength(2f, 6.0f)
                .lightLevel(state -> (int) (FluorescentThings.DEFAULT_LIGHT_LEVEL / 1.5)) // For example, glowstone uses state -> 15, and torches use state -> 14
                .mapColor(MapColor.COLOR_GREEN)
                .requiresCorrectToolForDrops());
    }
}
