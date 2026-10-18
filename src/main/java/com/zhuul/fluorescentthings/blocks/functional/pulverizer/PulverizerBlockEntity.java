package com.zhuul.fluorescentthings.blocks.functional.pulverizer;

import com.zhuul.fluorescentthings.Config;
import com.zhuul.fluorescentthings.blocks.functional.AbstractCraftingMachineBlockEntity;
import com.zhuul.fluorescentthings.blocks.functional.common.CraftingFeatures;
import com.zhuul.fluorescentthings.gui.screen.pulverizer.PulverizerMenu;
import com.zhuul.fluorescentthings.init.ModBlockEntities;
import com.zhuul.fluorescentthings.items.functional.upgrades.UpgradeSlotSpec;
import com.zhuul.fluorescentthings.items.functional.upgrades.UpgradeType;
import com.zhuul.fluorescentthings.recipe.ModRecipes;
import com.zhuul.fluorescentthings.recipe.PulverizerRecipe;
import com.zhuul.fluorescentthings.recipe.PulverizerRecipeInput;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class PulverizerBlockEntity extends AbstractCraftingMachineBlockEntity<PulverizerRecipeInput, PulverizerRecipe> {

    // Slot layout is defined by AbstractCraftingMachineBlockEntity: [inputs][outputs][battery][upgrades].
    // These constants must match it for CraftingFeatures.DEFAULT (1 input, 1 output, battery) and upgradeSlots() below.
    public static final int INPUT_SLOT = 0;
    public static final int OUTPUT_SLOT = 1;
    public static final int ENERGY_SLOT = 2;
    public static final int SPEED_UPGRADE_SLOT = 3;
    public static final int EFFICIENCY_UPGRADE_SLOT = 4;
    public static final int CAPACITY_UPGRADE_SLOT = 5;
    public static final int REDSTONE_UPGRADE_SLOT = 6;
    public static final int MAX_REDSTONE_UPGRADE = 1;
    private static final int DEFAULT_STACK_SIZE = 64;

    // The pulverizer has no machine specific ContainerData
    public static final int DATA_SLOTS = DATA_CRAFTING_END;

    public PulverizerBlockEntity(BlockPos pos, BlockState blockState) {
        super(ModBlockEntities.PULVERIZER_BLOCK_ENTITY.get(), pos, blockState, CraftingFeatures.DEFAULT, upgradeSlots());
    }

    /**
     * Upgrades accepted by the pulverizer. The ORDER must match the *_UPGRADE_SLOT constants above.
     */
    private static List<UpgradeSlotSpec> upgradeSlots() {
        return List.of(
                new UpgradeSlotSpec(UpgradeType.SPEED, Config.MAX_SPEED_UPGRADE.get()),
                new UpgradeSlotSpec(UpgradeType.EFFICIENCY, Config.MAX_EFFICIENCY_UPGRADE.get()),
                new UpgradeSlotSpec(UpgradeType.CAPACITY, Config.MAX_CAPACITY_UPGRADE.get()),
                new UpgradeSlotSpec(UpgradeType.REDSTONE, MAX_REDSTONE_UPGRADE)
        );
    }

    // ==================== Menu ====================

    @Override
    public Component getDisplayName() {
        return Component.translatable("block.fluorescentthings.pulverizer");
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new PulverizerMenu(containerId, playerInventory, this, this.data);
    }

    // ==================== Recipe ====================

    @Override
    protected RecipeType<PulverizerRecipe> getRecipeType() {
        return ModRecipes.PULVERIZER_TYPE.get();
    }

    @Override
    protected PulverizerRecipeInput buildRecipeInput() {
        return new PulverizerRecipeInput(inventory.getStackInSlot(INPUT_SLOT));
    }

    @Override
    protected boolean hasRoomForOutput(PulverizerRecipe recipe) {
        ItemStack output = recipe.output();
        return canInsertAmountIntoOutputSlot(output.getCount()) && canInsertItemIntoOutputSlot(output);
    }

    @Override
    protected void craft(PulverizerRecipe recipe) {
        ItemStack output = recipe.output();

        inventory.extractItem(INPUT_SLOT, recipe.inputItem().count(), false);
        inventory.setStackInSlot(OUTPUT_SLOT, new ItemStack(output.getItem(), inventory.getStackInSlot(OUTPUT_SLOT).getCount() + output.getCount()));
    }

    @Override
    protected int processingTimeOf(PulverizerRecipe recipe) {
        return recipe.processingTime().orElseGet(Config.PULVERIZER_DEFAULT_PROCESSING_TIME);
    }

    @Override
    protected int defaultProcessingTime() {
        return Config.PULVERIZER_DEFAULT_PROCESSING_TIME.get();
    }

    @Override
    protected int baseEnergyPerTick() {
        return Config.PULVERIZER_BASE_ENERGY_PER_TICK.get();
    }

    // ==================== internal methods ====================

    private boolean canInsertItemIntoOutputSlot(ItemStack output) {
        ItemStack outputSlot = inventory.getStackInSlot(OUTPUT_SLOT);
        return outputSlot.isEmpty() || outputSlot.getItem() == output.getItem();
    }

    private boolean canInsertAmountIntoOutputSlot(int count) {
        ItemStack outputSlot = inventory.getStackInSlot(OUTPUT_SLOT);
        int maxCount = outputSlot.isEmpty() ? DEFAULT_STACK_SIZE : outputSlot.getMaxStackSize();
        int currentCount = outputSlot.getCount();
        return currentCount + count <= maxCount;
    }
}
