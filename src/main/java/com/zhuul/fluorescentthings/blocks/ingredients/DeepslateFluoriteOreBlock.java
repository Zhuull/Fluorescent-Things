package com.zhuul.fluorescentthings.blocks.ingredients;

import com.zhuul.fluorescentthings.Config;
import com.zhuul.fluorescentthings.utils.FluoriteColor;
import net.minecraft.core.BlockPos;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import org.jetbrains.annotations.NotNull;

public class DeepslateFluoriteOreBlock extends DropExperienceBlock {

    public static final EnumProperty<FluoriteColor> COLOR = EnumProperty.create("color", FluoriteColor.class);

    public DeepslateFluoriteOreBlock(Properties properties) {
        super(UniformInt.of(3, 6), properties
                .sound(SoundType.DEEPSLATE) // The default value is SoundType.STONE
                .strength(4.5f, 3.0f) // equivalent to gold or iron ore
                .instrument(NoteBlockInstrument.BASEDRUM)
                .mapColor(MapColor.COLOR_GREEN)
                .requiresCorrectToolForDrops()
        );

        this.registerDefaultState(this.stateDefinition.any().setValue(COLOR, FluoriteColor.GREEN)); //default color : green
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(COLOR);
    }

    @Override
    public int getLightEmission(@NotNull BlockState state, @NotNull BlockGetter level, @NotNull BlockPos pos) {
        return (int) (Config.DEFAULT_LIGHT_LEVEL.get() * 0.75);
    }
}
