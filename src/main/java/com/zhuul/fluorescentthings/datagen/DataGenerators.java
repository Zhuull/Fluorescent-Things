package com.zhuul.fluorescentthings.datagen;

import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.datagen.client.ModDatapackProvider;
import com.zhuul.fluorescentthings.datagen.client.ModModelProvider;
import com.zhuul.fluorescentthings.datagen.server.*;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@EventBusSubscriber(modid = FluorescentThings.MOD_ID)
public class DataGenerators {

    @SubscribeEvent
    public static void gatherServerData(GatherDataEvent.Client event) {
        DataGenerator generator = event.getGenerator();
        PackOutput packOutput = generator.getPackOutput();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();

        // --- SERVER providers (loot tables / recipes / tags...)
        generator.addProvider(true, new LootTableProvider(packOutput, Collections.emptySet(),
                List.of(new LootTableProvider.SubProviderEntry(ModBlockLootTableProvider::new, LootContextParamSets.BLOCK)),
                lookupProvider
        ));

        // Recipes
        generator.addProvider(true, new ModRecipeProvider.Runner(packOutput, lookupProvider));
        // Maps (fuel)
        generator.addProvider(true, new ModDataMapProvider(packOutput, lookupProvider));

        // Tags
        BlockTagsProvider blockTagsProvider = new ModBlockTagProvider(packOutput, lookupProvider);
        generator.addProvider(true, blockTagsProvider);
        generator.addProvider(true, new ModItemTagProvider(packOutput, lookupProvider, blockTagsProvider.contentsGetter()));
//        generator.addProvider(true, new ModFluidTagProvider(packOutput, lookupProvider));

        // --- CLIENT providers (models / blockstates / item models...)
        generator.addProvider(true, new ModModelProvider(packOutput));
        generator.addProvider(true, new ModDatapackProvider(packOutput, lookupProvider));
    }

    @SubscribeEvent
    public static void gatherServerData(GatherDataEvent.Server event) {
        DataGenerator generator = event.getGenerator();
        PackOutput packOutput = generator.getPackOutput();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();

        // --- SERVER providers (loot tables / recipes / tags...)
        generator.addProvider(true, new LootTableProvider(packOutput, Collections.emptySet(),
                List.of(new LootTableProvider.SubProviderEntry(ModBlockLootTableProvider::new, LootContextParamSets.BLOCK)),
                lookupProvider
        ));

        // Recipes
        generator.addProvider(true, new ModRecipeProvider.Runner(packOutput, lookupProvider));
        // Maps (fuel)
        generator.addProvider(true, new ModDataMapProvider(packOutput, lookupProvider));

        // Tags
        BlockTagsProvider blockTagsProvider = new ModBlockTagProvider(packOutput, lookupProvider);
        generator.addProvider(true, blockTagsProvider);
        generator.addProvider(true, new ModItemTagProvider(packOutput, lookupProvider, blockTagsProvider.contentsGetter()));

        // --- CLIENT providers (models / blockstates / item models...)
        generator.addProvider(true, new ModModelProvider(packOutput));
        generator.addProvider(true, new ModDatapackProvider(packOutput, lookupProvider));
    }
}
