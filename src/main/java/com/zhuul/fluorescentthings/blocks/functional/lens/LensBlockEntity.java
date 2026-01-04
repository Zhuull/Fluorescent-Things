package com.zhuul.fluorescentthings.blocks.functional.lens;

import com.zhuul.fluorescentthings.init.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

/**
 * BlockEntity for basic Photofarm Lens.
 * Accelerates crop growth based on ambient light (block light + sky light).
 * Works when placed directly above crops or one block higher (to allow player passage).
 */
public class LensBlockEntity extends BaseLensBlockEntity {

    public LensBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.LENS_BLOCK_ENTITY.get(), pos, state);
    }

    /**
     * Server-side ticker that grows crops below this lens based on light efficiency.
     */
    public static void serverTick(Level level, BlockPos pos, BlockState state, LensBlockEntity blockEntity) {
        // Detect crop position (directly below or 2 blocks below)
        BlockPos cropPos = blockEntity.findCropPosition((ServerLevel) level, pos);
        final float oldEfficiency = blockEntity.currentEfficiency;

        if (cropPos == null) {
            blockEntity.currentEfficiency = 0.0f;
            blockEntity.cropDetected = false;
            blockEntity.detectedCropPos = null;
            return;
        }

        blockEntity.cropDetected = true;
        blockEntity.detectedCropPos = cropPos;

        // Calculate light efficiency (0.0 to 1.0)
        float lightEfficiency = blockEntity.calculateLightEfficiency((ServerLevel) level, pos);
        blockEntity.currentEfficiency = lightEfficiency;
        if (oldEfficiency != lightEfficiency) {
            level.updateNeighborsAt(pos,state.getBlock()); //notify neighbors for redstone updates
        }

        if (lightEfficiency <= 0.0f) {
            return;
        }

        blockEntity.tickCounter++;

        // Calculate adjusted tick interval based on light efficiency
        int adjustedTickInterval = blockEntity.calculateAdjustedTickInterval(lightEfficiency);

        if (blockEntity.tickCounter >= adjustedTickInterval) {
            blockEntity.tickCounter = 0;
            blockEntity.growCrop((ServerLevel) level, cropPos);
        }
    }
}

