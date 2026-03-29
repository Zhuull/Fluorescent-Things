package com.zhuul.fluorescentthings.datagen.server;

import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.init.ModFluids;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.FluidTags;
import net.neoforged.neoforge.common.Tags;
import net.minecraft.data.tags.FluidTagsProvider;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

public class ModFluidTagProvider extends FluidTagsProvider {
    public ModFluidTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, FluorescentThings.MOD_ID);
    }

    @Override
    protected void addTags(HolderLookup.@NotNull Provider provider) {
        tag(Tags.Fluids.WATER).add(
                ModFluids.FLUORESCENT_WATER_SOURCE.get(),
                ModFluids.FLUORESCENT_WATER_FLOWING.get()
        );

        tag(FluidTags.WATER).add(
                ModFluids.FLUORESCENT_WATER_SOURCE.get(),
                ModFluids.FLUORESCENT_WATER_FLOWING.get()
        );
    }
}
