package com.zhuul.fluorescentthings.datagen.server;

import java.util.Set;

import com.zhuul.fluorescentthings.blocks.food.FluorescentBerryBushBlock;
import com.zhuul.fluorescentthings.blocks.food.FluorescentWheatBlock;
import net.minecraft.advancements.critereon.ItemPredicate;
import net.minecraft.advancements.critereon.StatePropertiesPredicate;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.entries.LootPoolSingletonContainer;
import net.minecraft.world.level.storage.loot.predicates.BonusLevelTableCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.MatchTool;
import org.jetbrains.annotations.NotNull;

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
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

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
        dropSelf(ModBlocks.AUTUNITE_BLOCK.get());
        dropSelf(ModBlocks.SCHEELITE_BLOCK.get());
        dropSelf(ModBlocks.AGRELLITE_BLOCK.get());
        dropSelf(ModBlocks.WERNERITE_BLOCK.get());
        dropSelf(ModBlocks.RAINBOW_FLUORITE_BLOCK.get());
        dropSelf(ModBlocks.FLUONETHERITE_BLOCK.get());
        dropSelf(ModBlocks.FLUORESCENT_WOOD.get());
        dropSelf(ModBlocks.FLUORESCENT_LOG.get());
        dropSelf(ModBlocks.FLUORESCENT_STRIPPED_LOG.get());
        dropSelf(ModBlocks.FLUORESCENT_STRIPPED_WOOD.get());
        dropSelf(ModBlocks.FLUORESCENT_SAPLING.get());
        dropSelf(ModBlocks.FLUORESCENT_PLANKS.get());

        // add(ModBlocks.FLUORESCENT_LEAVES.get(), block -> createLeavesDrops(block, ModBlocks.FLUORESCENT_SAPLING.get(), NORMAL_LEAVES_SAPLING_CHANCES));
        add(ModBlocks.FLUORESCENT_LEAVES.get(), block -> createFluorescentLeavesDrops(block, ModBlocks.FLUORESCENT_SAPLING.get(), NORMAL_LEAVES_SAPLING_CHANCES));

        dropSelf(ModBlocks.FLUORESCENT_TORCH.get());

        dropSelf(ModBlocks.FLUORESCENT_STAIRS.get());
        dropSelf(ModBlocks.FLUORESCENT_SMOOTH_STONE_STAIRS.get());
        dropSelf(ModBlocks.FLUORESCENT_COBBLESTONE_STAIRS.get());
        dropSelf(ModBlocks.FLUORESCENT_BRICK_STAIRS.get());
        dropSelf(ModBlocks.FLUORESCENT_WOOD_STAIRS.get());

        dropSelf(ModBlocks.FLUORESCENT_STONE_PRESSURE_PLATE.get());
        dropSelf(ModBlocks.FLUORESCENT_WOOD_PRESSURE_PLATE.get());
        dropSelf(ModBlocks.FLUORESCENT_STONE_BUTTON.get());
        dropSelf(ModBlocks.FLUORESCENT_WOOD_BUTTON.get());

        dropSelf(ModBlocks.FLUORESCENT_WOODEN_FENCE.get());
        dropSelf(ModBlocks.FLUORESCENT_WOODEN_FENCE_GATE.get());
        dropWhenSilkTouch(ModBlocks.AUTUNITE_FLUORESCENT_GLASS.get());
        dropWhenSilkTouch(ModBlocks.SCHEELITE_FLUORESCENT_GLASS.get());
        dropWhenSilkTouch(ModBlocks.AGRELLITE_FLUORESCENT_GLASS.get());
        dropWhenSilkTouch(ModBlocks.WERNERITE_FLUORESCENT_GLASS.get());
        dropWhenSilkTouch(ModBlocks.AUTUNITE_FLUORESCENT_GLASS_PANE.get());
        dropWhenSilkTouch(ModBlocks.SCHEELITE_FLUORESCENT_GLASS_PANE.get());
        dropWhenSilkTouch(ModBlocks.AGRELLITE_FLUORESCENT_GLASS_PANE.get());
        dropWhenSilkTouch(ModBlocks.WERNERITE_FLUORESCENT_GLASS_PANE.get());

        dropSelf(ModBlocks.PHOTONFARM_LENS.get());
        dropSelf(ModBlocks.ADVANCED_PHOTONFARM_LENS.get());
        dropSelf(ModBlocks.AUTO_ADVANCED_PHOTONFARM_LENS.get());

        dropSelf(ModBlocks.PEDESTAL.get());
        dropSelf(ModBlocks.PULVERIZER.get());
        dropSelf(ModBlocks.FLUORITE_SMELTER.get());

        dropSelf(ModBlocks.FLUORESCENT_BRICK_WALL.get());
        dropSelf(ModBlocks.FLUORESCENT_COBBLESTONE_WALL.get());
        dropSelf(ModBlocks.FLUORESCENT_SMOOTH_STONE_WALL.get());

        dropSelf(ModBlocks.AUTUNITE_TRAPDOOR.get());
        dropSelf(ModBlocks.SCHEELITE_TRAPDOOR.get());
        dropSelf(ModBlocks.AGRELLITE_TRAPDOOR.get());
        dropSelf(ModBlocks.WERNERITE_TRAPDOOR.get());

        add(ModBlocks.FLUORESCENT_MELON.get(), block -> createSingleItemTableWithSilkTouch(block, ModItems.FLUORESCENT_MELON_SLICE.get(), ConstantValue.exactly(7)));
        add(ModBlocks.FLUORESCENT_MELON_STEM.get(), block -> createStemDrops(block, ModItems.FLUORESCENT_MELON_SEEDS.get()));
        add(ModBlocks.FLUORESCENT_ATTACHED_MELON_STEM.get(), block -> createAttachedStemDrops(block, ModItems.FLUORESCENT_MELON_SEEDS.get()));
        add(ModBlocks.FLUORESCENT_FARMLAND.get(), block -> createSingleItemTableWithSilkTouch(block, Blocks.DIRT));
        add(ModBlocks.AUTUNITE_FARMLAND.get(), block -> createSingleItemTableWithSilkTouch(block, Blocks.DIRT));
        add(ModBlocks.WERNERITE_FARMLAND.get(), block -> createSingleItemTableWithSilkTouch(block, Blocks.DIRT));
        add(ModBlocks.SCHEELITE_FARMLAND.get(), block -> createSingleItemTableWithSilkTouch(block, Blocks.DIRT));
        add(ModBlocks.AGRELLITE_FARMLAND.get(), block -> createSingleItemTableWithSilkTouch(block, Blocks.DIRT));
        add(ModBlocks.FLUORESCENT_WHEAT.get(), block -> createCrops(ModBlocks.FLUORESCENT_WHEAT.get(), ModItems.FLUORESCENT_WHEAT.get(), ModItems.FLUORESCENT_WHEAT_SEEDS.get(), FluorescentWheatBlock.MAX_AGE));
        add(ModBlocks.FLUORESCENT_BERRY_BUSH.get(), block -> createBerryBush(block,ModItems.FLUORESCENT_BERRY.get(), FluorescentBerryBushBlock.AGE));

        add(ModBlocks.FLUORESCENT_WALL_TORCH.get(), block -> createOreDrop(block, ModBlocks.FLUORESCENT_TORCH.asItem()));

        add(ModBlocks.FLUORESCENT_STONE.get(), block -> createSilkTouchDispatchTable(block, this.applyExplosionDecay(block, LootItem.lootTableItem(ModBlocks.FLUORESCENT_COBBLESTONE.get()))));

        add(ModBlocks.AUTUNITE_ORE.get(), block -> createOreDrop(block, ModItems.AUTUNITE_GEM.get()));
        add(ModBlocks.SCHEELITE_ORE.get(), block -> createOreDrop(block, ModItems.SCHEELITE_GEM.get()));
        add(ModBlocks.AGRELLITE_ORE.get(), block -> createOreDrop(block, ModItems.AGRELLITE_GEM.get()));
        add(ModBlocks.WERNERITE_ORE.get(), block -> createOreDrop(block, ModItems.WERNERITE_GEM.get()));
        add(ModBlocks.DEEPSLATE_AUTUNITE_ORE.get(), block -> createMultipleOreDrops(block, ModItems.AUTUNITE_GEM.get(), 1, 3));
        add(ModBlocks.DEEPSLATE_WERNERITE_ORE.get(), block -> createMultipleOreDrops(block, ModItems.WERNERITE_GEM.get(), 1, 3));

        add(ModBlocks.AUTUNITE_DOOR.get(), this::createDoorTable);
        add(ModBlocks.SCHEELITE_DOOR.get(), this::createDoorTable);
        add(ModBlocks.AGRELLITE_DOOR.get(), this::createDoorTable);
        add(ModBlocks.WERNERITE_DOOR.get(), this::createDoorTable);

        add(ModBlocks.FLUORESCENT_SLAB.get(), this::createSlabItemTable);
        add(ModBlocks.FLUORESCENT_BRICK_SLAB.get(), this::createSlabItemTable);
        add(ModBlocks.FLUORESCENT_COBBLESTONE_SLAB.get(), this::createSlabItemTable);
        add(ModBlocks.FLUORESCENT_SMOOTH_STONE_SLAB.get(), this::createSlabItemTable);
        add(ModBlocks.FLUORESCENT_WOOD_SLAB.get(), this::createSlabItemTable);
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

    private LootTable.Builder createCrops(Block crops, Item food, Item seeds, int maxAge) {
        LootItemCondition.Builder lootConditionBuilder = LootItemBlockStatePropertyCondition.hasBlockStateProperties(crops)
                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(FluorescentWheatBlock.AGE, maxAge));
        return this.createCropDrops(crops, food, seeds, lootConditionBuilder);
    }


    private LootTable.Builder createBerryBush(Block bush, Item berry, Property<Integer> age) {
        HolderLookup.RegistryLookup<Enchantment> registrylookup = this.registries.lookupOrThrow(Registries.ENCHANTMENT);
        return this.applyExplosionDecay(bush, LootTable.lootTable()
                .withPool(
                    LootPool.lootPool().when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(bush).setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(age, 3)))
                            .add(LootItem.lootTableItem(berry))
                            .apply(SetItemCountFunction.setCount(UniformGenerator.between(2.0F, 3.0F)))
                            .apply(ApplyBonusCount.addUniformBonusCount(registrylookup.getOrThrow(Enchantments.FORTUNE)))
                )
                .withPool(
                    LootPool.lootPool()
                            .when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(bush).setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(age, 2)))
                            .add(LootItem.lootTableItem(berry))
                            .apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 2.0F)))
                            .apply(ApplyBonusCount.addUniformBonusCount(registrylookup.getOrThrow(Enchantments.FORTUNE)))
                ));
    }



    protected LootTable.Builder createFluorescentLeavesDrops(Block leavesBlock, Block saplingBlock, float... chances) {
        HolderLookup.RegistryLookup<Enchantment> registrylookup = this.registries.lookupOrThrow(Registries.ENCHANTMENT);
        return this.createLeavesDrops(leavesBlock, saplingBlock, chances).withPool(
                LootPool.lootPool().setRolls(ConstantValue.exactly(1.0F))
                        .when(this.doesNotHaveShearsOrSilkTouch())
                        .add(
                                ((LootPoolSingletonContainer.Builder)this.applyExplosionCondition(leavesBlock, LootItem.lootTableItem(ModItems.FLUORESCENT_APPLE.get())))
                                        .when(BonusLevelTableCondition.bonusLevelFlatChance(registrylookup.getOrThrow(Enchantments.FORTUNE), new float[]{0.005F, 0.0055555557F, 0.00625F, 0.008333334F, 0.025F}))
                        )
        );
    }

    private LootItemCondition.Builder hasShearsOrSilkTouch() {
        return this.hasShears().or(this.hasSilkTouch());
    }

    private LootItemCondition.Builder doesNotHaveShearsOrSilkTouch() {
        return this.hasShearsOrSilkTouch().invert();
    }

    @Override
    protected @NotNull Iterable<Block> getKnownBlocks() {
        return ModBlocks.BLOCKS.getEntries().stream().map(Holder::value)::iterator;
    }
}
