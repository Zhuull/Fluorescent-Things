package com.zhuul.fluorescentthings.blocks.functional.pulverizer;

import com.zhuul.fluorescentthings.blocks.functional.AbstractInventoryBlockEntity;
import com.zhuul.fluorescentthings.blocks.functional.SlotRestrictedHandler;
import com.zhuul.fluorescentthings.gui.screen.PulverizerMenu;
import com.zhuul.fluorescentthings.init.ModBlockEntities;
import com.zhuul.fluorescentthings.items.functional.upgrades.CapacityUpgrade;
import com.zhuul.fluorescentthings.items.functional.upgrades.EfficiencyUpgrade;
import com.zhuul.fluorescentthings.items.functional.upgrades.RedstoneUpgrade;
import com.zhuul.fluorescentthings.items.functional.upgrades.SpeedUpgrade;
import com.zhuul.fluorescentthings.recipe.ModRecipes;
import com.zhuul.fluorescentthings.recipe.PulverizerRecipe;
import com.zhuul.fluorescentthings.recipe.PulverizerRecipeInput;
import com.zhuul.fluorescentthings.utils.ModTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.energy.EnergyStorage;
import net.neoforged.neoforge.energy.IEnergyStorage;
import net.neoforged.neoforge.items.IItemHandler;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;
import java.util.Set;

public class PulverizerBlockEntity extends AbstractInventoryBlockEntity {

    public static final int INPUT_SLOT = 0;
    public static final int OUTPUT_SLOT = 1;
    public static final int ENERGY_SLOT = 2;
    public static final int SPEED_UPGRADE_SLOT = 3;
    public static final int EFFICIENCY_UPGRADE_SLOT = 4;
    public static final int CAPACITY_UPGRADE_SLOT = 5;
    public static final int REDSTONE_UPGRADE_SLOT = 6;
    public static final int MAX_SPEED_UPGRADE = 4;//TODO: put it in config
    public static final int MAX_EFFICIENCY_UPGRADE = 4;//TODO: put it in config
    public static final int MAX_CAPACITY_UPGRADE = 4;//TODO: put it in config
    public static final int MAX_REDSTONE_UPGRADE = 1;
    public static final int BASE_PROGRESS_LENGTH = 70;
    private static final int DEFAULT_STACK_SIZE = 64;
    public static final int DATA_PROGRESS_INDEX = 0;
    public static final int DATA_MAX_PROGRESS_INDEX = 1;
    public static final int DATA_ENERGY_INDEX = 2;
    public static final int DATA_MAX_ENERGY_INDEX = 3;
    public static final int DATA_SLOTS = 4;
    private static final int ENERGY_CAPACITY = 10000;
    private static final int ENERGY_MAX_RECEIVE = 256;
    private static final int ENERGY_COST_PER_TICK = 20;


    protected final ContainerData data;
    private final IItemHandler externalHandler;
    private int progress = 0;
    private int maxProgress = BASE_PROGRESS_LENGTH;
    private int energy = 0;
    private int maxEnergy = ENERGY_CAPACITY;
    private final PulverizerEnergyStorage energyStorage;

    public PulverizerBlockEntity(BlockPos pos, BlockState blockState) {
        super(ModBlockEntities.PULVERIZER_BLOCK_ENTITY.get(), pos, blockState, PulverizerMenu.PULVERIZER_SLOTS);
        // let hopper insert/extract from input/output slots
        this.externalHandler = new SlotRestrictedHandler(inventory, Set.of(INPUT_SLOT, ENERGY_SLOT), Set.of(OUTPUT_SLOT, ENERGY_SLOT));

        data = new ContainerData() {
            @Override
            public int get(int index) {
                return switch (index) {
                    case DATA_PROGRESS_INDEX -> PulverizerBlockEntity.this.progress;
                    case DATA_MAX_PROGRESS_INDEX -> PulverizerBlockEntity.this.maxProgress;
                    case DATA_ENERGY_INDEX -> PulverizerBlockEntity.this.energy;
                    case DATA_MAX_ENERGY_INDEX -> PulverizerBlockEntity.this.maxEnergy;
                    default -> DATA_PROGRESS_INDEX;
                };
            }

            @Override
            public void set(int index, int value) {
                switch (index) {
                    case DATA_PROGRESS_INDEX:
                        PulverizerBlockEntity.this.progress = value;
                        break;
                    case DATA_MAX_PROGRESS_INDEX:
                        PulverizerBlockEntity.this.maxProgress = value;
                        break;
                    case DATA_ENERGY_INDEX:
                        PulverizerBlockEntity.this.energy = value;
                        break;
                    case DATA_MAX_ENERGY_INDEX:
                        PulverizerBlockEntity.this.maxEnergy = value;
                        break;
                }
            }

            @Override
            public int getCount() {
                return DATA_SLOTS; // how many variables we want to save in this container
            }
        };

        this.energyStorage = new PulverizerEnergyStorage(ENERGY_CAPACITY, ENERGY_MAX_RECEIVE, 0, 0);
    }

    private void onEnergyChanged() {
        setChanged();
        if (level != null && !level.isClientSide()) {
            level.sendBlockUpdated(getBlockPos(), getBlockState(), getBlockState(), 3);
            level.invalidateCapabilities(getBlockPos());
        }
    }

    private class PulverizerEnergyStorage extends EnergyStorage {
        public PulverizerEnergyStorage(int capacity, int maxReceive, int maxExtract, int initial) {
            super(capacity, maxReceive, maxExtract, initial);
        }

        @Override
        public int receiveEnergy(int toReceive, boolean simulate) {
            int received = super.receiveEnergy(toReceive, simulate);
            if (!simulate && received > 0) {
                onEnergyChanged();
            }
            return received;
        }

        public int consumeEnergy(int amount) {
            int consumed = Math.min(this.energy, amount);
            this.energy -= consumed;
            if (consumed > 0) onEnergyChanged();
            return consumed;
        }

        /**
         * Inject energy bypassing the maxReceive limit. Used for "all-or-nothing"
         * batteries (e.g. EnergeticSheeps wool) that only deliver in single bursts.
         * Excess that overflows the capacity is discarded.
         */
        public int forceReceiveEnergy(int amount) {
            int accepted = Math.min(amount, this.capacity - this.energy);
            if (accepted > 0) {
                this.energy += accepted;
                onEnergyChanged();
            }
            return accepted;
        }
    }

    @Override
    protected void saveExtra(@NotNull CompoundTag tag, HolderLookup.@NotNull Provider registries) {
        tag.putInt("pulverizer.progress", progress);
        tag.putInt("pulverizer.max_progress", maxProgress);
        tag.put("pulverizer.energy", energyStorage.serializeNBT(registries));
    }

    @Override
    protected void loadExtra(@NotNull CompoundTag tag, HolderLookup.@NotNull Provider registries) {
        progress = tag.getInt("pulverizer.progress");
        maxProgress = tag.getInt("pulverizer.max_progress");
        energyStorage.deserializeNBT(registries, tag.get("pulverizer.energy"));
    }

    public void tick(Level level, BlockPos blockPos, BlockState blockState) {
        chargeFromBatterySlot();
        this.energy = energyStorage.getEnergyStored();
        boolean wasLit = blockState.getValue(PulverizerBlock.LIT);
        boolean isLit = false;

        if (hasRecipe()) {
            energyStorage.consumeEnergy(ENERGY_COST_PER_TICK);
            progress();
            isLit = true;

            if (hasFinished()) {
                craftItem();
                resetProgress();
            }
        } else {
            resetProgress();
        }
        if (wasLit != isLit) {
            level.setBlock(blockPos, blockState.setValue(PulverizerBlock.LIT, isLit), Block.UPDATE_ALL);
        }
        setChanged(level, blockPos, blockState);
    }

    private void chargeFromBatterySlot() {
        ItemStack stack = inventory.getStackInSlot(ENERGY_SLOT);
        if (stack.isEmpty()) return;

        IEnergyStorage itemEnergy = stack.getCapability(Capabilities.EnergyStorage.ITEM);
        if (itemEnergy == null || !itemEnergy.canExtract()) return;

        int spaceLeft = energyStorage.getMaxEnergyStored() - energyStorage.getEnergyStored();
        if (spaceLeft <= 0) return;

        // Standard incremental batteries: extract up to our per-tick rate.
        int incrementalSim = itemEnergy.extractEnergy(Math.min(ENERGY_MAX_RECEIVE, spaceLeft), true);
        if (incrementalSim > 0) {
            int extracted = itemEnergy.extractEnergy(incrementalSim, false);
            if (extracted > 0) {
                energyStorage.receiveEnergy(extracted, false);
                setChanged();
            }
            return;
        }

        // All-or-nothing batteries (e.g. EnergeticSheeps wool): they only release
        // their full capacity in a single burst. We must ask for the entire stored
        // amount, bypass our maxReceive, and accept that overflow is discarded.
        int itemStored = itemEnergy.getEnergyStored();
        if (itemStored <= 0) return;
        if (itemEnergy.extractEnergy(itemStored, true) == itemStored) {
            itemEnergy.extractEnergy(itemStored, false);
            energyStorage.forceReceiveEnergy(itemStored);
            setChanged();
        }
    }

    private void resetProgress() {
        progress = 0;
        maxProgress = BASE_PROGRESS_LENGTH;
    }

    private void progress() {
        progress++;
    }

    private boolean hasFinished() {
        return this.progress >= this.maxProgress;
    }

    private void craftItem() {
        Optional<RecipeHolder<PulverizerRecipe>> recipe = getCurrentRecipe();
        ItemStack output = recipe.get().value().output();

        inventory.extractItem(INPUT_SLOT, recipe.get().value().inputItem().count(), false);
        inventory.setStackInSlot(OUTPUT_SLOT, new ItemStack(output.getItem(), inventory.getStackInSlot(OUTPUT_SLOT).getCount() + output.getCount()));
    }

    private boolean hasRecipe() {
        Optional<RecipeHolder<PulverizerRecipe>> recipe = getCurrentRecipe();
        if (recipe.isEmpty()) {
            return false;
        }

        ItemStack output = recipe.get().value().output();

        return canInsertAmountIntoOutputSlot(output.getCount())
                && canInsertItemIntoOutputSlot(output)
                && energyStorage.getEnergyStored() >= ENERGY_COST_PER_TICK;
    }

    private Optional<RecipeHolder<PulverizerRecipe>> getCurrentRecipe() {
        return ((ServerLevel) this.level).recipeAccess().getRecipeFor(
                ModRecipes.PULVERIZER_TYPE.get(),
                new PulverizerRecipeInput(inventory.getStackInSlot(INPUT_SLOT)),
                level
        );
    }

    private boolean canInsertItemIntoOutputSlot(ItemStack output) {
        ItemStack outputSlot = inventory.getStackInSlot(OUTPUT_SLOT);
        return outputSlot.isEmpty() || outputSlot.getItem() == output.getItem();
    }

    private boolean canInsertAmountIntoOutputSlot(int count) {
        ItemStack outputSlot = inventory.getStackInSlot(OUTPUT_SLOT);
        int maxCount = outputSlot.isEmpty() ? DEFAULT_STACK_SIZE : outputSlot.getMaxStackSize();
        int currentCount = outputSlot.getCount();
        return maxCount >= currentCount + count;
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable("block.fluorescentthings.pulverizer");
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new PulverizerMenu(containerId, playerInventory, this, this.data);
    }

    @Override
    protected boolean isItemValid(int slot, ItemStack stack) {
        if (slot == SPEED_UPGRADE_SLOT) return stack.getItem() instanceof SpeedUpgrade;
        if (slot == EFFICIENCY_UPGRADE_SLOT) return stack.getItem() instanceof EfficiencyUpgrade;
        if (slot == CAPACITY_UPGRADE_SLOT) return stack.getItem() instanceof CapacityUpgrade;
        if (slot == REDSTONE_UPGRADE_SLOT) return stack.getItem() instanceof RedstoneUpgrade;

        if (slot == INPUT_SLOT) {
            return stack.getCapability(Capabilities.EnergyStorage.ITEM) == null && !stack.is(ModTags.Items.UPGRADE); // all execpt energy and upgrade items
        }
        if (slot == ENERGY_SLOT) {
            IEnergyStorage e = stack.getCapability(Capabilities.EnergyStorage.ITEM);
            return e != null && e.canExtract();
        }
        return false;
    }

    @Override
    protected int getSlotLimit(int slot) {
        return switch (slot) {
            case SPEED_UPGRADE_SLOT -> MAX_SPEED_UPGRADE;
            case EFFICIENCY_UPGRADE_SLOT -> MAX_EFFICIENCY_UPGRADE;
            case CAPACITY_UPGRADE_SLOT -> MAX_CAPACITY_UPGRADE;
            case REDSTONE_UPGRADE_SLOT -> MAX_REDSTONE_UPGRADE;
            default -> super.getSlotLimit(slot);
        };
    }

    public IItemHandler getExternalItemHandler() {
        return externalHandler;
    }

    public IEnergyStorage getEnergyStorage() {
        return energyStorage;
    }
}
