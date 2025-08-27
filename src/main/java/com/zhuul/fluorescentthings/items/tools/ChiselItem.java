package com.zhuul.fluorescentthings.items.tools;

import com.zhuul.fluorescentthings.component.ModDataComponents;
import com.zhuul.fluorescentthings.init.ModBlocks;
import com.zhuul.fluorescentthings.sound.ModSounds;
import com.zhuul.fluorescentthings.utils.ModTags;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Map;

public class ChiselItem extends Item {

    private static Map<Block, Block> getChiselMap() {
        return Map.of(
                ModBlocks.FLUORESCENT_BRICKS.get(), ModBlocks.FLUORESCENT_CHISELED_BRICKS.get(),
                ModBlocks.FLUORESCENT_CHISELED_BRICKS.get(), ModBlocks.FLUORESCENT_SMOOTH_STONE.get(),
                ModBlocks.FLUORESCENT_SMOOTH_STONE.get(), ModBlocks.FLUORESCENT_BRICKS.get()
        );
    }

    public ChiselItem(Properties properties) {
        super(properties
                .durability(250)
                .rarity(Rarity.COMMON)
                .stacksTo(1)
        );
    }

    @Override
    public @NotNull InteractionResult use(@NotNull Level level, @NotNull Player player, @NotNull InteractionHand hand) {
        if (!level.isClientSide()) { //ONLY ON SERVER!

            BlockHitResult traceResult = player.level().clip(
                    new ClipContext(
                            player.getEyePosition(1f),
                            (player.getEyePosition(1f).add(player.getViewVector(1f).scale(6f))),
                            ClipContext.Block.COLLIDER,
                            ClipContext.Fluid.NONE,
                            player
                    )
            );

            // No bloc found ( == clicked in the air)
            if (traceResult.getType() == HitResult.Type.MISS) { // clear Component by pressing sneak+right click in air
                if(level.getBlockState(traceResult.getBlockPos()).is(Blocks.AIR) && player.isCrouching()){
                    player.getItemInHand(hand).set(ModDataComponents.COORDINATES, null);
                    player.getItemInHand(hand).set(ModDataComponents.BLOCK_INTERACT, null);
                }
                return InteractionResult.SUCCESS;
            }
        }
        return InteractionResult.FAIL;
    }

    @Override
    public @NotNull InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        Block clickedBlock = level.getBlockState(context.getClickedPos()).getBlock();
        Map<Block, Block> chiselMap = getChiselMap();

        if (chiselMap.containsKey(clickedBlock) && isValidBlock(clickedBlock)) {
            if (!level.isClientSide()) { //ONLY ON SERVER!
                level.setBlockAndUpdate(context.getClickedPos(), chiselMap.get(clickedBlock).defaultBlockState());
//                level.playSound(null, context.getClickedPos(), SoundEvents.GRINDSTONE_USE, SoundSource.BLOCKS);
                level.playSound(null, context.getClickedPos(), ModSounds.CHISEL_USE.get(), SoundSource.BLOCKS);

                // save coordinates in a component - Use context.getItemInHand to apply one this specificly used item
                context.getItemInHand().set(ModDataComponents.COORDINATES, context.getClickedPos());
                context.getItemInHand().set(ModDataComponents.BLOCK_INTERACT, chiselMap.get(clickedBlock).defaultBlockState());

                //Particles of the block
                ((ServerLevel) level).sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, clickedBlock.defaultBlockState()),
                        context.getClickedPos().getX() + 0.5, context.getClickedPos().getY() + 1.0,
                        context.getClickedPos().getZ() + 0.5, 5, 0, 0, 0, 1);

                // Dolphin Particles
                ((ServerLevel) level).sendParticles(ParticleTypes.DOLPHIN,
                        context.getClickedPos().getX() + 0.5, context.getClickedPos().getY() + 1.5,
                        context.getClickedPos().getZ() + 0.5, 5, 0, 0, 0, 3);

                // Custom Particles
//                ((ServerLevel) level).sendParticles(ModParticles.FLUORITE_PARTICLES.get(),
//                        context.getClickedPos().getX() + 0.5, context.getClickedPos().getY() + 1.0,
//                        context.getClickedPos().getZ() + 0.5, 5, 0, 0, 0, 3);

                //hurt and break used item
                context.getItemInHand().hurtAndBreak(
                        1,
                        (ServerLevel) level,
                        context.getPlayer(),
                        item -> context.getPlayer().onEquippedItemBroken(item, EquipmentSlot.MAINHAND)
                );
            }
        }

        return InteractionResult.SUCCESS;
    }

    private boolean isValidBlock(Block block) {
        return block.defaultBlockState().is(ModTags.Blocks.TRANSFORMABLE_BLOCKS);
    }

    @Override
    public void appendHoverText(@NotNull ItemStack stack, @NotNull TooltipContext context, @NotNull List<Component> tooltipComponents, @NotNull TooltipFlag tooltipFlag) {
        if (Screen.hasShiftDown()) {
            tooltipComponents.add(Component.translatable("tooltip.fluorescentthings.chisel.shift_down"));
            tooltipComponents.add(Component.translatable("tooltip.fluorescentthings.chisel.help"));
        } else {
            tooltipComponents.add(Component.translatable("tooltip.fluorescentthings.chisel.shift_up"));
        }

        if (stack.get(ModDataComponents.BLOCK_INTERACT) != null && stack.get(ModDataComponents.COORDINATES) != null) {
            tooltipComponents.add(Component.translatable(
                            "tooltip.fluorescentthings.chisel.lastchange",
                            stack.get(ModDataComponents.BLOCK_INTERACT).getBlock().getName()
                                    .withStyle(style -> style.withColor(ChatFormatting.AQUA).withItalic(true)),
                            Component.literal(stack.get(ModDataComponents.COORDINATES).toShortString())
                                    .withStyle(style -> style.withColor(ChatFormatting.AQUA).withItalic(true))
                    )
            );
        }

        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
    }
}
