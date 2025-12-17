package com.zhuul.fluorescentthings.blocks.food;

import com.zhuul.fluorescentthings.Config;
import com.zhuul.fluorescentthings.init.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.StemBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

/**
 * BlockEntity for Fluorescent (Fluonetherite) Farmland.
 * Provides progressive crop growth by incrementing crop stage at regular intervals.
 * Default: 1 growth stage every 20 ticks (1 second).
 */
public class FluorescentFarmlandBlockEntity extends BlockEntity {

    private int tickCounter = 0;

    public FluorescentFarmlandBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.FLUORESCENT_FARMLAND_BLOCK_ENTITY.get(), pos, state);
    }

    /**
     * Server-side ticker that grows crops above this farmland stage by stage.
     */
    public static void serverTick(Level level, BlockPos pos, BlockState state, FluorescentFarmlandBlockEntity blockEntity) {
        // Check if growth boost is enabled globally
        if (!Config.FARMLAND_GROWTH_BOOST_ENABLED.get()) {
            return;
        }

        blockEntity.tickCounter++;

        int tickInterval = Config.FLUORESCENT_FARMLAND_TICK_INTERVAL.get();
        
        if (blockEntity.tickCounter >= tickInterval) {
            blockEntity.tickCounter = 0;
            blockEntity.growCropAbove((ServerLevel) level, pos.above());
        }
    }

    /**
     * Grows the crop above this farmland by one stage (stage++).
     */
    private void growCropAbove(ServerLevel level, BlockPos cropPos) {
        BlockState cropState = level.getBlockState(cropPos);
        Block block = cropState.getBlock();

        // Support CropBlock (wheat, carrots, potatoes, beetroot, etc.)
        if (block instanceof CropBlock cropBlock) {
            if (!cropBlock.isMaxAge(cropState)) {
                int currentAge = cropBlock.getAge(cropState);
                int maxAge = cropBlock.getMaxAge();
                if (currentAge < maxAge) {
                    BlockState newState = cropBlock.getStateForAge(currentAge + 1);
                    level.setBlock(cropPos, newState, Block.UPDATE_CLIENTS);
                }
            }
        }
        // Support StemBlock (melon stem, pumpkin stem)
        else if (block instanceof StemBlock) {
            int age = cropState.getValue(StemBlock.AGE);
            if (age < StemBlock.MAX_AGE) {
                // Grow stem by 1 stage
                BlockState newState = cropState.setValue(StemBlock.AGE, age + 1);
                level.setBlock(cropPos, newState, Block.UPDATE_CLIENTS);
            } else {
                // Stem is mature, try to spawn fruit by calling randomTick
                cropState.randomTick(level, cropPos, level.random);
            }
        }
    }
}
