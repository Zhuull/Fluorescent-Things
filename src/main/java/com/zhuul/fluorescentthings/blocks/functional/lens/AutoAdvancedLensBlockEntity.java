package com.zhuul.fluorescentthings.blocks.functional.lens;

import com.zhuul.fluorescentthings.init.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;

/**
 * BlockEntity for Automatic Advanced Photofarm Lens.
 * Extends Advanced Lens with automatic harvesting and replanting capabilities.
 * 
 * Inventory structure:
 * - Slots 0-3: General storage (harvest output, seed input)
 * - Slot 4: Seed buffer (never exported, keeps minimum 1 seed for replanting)
 * 
 * TODO: Add inventory implementation (Container interface)
 * TODO: Add auto-harvest logic (check if crop is mature)
 * TODO: Add auto-replant logic (use seed from buffer)
 * TODO: Add export to storage above (check for Container capability above)
 * TODO: Add GUI menu
 */
public class AutoAdvancedLensBlockEntity extends BaseLensBlockEntity {

    private float efficiencyMultiplier = 1.0f;
    
    // Internal inventory: 4 general slots + 1 seed buffer slot
    private NonNullList<ItemStack> inventory = NonNullList.withSize(5, ItemStack.EMPTY);
    
    // Slot indices
    @SuppressWarnings("unused")
    private static final int GENERAL_SLOTS_START = 0;
    @SuppressWarnings("unused")
    private static final int GENERAL_SLOTS_END = 3;
    @SuppressWarnings("unused")
    private static final int SEED_BUFFER_SLOT = 4;

    public AutoAdvancedLensBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.AUTO_ADVANCED_LENS_BLOCK_ENTITY.get(), pos, state);
    }

    /**
     * Server-side ticker.
     * TODO: Add auto-harvest and replant logic
     * TODO: Add export to storage above
     */
    public static void serverTick(Level level, BlockPos pos, BlockState state, AutoAdvancedLensBlockEntity blockEntity) {
        BlockPos cropPos = blockEntity.findCropPosition((ServerLevel) level, pos);

        if (cropPos == null) {
            blockEntity.currentEfficiency = 0.0f;
            blockEntity.cropDetected = false;
            blockEntity.detectedCropPos = null;
            return;
        }

        blockEntity.cropDetected = true;
        blockEntity.detectedCropPos = cropPos;

        float lightEfficiency = blockEntity.calculateLightEfficiency((ServerLevel) level, pos);
        blockEntity.currentEfficiency = lightEfficiency * blockEntity.efficiencyMultiplier;

        if (lightEfficiency <= 0.0f) {
            return;
        }

        blockEntity.tickCounter++;

        // Calculate adjusted tick interval with efficiency multiplier
        int adjustedTickInterval = blockEntity.calculateAdjustedTickInterval(lightEfficiency, blockEntity.efficiencyMultiplier);

        if (blockEntity.tickCounter >= adjustedTickInterval) {
            blockEntity.tickCounter = 0;
            
            // TODO: Check if crop is mature
            // if (isCropMature(level, cropPos)) {
            //     blockEntity.harvestAndReplant(level, cropPos);
            // } else {
                // Apply bonus growth ticks based on efficiency multiplier
                int bonusTicks = Math.max(1, (int) blockEntity.efficiencyMultiplier);
                blockEntity.growCrop((ServerLevel) level, cropPos, bonusTicks);
            // }
            
            // TODO: Try to export items to storage above
            // blockEntity.exportToStorageAbove(level, pos);
        }
    }

    /**
     * TODO: Implement harvest logic
     * - Break the mature crop
     * - Collect drops into inventory
     * - Keep 1 seed in buffer
     * - Replant immediately if seed available
     */
    // private void harvestAndReplant(ServerLevel level, BlockPos cropPos) {
    //     // Harvest logic here
    // }

    /**
     * TODO: Implement export logic
     * - Check for Container/Inventory above (pos.above())
     * - Transfer items from general slots (0-3) to storage
     * - Never export from seed buffer slot (4)
     */
    // private void exportToStorageAbove(Level level, BlockPos lensPos) {
    //     // Export logic here
    // }

    // Inventory access methods (for future GUI)
    public NonNullList<ItemStack> getInventory() {
        return inventory;
    }

    public ItemStack getItem(int slot) {
        return inventory.get(slot);
    }

    public void setItem(int slot, ItemStack stack) {
        inventory.set(slot, stack);
        setChanged();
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
        ContainerHelper.saveAllItems(tag, inventory, registries);
    }

    @Override
    protected void loadAdditional(@NotNull CompoundTag tag, HolderLookup.@NotNull Provider registries) {
        super.loadAdditional(tag, registries);
        efficiencyMultiplier = tag.getFloat("EfficiencyMultiplier");
        ContainerHelper.loadAllItems(tag, inventory, registries);
    }
}
