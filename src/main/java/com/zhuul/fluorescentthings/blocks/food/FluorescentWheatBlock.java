package com.zhuul.fluorescentthings.blocks.food;

import com.zhuul.fluorescentthings.Config;
import com.zhuul.fluorescentthings.init.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.NotNull;

public class FluorescentWheatBlock extends CropBlock {
    public static final int MAX_AGE = 7;
    public static final IntegerProperty AGE = IntegerProperty.create("age",0,7);
    private static final VoxelShape[] SHAPE_BY_AGE = new VoxelShape[]{
            Block.box((double) 0.0F, (double) 0.0F, (double) 0.0F, (double) 16.0F, (double) 2.0F, (double) 16.0F),
            Block.box((double) 0.0F, (double) 0.0F, (double) 0.0F, (double) 16.0F, (double) 4.0F, (double) 16.0F),
            Block.box((double) 0.0F, (double) 0.0F, (double) 0.0F, (double) 16.0F, (double) 6.0F, (double) 16.0F),
            Block.box((double) 0.0F, (double) 0.0F, (double) 0.0F, (double) 16.0F, (double) 8.0F, (double) 16.0F),
            Block.box((double) 0.0F, (double) 0.0F, (double) 0.0F, (double) 16.0F, (double) 10.0F, (double) 16.0F),
            Block.box((double) 0.0F, (double) 0.0F, (double) 0.0F, (double) 16.0F, (double) 12.0F, (double) 16.0F),
            Block.box((double) 0.0F, (double) 0.0F, (double) 0.0F, (double) 16.0F, (double) 14.0F, (double) 16.0F),
            Block.box((double) 0.0F, (double) 0.0F, (double) 0.0F, (double) 16.0F, (double) 16.0F, (double) 16.0F)
    };

    public FluorescentWheatBlock(Properties properties) {
        super(properties
                .mapColor(s -> s.getValue(AGE) >= 6 ? MapColor.COLOR_LIGHT_GREEN : MapColor.PLANT)
                .noCollission()
                .randomTicks().instabreak().sound(SoundType.CROP).pushReaction(PushReaction.DESTROY)
        );
    }

    @Override
    public int getLightEmission(@NotNull BlockState state, @NotNull BlockGetter level, @NotNull BlockPos pos) {
        return (int) (Config.DEFAULT_LIGHT_LEVEL.get() * 0.8);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE_BY_AGE[state.getValue(AGE)];
    }

    @Override
    protected ItemLike getBaseSeedId() {
        return ModItems.FLUORESCENT_WHEAT_SEEDS;
    }

    @Override
    protected IntegerProperty getAgeProperty() {
        return AGE;
    }

    @Override
    public int getMaxAge() {
        return MAX_AGE;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(AGE);
    }
}
