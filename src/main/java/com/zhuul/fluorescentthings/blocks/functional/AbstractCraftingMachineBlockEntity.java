package com.zhuul.fluorescentthings.blocks.functional;

import com.zhuul.fluorescentthings.Config;
import com.zhuul.fluorescentthings.blocks.functional.common.CraftingFeatures;
import com.zhuul.fluorescentthings.blocks.functional.common.RedstoneMode;
import com.zhuul.fluorescentthings.blocks.functional.common.RelativeFace;
import com.zhuul.fluorescentthings.blocks.functional.common.SideConfig;
import com.zhuul.fluorescentthings.items.functional.upgrades.UpgradeSlotSpec;
import com.zhuul.fluorescentthings.items.functional.upgrades.UpgradeType;
import com.zhuul.fluorescentthings.utils.ModTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeInput;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.energy.IEnergyStorage;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.ItemHandlerHelper;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;
import java.util.*;

/**
 * Base of the machines that transform items with a recipe, using energy (pulverizer, smelter...).
 * <p>
 * Handles: face configuration, auto output, redstone control (with the REDSTONE upgrade), battery slot,
 * craft progress and the whole server tick. A machine only has to provide its recipe type, how to read its inputs,
 * how to craft, and its base values.
 * <p>
 * Slot layout: [inputs][outputs][battery (optional)][upgrades]
 *
 * @param <I> recipe input type
 * @param <R> recipe type
 */
public abstract class AbstractCraftingMachineBlockEntity<I extends RecipeInput, R extends Recipe<I>> extends AbstractEnergyBlockEntity {

    public static final int BLOCK_FACE_COUNT = 6;
    private static final int AUTO_INPUT_INTERVAL = 8; // ticks between two auto-import attempts

    // ContainerData indexes are ABSOLUTE: the first DATA_COMMON_COUNT ones belong to AbstractEnergyBlockEntity.
    // Values bigger than 16 bits use two consecutive indexes (low half, high half).
    public static final int DATA_PROGRESS_INDEX = DATA_COMMON_COUNT;
    public static final int DATA_MAX_PROGRESS_INDEX = DATA_COMMON_COUNT + 1;
    public static final int DATA_ENERGY_PER_TICK_INDEX = DATA_COMMON_COUNT + 2;        // 2 indexes
    public static final int DATA_ENERGY_PER_OPERATION_INDEX = DATA_COMMON_COUNT + 4;   // 2 indexes
    public static final int DATA_REDSTONE_MODE_INDEX = DATA_COMMON_COUNT + 6;
    public static final int DATA_SIDECONFIG_START_INDEX = DATA_COMMON_COUNT + 7;       // 6 indexes
    public static final int DATA_AUTO_OUTPUT_INDEX = DATA_COMMON_COUNT + 13;
    public static final int DATA_AUTO_INPUT_INDEX = DATA_COMMON_COUNT + 14;
    /**
     * First index available for the values specific to a machine (see getMachineData).
     */
    public static final int DATA_CRAFTING_END = DATA_COMMON_COUNT + 15;

    protected final CraftingFeatures features;

    private final IItemHandler inputHandler;
    private final IItemHandler outputHandler;
    private final IItemHandler bothHandler;

    private int progress = 0;
    private int maxProgress = 1; // real values are computed on the first tick (see recomputeMachineParams)
    private int currentEnergyPerTick = 0;
    private int currentEnergyPerOperation = 0;
    private @Nullable ResourceKey<Recipe<?>> activeRecipe = null;

    private RedstoneMode redstoneMode = RedstoneMode.DISABLED;

    private final SideConfig[] sideConfigs = new SideConfig[BLOCK_FACE_COUNT];
    private boolean autoOutput = false;
    private boolean autoInput = false;

    protected AbstractCraftingMachineBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState blockState, CraftingFeatures features, List<UpgradeSlotSpec> upgradeSlots) {
        super(type, pos, blockState, features.leadingSlots(), upgradeSlots, Config.MACHINE_BASE_ENERGY_CAPACITY.get(), Config.MACHINE_BASE_ENERGY_MAX_RECEIVE.get(), 0);
        this.features = features;

        Arrays.fill(sideConfigs, SideConfig.NONE);

        // Handlers exposed to the outside (hoppers, pipes...), one per face configuration.
        Set<Integer> insertSlots = new HashSet<>();
        Set<Integer> extractSlots = new HashSet<>();
        for (int i = 0; i < features.inputSlots(); i++) {
            insertSlots.add(inputSlot(i));
        }
        if (features.batterySlot()) {
            insertSlots.add(batterySlot());
        }
        for (int i = 0; i < features.outputSlots(); i++) {
            extractSlots.add(outputSlot(i));
        }

        this.inputHandler = new SlotRestrictedHandler(inventory, insertSlots, Set.of());
        this.outputHandler = new SlotRestrictedHandler(inventory, Set.of(), extractSlots);
        this.bothHandler = new SlotRestrictedHandler(inventory, insertSlots, extractSlots);
    }

    // ==================== What a machine must provide ====================

    protected abstract RecipeType<R> getRecipeType();

    /**
     * Build the recipe input from the content of the input slots.
     */
    protected abstract I buildRecipeInput();

    /**
     * @return true if the result of the recipe fits in the output slots
     */
    protected abstract boolean hasRoomForOutput(R recipe);

    /**
     * Consume the inputs and put the result in the output slots.
     */
    protected abstract void craft(R recipe);

    /**
     * Duration of the recipe in ticks, before upgrades.
     */
    protected abstract int processingTimeOf(R recipe);

    /**
     * Duration used when there is no recipe, before upgrades.
     */
    protected abstract int defaultProcessingTime();

    /**
     * Energy used per tick while crafting, before upgrades.
     */
    protected abstract int baseEnergyPerTick();

    /**
     * Optional: machine specific ContainerData values. {@code index} is absolute (>= DATA_CRAFTING_END).
     */
    protected int getMachineData(int index) {
        return 0;
    }

    /**
     * Optional: number of machine specific ContainerData indexes.
     */
    protected int getMachineDataCount() {
        return 0;
    }

    /**
     * Optional: restrict what an input slot accepts. {@code inputIndex} starts at 0.
     */
    protected boolean isInputItemValid(int inputIndex, ItemStack stack) {
        // all except energy and upgrade items
        return stack.getCapability(Capabilities.EnergyStorage.ITEM) == null && !stack.is(ModTags.Items.UPGRADE);
    }

    /**
     * Optional: true if auto-import may pull this item into the input slot {@code inputIndex}.
     * Server side only. By default: same rule as the slot itself.
     */
    protected boolean canAutoImport(int inputIndex, ItemStack stack) {
        return isInputItemValid(inputIndex, stack);
    }

    /**
     * Optional: true if the machine can pay for one tick of work. By default: enough RF.
     */
    protected boolean hasPowerForTick(R recipe) {
        return energyStorage.getEnergyStored() >= this.currentEnergyPerTick;
    }

    /**
     * Optional: speed bonus that does not come from upgrades (1.0 = none, 1.2 = 20% faster).
     * Call requestRecompute() when it changes.
     */
    protected double speedBonus() {
        return 1.0;
    }

    /**
     * Optional: pay for one tick of work. By default: consume RF.
     */
    protected void consumePowerForTick(R recipe) {
        energyStorage.consumeEnergy(this.currentEnergyPerTick);
    }

    // ==================== Slots ====================

    public final int inputSlot(int index) {
        return index;
    }

    public final int outputSlot(int index) {
        return features.inputSlots() + index;
    }

    public final CraftingFeatures getFeatures() {
        return features;
    }

    /**
     * @return the battery slot index, or -1 if the machine has none
     */
    public final int batterySlot() {
        return features.batterySlot() ? features.inputSlots() + features.outputSlots() : -1;
    }

    protected final boolean isInputSlot(int slot) {
        return slot >= 0 && slot < features.inputSlots();
    }

    protected final boolean isOutputSlot(int slot) {
        return slot >= features.inputSlots() && slot < features.inputSlots() + features.outputSlots();
    }

    @Override
    protected boolean isItemValid(int slot, ItemStack stack) {
        if (isInputSlot(slot)) {
            return isInputItemValid(slot, stack);
        }
        if (isOutputSlot(slot)) {
            return false; // only the machine puts items in the output
        }
        if (slot == batterySlot()) {
            IEnergyStorage energy = stack.getCapability(Capabilities.EnergyStorage.ITEM);
            return energy != null && energy.canExtract();
        }
        return super.isItemValid(slot, stack); // upgrade slots
    }

    @Override
    protected void onSlotChanged(int slot) {
        super.onSlotChanged(slot); // upgrade slots -> requestRecompute()

        // processing time depends on the recipe, so it must be recomputed when an input changes
        if (isInputSlot(slot)) {
            requestRecompute();
        }

        // reset the mode if the redstone upgrade is removed
        if (slot == upgradeSlotIndex(UpgradeType.REDSTONE) && inventory.getStackInSlot(slot).isEmpty()) {
            this.redstoneMode = RedstoneMode.DISABLED;
        }
    }

    protected final int getMaxProgress() {
        return maxProgress;
    }

    /**
     * @return true if {@code result} can be added to the output slot (same item and components, enough room)
     */
    protected final boolean canFitInOutput(int slot, ItemStack result) {
        ItemStack current = inventory.getStackInSlot(slot);
        if (current.isEmpty()) {
            return result.getCount() <= result.getMaxStackSize();
        }
        return ItemStack.isSameItemSameComponents(current, result) && current.getCount() + result.getCount() <= current.getMaxStackSize();
    }

    /**
     * Add {@code result} to the output slot. Check canFitInOutput first.
     */
    protected final void insertIntoOutput(int slot, ItemStack result) {
        ItemStack current = inventory.getStackInSlot(slot);
        if (current.isEmpty()) {
            inventory.setStackInSlot(slot, result.copy());
        } else {
            inventory.setStackInSlot(slot, current.copyWithCount(current.getCount() + result.getCount()));
        }
    }

    // ==================== Tick ====================

    @Override
    public void tick(Level level, BlockPos blockPos, BlockState blockState) {
        // If an upgrade has been inserted or removed, we need to recompute machine stats
        recomputeIfNeeded();

        boolean redstonePaused = isPausedByRedstone(level, blockPos);

        chargeFromBatterySlot();   // Machine can always charge even if paused by redstone

        boolean wasLit = blockState.hasProperty(BlockStateProperties.LIT) && blockState.getValue(BlockStateProperties.LIT);
        boolean isLit = false;

        if (features.sideConfig() && this.autoOutput && Config.MACHINE_AUTO_OUTPUT_ENABLED.get()) {
            autoOutputItems();
        }
        if (features.sideConfig() && this.autoInput && Config.MACHINE_AUTO_INPUT_ENABLED.get() && level.getGameTime() % AUTO_INPUT_INTERVAL == 0) {
            autoInputItems();
        }

        // A machine paused by redstone keeps its progress untouched
        if (!redstonePaused) {
            Optional<RecipeHolder<R>> recipe = getCurrentRecipe();
            if (recipe.isEmpty()) {
                resetProgress(); // nothing to craft anymore: the progress is meaningless
            } else {
                RecipeHolder<R> holder = recipe.get();

                // The input switched to another recipe: the progress of the previous one must not carry over
                if (!holder.id().equals(activeRecipe)) {
                    resetProgress();
                    activeRecipe = holder.id();
                }

                if (canWork(holder.value())) {
                    consumePowerForTick(holder.value());
                    progress();
                    isLit = true;
                    if (hasFinished()) {
                        craft(holder.value());
                        resetProgress();
                    }
                } else {
                    // Not enough energy for this tick, or output full: wait while keeping the progress
                    // (and the energy already spent). Stay lit while a craft is in progress to avoid
                    // toggling the block state (and so the lighting) every other tick.
                    isLit = progress > 0;
                }
            }
        }

        if (blockState.hasProperty(BlockStateProperties.LIT) && wasLit != isLit) {
            level.setBlock(blockPos, blockState.setValue(BlockStateProperties.LIT, isLit), Block.UPDATE_ALL);
        }

        energyStorage.endTick();
    }

    private boolean isPausedByRedstone(Level level, BlockPos pos) {
        if (upgradeCount(UpgradeType.REDSTONE) == 0 || redstoneMode == RedstoneMode.DISABLED) {
            return false;
        }

        boolean powered = level.hasNeighborSignal(pos);
        boolean shouldRun = (redstoneMode == RedstoneMode.HIGH && powered) || (redstoneMode == RedstoneMode.LOW && !powered);
        return !shouldRun;
    }

    /**
     * @return true if the machine can advance its craft this tick: room in the output and enough energy
     */
    private boolean canWork(R recipe) {
        return hasRoomForOutput(recipe) && hasPowerForTick(recipe);
    }

    protected final Optional<RecipeHolder<R>> getCurrentRecipe() {
        return ((ServerLevel) this.level).recipeAccess().getRecipeFor(getRecipeType(), buildRecipeInput(), level);
    }

    private void progress() {
        progress++;
        markSaveNeeded();
    }

    private void resetProgress() {
        if (progress != 0) {
            progress = 0;
            markSaveNeeded();
        }
        activeRecipe = null;
    }

    private boolean hasFinished() {
        return this.progress >= this.maxProgress;
    }

    // ==================== Upgrades effect ====================

    @Override
    protected void recomputeMachineParams() {
        double multiplier = Config.MACHINE_UPGRADE_MULTIPLIER.get();
        int baseTicks = getCurrentRecipe().map(holder -> processingTimeOf(holder.value())).orElseGet(this::defaultProcessingTime);

        double speedRatio = upgradeRatio(UpgradeType.SPEED);
        double efficiencyRatio = upgradeRatio(UpgradeType.EFFICIENCY);
        double capacityRatio = upgradeRatio(UpgradeType.CAPACITY);

        // comsumption and speed formulas
        double speed = -speedRatio;
        double energy = 2.0 * speedRatio - efficiencyRatio;
        double capacity = Math.pow(multiplier, capacityRatio);

        int newCapacity = Math.max(1, (int) Math.round(Config.MACHINE_BASE_ENERGY_CAPACITY.get() * capacity));
        int newMaxReceive = Math.max(1, (int) Math.round(Config.MACHINE_BASE_ENERGY_MAX_RECEIVE.get() * capacity));

        this.maxProgress = Math.max(1, (int) Math.round(baseTicks * Math.pow(multiplier, speed) / speedBonus()));
        this.currentEnergyPerTick = Math.max(1, (int) Math.round(baseEnergyPerTick() * Math.pow(multiplier, energy)));
        energyStorage.updateLimits(newCapacity, newMaxReceive);
        this.currentEnergyPerOperation = this.currentEnergyPerTick * this.maxProgress;
    }

    // ==================== Battery ====================

    private void chargeFromBatterySlot() {
        int batterySlot = batterySlot();
        if (batterySlot < 0) return;

        ItemStack stack = inventory.getStackInSlot(batterySlot);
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
        }
    }
    // ==================== Faces and auto output ====================

    public @Nullable IItemHandler getItemHandlerForSide(@Nullable Direction worldSide) {
        if (worldSide == null) return inventory; // null = internal access (menus, etc.)
        if (!features.sideConfig()) return bothHandler;

        Direction facing = getBlockState().getValue(HorizontalDirectionalBlock.FACING);
        RelativeFace relativeFace = RelativeFace.fromWorld(worldSide, facing);
        return switch (sideConfigs[relativeFace.ordinal()]) {
            case NONE -> null;
            case INPUT -> inputHandler;
            case OUTPUT -> outputHandler;
            case BOTH -> bothHandler;
        };
    }

    private void autoOutputItems() {
        Direction facing = getBlockState().getValue(HorizontalDirectionalBlock.FACING);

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

            for (int i = 0; i < features.outputSlots(); i++) {
                int slot = outputSlot(i);
                ItemStack stack = inventory.getStackInSlot(slot);
                if (stack.isEmpty()) continue;

                // Try to insert items -> simulate to see if items can be transfered (if there is enough space for example)
                ItemStack toInsert = inventory.extractItem(slot, stack.getCount(), true);
                ItemStack remainder = ItemHandlerHelper.insertItemStacked(adjacent, toInsert, false);
                int inserted = toInsert.getCount() - remainder.getCount();

                if (inserted > 0) {
                    inventory.extractItem(slot, inserted, false); //insert for real now
                }

                // If all items have been transfered : stop the process here. No need to check the other faces
                // if (inventory.getStackInSlot(slot).isEmpty()) break;
            }
        }
    }

    private void autoInputItems() {
        Direction facing = getBlockState().getValue(HorizontalDirectionalBlock.FACING);

        // cycle all faces
        for (RelativeFace face : RelativeFace.values()) {
            // skip if the face does not allow output
            if (!sideConfigs[face.ordinal()].allowsInput()) continue;

            Direction worldDir = face.toWorld(facing);
            IItemHandler adjacent = level.getCapability(
                    Capabilities.ItemHandler.BLOCK,
                    worldPosition.relative(worldDir),
                    worldDir.getOpposite() // ex : pull to EAST = WEST side of the adjacent block
            );

            // Skip if no adjacent block with an inventory
            if (adjacent == null) continue;

            for (int i = 0; i < features.inputSlots(); i++) {
                // One transfer per call: keeps the cost low with big inventories
                if (pullInto(adjacent, inputSlot(i), i)) return;
            }
        }
    }

    /**
     * Move the first acceptable stack of {@code source} into our input slot.
     * @return true if something has been moved
     */
    private boolean pullInto(IItemHandler source, int slot, int inputIndex) {
        ItemStack current = inventory.getStackInSlot(slot);
        if (!current.isEmpty() && current.getCount() >= current.getMaxStackSize()) return false; // slot full

        for (int s = 0; s < source.getSlots(); s++) {
            ItemStack available = source.extractItem(s, 64, true); // Simulate what can be taken from this slot
            if (available.isEmpty() || !canAutoImport(inputIndex, available)) continue;

            ItemStack notInserted = inventory.insertItem(slot, available, true); // Simulate how much fits in the machine slot
            int toMove = available.getCount() - notInserted.getCount();
            if (toMove <= 0) continue;

            //pull for real now
            ItemStack extracted = source.extractItem(s, toMove, false);
            ItemStack leftover = inventory.insertItem(slot, extracted, false);
            if (!leftover.isEmpty()) {
                // In therory that should not happen but give items back instead of destroy them
                ItemHandlerHelper.insertItemStacked(source, leftover, false);
            }
            return true;
        }
        return false;
    }

    // ==================== Config (buttons of the menu) ====================

    public void cycleRedstoneMode() {
        this.redstoneMode = redstoneMode.next();
        setChanged();
    }

    public RedstoneMode getRedstoneMode() {
        return redstoneMode;
    }

    public SideConfig getSideConfig(RelativeFace face) {
        return sideConfigs[face.ordinal()];
    }

    public void cycleSideConfig(RelativeFace face, boolean reverse) {
        SideConfig current = sideConfigs[face.ordinal()];
        sideConfigs[face.ordinal()] = reverse ? current.previous() : current.next();
        setChanged();
        invalidateCapabilities();
    }

    public void resetSideConfig(RelativeFace face) {
        sideConfigs[face.ordinal()] = SideConfig.NONE;
        setChanged();
        invalidateCapabilities();
    }

    public void toggleAutoOutput() {
        autoOutput = !autoOutput;
        setChanged();
    }

    public void toggleAutoInput() {
        autoInput = !autoInput;
        setChanged();
    }

    // ==================== Comparator ====================

    /**
     * Comparator output: 15 as soon as there is something in an output slot.
     */
    @Override
    public int getComparatorSignal() {
        for (int i = 0; i < features.outputSlots(); i++) {
            if (!inventory.getStackInSlot(outputSlot(i)).isEmpty()) return 15;
        }
        return 0;
    }

    // ==================== ContainerData ====================

    @Override
    protected final int getExtraDataCount() {
        return (DATA_CRAFTING_END - DATA_COMMON_COUNT) + getMachineDataCount();
    }

    @Override
    protected final int getExtraData(int index) {
        if (index >= DATA_SIDECONFIG_START_INDEX && index < DATA_SIDECONFIG_START_INDEX + BLOCK_FACE_COUNT) {
            return sideConfigs[index - DATA_SIDECONFIG_START_INDEX].ordinal();
        }
        return switch (index) {
            case DATA_PROGRESS_INDEX -> progress;
            case DATA_MAX_PROGRESS_INDEX -> maxProgress;
            case DATA_ENERGY_PER_TICK_INDEX -> lo(currentEnergyPerTick);
            case DATA_ENERGY_PER_TICK_INDEX + 1 -> hi(currentEnergyPerTick);
            case DATA_ENERGY_PER_OPERATION_INDEX -> lo(currentEnergyPerOperation);
            case DATA_ENERGY_PER_OPERATION_INDEX + 1 -> hi(currentEnergyPerOperation);
            case DATA_REDSTONE_MODE_INDEX -> redstoneMode.ordinal();
            case DATA_AUTO_OUTPUT_INDEX -> autoOutput ? 1 : 0;
            case DATA_AUTO_INPUT_INDEX -> autoInput ? 1 : 0;
            default -> getMachineData(index);
        };
    }

    // ==================== NBT ====================

    @Override
    protected void saveExtra(@NotNull CompoundTag tag, HolderLookup.@NotNull Provider registries) {
        super.saveExtra(tag, registries); // energy
        tag.putInt("progress", progress);
        tag.putInt("max_progress", maxProgress);
        if (activeRecipe != null) {
            tag.putString("active_recipe", activeRecipe.location().toString());
        }
        tag.putInt("redstone_mode", redstoneMode.ordinal());
        tag.putBoolean("auto_output", autoOutput);
        tag.putBoolean("auto_input", autoInput);
        for (RelativeFace face : RelativeFace.values()) {
            tag.putInt("side_config." + face.name(), sideConfigs[face.ordinal()].ordinal());
        }
    }

    @Override
    protected void loadExtra(@NotNull CompoundTag tag, HolderLookup.@NotNull Provider registries) {
        super.loadExtra(tag, registries); // energy
        progress = tag.getInt("progress");
        maxProgress = Math.max(1, tag.getInt("max_progress"));
        activeRecipe = null;
        if (tag.contains("active_recipe")) {
            ResourceLocation recipeId = ResourceLocation.tryParse(tag.getString("active_recipe"));
            if (recipeId != null) {
                activeRecipe = ResourceKey.create(Registries.RECIPE, recipeId);
            }
        }

        // For redstoneMode : ensure the value is in the accepted range of the enum or the game will crash (in case of corrupted NBT)
        int idx = tag.getInt("redstone_mode");
        this.redstoneMode = (idx >= 0 && idx < RedstoneMode.values().length) ? RedstoneMode.values()[idx] : RedstoneMode.DISABLED;

        autoOutput = tag.getBoolean("auto_output");
        autoInput = tag.getBoolean("auto_input");

        for (RelativeFace face : RelativeFace.values()) {
            int i = tag.getInt("side_config." + face.name());
            sideConfigs[face.ordinal()] = (i >= 0 && i < SideConfig.values().length) ? SideConfig.values()[i] : SideConfig.NONE;
        }
    }

}
