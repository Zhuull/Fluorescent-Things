package com.zhuul.fluorescentthings.blocks.ingredients;

import com.zhuul.fluorescentthings.Config;
import com.zhuul.fluorescentthings.utils.MineralColor;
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

public class DeepslateMineralOreBlock extends DropExperienceBlock {

    public static final EnumProperty<MineralColor> COLOR = EnumProperty.create("color", MineralColor.class);

    public DeepslateMineralOreBlock(Properties properties) {
        super(UniformInt.of(3, 6), properties
                .sound(SoundType.DEEPSLATE) // The default value is SoundType.STONE
                .strength(4.5f, 3.0f) // equivalent to gold or iron ore
                .instrument(NoteBlockInstrument.BASEDRUM)
                .mapColor(MapColor.COLOR_GREEN)
                .requiresCorrectToolForDrops()
        );

        this.registerDefaultState(this.stateDefinition.any().setValue(COLOR, MineralColor.AUTUNITE)); //default color : green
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
