package com.zhuul.fluorescentthings.blocks.natural;

import com.zhuul.fluorescentthings.Config;
import com.zhuul.fluorescentthings.worldgen.tree.ModTreeGrowers;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.FarmBlock;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import org.jetbrains.annotations.NotNull;

public class FluorescentSaplingBlock extends SaplingBlock {

    public FluorescentSaplingBlock(Properties properties) {
        super(ModTreeGrowers.FLUORESCENT_WOOD, properties
                .mapColor(MapColor.PLANT)
                .noCollission()
                .randomTicks()
                .instabreak()
                .sound(SoundType.GRASS)
                .pushReaction(PushReaction.DESTROY)
        );
    }
//
//    @Override
//    public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
//        return 30;
//    }
//
//    @Override
//    public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
//        return 60;
//    }
//
//    @Override
//    public boolean isFlammable(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
//        return true;
//    }

    @Override
    protected boolean mayPlaceOn(BlockState state, BlockGetter level, BlockPos pos) {
        return state.is(BlockTags.DIRT);
    }

    @Override
    public int getLightEmission(@NotNull BlockState state, @NotNull BlockGetter level, @NotNull BlockPos pos) {
        return (int) (Config.DEFAULT_LIGHT_LEVEL.get() * 0.75);
    }

}
