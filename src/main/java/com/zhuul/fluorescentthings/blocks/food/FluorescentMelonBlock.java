package com.zhuul.fluorescentthings.blocks.food;

import com.zhuul.fluorescentthings.Config;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import org.jetbrains.annotations.NotNull;

public class FluorescentMelonBlock extends Block {

    public FluorescentMelonBlock(Properties properties) {
        super(properties
                .strength(1.0f)
                .sound(SoundType.CHERRY_WOOD)
                .mapColor(MapColor.COLOR_LIGHT_GREEN)
                .pushReaction(PushReaction.DESTROY)
        );
    }

    @Override
    public int getLightEmission(@NotNull BlockState state, @NotNull BlockGetter level, @NotNull BlockPos pos) {
        return (int) (Config.DEFAULT_LIGHT_LEVEL.get() * 0.7);
    }


}
