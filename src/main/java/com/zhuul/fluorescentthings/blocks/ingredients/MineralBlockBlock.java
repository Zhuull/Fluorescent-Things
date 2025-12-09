package com.zhuul.fluorescentthings.blocks.ingredients;

import com.zhuul.fluorescentthings.Config;
import com.zhuul.fluorescentthings.utils.MineralColor;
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

public class MineralBlockBlock extends Block {
    public static final EnumProperty<MineralColor> COLOR = EnumProperty.create("color", MineralColor.class);

    public MineralBlockBlock(Properties properties) {
        super(properties
                        .sound(SoundType.METAL) // The default value is SoundType.STONE
                        .strength(5.0f, 6.0f) // default values for iron block
                        .mapColor(MapColor.COLOR_GREEN)
                        .instrument(NoteBlockInstrument.IRON_XYLOPHONE)
//                .sound(ModSounds.FLUORESCENT_BLOCK_SOUNDS) // custom sounds
                        .requiresCorrectToolForDrops()
        );

        //TODO : for the rainbow fluorite, add rarity(Rarity.EPIC)

        this.registerDefaultState(this.stateDefinition.any().setValue(COLOR, MineralColor.AUTUNITE)); //default color : green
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
