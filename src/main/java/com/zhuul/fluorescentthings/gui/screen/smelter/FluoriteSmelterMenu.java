package com.zhuul.fluorescentthings.gui.screen.smelter;

import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.blocks.functional.smelter.FluoriteSmelterBlockEntity;
import com.zhuul.fluorescentthings.gui.ModMenuTypes;
import com.zhuul.fluorescentthings.gui.screen.AbstractCraftingMenu;
import com.zhuul.fluorescentthings.init.ModBlocks;
import com.zhuul.fluorescentthings.items.functional.upgrades.UpgradeType;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.SimpleContainerData;
import net.neoforged.neoforge.items.SlotItemHandler;

public class FluoriteSmelterMenu extends AbstractCraftingMenu<FluoriteSmelterBlockEntity> {

    // Sprite shown in the empty flux slot: assets/fluorescentthings/textures/gui/sprites/container/slot/flux.png (16x16)
    public static final ResourceLocation EMPTY_FLUX_SLOT_SPRITE = ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "container/slot/flux");

    private static final Layout LAYOUT = Layout.DEFAULT
            .withInventoryYPosition(109)
            .withHotbarYPosition(167);

    // Server side: the ContainerData comes from the block entity
    public FluoriteSmelterMenu(int containerId, Inventory inventory, FluoriteSmelterBlockEntity blockEntity, ContainerData data) {
        super(ModMenuTypes.FLUORITE_SMELTER_MENU.get(), containerId, inventory, blockEntity, data, ModBlocks.FLUORITE_SMELTER.get(), LAYOUT);
    }

    // Client side (registered in ModMenuTypes): find the block entity from the position sent by the server
    public FluoriteSmelterMenu(int containerId, Inventory inventory, FriendlyByteBuf extraData) {
        this(containerId, inventory, (FluoriteSmelterBlockEntity) inventory.player.level().getBlockEntity(extraData.readBlockPos()));
    }

    private FluoriteSmelterMenu(int containerId, Inventory inventory, FluoriteSmelterBlockEntity blockEntity) {
        this(containerId, inventory, blockEntity, new SimpleContainerData(blockEntity.getDataCount()));
    }

    @Override
    protected void addContainerSlots() {
        // Slots MUST be added in the order of the inventory indexes (quickMoveStack relies on it)
        this.addSlot(new SlotItemHandler(blockEntity.inventory, FluoriteSmelterBlockEntity.INPUT_SLOT, 54, 19));
        this.addSlot(new SlotItemHandler(blockEntity.inventory, FluoriteSmelterBlockEntity.FLUX_SLOT, 54, 52).setBackground(EMPTY_FLUX_SLOT_SPRITE));
        this.addSlot(new SlotItemHandler(blockEntity.inventory, FluoriteSmelterBlockEntity.OUTPUT_SLOT, 104, 35));
        addBatterySlot(152, 77);
        addUpgradeSlot(UpgradeType.SPEED, 8, 77);
        addUpgradeSlot(UpgradeType.EFFICIENCY, 26, 77);
        addUpgradeSlot(UpgradeType.CAPACITY, 44, 77);
        addUpgradeSlot(UpgradeType.REDSTONE, 62, 77);
    }

    public int getMultiplier() {
        return this.data.get(FluoriteSmelterBlockEntity.DATA_MULTIPLIER_INDEX);
    }
}
