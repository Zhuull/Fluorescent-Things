package com.zhuul.fluorescentthings.blocks.functional.smelter;

import com.mojang.serialization.MapCodec;
import com.zhuul.fluorescentthings.blocks.functional.AbstractCraftingMachineBlock;
import com.zhuul.fluorescentthings.init.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

import javax.annotation.Nullable;

public class FluoriteSmelterBlock extends AbstractCraftingMachineBlock<FluoriteSmelterBlockEntity> {

    public static final MapCodec<FluoriteSmelterBlock> CODEC = simpleCodec(FluoriteSmelterBlock::new);

    public FluoriteSmelterBlock(Properties properties) {
        super(properties, ModBlockEntities.FLUORITE_SMELTER_BLOCK_ENTITY);
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new FluoriteSmelterBlockEntity(pos, state);
    }
}
