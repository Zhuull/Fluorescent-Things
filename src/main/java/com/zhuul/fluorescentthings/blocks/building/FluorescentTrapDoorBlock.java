package com.zhuul.fluorescentthings.blocks.building;

import com.zhuul.fluorescentthings.FluorescentThings;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.material.MapColor;

public class FluorescentTrapDoorBlock extends TrapDoorBlock {
    public FluorescentTrapDoorBlock(Properties properties) {
        super(BlockSetType.COPPER, properties
                .sound(SoundType.METAL)
                .strength(1.5f, 6.0f)
                .lightLevel(state -> FluorescentThings.DEFAULT_LIGHT_LEVEL) // For example, glowstone uses state -> 15, and torches use state -> 14
                .mapColor(MapColor.COLOR_GREEN)
                .requiresCorrectToolForDrops()
                .noOcclusion()
        );
    }
}
