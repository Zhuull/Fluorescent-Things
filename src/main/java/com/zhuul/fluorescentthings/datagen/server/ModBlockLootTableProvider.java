package com.zhuul.fluorescentthings.datagen.server;

import com.zhuul.fluorescentthings.init.ModBlocks;
import com.zhuul.fluorescentthings.init.ModItems;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import org.jetbrains.annotations.NotNull;

import java.util.Set;

public class ModBlockLootTableProvider extends BlockLootSubProvider {

    public ModBlockLootTableProvider(HolderLookup.Provider registries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
    }

    @Override
    protected void generate() {
        dropSelf(ModBlocks.FLUORESCENT_LAMP.get());
        dropSelf(ModBlocks.FLUORESCENT_COBBLESTONE.get());
        dropSelf(ModBlocks.FLUORESCENT_SMOOTH_STONE.get());
        dropSelf(ModBlocks.FLUORESCENT_CHISELED_BRICKS.get());
        dropSelf(ModBlocks.FLUORESCENT_BRICKS.get());
        dropSelf(ModBlocks.FLUORITE_BLOCK.get());
        dropSelf(ModBlocks.FLUORESCENT_TORCH.get());

        add(ModBlocks.FLUORESCENT_WALL_TORCH.get(), block -> createOreDrop(block, ModBlocks.FLUORESCENT_TORCH.asItem()));

//        add(ModBlocks.FLUORESCENT_STONE.get(), block -> createOreDrop(ModBlocks.FLUORESCENT_STONE.get(), ModBlocks.FLUORESCENT_COBBLESTONE.asItem()));
        add(ModBlocks.FLUORESCENT_STONE.get(), block -> createSilkTouchDispatchTable(block, this.applyExplosionDecay(block,LootItem.lootTableItem(ModBlocks.FLUORESCENT_COBBLESTONE.get()))));

        add(ModBlocks.FLUORITE_ORE.get(), block -> createOreDrop(block, ModItems.FLUORITE_GEM.get()));
        add(ModBlocks.DEEPSLATE_FLUORITE_ORE.get(), block -> createMultipleOreDrops(block, ModItems.FLUORITE_GEM.get(), 1, 3));
    }

    protected LootTable.Builder createMultipleOreDrops(Block pBlock, Item item, float minDrops, float maxDrops) {
        HolderLookup.RegistryLookup<Enchantment> registryLookup = this.registries.lookupOrThrow(Registries.ENCHANTMENT);
        return this.createSilkTouchDispatchTable(
                pBlock,
                this.applyExplosionDecay(
                        pBlock,
                        LootItem.lootTableItem(item)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(minDrops, maxDrops)))
                                .apply(ApplyBonusCount.addOreBonusCount(registryLookup.getOrThrow(Enchantments.FORTUNE)))
                )
        );
    }

    @Override
    protected @NotNull Iterable<Block> getKnownBlocks() {
        return ModBlocks.BLOCKS.getEntries().stream().map(Holder::value)::iterator;
    }
}
