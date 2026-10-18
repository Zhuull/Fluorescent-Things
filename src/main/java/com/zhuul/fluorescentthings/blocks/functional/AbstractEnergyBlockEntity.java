package com.zhuul.fluorescentthings.blocks.functional;

import com.zhuul.fluorescentthings.blocks.functional.common.MachineEnergyStorage;
import com.zhuul.fluorescentthings.items.functional.upgrades.UpgradeItem;
import com.zhuul.fluorescentthings.items.functional.upgrades.UpgradeSlotSpec;
import com.zhuul.fluorescentthings.items.functional.upgrades.UpgradeType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.energy.IEnergyStorage;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;
import java.util.List;

public abstract class AbstractEnergyBlockEntity extends AbstractInventoryBlockEntity {

    public static final int DATA_ENERGY_INDEX = 0;       // 0 = low half, 1 = high half
    public static final int DATA_MAX_ENERGY_INDEX = 2;   // 2 = low half, 3 = high half
    public static final int DATA_RECEIVE_ENERGY_INDEX = 4;
    public static final int DATA_LAST_RECEIVED_INDEX = 6;
    public static final int DATA_COMMON_COUNT = 8;

    protected final MachineEnergyStorage energyStorage;
    protected final ContainerData data;

    private final int leadingSlots;
    private final List<UpgradeSlotSpec> upgradeSlots;
    private boolean needsRecompute = true; // initialized to true so stats are computed on first tick after world load

    protected AbstractEnergyBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState blockState,
                                        int slots, List<UpgradeSlotSpec> upgradeSlots,
                                        int energyCapacity, int maxReceive, int maxExtract) {
        super(type, pos, blockState, slots + upgradeSlots.size());
        this.leadingSlots = slots;
        this.upgradeSlots = upgradeSlots;
        this.energyStorage = new MachineEnergyStorage(energyCapacity, maxReceive, maxExtract, 0, this::onEnergyChanged);
        this.data = new ContainerData() {
            @Override
            public int get(int index) {
                return switch (index) {
                    case DATA_ENERGY_INDEX -> lo(energyStorage.getEnergyStored());
                    case DATA_ENERGY_INDEX + 1 -> hi(energyStorage.getEnergyStored());
                    case DATA_MAX_ENERGY_INDEX -> lo(energyStorage.getMaxEnergyStored());
                    case DATA_MAX_ENERGY_INDEX + 1 -> hi(energyStorage.getMaxEnergyStored());
                    case DATA_RECEIVE_ENERGY_INDEX -> lo(energyStorage.getMaxReceive());
                    case DATA_RECEIVE_ENERGY_INDEX + 1 -> hi(energyStorage.getMaxReceive());
                    case DATA_LAST_RECEIVED_INDEX -> lo(energyStorage.getLastReceived());
                    case DATA_LAST_RECEIVED_INDEX + 1 -> hi(energyStorage.getLastReceived());
                    default -> getExtraData(index);
                };
            }

            @Override
            public void set(int index, int value) {
                // Never called on the server
            }

            @Override
            public int getCount() {
                return DATA_COMMON_COUNT + getExtraDataCount();
            }
        };
    }

    /**
     * Server tick, called by the block ticker. Does nothing by default.
     */
    public void tick(Level level, BlockPos pos, BlockState state) {
    }

    // ==================== ContainerData helpers ====================

    protected int getExtraData(int index) {
        return 0;
    }

    protected int getExtraDataCount() {
        return 0;
    }

    public static int lo(int value) {
        return value & 0xFFFF;
    }

    public static int hi(int value) {
        return value >>> 16;
    }

    public static int readInt(ContainerData data, int loIndex) {
        return (data.get(loIndex + 1) << 16) | (data.get(loIndex) & 0xFFFF);
    }

    // ==================== Upgrades ====================

    /**
     * Number of ContainerData values of this machine (the client menu needs it to build its copy).
     */
    public final int getDataCount() {
        return data.getCount();
    }

    /** Index of the first upgrade slot. */
    public final int getFirstUpgradeSlot() {
        return leadingSlots;
    }

    public final int getUpgradeSlotCount() {
        return upgradeSlots.size();
    }

    protected final boolean isUpgradeSlot(int slot) {
        return slot >= leadingSlots && slot < leadingSlots + upgradeSlots.size();
    }

    private UpgradeSlotSpec upgradeSpecAt(int slot) {
        return upgradeSlots.get(slot - leadingSlots);
    }

    /**
     * @return the slot index holding the given upgrade type, or -1 if this machine does not accept it
     */
    public final int upgradeSlotIndex(UpgradeType type) {
        for (int i = 0; i < upgradeSlots.size(); i++) {
            if (upgradeSlots.get(i).type() == type) return leadingSlots + i;
        }
        return -1;
    }

    /**
     * @return number of upgrades of the given type currently installed (0 if the machine does not accept it)
     */
    public final int upgradeCount(UpgradeType type) {
        int slot = upgradeSlotIndex(type);
        return slot < 0 ? 0 : inventory.getStackInSlot(slot).getCount();
    }

    /**
     * @return maximum number of upgrades of the given type this machine accepts (0 if it does not accept it)
     */
    public final int upgradeMax(UpgradeType type) {
        for (UpgradeSlotSpec spec : upgradeSlots) {
            if (spec.type() == type) return spec.maxCount();
        }
        return 0;
    }

    /**
     * @return how full the upgrade slot of this type is, from 0.0 to 1.0 (0.0 if the machine does not accept it)
     */
    protected final double upgradeRatio(UpgradeType type) {
        int max = upgradeMax(type);
        return max == 0 ? 0.0 : (double) upgradeCount(type) / max;
    }

    /**
     * Ask for the machine stats to be recomputed at the next tick (call it when something they depend on changes).
     */
    protected final void requestRecompute() {
        this.needsRecompute = true;
    }

    /**
     * To be called at the beginning of the server tick.
     */
    protected final void recomputeIfNeeded() {
        if (!needsRecompute) return;
        needsRecompute = false;
        if (level == null || level.isClientSide()) return;
        recomputeMachineParams();
    }

    /**
     * Apply the effect of the installed upgrades (speed, consumption, capacity...). Server side only.
     */
    protected void recomputeMachineParams() {
    }

    @Override
    protected boolean isItemValid(int slot, ItemStack stack) {
        if (isUpgradeSlot(slot)) {
            return UpgradeItem.isOfType(stack, upgradeSpecAt(slot).type());
        }
        return super.isItemValid(slot, stack);
    }

    @Override
    protected int getSlotLimit(int slot) {
        if (isUpgradeSlot(slot)) {
            return upgradeSpecAt(slot).maxCount();
        }
        return super.getSlotLimit(slot);
    }

    @Override
    protected void onSlotChanged(int slot) {
        super.onSlotChanged(slot);
        if (isUpgradeSlot(slot)) {
            requestRecompute();
        }
    }

    // ==================== Energy ====================

    /**
     * Flag the chunk as needing to be saved, without anything else.
     */
    protected final void markSaveNeeded() {
        if (level != null) {
            level.blockEntityChanged(worldPosition);
            //level.invalidateCapabilities(getBlockPos());
        }
    }

    protected void onEnergyChanged() {
        // The energy is synced to the open menu through ContainerData, nothing else needs it on the client.
        markSaveNeeded();
    }

    /**
     * Used for the energy capability registration. Generators can override it to restrict what each face exposes.
     */
    public IEnergyStorage getEnergyStorage(@Nullable Direction side) {
        return energyStorage;
    }

    /**
     * Default comparator output: percentage of charge (0 = empty, 15 = full).
     */
    public int getComparatorSignal() {
        int stored = energyStorage.getEnergyStored();
        int max = energyStorage.getMaxEnergyStored();
        if (stored <= 0 || max <= 0) return 0;
        return 1 + (int) ((long) stored * 14 / max);
    }

    // ==================== NBT ====================

    @Override
    protected void saveExtra(@NotNull CompoundTag tag, HolderLookup.@NotNull Provider registries) {
        tag.put("energy", energyStorage.serializeNBT(registries));
    }

    @Override
    protected void loadExtra(@NotNull CompoundTag tag, HolderLookup.@NotNull Provider registries) {
        // NeoForge's EnergyStorage throws if the tag is missing, so check first
        if (tag.contains("energy")) {
            energyStorage.deserializeNBT(registries, tag.get("energy"));
        }
    }
}
