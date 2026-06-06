package com.zhuul.fluorescentthings.blocks.functional.pulverizer;

import com.zhuul.fluorescentthings.Config;
import com.zhuul.fluorescentthings.blocks.functional.AbstractInventoryBlockEntity;
import com.zhuul.fluorescentthings.blocks.functional.SlotRestrictedHandler;
import com.zhuul.fluorescentthings.blocks.functional.common.RedstoneMode;
import com.zhuul.fluorescentthings.blocks.functional.common.RelativeFace;
import com.zhuul.fluorescentthings.blocks.functional.common.SideConfig;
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
import net.minecraft.core.Direction;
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
import net.neoforged.neoforge.items.ItemHandlerHelper;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Arrays;
import java.util.Optional;
import java.util.Set;

public class PulverizerBlockEntity extends AbstractInventoryBlockEntity {

    public static final int BLOCK_FACE_COUNT = 6;
    public static final int INPUT_SLOT = 0;
    public static final int OUTPUT_SLOT = 1;
    public static final int ENERGY_SLOT = 2;
    public static final int SPEED_UPGRADE_SLOT = 3;
    public static final int EFFICIENCY_UPGRADE_SLOT = 4;
    public static final int CAPACITY_UPGRADE_SLOT = 5;
    public static final int REDSTONE_UPGRADE_SLOT = 6;
    public static final int MAX_REDSTONE_UPGRADE = 1;
    private static final int DEFAULT_STACK_SIZE = 64;
    public static final int DATA_PROGRESS_INDEX = 0;
    public static final int DATA_MAX_PROGRESS_INDEX = 1;
    public static final int DATA_ENERGY_INDEX = 2;
    public static final int DATA_MAX_ENERGY_INDEX = 3;
    public static final int DATA_ENERGY_PER_TICK_INDEX = 4;
    public static final int DATA_ENERGY_PER_OPERATION_INDEX = 5;
    public static final int DATA_REDSTONE_MODE_INDEX = 6;
    public static final int DATA_SIDECONFIG_START_INDEX = 7;
    public static final int DATA_SIDECONFIG_OUTPUT_INDEX = 13;
    public static final int DATA_SLOTS = 14;

    protected final ContainerData data;
    private final IItemHandler externalHandler;
    private int progress = 0;
    private int maxProgress = Config.PULVERIZER_DEFAULT_PROCESSING_TIME.get();
    private int currentEnergyPerTick = Config.PULVERIZER_BASE_ENERGY_PER_TICK.get();
    private int currentEnergyPerOperation = this.currentEnergyPerTick * this.maxProgress;
    private int energy = 0;
    private int maxEnergy = Config.MACHINE_BASE_ENERGY_CAPACITY.get();
    private final PulverizerEnergyStorage energyStorage;
    private boolean needsRecompute = true; // initialized to compute on first tick on world load
    private RedstoneMode redstoneMode = RedstoneMode.DISABLED;
    private final SideConfig[] sideConfigs = new SideConfig[BLOCK_FACE_COUNT];
    private boolean autoOutput = false;

    public PulverizerBlockEntity(BlockPos pos, BlockState blockState) {
        super(ModBlockEntities.PULVERIZER_BLOCK_ENTITY.get(), pos, blockState, PulverizerMenu.PULVERIZER_SLOTS);
        // let hopper insert/extract from input/output slots
        this.externalHandler = new SlotRestrictedHandler(inventory, Set.of(INPUT_SLOT, ENERGY_SLOT), Set.of(OUTPUT_SLOT, ENERGY_SLOT));

        data = new ContainerData() {
            @Override
            public int get(int index) {
                if (index >= DATA_SIDECONFIG_START_INDEX && index < DATA_SIDECONFIG_OUTPUT_INDEX) {
                    return sideConfigs[index - DATA_SIDECONFIG_START_INDEX].ordinal();
                }
                return switch (index) {
                    case DATA_PROGRESS_INDEX -> PulverizerBlockEntity.this.progress;
                    case DATA_MAX_PROGRESS_INDEX -> PulverizerBlockEntity.this.maxProgress;
                    case DATA_ENERGY_INDEX -> PulverizerBlockEntity.this.energy;
                    case DATA_MAX_ENERGY_INDEX -> PulverizerBlockEntity.this.maxEnergy;
                    case DATA_ENERGY_PER_TICK_INDEX -> PulverizerBlockEntity.this.currentEnergyPerTick;
                    case DATA_ENERGY_PER_OPERATION_INDEX -> PulverizerBlockEntity.this.currentEnergyPerOperation;
                    case DATA_REDSTONE_MODE_INDEX -> PulverizerBlockEntity.this.redstoneMode.ordinal();
                    case DATA_SIDECONFIG_OUTPUT_INDEX -> PulverizerBlockEntity.this.autoOutput ? 1 : 0;
                    default -> DATA_PROGRESS_INDEX;
                };
            }

            @Override
            public void set(int index, int value) {
                if (index >= DATA_SIDECONFIG_START_INDEX && index < DATA_SIDECONFIG_START_INDEX + BLOCK_FACE_COUNT) {
                    sideConfigs[index - DATA_SIDECONFIG_START_INDEX] = SideConfig.values()[value];
                }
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
                    case DATA_ENERGY_PER_TICK_INDEX:
                        PulverizerBlockEntity.this.currentEnergyPerTick = value;
                        break;
                    case DATA_ENERGY_PER_OPERATION_INDEX:
                        PulverizerBlockEntity.this.currentEnergyPerOperation = value;
                        break;
                    case DATA_REDSTONE_MODE_INDEX:
                        PulverizerBlockEntity.this.redstoneMode = RedstoneMode.values()[value];
                        break;
                    case DATA_SIDECONFIG_OUTPUT_INDEX:
                        PulverizerBlockEntity.this.autoOutput = value == 1;
                        break;
                }
            }

            @Override
            public int getCount() {
                return DATA_SLOTS; // how many variables we want to save in this container
            }
        };

        this.energyStorage = new PulverizerEnergyStorage(Config.MACHINE_BASE_ENERGY_CAPACITY.get(), Config.MACHINE_BASE_ENERGY_MAX_RECEIVE.get(), 0, 0);
        // Init all face configs to NONE
        Arrays.fill(sideConfigs, SideConfig.NONE);
    }

    private void onEnergyChanged() {
        setChanged();
        if (level != null && !level.isClientSide()) {
            level.sendBlockUpdated(getBlockPos(), getBlockState(), getBlockState(), 3);
            //level.invalidateCapabilities(getBlockPos());
        }
    }

    public @Nullable IItemHandler getItemHandlerForSide(@Nullable Direction worldSide) {
        if (worldSide == null) return inventory; // null = internal access (menus, etc.)

        Direction facing = getBlockState().getValue(PulverizerBlock.FACING);
        RelativeFace relativeFace = RelativeFace.fromWorld(worldSide, facing);
        SideConfig config = sideConfigs[relativeFace.ordinal()];
        return switch (config) {
            case NONE -> null;
            case INPUT -> new SlotRestrictedHandler(inventory, Set.of(INPUT_SLOT, ENERGY_SLOT), Set.of());
            case OUTPUT -> new SlotRestrictedHandler(inventory, Set.of(), Set.of(OUTPUT_SLOT));
            case BOTH -> new SlotRestrictedHandler(inventory, Set.of(INPUT_SLOT, ENERGY_SLOT), Set.of(OUTPUT_SLOT));
        };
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

        public void updateLimits(int capacity, int maxReceive) {
            this.capacity = capacity;
            this.maxReceive = maxReceive;
            if (this.energy > this.capacity) {
                this.energy = this.capacity; // void energy over the limit
                onEnergyChanged();
            }
        }

        public int getMaxReceive() {
            return this.maxReceive;
        }
    }

    @Override
    protected void saveExtra(@NotNull CompoundTag tag, HolderLookup.@NotNull Provider registries) {
        tag.putInt("pulverizer.progress", progress);
        tag.putInt("pulverizer.max_progress", maxProgress);
        tag.put("pulverizer.energy", energyStorage.serializeNBT(registries));
        tag.putInt("pulverizer.redstoneMode", redstoneMode.ordinal());
        tag.putBoolean("pulverizer.autoOutput", autoOutput);
        for (RelativeFace face : RelativeFace.values()) {
            tag.putInt("pulverize.sideconfig." + face.name(), sideConfigs[face.ordinal()].ordinal());
        }
    }

    @Override
    protected void loadExtra(@NotNull CompoundTag tag, HolderLookup.@NotNull Provider registries) {
        progress = tag.getInt("pulverizer.progress");
        maxProgress = tag.getInt("pulverizer.max_progress");
        energyStorage.deserializeNBT(registries, tag.get("pulverizer.energy"));
        // For redstoneMode : ensure the value is in the accepted range of the enum or the game will crash (in case of corrupted NBT)
        int idx = tag.getInt("pulverizer.redstoneMode");
        this.redstoneMode = (idx >= 0 && idx < RedstoneMode.values().length) ? RedstoneMode.values()[idx] : RedstoneMode.DISABLED;

        autoOutput = tag.getBoolean("pulverizer.autoOutput");

        for (RelativeFace face : RelativeFace.values()) {
            int i = tag.getInt("pulverize.sideconfig." + face.name());
            sideConfigs[face.ordinal()] = (i >= 0 && i < SideConfig.values().length) ? SideConfig.values()[i] : SideConfig.NONE;
        }
    }

    public void tick(Level level, BlockPos blockPos, BlockState blockState) {
        //If an upgrade has been inserted or removed, we need to recompute machine stats
        if (needsRecompute) {
            this.needsRecompute = false;
            recomputeMachineParams();
        }

        // check redstone mode before any other action because the entity could be disabled by a redstone signal
        boolean redstonePaused = false;
        boolean hasRedstoneUpgrade = !inventory.getStackInSlot(REDSTONE_UPGRADE_SLOT).isEmpty();
        if (hasRedstoneUpgrade && redstoneMode != RedstoneMode.DISABLED) {
            boolean powered = level.hasNeighborSignal(blockPos);
            boolean shouldRun = (redstoneMode == RedstoneMode.HIGH && powered) || (redstoneMode == RedstoneMode.LOW && !powered);
            redstonePaused = !shouldRun;
        }

        chargeFromBatterySlot();   // Machine can always charge even if powered by redstone
        this.energy = energyStorage.getEnergyStored();

        boolean wasLit = blockState.getValue(PulverizerBlock.LIT);
        boolean isLit = false;

        if (this.autoOutput && Config.MACHINE_AUTO_OUTPUT_ENABLED.get()) {
            autoOutputItems();
        }
        if (!redstonePaused && hasRecipe()) {
            energyStorage.consumeEnergy(this.currentEnergyPerTick);
            progress();
            isLit = true;
            if (hasFinished()) {
                craftItem();
                resetProgress();
            }
            // don't reset the progress if machine is paused by redstone
        } else if (!redstonePaused) {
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
        int incrementalSim = itemEnergy.extractEnergy(Math.min(energyStorage.getMaxReceive(), spaceLeft), true);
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

    private void autoOutputItems() {
        ItemStack outputStack = inventory.getStackInSlot(OUTPUT_SLOT);
        if (outputStack.isEmpty()) return;

        Direction facing = getBlockState().getValue(PulverizerBlock.FACING);

        // cycle all faces
        for (RelativeFace face : RelativeFace.values()) {
            // skip if the face does not allow output
            if (!sideConfigs[face.ordinal()].allowsOutput()) continue;

            Direction worldDir = face.toWorld(facing);
            IItemHandler adjacent = level.getCapability(
                    Capabilities.ItemHandler.BLOCK,
                    worldPosition.relative(worldDir),
                    worldDir.getOpposite() // ex : push to EAST = WEST side of the adjacent block
            );

            // Skip if no adjacent block with an inventory
            if (adjacent == null) continue;

            // Try to insert items -> simulate to see if items can be transfered (if there is enough space for example)
            ItemStack toInsert = inventory.extractItem(OUTPUT_SLOT, outputStack.getCount(), true);
            ItemStack remainder = ItemHandlerHelper.insertItemStacked(adjacent, toInsert, false);
            int inserted = toInsert.getCount() - remainder.getCount();

            if (inserted > 0) {
                inventory.extractItem(OUTPUT_SLOT, inserted, false); //insert for real now
            }

            // If all items have been transfered : stop the process here. No need to check the other faces
            if (inventory.getStackInSlot(OUTPUT_SLOT).isEmpty()) break;
        }
    }

    private boolean hasRecipe() {
        Optional<RecipeHolder<PulverizerRecipe>> recipe = getCurrentRecipe();
        if (recipe.isEmpty()) {
            return false;
        }

        ItemStack output = recipe.get().value().output();

        return canInsertAmountIntoOutputSlot(output.getCount())
                && canInsertItemIntoOutputSlot(output)
                && energyStorage.getEnergyStored() >= this.currentEnergyPerTick;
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

    private void recomputeMachineParams() {
        if (level == null || level.isClientSide()) return;

        // Base values based on configs
        int baseTicks = getCurrentRecipe().flatMap(recipeHolder -> recipeHolder.value().processingTime()).orElseGet(Config.PULVERIZER_DEFAULT_PROCESSING_TIME);
        int baseEnergy = Config.PULVERIZER_BASE_ENERGY_PER_TICK.get();
        int maxSpeedUpgrades = Config.MAX_SPEED_UPGRADE.get();
        int maxEfficiencyUpgrades = Config.MAX_EFFICIENCY_UPGRADE.get();
        int maxCapacityUpgrades = Config.MAX_CAPACITY_UPGRADE.get();
        double multiplier = Config.MACHINE_UPGRADE_MULTIPLIER.get();

        // count upgrade in each slot
        int speedCount = inventory.getStackInSlot(SPEED_UPGRADE_SLOT).getCount();
        int efficiencyCount = inventory.getStackInSlot(EFFICIENCY_UPGRADE_SLOT).getCount();
        int capacityCount = inventory.getStackInSlot(CAPACITY_UPGRADE_SLOT).getCount();

        // comsumption and speed formulas
        double speed = (double) -speedCount / maxSpeedUpgrades;
        double energy = 2.0 * speedCount / maxSpeedUpgrades - (double) efficiencyCount / maxEfficiencyUpgrades;
        double capacity = Math.pow(multiplier, (double) capacityCount / maxCapacityUpgrades);

        int newCapacity = Math.max(1, (int) Math.round(Config.MACHINE_BASE_ENERGY_CAPACITY.get() * capacity));
        int newMaxReceive = Math.max(1, (int) Math.round(Config.MACHINE_BASE_ENERGY_MAX_RECEIVE.get() * capacity));

        this.maxProgress = Math.max(1, (int) Math.round(baseTicks * Math.pow(multiplier, speed)));
        this.currentEnergyPerTick = Math.max(1, (int) Math.round(baseEnergy * Math.pow(multiplier, energy)));
        energyStorage.updateLimits(newCapacity, newMaxReceive);
        this.maxEnergy = newCapacity;
        this.currentEnergyPerOperation = this.currentEnergyPerTick * this.maxProgress;
    }

    @Override
    protected void onSlotChanged(int slot) {
        if (slot == SPEED_UPGRADE_SLOT || slot == EFFICIENCY_UPGRADE_SLOT || slot == CAPACITY_UPGRADE_SLOT || slot == INPUT_SLOT)
            this.needsRecompute = true;

        // reset mode if the upgrade is removed
        if (slot == REDSTONE_UPGRADE_SLOT && inventory.getStackInSlot(REDSTONE_UPGRADE_SLOT).isEmpty())
            this.redstoneMode = RedstoneMode.DISABLED;
    }

    @Override
    protected int getSlotLimit(int slot) {
        return switch (slot) {
            case SPEED_UPGRADE_SLOT -> Config.MAX_SPEED_UPGRADE.get();
            case EFFICIENCY_UPGRADE_SLOT -> Config.MAX_EFFICIENCY_UPGRADE.get();
            case CAPACITY_UPGRADE_SLOT -> Config.MAX_CAPACITY_UPGRADE.get();
            case REDSTONE_UPGRADE_SLOT -> MAX_REDSTONE_UPGRADE;
            default -> super.getSlotLimit(slot);
        };
    }

    public void cycleRedstoneMode() {
        this.redstoneMode = redstoneMode.next();
        setChanged();
    }

    public SideConfig getSideConfig(RelativeFace face) {
        return sideConfigs[face.ordinal()];
    }

    public void cycleSideConfig(RelativeFace face) {
        sideConfigs[face.ordinal()] = sideConfigs[face.ordinal()].next();
        setChanged();
        invalidateCapabilities();
    }

    public void toggleAutoOutput() {
        autoOutput = !autoOutput;
        setChanged();
    }


    public RedstoneMode getRedstoneMode() {
        return redstoneMode;
    }

    public IItemHandler getExternalItemHandler() {
        return externalHandler;
    }

    public IEnergyStorage getEnergyStorage(Direction side) {
        return energyStorage;
    }
}
