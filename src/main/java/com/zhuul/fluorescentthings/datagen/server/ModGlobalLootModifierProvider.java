package com.zhuul.fluorescentthings.datagen.server;

import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.effect.ModEffects;
import com.zhuul.fluorescentthings.init.ModItems;
import com.zhuul.fluorescentthings.loot.AddItemModifier;
import com.zhuul.fluorescentthings.loot.FluoMeatConfigEnabledCondition;
import com.zhuul.fluorescentthings.loot.ReplaceItemsMapModifier;
import net.minecraft.advancements.critereon.EntityPredicate;
import net.minecraft.advancements.critereon.MobEffectsPredicate;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemEntityPropertyCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.neoforged.neoforge.common.data.GlobalLootModifierProvider;
import net.neoforged.neoforge.common.loot.LootTableIdCondition;

import java.util.Map;
import java.util.concurrent.CompletableFuture;

public class ModGlobalLootModifierProvider extends GlobalLootModifierProvider {
    public ModGlobalLootModifierProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, FluorescentThings.MOD_ID);
    }

    final Map<Item, Item> FLUO_MEAT_MAP = Map.ofEntries(
            Map.entry(Items.BEEF, ModItems.FLUORESCENT_STEAK.get()),
            Map.entry(Items.COOKED_BEEF, ModItems.FLUORESCENT_COOKED_STEAK.get()),
            Map.entry(Items.PORKCHOP, ModItems.FLUORESCENT_PORKCHOP.get()),
            Map.entry(Items.COOKED_PORKCHOP, ModItems.FLUORESCENT_COOKED_PORKCHOP.get()),
            Map.entry(Items.MUTTON, ModItems.FLUORESCENT_MUTTON.get()),
            Map.entry(Items.COOKED_MUTTON, ModItems.FLUORESCENT_COOKED_MUTTON.get()),
            Map.entry(Items.CHICKEN, ModItems.FLUORESCENT_CHICKEN.get()),
            Map.entry(Items.COOKED_CHICKEN, ModItems.FLUORESCENT_COOKED_CHICKEN.get()),
            Map.entry(Items.SALMON, ModItems.FLUORESCENT_SALMON.get()),
            Map.entry(Items.COOKED_SALMON, ModItems.FLUORESCENT_COOKED_SALMON.get()),
            Map.entry(Items.COD, ModItems.FLUORESCENT_COD.get()),
            Map.entry(Items.COOKED_COD, ModItems.FLUORESCENT_COOKED_COD.get()),
            Map.entry(Items.RABBIT, ModItems.FLUORESCENT_RABBIT.get()),
            Map.entry(Items.COOKED_RABBIT, ModItems.FLUORESCENT_COOKED_RABBIT.get())
    );

    @Override
    protected void start() {
        this.add("fluorescent_wheat_seeds_to_short_grass",
                new AddItemModifier(new LootItemCondition[]{
                        LootItemBlockStatePropertyCondition.hasBlockStateProperties(Blocks.SHORT_GRASS).build(),
                        LootItemRandomChanceCondition.randomChance(0.1f).build()
                }, ModItems.FLUORESCENT_WHEAT_SEEDS.get()));

        this.add("fluorescent_wheat_seeds_to_tall_grass",
                new AddItemModifier(new LootItemCondition[]{
                        LootItemBlockStatePropertyCondition.hasBlockStateProperties(Blocks.TALL_GRASS).build(),
                        LootItemRandomChanceCondition.randomChance(0.1f).build()
                }, ModItems.FLUORESCENT_WHEAT_SEEDS.get()));

        this.add("chisel_from_jungle_temple",
                new AddItemModifier(new LootItemCondition[]{
                        new LootTableIdCondition.Builder(ResourceLocation.withDefaultNamespace("chests/jungle_temple")).build()
                }, ModItems.AUTUNITE_CHISEL.get()));

        this.add("rainbow_fluorite_from_end_city",
                new AddItemModifier(new LootItemCondition[]{
                        new LootTableIdCondition.Builder(ResourceLocation.withDefaultNamespace("chests/end_city_treasure")).build()
                }, ModItems.RAINBOW_FLUORITE_INGOT.get()));

        this.add("fluo_meat_from_entity_with_fluo_effect",
                new ReplaceItemsMapModifier(new LootItemCondition[]{
                        new FluoMeatConfigEnabledCondition(),
                        LootItemEntityPropertyCondition.hasProperties(
                                LootContext.EntityTarget.THIS,
                                EntityPredicate.Builder.entity().effects(MobEffectsPredicate.Builder.effects().and(ModEffects.FLUO_EFFECT))
                        ).build()
                }, FLUO_MEAT_MAP));
    }


}