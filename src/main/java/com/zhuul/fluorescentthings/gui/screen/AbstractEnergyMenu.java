package com.zhuul.fluorescentthings.gui.screen;

import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.blocks.functional.AbstractEnergyBlockEntity;
import com.zhuul.fluorescentthings.items.functional.upgrades.UpgradeType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.items.SlotItemHandler;

import java.util.Locale;

/**
 * Base menu of the machines using energy: holds the synced ContainerData and the energy getters.
 */
public abstract class AbstractEnergyMenu<T extends AbstractEnergyBlockEntity> extends AbstractInventoryMenu<T> {

    protected final ContainerData data;

    protected AbstractEnergyMenu(MenuType<?> menuType, int containerId, Inventory playerInventory, T blockEntity,
                                 ContainerData data, Block block, Layout layout) {
        super(menuType, containerId, playerInventory, blockEntity, block, blockEntity.inventory.getSlots(), layout);
        this.data = data;
        addDataSlots(data);
    }

    public int getEnergy() {
        return AbstractEnergyBlockEntity.readInt(this.data, AbstractEnergyBlockEntity.DATA_ENERGY_INDEX);
    }

    public int getMaxEnergy() {
        return AbstractEnergyBlockEntity.readInt(this.data, AbstractEnergyBlockEntity.DATA_MAX_ENERGY_INDEX);
    }

    public int getMaxReceiveEnergy() {
        return AbstractEnergyBlockEntity.readInt(this.data, AbstractEnergyBlockEntity.DATA_RECEIVE_ENERGY_INDEX);
    }

    public int getLastReceiveEnergy() {
        return AbstractEnergyBlockEntity.readInt(this.data, AbstractEnergyBlockEntity.DATA_LAST_RECEIVED_INDEX);
    }

    /**
     * Add the slot of an upgrade type, with its ghost icon.
     * The inventory index comes from the block entity, so it always matches the machine's upgrade list.
     */
    protected Slot addUpgradeSlot(UpgradeType type, int x, int y) {
        ResourceLocation sprite = ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "container/slot/upgrade_" + type.name().toLowerCase(Locale.ROOT));
        return this.addSlot(new SlotItemHandler(blockEntity.inventory, blockEntity.upgradeSlotIndex(type), x, y).setBackground(sprite));
    }

}
