package com.zhuul.fluorescentthings.blocks.functional.pulverizer;

import com.mojang.serialization.MapCodec;
import com.zhuul.fluorescentthings.blocks.functional.AbstractCraftingMachineBlock;
import com.zhuul.fluorescentthings.init.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class PulverizerBlock extends AbstractCraftingMachineBlock<PulverizerBlockEntity> {

    public static final MapCodec<PulverizerBlock> CODEC = simpleCodec(PulverizerBlock::new);

    public PulverizerBlock(Properties properties) {
        super(properties, ModBlockEntities.PULVERIZER_BLOCK_ENTITY);
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new PulverizerBlockEntity(pos, state);
    }
}
