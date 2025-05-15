package com.zhuul.fluorescentthings.blocks;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;

public class DeepslateFluoriteOreBlock extends Block {

    public DeepslateFluoriteOreBlock(Properties properties) {
        super(properties
                .sound(SoundType.DEEPSLATE) // The default value is SoundType.STONE
                .destroyTime(2.0f) // Stone has a destroy time of 1.5, dirt has 0.5, obsidian has 50, and bedrock has -1 (unbreakable).
                .explosionResistance(10.0f) // Stone has an explosion resistance of 6.0, dirt has 0.5, obsidian has 1,200, and bedrock has 3,600,000.
                .lightLevel(state -> 7) // For example, glowstone uses state -> 15, and torches use state -> 14
        );
    }
}
