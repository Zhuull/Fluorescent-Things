package com.zhuul.fluorescentthings.gui.screen;

import com.zhuul.fluorescentthings.blocks.functional.AbstractEnergyBlockEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.level.block.Block;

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
}
