package com.zhuul.fluorescentthings.gui.screen;

import com.zhuul.fluorescentthings.blocks.functional.pulverizer.PulverizerBlockEntity;
import com.zhuul.fluorescentthings.gui.ModMenuTypes;
import com.zhuul.fluorescentthings.init.ModBlocks;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.SimpleContainerData;
import net.neoforged.neoforge.items.SlotItemHandler;

public class PulverizerMenu extends AbstractInventoryMenu<PulverizerBlockEntity> {

    public static final int PULVERIZER_SLOTS = 2;

    public final ContainerData data;

    public PulverizerMenu(int containerId, Inventory inventory, PulverizerBlockEntity blockEntity, ContainerData data) {
        super(ModMenuTypes.PULVERIZER_MENU.get(), containerId, inventory, blockEntity, ModBlocks.PULVERIZER.get(), PULVERIZER_SLOTS);
        this.data = data;
        addDataSlots(data);
    }

    public PulverizerMenu(int containerId, Inventory inventory, FriendlyByteBuf extraData) {
        this(containerId, inventory, (PulverizerBlockEntity) inventory.player.level().getBlockEntity(extraData.readBlockPos()), new SimpleContainerData(PULVERIZER_SLOTS));
    }

    @Override
    protected void addContainerSlots() {
        this.addSlot(new SlotItemHandler(blockEntity.inventory, 0, 54, 34));
        this.addSlot(new SlotItemHandler(blockEntity.inventory, 1, 104, 34));
    }

    public boolean isCrafting() {
        return data.get(PulverizerBlockEntity.DATA_PROGRESS_INDEX) > 0;
    }

    public int getScaledArrowProgress() {
        int progress = this.data.get(PulverizerBlockEntity.DATA_PROGRESS_INDEX);
        int maxProgress = this.data.get(PulverizerBlockEntity.DATA_MAX_PROGRESS_INDEX);
        return maxProgress != 0 && progress != 0 ? progress * PulverizerScreen.ARROW_WIDTH / maxProgress : 0;
    }
}
