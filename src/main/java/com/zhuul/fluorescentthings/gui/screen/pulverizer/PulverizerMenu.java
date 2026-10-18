package com.zhuul.fluorescentthings.gui.screen.pulverizer;

import com.zhuul.fluorescentthings.blocks.functional.pulverizer.PulverizerBlockEntity;
import com.zhuul.fluorescentthings.gui.ModMenuTypes;
import com.zhuul.fluorescentthings.gui.screen.AbstractCraftingMenu;
import com.zhuul.fluorescentthings.init.ModBlocks;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.SimpleContainerData;
import net.neoforged.neoforge.items.SlotItemHandler;

public class PulverizerMenu extends AbstractCraftingMenu<PulverizerBlockEntity> {

    private static final Layout LAYOUT = Layout.DEFAULT
            .withInventoryYPosition(89)
            .withHotbarYPosition(147);

    // Server side: the ContainerData comes from the block entity
    public PulverizerMenu(int containerId, Inventory inventory, PulverizerBlockEntity blockEntity, ContainerData data) {
        super(ModMenuTypes.PULVERIZER_MENU.get(), containerId, inventory, blockEntity, data, ModBlocks.PULVERIZER.get(), LAYOUT);
    }

    // Client side (registered in ModMenuTypes): find the block entity from the position sent by the server
    public PulverizerMenu(int containerId, Inventory inventory, FriendlyByteBuf extraData) {
        this(containerId, inventory, (PulverizerBlockEntity) inventory.player.level().getBlockEntity(extraData.readBlockPos()));
    }

    private PulverizerMenu(int containerId, Inventory inventory, PulverizerBlockEntity blockEntity) {
        this(containerId, inventory, blockEntity, new SimpleContainerData(blockEntity.getDataCount()));
    }


    @Override
    protected void addContainerSlots() {
        this.addSlot(new SlotItemHandler(blockEntity.inventory, PulverizerBlockEntity.INPUT_SLOT, 54, 29));
        this.addSlot(new SlotItemHandler(blockEntity.inventory, PulverizerBlockEntity.OUTPUT_SLOT, 104, 29));
        this.addSlot(new SlotItemHandler(blockEntity.inventory, PulverizerBlockEntity.ENERGY_SLOT, 137, 57));
        this.addSlot(new SlotItemHandler(blockEntity.inventory, PulverizerBlockEntity.SPEED_UPGRADE_SLOT, 8, 57));
        this.addSlot(new SlotItemHandler(blockEntity.inventory, PulverizerBlockEntity.EFFICIENCY_UPGRADE_SLOT, 26, 57));
        this.addSlot(new SlotItemHandler(blockEntity.inventory, PulverizerBlockEntity.CAPACITY_UPGRADE_SLOT, 44, 57));
        this.addSlot(new SlotItemHandler(blockEntity.inventory, PulverizerBlockEntity.REDSTONE_UPGRADE_SLOT, 62, 57));
    }
}
