package com.zhuul.fluorescentthings.gui.screen;

import com.zhuul.fluorescentthings.blocks.functional.pedestal.PedestalBlockEntity;
import com.zhuul.fluorescentthings.gui.ModMenuTypes;
import com.zhuul.fluorescentthings.init.ModBlocks;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.neoforged.neoforge.items.SlotItemHandler;

public class PedestalMenu extends AbstractInventoryMenu<PedestalBlockEntity> {

    public static final int PEDESTAL_SLOTS = 1;

    public PedestalMenu(int containerId, Inventory inventory, PedestalBlockEntity blockEntity) {
        super(ModMenuTypes.PEDESTAL_MENU.get(), containerId, inventory, blockEntity, ModBlocks.PEDESTAL.get(), PEDESTAL_SLOTS);
    }

    public PedestalMenu(int containerId, Inventory inventory, FriendlyByteBuf extraData) {
        this(containerId, inventory, (PedestalBlockEntity) inventory.player.level().getBlockEntity(extraData.readBlockPos()));
        this.inventoryYPosition = 58;
        this.hotbarYPosition = 116;
    }

    @Override
    protected void addContainerSlots() {
        this.addSlot(new SlotItemHandler(this.blockEntity.inventory, 0, 80, 19));
    }
}
