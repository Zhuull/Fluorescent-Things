package com.zhuul.fluorescentthings.datagen.server;

import com.zhuul.fluorescentthings.datamap.ModDataMaps;
import com.zhuul.fluorescentthings.datamap.SmelterFlux;
import com.zhuul.fluorescentthings.init.ModBlocks;
import com.zhuul.fluorescentthings.init.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.DataMapProvider;
import net.neoforged.neoforge.registries.datamaps.builtin.Compostable;
import net.neoforged.neoforge.registries.datamaps.builtin.FurnaceFuel;
import net.neoforged.neoforge.registries.datamaps.builtin.NeoForgeDataMaps;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

public class ModDataMapProvider extends DataMapProvider {
    public ModDataMapProvider(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(packOutput, lookupProvider);
    }

    @Override
    protected void gather(HolderLookup.@NotNull Provider provider) {
        this.builder(NeoForgeDataMaps.FURNACE_FUELS)
                .add(ModBlocks.FLUORESCENT_TORCH.getId(), new FurnaceFuel(300), false)
                .add(ModItems.FLUORESCENT_COAL.getId(), new FurnaceFuel(2400), false)
                .add(ModBlocks.FLUORESCENT_WOOD.getId(), new FurnaceFuel(400), false)
                .add(ModBlocks.FLUORESCENT_PLANKS.getId(), new FurnaceFuel(400), false)
                .add(ModBlocks.FLUORESCENT_WOODEN_FENCE.getId(), new FurnaceFuel(400), false)
                .add(ModBlocks.FLUORESCENT_WOODEN_FENCE_GATE.getId(), new FurnaceFuel(400), false)
                .add(ModBlocks.FLUORESCENT_WOOD_STAIRS.getId(), new FurnaceFuel(400), false)
                .add(ModBlocks.FLUORESCENT_WOOD_SLAB.getId(), new FurnaceFuel(200), false);

        this.builder(NeoForgeDataMaps.COMPOSTABLES)
                .add(ModItems.FLUORESCENT_MELON_SEEDS.getId(), new Compostable(0.4f),false)
                .add(ModItems.FLUORESCENT_MELON_SLICE.getId(), new Compostable(0.6f),false)
                .add(ModBlocks.FLUORESCENT_MELON.getId(), new Compostable(0.7f),false)
                .add(ModItems.FLUORESCENT_WHEAT.getId(), new Compostable(0.6f),false)
                .add(ModItems.FLUORESCENT_WHEAT_SEEDS.getId(), new Compostable(0.4f),false)
                .add(ModItems.FLUORESCENT_BERRY.getId(), new Compostable(0.3f),false)
                .add(ModBlocks.FLUORESCENT_LEAVES.getId(), new Compostable(0.3f), false)
                .add(ModBlocks.FLUORESCENT_SAPLING.getId(), new Compostable(0.3f), false);

        this.builder(ModDataMaps.SMELTER_FLUX)
                .add(ModItems.AUTUNITE_DUST.getId(), new SmelterFlux(2, 1), false)
                .add(ModItems.WERNERITE_DUST.getId(), new SmelterFlux(3, 1), false)
                .add(ModItems.SCHEELITE_DUST.getId(), new SmelterFlux(4, 1), false)
                .add(ModItems.AGRELLITE_DUST.getId(), new SmelterFlux(5, 1), false)
                .add(ModItems.FLUONETHERITE_DUST.getId(), new SmelterFlux(6, 1), false);
    }
}