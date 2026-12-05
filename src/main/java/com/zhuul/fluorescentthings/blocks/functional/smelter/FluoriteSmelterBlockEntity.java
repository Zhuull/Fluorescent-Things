package com.zhuul.fluorescentthings.blocks.functional.smelter;

import com.zhuul.fluorescentthings.Config;
import com.zhuul.fluorescentthings.blocks.functional.AbstractCraftingMachineBlockEntity;
import com.zhuul.fluorescentthings.blocks.functional.common.CraftingFeatures;
import com.zhuul.fluorescentthings.datamap.ModDataMaps;
import com.zhuul.fluorescentthings.datamap.SmelterFlux;
import com.zhuul.fluorescentthings.gui.screen.smelter.FluoriteSmelterMenu;
import com.zhuul.fluorescentthings.init.ModBlockEntities;
import com.zhuul.fluorescentthings.items.functional.upgrades.UpgradeSlotSpec;
import com.zhuul.fluorescentthings.items.functional.upgrades.UpgradeType;
import com.zhuul.fluorescentthings.utils.ModTags;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipePropertySet;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.item.crafting.SmeltingRecipe;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class FluoriteSmelterBlockEntity extends AbstractCraftingMachineBlockEntity<SingleRecipeInput, SmeltingRecipe> {

    // Slot layout is defined by AbstractCraftingMachineBlockEntity: [inputs][outputs][battery][upgrades]
    public static final int INPUT_SLOT = 0;
    public static final int FLUX_SLOT = 1;
    public static final int OUTPUT_SLOT = 2;
    public static final int ENERGY_SLOT = 3;
    public static final int SPEED_UPGRADE_SLOT = 4;
    public static final int EFFICIENCY_UPGRADE_SLOT = 5;
    public static final int CAPACITY_UPGRADE_SLOT = 6;
    public static final int REDSTONE_UPGRADE_SLOT = 7;
    public static final int MAX_REDSTONE_UPGRADE = 1;

    private static final int DEFAULT_PROCESSING_TIME = 100;

    // Machine specific ContainerData: the multiplier that the flux currently applies (1 = none), shown in the GUI
    public static final int DATA_MULTIPLIER_INDEX = DATA_CRAFTING_END;
    public static final int DATA_SLOTS = DATA_CRAFTING_END + 1;

    public FluoriteSmelterBlockEntity(BlockPos pos, BlockState blockState) {
        super(ModBlockEntities.FLUORITE_SMELTER_BLOCK_ENTITY.get(), pos, blockState, CraftingFeatures.DEFAULT.withInputs(2), upgradeSlots());
    }

    /**
     * Upgrades accepted by the smelter. The ORDER must match the *_UPGRADE_SLOT constants above.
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
        return Component.translatable("block.fluorescentthings.fluorite_smelter");
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new FluoriteSmelterMenu(containerId, playerInventory, this, this.data);
    }

    // ==================== Slots ====================

    @Override
    protected boolean isInputItemValid(int inputIndex, ItemStack stack) {
        if (level == null) return true; // called while loading: never refuse what was saved
        return switch (inputIndex) {
            case INPUT_SLOT -> level.recipeAccess().propertySet(RecipePropertySet.FURNACE_INPUT).test(stack);
            case FLUX_SLOT -> ModDataMaps.getFlux(stack) != null;
            default -> false;
        };
    }

    // ==================== Recipe ====================

    @Override
    protected RecipeType<SmeltingRecipe> getRecipeType() {
        return RecipeType.SMELTING;
    }

    @Override
    protected SingleRecipeInput buildRecipeInput() {
        return new SingleRecipeInput(inventory.getStackInSlot(INPUT_SLOT));
    }

    @Override
    protected boolean hasRoomForOutput(SmeltingRecipe recipe) {
        return canFitInOutput(OUTPUT_SLOT, prepare(recipe).stack());
    }

    @Override
    protected void craft(SmeltingRecipe recipe) {
        // computed BEFORE consuming anything: the result depends on the input and the flux
        SmeltResult smelt = prepare(recipe);

        inventory.extractItem(INPUT_SLOT, 1, false);
        if (smelt.flux() != null) {
            inventory.extractItem(FLUX_SLOT, smelt.flux().consumption(), false);
        }
        insertIntoOutput(OUTPUT_SLOT, smelt.stack());
    }

    @Override
    protected int processingTimeOf(SmeltingRecipe recipe) {
        return recipe.cookingTime();
    }

    @Override
    protected int defaultProcessingTime() {
        return DEFAULT_PROCESSING_TIME;
    }

    @Override
    protected int baseEnergyPerTick() {
        return Config.SMELTER_BASE_ENERGY_PER_TICK.get();
    }

    // ==================== Flux ====================

    private record SmeltResult(ItemStack stack, @Nullable SmelterFlux flux) {
    }

    /**
     * Result of the recipe with the flux applied (if any), and the flux to consume (null = none).
     */
    private SmeltResult prepare(SmeltingRecipe recipe) {
        ItemStack result = recipe.assemble(buildRecipeInput(), level.registryAccess());
        SmelterFlux flux = usableFlux();
        if (flux != null) {
            int multiplied = result.getCount() * flux.multiplier();
            // a result that would not fit in one stack is smelted 1:1, otherwise the machine would be stuck
            if (multiplied <= result.getMaxStackSize()) {
                return new SmeltResult(result.copyWithCount(multiplied), flux);
            }
        }
        return new SmeltResult(result, null);
    }

    private @Nullable SmelterFlux usableFlux() {
        if (!Config.SMELTER_FLUX_ENABLED.get()) return null;
        if (!inventory.getStackInSlot(INPUT_SLOT).is(ModTags.Items.SMELTER_MULTIPLIABLE)) return null;

        ItemStack fluxStack = inventory.getStackInSlot(FLUX_SLOT);
        SmelterFlux flux = ModDataMaps.getFlux(fluxStack);
        return flux != null && fluxStack.getCount() >= flux.consumption() ? flux : null;
    }

    /**
     * Multiplier applied to the current recipe (1 = no flux used). Server side only.
     */
    private int currentMultiplier() {
        return getCurrentRecipe()
                .map(holder -> prepare(holder.value()).flux())
                .map(SmelterFlux::multiplier)
                .orElse(1);
    }

    // ==================== ContainerData ====================

    @Override
    protected int getMachineDataCount() {
        return DATA_SLOTS - DATA_CRAFTING_END;
    }

    @Override
    protected int getMachineData(int index) {
        return index == DATA_MULTIPLIER_INDEX ? currentMultiplier() : 0;
    }
}
