package com.zhuul.fluorescentthings.blocks.functional;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.energy.IEnergyStorage;

import javax.annotation.Nullable;
import java.util.function.Supplier;

/**
 * Base of every block holding an {@link AbstractEnergyBlockEntity}: opens the menu, drops the content when broken,
 * ticks the block entity, and exposes its comparator signal.
 * <p>
 * A concrete block still has to provide its {@code CODEC}, {@code codec()} and {@code newBlockEntity()}.
 */
public abstract class AbstractMachineBlock<T extends AbstractEnergyBlockEntity> extends BaseEntityBlock {
    private final Supplier<BlockEntityType<T>> blockEntityType;

    protected AbstractMachineBlock(Properties properties, Supplier<BlockEntityType<T>> blockEntityType) {
        super(properties
                .strength(3.5f)
                .sound(SoundType.METAL)
                .requiresCorrectToolForDrops()
        );
        this.blockEntityType = blockEntityType;
    }

    @Override
    protected RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }

    @Override
    protected void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean movedByPiston) {
        if (state.getBlock() != newState.getBlock()) {
            if (level.getBlockEntity(pos) instanceof AbstractEnergyBlockEntity machine) {
                machine.drops();
                level.updateNeighbourForOutputSignal(pos, this);
            }
        }
        super.onRemove(state, level, pos, newState, movedByPiston);
    }

    @Override
    protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        // Let energy items handle the right-click themselves (their Item.useOn will see our EnergyStorage.BLOCK capability and transfer their charge into us).
        ItemStack itemInHand = player.getItemInHand(hand);
        IEnergyStorage itemEnergy = itemInHand.getCapability(Capabilities.EnergyStorage.ITEM);
        if (itemEnergy != null && !player.isShiftKeyDown() && itemEnergy.getEnergyStored() > 0) {
            return InteractionResult.PASS; // Returning PASS allows the item's useOn to run after this.
        }

        // Open Menu
        if (!level.isClientSide()) {
            if (level.getBlockEntity(pos) instanceof AbstractEnergyBlockEntity machine) {
                player.openMenu(machine, pos);
            } else {
                throw new IllegalStateException("Container provider is missing");
            }
        }

        return InteractionResult.SUCCESS;
    }

    @Override
    public @Nullable <E extends BlockEntity> BlockEntityTicker<E> getTicker(Level level, BlockState state, BlockEntityType<E> type) {
        if (level.isClientSide()) {
            return null;
        }
        return createTickerHelper(type, blockEntityType.get(), (l, pos, s, machine) -> machine.tick(l, pos, s));
    }

    // -------------------------------- REDSTONE --------------------------------

    @Override
    protected boolean hasAnalogOutputSignal(BlockState blockState) {
        return true;
    }

    @Override
    protected int getAnalogOutputSignal(BlockState blockState, Level level, BlockPos pos) {
        if (level.getBlockEntity(pos) instanceof AbstractEnergyBlockEntity machine) {
            return machine.getComparatorSignal();
        }
        return 0;
    }

}
