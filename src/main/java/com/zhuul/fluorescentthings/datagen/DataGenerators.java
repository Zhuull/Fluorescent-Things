package com.zhuul.fluorescentthings.datagen;

import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.datagen.server.ModDatapackProvider;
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

    // --- CLIENT providers (models / blockstates / item models...)
    // --- SERVER providers (loot tables / recipes / tags...)

    /*
    * See : https://neoforged.net/news/21.4release/
    * A notable change in Minecraft 1.21.4 is that there are now two data generation entrypoints: one for client assets,
    *  and one for server data. To reflect this, the GatherDataEvent has been split into GatherDataEvent.Client and GatherDataEvent.Server.
    *
    * -> While split data generation is possible and fully supported, we do not encourage it : Our recommendation is instead to generate all assets and data in a single clientData run.
    *
    * */
    @SubscribeEvent
    public static void gatherClientData(GatherDataEvent.Client event) {
        DataGenerator generator = event.getGenerator();
        PackOutput packOutput = generator.getPackOutput();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();

        // Models
        generator.addProvider(true, new ModModelProvider(packOutput));

        // LootTables
        generator.addProvider(true, new LootTableProvider(packOutput, Collections.emptySet(),
                List.of(new LootTableProvider.SubProviderEntry(ModBlockLootTableProvider::new, LootContextParamSets.BLOCK)),
                lookupProvider
        ));
        generator.addProvider(true, new ModGlobalLootModifierProvider(packOutput, lookupProvider));

        // Recipes
        generator.addProvider(true, new ModRecipeProvider.Runner(packOutput, lookupProvider));
        // Maps (fuel)
        generator.addProvider(true, new ModDataMapProvider(packOutput, lookupProvider));

        // Tags
        BlockTagsProvider blockTagsProvider = new ModBlockTagProvider(packOutput, lookupProvider);
        generator.addProvider(true, blockTagsProvider);
        generator.addProvider(true, new ModItemTagProvider(packOutput, lookupProvider, blockTagsProvider.contentsGetter()));
        generator.addProvider(true, new ModFluidTagProvider(packOutput, lookupProvider));

        // Datapacks
        generator.addProvider(true, new ModDatapackProvider(packOutput, lookupProvider));
    }
}
