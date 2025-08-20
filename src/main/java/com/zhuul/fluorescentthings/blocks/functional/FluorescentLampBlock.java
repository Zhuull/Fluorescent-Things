package com.zhuul.fluorescentthings.blocks.functional;

import com.zhuul.fluorescentthings.init.ModBlocks;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class FluorescentLampBlock extends Block {

    public FluorescentLampBlock(BlockBehaviour.Properties properties) {
        super(properties
                .sound(SoundType.GLASS) // The default value is SoundType.STONE
                .strength(0.3f)
                .lightLevel(state -> 15) // For example, glowstone uses state -> 15, and torches use state -> 14
                .mapColor(MapColor.TERRACOTTA_YELLOW)
                .instrument(NoteBlockInstrument.HAT)
                .isValidSpawn(ModBlocks::always)
                .isRedstoneConductor(ModBlocks::never)
        );
    }

    @Override
    public void appendHoverText(@NotNull ItemStack stack, Item.@NotNull TooltipContext context, @NotNull List<Component> tooltipComponents, @NotNull TooltipFlag tooltipFlag) {
        tooltipComponents.add(Component.translatable("tooltip.fluorescentthings.fluorescent_lamp.tooltip"));
        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
    }
}
