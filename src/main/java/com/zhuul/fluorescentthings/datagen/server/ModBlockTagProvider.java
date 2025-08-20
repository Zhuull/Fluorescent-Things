package com.zhuul.fluorescentthings.datagen.server;

import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.blocks.utils.ModTags;
import com.zhuul.fluorescentthings.init.ModBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends BlockTagsProvider {
    public ModBlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, FluorescentThings.MOD_ID);
    }

    @Override
    protected void addTags(HolderLookup.@NotNull Provider provider) {
        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.FLUORESCENT_STONE.get())
                .add(ModBlocks.FLUORESCENT_COBBLESTONE.get())
                .add(ModBlocks.FLUORESCENT_SMOOTH_STONE.get())
                .add(ModBlocks.FLUORESCENT_CHISELED_BRICKS.get())
                .add(ModBlocks.FLUORESCENT_BRICKS.get())
                .add(ModBlocks.FLUORITE_ORE.get())
                .add(ModBlocks.DEEPSLATE_FLUORITE_ORE.get())
                .add(ModBlocks.FLUORITE_BLOCK.get());

        tag(BlockTags.NEEDS_STONE_TOOL)
                .add(ModBlocks.FLUORESCENT_STONE.get())
                .add(ModBlocks.FLUORESCENT_BRICKS.get())
                .add(ModBlocks.FLUORESCENT_CHISELED_BRICKS.get())
                .add(ModBlocks.FLUORESCENT_SMOOTH_STONE.get());

        tag(BlockTags.NEEDS_IRON_TOOL)
                .add(ModBlocks.FLUORITE_ORE.get())
                .add(ModBlocks.DEEPSLATE_FLUORITE_ORE.get())
                .add(ModBlocks.FLUORITE_BLOCK.get());

        //custom tags
        tag(ModTags.Blocks.TRANSFORMABLE_BLOCKS)
                .add(ModBlocks.FLUORESCENT_SMOOTH_STONE.get())
                .add(ModBlocks.FLUORESCENT_CHISELED_BRICKS.get())
                .add(ModBlocks.FLUORESCENT_BRICKS.get());
    }
}
