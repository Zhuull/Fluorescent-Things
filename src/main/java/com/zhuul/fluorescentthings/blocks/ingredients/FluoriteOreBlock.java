package com.zhuul.fluorescentthings.blocks.ingredients;

import com.zhuul.fluorescentthings.Config;
import net.minecraft.core.BlockPos;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import org.jetbrains.annotations.NotNull;

public class FluoriteOreBlock extends DropExperienceBlock {

    public FluoriteOreBlock(Properties properties) {
        super(UniformInt.of(2,4),properties
                .sound(SoundType.STONE) // The default value is SoundType.STONE
                .strength(3.0f,3.0f) // equivalent to gold or iron ore,000.
                .instrument(NoteBlockInstrument.BASEDRUM)
                .mapColor(MapColor.COLOR_GREEN)
                .requiresCorrectToolForDrops()
        );
    }

    @Override
    public int getLightEmission(@NotNull BlockState state, @NotNull BlockGetter level, @NotNull BlockPos pos) {
        return Config.DEFAULT_LIGHT_LEVEL.get();
    }

}
