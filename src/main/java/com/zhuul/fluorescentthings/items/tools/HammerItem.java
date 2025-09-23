package com.zhuul.fluorescentthings.items.tools;

import com.zhuul.fluorescentthings.init.ModItems;
import com.zhuul.fluorescentthings.utils.ModTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.*;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

import java.util.ArrayList;
import java.util.List;


public class HammerItem extends DiggerItem {

    private final int range;

    public int DEFAULT_RANGE = 1;
    public static float DEFAULT_ATTACK_DAMAGE = 6f;
    public static float DEFAULT_ATTACK_SPEED = -3f;
    public static int DEFAULT_ENCHANTABILITY = 28;

    public HammerItem(ToolMaterial toolMaterial, Properties properties) {
        super(toolMaterial, BlockTags.MINEABLE_WITH_PICKAXE, DEFAULT_ATTACK_DAMAGE, DEFAULT_ATTACK_SPEED, getProperties(properties));
        this.range = DEFAULT_RANGE;
    }

    public HammerItem(ToolMaterial toolMaterial, int range, Properties properties) {
        super(toolMaterial, BlockTags.MINEABLE_WITH_PICKAXE, DEFAULT_ATTACK_DAMAGE, DEFAULT_ATTACK_SPEED, getProperties(properties));
        this.range = range;
    }

    public HammerItem(ToolMaterial toolMaterial, int range, float attackDamage, float attackSpeed, Properties properties) {
        super(toolMaterial, BlockTags.MINEABLE_WITH_PICKAXE, attackDamage, attackSpeed, getProperties(properties));
        this.range = range;
    }

    private static Properties getProperties(Properties properties) {
        return properties
                .rarity(Rarity.RARE)
                .enchantable(DEFAULT_ENCHANTABILITY)
                .repairable(ModTags.Items.MINERAL_GEM);
    }

    public static List<BlockPos> getBlocksToMine(int range, BlockPos initialBlock, ServerPlayer player) {
        List<BlockPos> pos = new ArrayList<>();

        // is player actually looking at a bloc ?
        BlockHitResult traceResult = player.level().clip(
                new ClipContext(
                        player.getEyePosition(1f),
                        (player.getEyePosition(1f).add(player.getViewVector(1f).scale(6f))),
                        ClipContext.Block.COLLIDER,
                        ClipContext.Fluid.NONE,
                        player
                )
        );

        // No bloc found
        if (traceResult.getType() == HitResult.Type.MISS) {
            return pos;
        }

        // Note : less compact code but better for performances because it only does 3 verifications
        if (traceResult.getDirection() == Direction.DOWN || traceResult.getDirection() == Direction.UP) {
            for (int x = -range; x <= range; x++) {
                for (int y = -range; y <= range; y++) {
                    pos.add(new BlockPos(initialBlock.getX() + x, initialBlock.getY(), initialBlock.getZ() + y));
                }
            }
        }
        if (traceResult.getDirection() == Direction.NORTH || traceResult.getDirection() == Direction.SOUTH) {
            for (int x = -range; x <= range; x++) {
                for (int y = -range; y <= range; y++) {
                    pos.add(new BlockPos(initialBlock.getX() + x, initialBlock.getY() + y, initialBlock.getZ()));
                }
            }
        }
        if (traceResult.getDirection() == Direction.EAST || traceResult.getDirection() == Direction.WEST) {
            for (int x = -range; x <= range; x++) {
                for (int y = -range; y <= range; y++) {
                    pos.add(new BlockPos(initialBlock.getX(), initialBlock.getY() + y, initialBlock.getZ() + x));
                }
            }
        }

        return pos;
    }


    public int getRange() {
        return range;
    }
}
