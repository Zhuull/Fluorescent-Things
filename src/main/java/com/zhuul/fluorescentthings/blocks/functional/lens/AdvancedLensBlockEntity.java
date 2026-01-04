package com.zhuul.fluorescentthings.blocks.functional.lens;

import com.zhuul.fluorescentthings.init.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;

/**
 * BlockEntity for Advanced Photofarm Lens.
 * Requires energy to function and allows efficiency adjustment via GUI.
 * 
 * TODO: Add energy storage and consumption
 * TODO: Add GUI interaction
 * TODO: Implement efficiency multiplier (1.0 to 2.0)
 */
public class AdvancedLensBlockEntity extends BaseLensBlockEntity {
    
    // TODO: Add energy storage
    // private int energy = 0;
    // private static final int MAX_ENERGY = 10000;
    
    // Efficiency multiplier (1.0 = base speed, 2.0 = double speed)
    private float efficiencyMultiplier = 1.0f;

    public AdvancedLensBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.ADVANCED_LENS_BLOCK_ENTITY.get(), pos, state);
    }

    /**
     * Server-side ticker.
     * TODO: Add energy consumption check before growing crops
     */
    public static void serverTick(Level level, BlockPos pos, BlockState state, AdvancedLensBlockEntity blockEntity) {
        // Detect crop position
        BlockPos cropPos = blockEntity.findCropPosition((ServerLevel) level, pos);

        if (cropPos == null) {
            blockEntity.currentEfficiency = 0.0f;
            blockEntity.cropDetected = false;
            blockEntity.cropMature = false;
            blockEntity.detectedCropPos = null;
            return;
        }

        blockEntity.cropDetected = true;
        blockEntity.detectedCropPos = cropPos;

        // Calculate light efficiency
        float lightEfficiency = blockEntity.calculateLightEfficiency((ServerLevel) level, pos);
        blockEntity.currentEfficiency = lightEfficiency * blockEntity.efficiencyMultiplier;

        if (lightEfficiency <= 0.0f) {
            return;
        }

        // TODO: Check if enough energy is available
        // if (blockEntity.energy < getEnergyConsumption()) return;

        blockEntity.tickCounter++;

        // Calculate adjusted tick interval with efficiency multiplier
        int adjustedTickInterval = blockEntity.calculateAdjustedTickInterval(lightEfficiency, blockEntity.efficiencyMultiplier);

        if (blockEntity.tickCounter >= adjustedTickInterval) {
            blockEntity.tickCounter = 0;
            // TODO: Consume energy here
            // blockEntity.energy -= getEnergyConsumption();
            
            // Apply bonus growth ticks based on efficiency multiplier
            int bonusTicks = Math.max(1, (int) blockEntity.efficiencyMultiplier);
            blockEntity.growCrop((ServerLevel) level, cropPos, bonusTicks);
        }
    }

    // Getters/Setters for efficiency multiplier
    public float getEfficiencyMultiplier() {
        return efficiencyMultiplier;
    }

    public void setEfficiencyMultiplier(float multiplier) {
        this.efficiencyMultiplier = Math.clamp(multiplier, 1.0f, 2.0f);
        setChanged();
    }

    // NBT Save/Load
    @Override
    protected void saveAdditional(@NotNull CompoundTag tag, HolderLookup.@NotNull Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putFloat("EfficiencyMultiplier", efficiencyMultiplier);
        // TODO: Save energy
        // tag.putInt("Energy", energy);
    }

    @Override
    protected void loadAdditional(@NotNull CompoundTag tag, HolderLookup.@NotNull Provider registries) {
        super.loadAdditional(tag, registries);
        efficiencyMultiplier = tag.getFloat("EfficiencyMultiplier");
        // TODO: Load energy
        // energy = tag.getInt("Energy");
    }
}

