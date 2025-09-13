package com.zhuul.fluorescentthings.blocks.ingredients;

import com.zhuul.fluorescentthings.Config;
import com.zhuul.fluorescentthings.utils.FluoriteColor;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import org.jetbrains.annotations.NotNull;

public class FluoriteBlockBlock extends Block {
    public static final EnumProperty<FluoriteColor> COLOR = EnumProperty.create("color", FluoriteColor.class);

    public FluoriteBlockBlock(Properties properties) {
        super(properties
                        .sound(SoundType.METAL) // The default value is SoundType.STONE
                        .strength(5.0f, 6.0f) // default values for iron block
                        .mapColor(MapColor.COLOR_GREEN)
                        .instrument(NoteBlockInstrument.IRON_XYLOPHONE)
//                .sound(ModSounds.FLUORITE_BLOCK_SOUNDS) // custom sounds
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
        return Config.DEFAULT_LIGHT_LEVEL.get();
    }
}
