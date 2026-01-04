package com.zhuul.fluorescentthings.blocks.functional.lens;

import com.zhuul.fluorescentthings.Config;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

/**
 * Base class for all Lens BlockEntities.
 * Provides common functionality for crop detection, light calculation, and growth.
 */
public abstract class BaseLensBlockEntity extends BlockEntity {

    protected int tickCounter = 0;
    protected float currentEfficiency = 0.0f;
    protected boolean cropDetected = false;
    protected boolean cropMature = false;
    protected BlockPos detectedCropPos = null;

    public BaseLensBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    // ==================== Common Crop Detection ====================

    /**
     * Finds the crop position below this lens.
     * Checks two positions: directly below (1 block) or 2 blocks below (with air gap).
     *
     * @return BlockPos of the crop, or null if no valid crop found
     */
    protected BlockPos findCropPosition(ServerLevel level, BlockPos lensPos) {
        // Position 1: directly below (farmland -> crops -> lens)
        BlockPos pos1 = lensPos.below();
        if (isValidCrop(level, pos1)) {
            return pos1;
        }

        // Position 2: 2 blocks below (farmland -> crops -> air -> lens)
        BlockPos pos2 = lensPos.below(2);
        BlockPos airPos = lensPos.below();

        // Check that the block is not view blocking
        if (level.getBlockState(airPos).isAir() && isValidCrop(level, pos2)) {
            return pos2;
        }

        return null;
    }

    /**
     * Checks if the block at the given position is a valid crop (CropBlock or StemBlock).
     */
    protected boolean isValidCrop(ServerLevel level, BlockPos pos) {
        BlockState state = level.getBlockState(pos);
        Block block = state.getBlock();
//        return block instanceof CropBlock || block instanceof StemBlock || block instanceof AttachedStemBlock;
        return block instanceof BushBlock || block instanceof CactusBlock || block instanceof SugarCaneBlock;
    }

    // ==================== Common Light Calculation ====================

    /**
     * Calculates light efficiency based on block light + skylight.
     * Maximum light = 14 (block) + 15 (sky) = 29 total
     * Returns a value between 0.0 and 1.0
     */
    protected float calculateLightEfficiency(ServerLevel level, BlockPos pos) {
        final float MAX = 29f;
        int blockLight = level.getBrightness(LightLayer.BLOCK, pos);
        int sunlight = 15 - level.getSkyDarken(); // based on hour of the day

        if (!level.canSeeSky(pos)) {
            sunlight = 0; // if sky is obstructed => 0 anyway
        }

        int totalLight = blockLight + sunlight;
        return Math.min(1.0f, totalLight / MAX);
    }

    // ==================== Common Growth Logic ====================

    /**
     * Grows the crop at the given position by applying bonus growth ticks.
     * Uses randomTick like mineral farmlands for more natural growth behavior.
     *
     * @param bonusTicks Number of random ticks to apply (default: 1)
     */
    protected void growCrop(ServerLevel level, BlockPos cropPos, int bonusTicks) {
        BlockState cropState = level.getBlockState(cropPos);
        Block block = cropState.getBlock();

        if (block instanceof CactusBlock || block instanceof SugarCaneBlock || block instanceof BushBlock) {
            for (int i = 0; i < bonusTicks; i++) {
                cropState = level.getBlockState(cropPos);
                if (block instanceof CropBlock cropBlock && cropBlock.isMaxAge(cropState)) {
                    cropMature = true;
                    break;
                }
                cropState.randomTick(level, cropPos, level.random);
            }
        }
        else if (block instanceof StemBlock) {
            for (int i = 0; i < bonusTicks; i++) {
                cropState = level.getBlockState(cropPos);
                cropState.randomTick(level, cropPos, level.random);
            }
        } else if (block instanceof AttachedStemBlock) {
            cropMature = true;
        }
    }

    /**
     * Grows the crop with 1 bonus tick (convenience method).
     */
    protected void growCrop(ServerLevel level, BlockPos cropPos) {
        growCrop(level, cropPos, 1);
    }

// ==================== Common Tick Interval Calculation ====================

    /**
     * Calculates the adjusted tick interval based on light efficiency and optional multiplier.
     *
     * @param lightEfficiency Light efficiency (0.0 to 1.0)
     * @param multiplier      Optional efficiency multiplier (default: 1.0)
     * @return Adjusted tick interval
     */
    protected int calculateAdjustedTickInterval(float lightEfficiency, float multiplier) {
        int baseTickInterval = Config.LENS_TICK_INTERVAL.get();
        float totalEfficiency = lightEfficiency * multiplier;
        return Math.max(1, (int) (baseTickInterval / totalEfficiency));
    }

    /**
     * Calculates the adjusted tick interval without multiplier (convenience method).
     */
    protected int calculateAdjustedTickInterval(float lightEfficiency) {
        return calculateAdjustedTickInterval(lightEfficiency, 1.0f);
    }

// ==================== Getters for Jade Integration ====================

    public float getCurrentEfficiency() {
        return currentEfficiency;
    }

    public boolean isCropDetected() {
        return cropDetected;
    }

    public boolean isCropMature() {
        return cropMature;
    }

    /**
     * Returns the ResourceLocation (ID) of the detected crop block.
     * Returns null if no crop is detected or if the world is not available.
     */
    @Nullable
    public String getDetectedCropId(ServerLevel level) {
        if (detectedCropPos == null || !cropDetected) {
            return null;
        }

        ResourceLocation blockId = BuiltInRegistries.BLOCK.getKey(level.getBlockState(detectedCropPos).getBlock());

        return blockId.toString();
    }
}

