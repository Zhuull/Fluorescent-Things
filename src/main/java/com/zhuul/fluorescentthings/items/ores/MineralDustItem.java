package com.zhuul.fluorescentthings.items.ores;

import com.zhuul.fluorescentthings.init.ModBlocks;
import com.zhuul.fluorescentthings.utils.MineralColor;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FarmBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import org.jetbrains.annotations.NotNull;


public class MineralDustItem extends Item {

    private final MineralColor mineralColor;

    public MineralDustItem(MineralColor mineralColor, Properties properties) {
        super(properties
                .rarity(Rarity.COMMON)
                .stacksTo(64)
        );
        this.mineralColor = mineralColor;
    }

    public MineralColor getMineralColor() {
        return mineralColor;
    }

    private Block getFarmlandBlock() {
        return switch (getMineralColor()) {
            case AUTUNITE -> ModBlocks.AUTUNITE_FARMLAND.get();
            case WERNERITE -> ModBlocks.WERNERITE_FARMLAND.get();
            case SCHEELITE -> ModBlocks.SCHEELITE_FARMLAND.get();
            case AGRELLITE -> ModBlocks.AGRELLITE_FARMLAND.get();
            case FLUONETHERITE -> ModBlocks.FLUORESCENT_FARMLAND.get();
        };
    }

    @Override
    public @NotNull InteractionResult useOn(@NotNull UseOnContext context) {
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        Block clickedBlock = level.getBlockState(pos).getBlock();
        Player player = context.getPlayer();

        if (player == null) {
            return InteractionResult.FAIL;
        }

        if (!level.isClientSide()) {
            BlockHitResult traceResult = player.level().clip(
                    new ClipContext(
                            player.getEyePosition(1f),
                            (player.getEyePosition(1f).add(player.getViewVector(1f).scale(6f))),
                            ClipContext.Block.COLLIDER,
                            ClipContext.Fluid.NONE,
                            player
                    )
            );

            if (traceResult.getType() == HitResult.Type.MISS) {
                return InteractionResult.FAIL;
            }
            
            // Check if the clicked block is vanilla farmland
            if (clickedBlock.equals(Blocks.FARMLAND)) {
                Block targetFarmland = getFarmlandBlock();
                BlockState currentState = level.getBlockState(pos);
                // Preserve the moisture level from the original farmland
                BlockState newState = targetFarmland.defaultBlockState().setValue(FarmBlock.MOISTURE, currentState.getValue(FarmBlock.MOISTURE));
                level.setBlockAndUpdate(pos, newState);
                context.getItemInHand().shrink(1);
                return InteractionResult.SUCCESS;
            }
        }
        return InteractionResult.FAIL;
    }
}
