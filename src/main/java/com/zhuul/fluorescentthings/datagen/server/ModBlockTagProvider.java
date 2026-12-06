package com.zhuul.fluorescentthings.datagen.server;

import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.init.ModBlocks;
import com.zhuul.fluorescentthings.utils.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends BlockTagsProvider {
    public ModBlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, FluorescentThings.MOD_ID);
    }

    @Override
    protected void addTags(HolderLookup.@NotNull Provider provider) {
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(
                ModBlocks.AUTUNITE_DOOR.get(),
                ModBlocks.SCHEELITE_DOOR.get(),
                ModBlocks.AGRELLITE_DOOR.get(),
                ModBlocks.WERNERITE_DOOR.get(),
                ModBlocks.AUTUNITE_TRAPDOOR.get(),
                ModBlocks.SCHEELITE_TRAPDOOR.get(),
                ModBlocks.AGRELLITE_TRAPDOOR.get(),
                ModBlocks.WERNERITE_TRAPDOOR.get(),
                ModBlocks.AUTUNITE_ORE.get(),
                ModBlocks.SCHEELITE_ORE.get(),
                ModBlocks.AGRELLITE_ORE.get(),
                ModBlocks.WERNERITE_ORE.get(),
                ModBlocks.DEEPSLATE_AUTUNITE_ORE.get(),
                ModBlocks.DEEPSLATE_WERNERITE_ORE.get(),
                ModBlocks.AUTUNITE_BLOCK.get(),
                ModBlocks.SCHEELITE_BLOCK.get(),
                ModBlocks.AGRELLITE_BLOCK.get(),
                ModBlocks.WERNERITE_BLOCK.get(),
                ModBlocks.RAINBOW_FLUORITE_BLOCK.get(),
                ModBlocks.FLUONETHERITE_BLOCK.get(),
                ModBlocks.PHOTONFARM_LENS.get(),
                ModBlocks.ADVANCED_PHOTONFARM_LENS.get(),
                ModBlocks.AUTO_ADVANCED_PHOTONFARM_LENS.get(),
                ModBlocks.PEDESTAL.get()
        ).addTag(ModTags.Blocks.MACHINES);

        tag(BlockTags.MINEABLE_WITH_AXE).add(
                ModBlocks.FLUORESCENT_WOOD.get(),
                ModBlocks.FLUORESCENT_PLANKS.get(),
                ModBlocks.FLUORESCENT_WOODEN_FENCE.get(),
                ModBlocks.FLUORESCENT_WOODEN_FENCE_GATE.get(),
                ModBlocks.FLUORESCENT_WOOD_STAIRS.get(),
                ModBlocks.FLUORESCENT_WOOD_SLAB.get(),
                ModBlocks.FLUORESCENT_WOOD_BUTTON.get(),
                ModBlocks.FLUORESCENT_WOOD_PRESSURE_PLATE.get(),
                ModBlocks.FLUORESCENT_MELON.get(),
                ModBlocks.FLUORESCENT_WOOD_DOOR.get(),
                ModBlocks.FLUORESCENT_WOOD_TRAPDOOR.get()
        );

        tag(BlockTags.MINEABLE_WITH_SHOVEL).add(
                ModBlocks.FLUORESCENT_FARMLAND.get(),
                ModBlocks.AGRELLITE_FARMLAND.get(),
                ModBlocks.WERNERITE_FARMLAND.get(),
                ModBlocks.SCHEELITE_FARMLAND.get(),
                ModBlocks.AUTUNITE_FARMLAND.get()
        );
        tag(BlockTags.MINEABLE_WITH_HOE).add(
                ModBlocks.FLUORESCENT_LEAVES.get()
        );
        tag(BlockTags.NEEDS_STONE_TOOL).add(
                ModBlocks.PEDESTAL.get()
        );
        tag(BlockTags.NEEDS_IRON_TOOL).add(
                ModBlocks.AUTUNITE_ORE.get(),
                ModBlocks.SCHEELITE_ORE.get(),
                ModBlocks.AGRELLITE_ORE.get(),
                ModBlocks.WERNERITE_ORE.get(),
                ModBlocks.DEEPSLATE_AUTUNITE_ORE.get(),
                ModBlocks.DEEPSLATE_WERNERITE_ORE.get(),
                ModBlocks.AUTUNITE_BLOCK.get(),
                ModBlocks.SCHEELITE_BLOCK.get(),
                ModBlocks.AGRELLITE_BLOCK.get(),
                ModBlocks.WERNERITE_BLOCK.get(),
                ModBlocks.AUTUNITE_DOOR.get(),
                ModBlocks.SCHEELITE_DOOR.get(),
                ModBlocks.AGRELLITE_DOOR.get(),
                ModBlocks.WERNERITE_DOOR.get(),
                ModBlocks.AUTUNITE_TRAPDOOR.get(),
                ModBlocks.SCHEELITE_TRAPDOOR.get(),
                ModBlocks.AGRELLITE_TRAPDOOR.get(),
                ModBlocks.WERNERITE_TRAPDOOR.get()
        );
        tag(BlockTags.NEEDS_DIAMOND_TOOL).add(
                ModBlocks.FLUONETHERITE_BLOCK.get(),
                ModBlocks.RAINBOW_FLUORITE_BLOCK.get()
        );
        tag(BlockTags.BEACON_BASE_BLOCKS).add(
                ModBlocks.AUTUNITE_BLOCK.get(),
                ModBlocks.SCHEELITE_BLOCK.get(),
                ModBlocks.AGRELLITE_BLOCK.get(),
                ModBlocks.WERNERITE_BLOCK.get(),
                ModBlocks.FLUONETHERITE_BLOCK.get(),
                ModBlocks.RAINBOW_FLUORITE_BLOCK.get()
        );
        tag(Tags.Blocks.STORAGE_BLOCKS).add(
                ModBlocks.AUTUNITE_BLOCK.get(),
                ModBlocks.SCHEELITE_BLOCK.get(),
                ModBlocks.AGRELLITE_BLOCK.get(),
                ModBlocks.WERNERITE_BLOCK.get(),
                ModBlocks.RAINBOW_FLUORITE_BLOCK.get()
        );
        tag(Tags.Blocks.ORES_IN_GROUND_STONE).add(
                ModBlocks.AGRELLITE_ORE.get()
        );
        tag(Tags.Blocks.ORES_IN_GROUND_DEEPSLATE).add(
                ModBlocks.DEEPSLATE_AUTUNITE_ORE.get(),
                ModBlocks.DEEPSLATE_WERNERITE_ORE.get()
        );
        tag(Tags.Blocks.ORES_IN_GROUND_NETHERRACK).add(
                ModBlocks.AGRELLITE_ORE.get()
        );
        tag(Tags.Blocks.ORES).add(
                ModBlocks.AUTUNITE_ORE.get(),
                ModBlocks.SCHEELITE_ORE.get(),
                ModBlocks.AGRELLITE_ORE.get(),
                ModBlocks.WERNERITE_ORE.get(),
                ModBlocks.DEEPSLATE_AUTUNITE_ORE.get(),
                ModBlocks.DEEPSLATE_WERNERITE_ORE.get()
        );
        tag(BlockTags.FENCE_GATES).add(ModBlocks.FLUORESCENT_WOODEN_FENCE_GATE.get());
        tag(BlockTags.FENCES).add(ModBlocks.FLUORESCENT_WOODEN_FENCE.get());
        tag(BlockTags.WOODEN_FENCES).add(ModBlocks.FLUORESCENT_WOODEN_FENCE.get());
        tag(BlockTags.WOODEN_DOORS).add(ModBlocks.FLUORESCENT_WOOD_DOOR.get());
        tag(BlockTags.WOODEN_TRAPDOORS).add(ModBlocks.FLUORESCENT_WOOD_TRAPDOOR.get());
        tag(BlockTags.PLANKS).add(ModBlocks.FLUORESCENT_PLANKS.get());
        tag(BlockTags.LOGS).add(ModBlocks.FLUORESCENT_WOOD.get(), ModBlocks.FLUORESCENT_LOG.get());
        tag(Tags.Blocks.STRIPPED_LOGS).add(
                ModBlocks.FLUORESCENT_STRIPPED_WOOD.get(),
                ModBlocks.FLUORESCENT_STRIPPED_LOG.get()
        );
        tag(BlockTags.LOGS_THAT_BURN).add(
                ModBlocks.FLUORESCENT_STRIPPED_WOOD.get(),
                ModBlocks.FLUORESCENT_WOOD.get(),
                ModBlocks.FLUORESCENT_STRIPPED_LOG.get(),
                ModBlocks.FLUORESCENT_LOG.get()
        );
        tag(ModTags.Blocks.FLUORESCENT_LOGS).add(
                ModBlocks.FLUORESCENT_STRIPPED_WOOD.get(),
                ModBlocks.FLUORESCENT_WOOD.get(),
                ModBlocks.FLUORESCENT_STRIPPED_LOG.get(),
                ModBlocks.FLUORESCENT_LOG.get()
        );
        tag(BlockTags.OVERWORLD_NATURAL_LOGS).add(
                ModBlocks.FLUORESCENT_LOG.get()
        );
        tag(BlockTags.SAPLINGS).add(
                ModBlocks.FLUORESCENT_SAPLING.get()
        );
        tag(BlockTags.LEAVES).add(
                ModBlocks.FLUORESCENT_LEAVES.get()
        );

        tag(BlockTags.SNAPS_GOAT_HORN).add(
                ModBlocks.FLUORESCENT_LOG.get()
        );

        tag(Tags.Blocks.GLASS_BLOCKS).add(
                ModBlocks.AUTUNITE_FLUORESCENT_GLASS.get(),
                ModBlocks.SCHEELITE_FLUORESCENT_GLASS.get(),
                ModBlocks.AGRELLITE_FLUORESCENT_GLASS.get(),
                ModBlocks.WERNERITE_FLUORESCENT_GLASS.get()
        );
        tag(Tags.Blocks.GLASS_BLOCKS_CHEAP).add(
                ModBlocks.AUTUNITE_FLUORESCENT_GLASS.get(),
                ModBlocks.SCHEELITE_FLUORESCENT_GLASS.get(),
                ModBlocks.AGRELLITE_FLUORESCENT_GLASS.get(),
                ModBlocks.WERNERITE_FLUORESCENT_GLASS.get()
        );
        tag(Tags.Blocks.GLASS_PANES).add(
                ModBlocks.AUTUNITE_FLUORESCENT_GLASS_PANE.get(),
                ModBlocks.SCHEELITE_FLUORESCENT_GLASS_PANE.get(),
                ModBlocks.AGRELLITE_FLUORESCENT_GLASS_PANE.get(),
                ModBlocks.WERNERITE_FLUORESCENT_GLASS_PANE.get()
        );
        tag(Tags.Blocks.DYED).add(
                ModBlocks.AUTUNITE_FLUORESCENT_GLASS.get(),
                ModBlocks.SCHEELITE_FLUORESCENT_GLASS.get(),
                ModBlocks.AGRELLITE_FLUORESCENT_GLASS.get(),
                ModBlocks.WERNERITE_FLUORESCENT_GLASS.get(),
                ModBlocks.AUTUNITE_FLUORESCENT_GLASS_PANE.get(),
                ModBlocks.SCHEELITE_FLUORESCENT_GLASS_PANE.get(),
                ModBlocks.AGRELLITE_FLUORESCENT_GLASS_PANE.get(),
                ModBlocks.WERNERITE_FLUORESCENT_GLASS_PANE.get()
        );
        tag(Tags.Blocks.VILLAGER_FARMLANDS).add(
                ModBlocks.FLUORESCENT_FARMLAND.get(),
                ModBlocks.AGRELLITE_FARMLAND.get(),
                ModBlocks.WERNERITE_FARMLAND.get(),
                ModBlocks.SCHEELITE_FARMLAND.get(),
                ModBlocks.AUTUNITE_FARMLAND.get()
        );
        tag(BlockTags.BIG_DRIPLEAF_PLACEABLE).add(
                ModBlocks.FLUORESCENT_FARMLAND.get(),
                ModBlocks.AGRELLITE_FARMLAND.get(),
                ModBlocks.WERNERITE_FARMLAND.get(),
                ModBlocks.SCHEELITE_FARMLAND.get(),
                ModBlocks.AUTUNITE_FARMLAND.get()
        );
        tag(ModTags.Blocks.NEEDS_FLUORESCENT_TOOL_IRON_TIER).addTag(BlockTags.NEEDS_IRON_TOOL);
        tag(ModTags.Blocks.INCORRECT_FOR_FLUORESCENT_TOOL_IRON_TIER).addTag(BlockTags.INCORRECT_FOR_IRON_TOOL).remove(ModTags.Blocks.NEEDS_FLUORESCENT_TOOL_IRON_TIER);
        tag(ModTags.Blocks.NEEDS_FLUORESCENT_TOOL_DIAMOND_TIER).addTag(BlockTags.NEEDS_DIAMOND_TOOL);
        tag(ModTags.Blocks.INCORRECT_FOR_FLUORESCENT_TOOL_DIAMOND_TIER).addTag(BlockTags.INCORRECT_FOR_DIAMOND_TOOL).remove(ModTags.Blocks.NEEDS_FLUORESCENT_TOOL_DIAMOND_TIER);

        tag(BlockTags.ENDERMAN_HOLDABLE).add(
                ModBlocks.FLUORESCENT_MELON.get()
        );
        tag(BlockTags.SWORD_EFFICIENT).add(
                ModBlocks.FLUORESCENT_MELON.get(),
                ModBlocks.FLUORESCENT_BERRY_BUSH.get()
        );
        tag(BlockTags.FALL_DAMAGE_RESETTING).add(
                ModBlocks.FLUORESCENT_BERRY_BUSH.get()
        );
        tag(BlockTags.BEE_GROWABLES).add(
                ModBlocks.FLUORESCENT_BERRY_BUSH.get()
        );

        tag(ModTags.Blocks.PEDESTALS).add(
                ModBlocks.PEDESTAL.get()
        );

        tag(ModTags.Blocks.MACHINES).addTag(ModTags.Blocks.LENS).add(
                ModBlocks.PEDESTAL.get(),
                ModBlocks.PULVERIZER.get(),
                ModBlocks.FLUORITE_SMELTER.get()
        );

        tag(ModTags.Blocks.LENS).add(
                ModBlocks.PHOTONFARM_LENS.get(),
                ModBlocks.ADVANCED_PHOTONFARM_LENS.get(),
                ModBlocks.AUTO_ADVANCED_PHOTONFARM_LENS.get()
        );
        tag(Tags.Blocks.RELOCATION_NOT_SUPPORTED).addTag(ModTags.Blocks.MACHINES);
        tag(BlockTags.FEATURES_CANNOT_REPLACE).addTag(ModTags.Blocks.MACHINES);
        tag(BlockTags.DRAGON_IMMUNE).addTag(ModTags.Blocks.PEDESTALS);
        tag(BlockTags.WITHER_IMMUNE).addTag(ModTags.Blocks.PEDESTALS);

        tag(BlockTags.WALL_POST_OVERRIDE).add(ModBlocks.FLUORESCENT_TORCH.get(), ModBlocks.FLUORESCENT_WOOD_PRESSURE_PLATE.get());
        tag(BlockTags.PRESSURE_PLATES).add(ModBlocks.FLUORESCENT_WOOD_PRESSURE_PLATE.get());
        tag(BlockTags.WOODEN_PRESSURE_PLATES).add(ModBlocks.FLUORESCENT_WOOD_PRESSURE_PLATE.get());

    }
}
