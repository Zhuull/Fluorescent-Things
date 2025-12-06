package com.zhuul.fluorescentthings.blocks.food;

import com.zhuul.fluorescentthings.Config;
import com.zhuul.fluorescentthings.FluorescentThings;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.StemBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import org.jetbrains.annotations.NotNull;

public class FluorescentMelonStemBlock extends StemBlock {

    public FluorescentMelonStemBlock(Properties properties) {
        super(
                ResourceKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "fluorescent_melon")), // equivalent to "fluorescentthings:fluorescent_melon" from block registry
                ResourceKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "fluorescent_attached_melon_stem")),
                ResourceKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "fluorescent_melon_seeds")),
                properties
                        .sound(SoundType.HARD_CROP)
                        .mapColor(MapColor.PLANT)
                        .noCollission()
                        .randomTicks()
                        .instabreak()
                        .pushReaction(PushReaction.DESTROY)
        );
    }

    @Override
    public int getLightEmission(@NotNull BlockState state, @NotNull BlockGetter level, @NotNull BlockPos pos) {
        return (int) (Config.DEFAULT_LIGHT_LEVEL.get() * 0.6);
    }

}
