package com.zhuul.fluorescentthings.gui.screen.pedestal;

import com.zhuul.fluorescentthings.blocks.functional.pedestal.PedestalBlockEntity;
import com.zhuul.fluorescentthings.gui.ModMenuTypes;
import com.zhuul.fluorescentthings.gui.screen.AbstractInventoryMenu;
import com.zhuul.fluorescentthings.init.ModBlocks;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.neoforged.neoforge.items.SlotItemHandler;

public class PedestalMenu extends AbstractInventoryMenu<PedestalBlockEntity> {

    public static final int PEDESTAL_SLOTS = 1;

    private static final Layout LAYOUT = Layout.DEFAULT
            .withInventoryYPosition(58)
            .withHotbarYPosition(116);

    public PedestalMenu(int containerId, Inventory inventory, PedestalBlockEntity blockEntity) {
        super(ModMenuTypes.PEDESTAL_MENU.get(), containerId, inventory, blockEntity, ModBlocks.PEDESTAL.get(), PEDESTAL_SLOTS, LAYOUT);
    }

    public PedestalMenu(int containerId, Inventory inventory, FriendlyByteBuf extraData) {
        this(containerId, inventory, (PedestalBlockEntity) inventory.player.level().getBlockEntity(extraData.readBlockPos()));
    }

    @Override
    protected void addContainerSlots() {
        this.addSlot(new SlotItemHandler(this.blockEntity.inventory, 0, 80, 19));
    }
}
