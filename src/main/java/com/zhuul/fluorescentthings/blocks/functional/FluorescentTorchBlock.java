package com.zhuul.fluorescentthings.blocks.functional;

import com.zhuul.fluorescentthings.blocks.functional.custom.CustomTorchBlock;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.material.PushReaction;

public class FluorescentTorchBlock extends CustomTorchBlock {

    public FluorescentTorchBlock(Properties properties) {
        super(ParticleTypes.GLOW, false,
                properties
                        .noCollission()
                        .instabreak()
                        .lightLevel(state -> 15)
                        .sound(SoundType.WOOD)
                        .pushReaction(PushReaction.DESTROY)
        );
    }
}
