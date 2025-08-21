package com.zhuul.fluorescentthings.blocks.building;

import com.zhuul.fluorescentthings.FluorescentThings;
import net.minecraft.world.level.block.ButtonBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.material.MapColor;

public class FluorescentStoneButtonBlock extends ButtonBlock {
    public FluorescentStoneButtonBlock(Properties properties) {
        super(BlockSetType.STONE, 20, properties
                .sound(SoundType.STONE)
                .strength(2f, 6.0f)
                .lightLevel(state -> FluorescentThings.DEFAULT_LIGHT_LEVEL / 2) // For example, glowstone uses state -> 15, and torches use state -> 14
                .mapColor(MapColor.COLOR_GREEN)
                .noCollission()
                .requiresCorrectToolForDrops());
    }
}
