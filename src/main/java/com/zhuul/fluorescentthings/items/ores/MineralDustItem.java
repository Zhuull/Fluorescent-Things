package com.zhuul.fluorescentthings.items.ores;

import com.zhuul.fluorescentthings.init.ModBlocks;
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
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;


public class MineralDustItem extends Item {

    public MineralDustItem(Properties properties) {
        super(properties
                .rarity(Rarity.COMMON)
                .stacksTo(64)
        );
    }


    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        Block clickedBlock = level.getBlockState(pos).getBlock();
        Player player = context.getPlayer();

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
            
            // vérifier si le bloc cliqué est un bloc de farmland vanilla
            if (clickedBlock.equals(Blocks.FARMLAND)) {
                level.setBlockAndUpdate(pos, ModBlocks.FLUORESCENT_FARMLAND.get().defaultBlockState());
                context.getItemInHand().shrink(1);
                return InteractionResult.SUCCESS;
            }
        }
        return InteractionResult.FAIL;
    }


/*
    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        Block clickedBlock = level.getBlockState(pos).getBlock();

        int blockLightEmission = clickedBlock.getLightEmission(clickedBlock.defaultBlockState(), level, pos);
        int newLightLevel = 8;

        // 3 niveaux de lumière possible
        Map<Integer, Integer> lightMap = Map.of(
                8, 11,
                11, 14,
                14, 15
        );

        if (!level.isClientSide()) {
            if (blockLightEmission < 8) {
            } else {
                newLightLevel = lightMap.getOrDefault(blockLightEmission, blockLightEmission);
            }

            // Je bloque ici. Comment faire pour modifier la propriété lightEmission du bloc ??
            //clickedBlock.properties().lightLevel(newLightLevel);

            level.setBlockAndUpdate(pos, clickedBlock.defaultBlockState());
            context.getItemInHand().shrink(1);
        }
        return InteractionResult.FAIL;
    }

 */
}
