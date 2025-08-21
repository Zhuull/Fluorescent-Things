package com.zhuul.fluorescentthings.items.tools;

import java.util.List;
import java.util.Map;

import net.minecraft.network.chat.ClickEvent;
import org.jetbrains.annotations.NotNull;

import com.zhuul.fluorescentthings.blocks.utils.ModTags;
import com.zhuul.fluorescentthings.component.ModDataComponents;
import com.zhuul.fluorescentthings.init.ModBlocks;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;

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
    public @NotNull InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        Block clickedBlock = level.getBlockState(context.getClickedPos()).getBlock();
        Map<Block, Block> chiselMap = getChiselMap();

        if (chiselMap.containsKey(clickedBlock) && isValidBlock(clickedBlock)) {
            if (!level.isClientSide()) { //ONLY ON SERVER!
                level.setBlockAndUpdate(context.getClickedPos(), chiselMap.get(clickedBlock).defaultBlockState());
                level.playSound(null, context.getClickedPos(), SoundEvents.GRINDSTONE_USE, SoundSource.BLOCKS);

                // save coordinates in a component - Use context.getItemInHand to apply one this specificly used item
                context.getItemInHand().set(ModDataComponents.COORDINATES, context.getClickedPos());
                context.getItemInHand().set(ModDataComponents.BLOCK_INTERACT, chiselMap.get(clickedBlock).defaultBlockState());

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
        } else {
            tooltipComponents.add(Component.translatable("tooltip.fluorescentthings.chisel.shift_up"));
        }

        if (stack.get(ModDataComponents.BLOCK_INTERACT) != null && stack.get(ModDataComponents.COORDINATES) != null) {
            tooltipComponents.add(Component.translatable(
                            "tooltip.fluorescentthings.chisel.lastchange",
                            Component.literal(stack.get(ModDataComponents.BLOCK_INTERACT).toString())
                                    .withStyle(style -> style.withColor(0x55FFFF).withItalic(true)),
                            Component.literal(stack.get(ModDataComponents.COORDINATES).toString())
                                    .withStyle(style -> style.withColor(0x55FFFF).withItalic(true))
                    )
            );
        }

        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
    }
}
