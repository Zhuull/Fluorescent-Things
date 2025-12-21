package com.zhuul.fluorescentthings.items.tools;

import com.zhuul.fluorescentthings.utils.ModTags;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.*;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;


public class HammerItem extends DiggerItem {

    private final int range;
    private final float miningSpeedMultiplier;
    private final ToolMaterial toolMaterial;

    public int DEFAULT_RANGE = 1;
    public float DEFAULT_MINING_SPEED_MULTIPLIER = 1f;
    public static float DEFAULT_ATTACK_DAMAGE = 6f;
    public static float DEFAULT_ATTACK_SPEED = -3f;
    public static int DEFAULT_ENCHANTABILITY = 28;

    public HammerItem(ToolMaterial toolMaterial, Properties properties) {
        super(toolMaterial, BlockTags.MINEABLE_WITH_PICKAXE, DEFAULT_ATTACK_DAMAGE, DEFAULT_ATTACK_SPEED, getProperties(properties));
        this.range = DEFAULT_RANGE;
        this.miningSpeedMultiplier = DEFAULT_MINING_SPEED_MULTIPLIER;
        this.toolMaterial = toolMaterial;
    }

    public HammerItem(ToolMaterial toolMaterial, int range, Properties properties) {
        super(toolMaterial, BlockTags.MINEABLE_WITH_PICKAXE, DEFAULT_ATTACK_DAMAGE, DEFAULT_ATTACK_SPEED, getProperties(properties));
        this.range = range;
        this.miningSpeedMultiplier = DEFAULT_MINING_SPEED_MULTIPLIER;
        this.toolMaterial = toolMaterial;
    }

    public HammerItem(ToolMaterial toolMaterial, int range, float miningSpeedMultiplier, Properties properties) {
        super(toolMaterial, BlockTags.MINEABLE_WITH_PICKAXE, DEFAULT_ATTACK_DAMAGE, DEFAULT_ATTACK_SPEED, getProperties(properties));
        this.range = range;
        this.miningSpeedMultiplier = miningSpeedMultiplier;
        this.toolMaterial = toolMaterial;
    }

    public HammerItem(ToolMaterial toolMaterial, int range, float attackDamage, float attackSpeed, Properties properties) {
        super(toolMaterial, BlockTags.MINEABLE_WITH_PICKAXE, attackDamage, attackSpeed, getProperties(properties));
        this.range = range;
        this.miningSpeedMultiplier = DEFAULT_MINING_SPEED_MULTIPLIER;
        this.toolMaterial = toolMaterial;
    }

    public HammerItem(ToolMaterial toolMaterial, int range, float miningSpeedMultiplier, float attackDamage, float attackSpeed, Properties properties) {
        super(toolMaterial, BlockTags.MINEABLE_WITH_PICKAXE, attackDamage, attackSpeed, getProperties(properties));
        this.range = range;
        this.miningSpeedMultiplier = miningSpeedMultiplier;
        this.toolMaterial = toolMaterial;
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

        // if crouching, only destroy the initial block
        if (player.isCrouching()) {
            //pos.add(new BlockPos(initialBlock.getX(), initialBlock.getY(), initialBlock.getZ()));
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

    @Override
    public boolean isCorrectToolForDrops(ItemStack stack, BlockState state) {
        // Accept blocks mineable by pickaxe, axe or shovel
        if(state.is(BlockTags.MINEABLE_WITH_PICKAXE) || state.is(BlockTags.MINEABLE_WITH_AXE) || state.is(BlockTags.MINEABLE_WITH_SHOVEL) || state.is(BlockTags.MINEABLE_WITH_HOE)){
            return !state.is(toolMaterial.incorrectBlocksForDrops()); // check tool level too (iron, diamond,...)
        }
        return false;
    }

    @Override
    public float getDestroySpeed(ItemStack stack, BlockState state) {
        // apply mining speed
        if (state.is(BlockTags.MINEABLE_WITH_PICKAXE) || state.is(BlockTags.MINEABLE_WITH_AXE) || state.is(BlockTags.MINEABLE_WITH_SHOVEL) || state.is(BlockTags.MINEABLE_WITH_HOE)) {
            return super.getDestroySpeed(stack, state) * getMiningSpeedMultiplier();
        }
        return getMiningSpeedMultiplier();
    }

    @Override
    public void appendHoverText(@NotNull ItemStack stack, Item.@NotNull TooltipContext context, @NotNull List<Component> tooltipComponents, @NotNull TooltipFlag tooltipFlag) {
        // Display mining area size (range 1 = 3x3, range 2 = 5x5, etc.)
        int size = range * 2 + 1;
        tooltipComponents.add(Component.translatable("tooltip.fluorescentthings.hammer_mining_area", size, size));
        
        if (Screen.hasShiftDown()) {
            tooltipComponents.add(Component.translatable("tooltip.fluorescentthings.hammer_crounching"));
        } else {
            tooltipComponents.add(Component.translatable("tooltip.fluorescentthings.shift_up"));
        }
        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
    }

    protected float getMiningSpeedMultiplier() {
        return miningSpeedMultiplier;
    }

    public int getRange() {
        return range;
    }

    public ToolMaterial getToolMaterial() {
        return toolMaterial;
    }
}
