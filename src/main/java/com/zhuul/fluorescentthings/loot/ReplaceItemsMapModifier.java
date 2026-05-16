package com.zhuul.fluorescentthings.loot;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.common.loot.LootModifier;

import java.util.Map;

public class ReplaceItemsMapModifier extends LootModifier {
    public static final MapCodec<ReplaceItemsMapModifier> CODEC = RecordCodecBuilder.mapCodec(inst ->
            LootModifier.codecStart(inst).and(
                    Codec.unboundedMap(
                            BuiltInRegistries.ITEM.byNameCodec(),
                            BuiltInRegistries.ITEM.byNameCodec()
                    ).fieldOf("replacements").forGetter(e -> e.replacements)
            ).apply(inst, ReplaceItemsMapModifier::new));

    private final Map<Item, Item> replacements;

    public ReplaceItemsMapModifier(LootItemCondition[] conditionsIn, Map<Item, Item> replacements) {
        super(conditionsIn);
        this.replacements = replacements;
    }

    @Override
    protected ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> generatedLoot, LootContext lootContext) {
        for (LootItemCondition condition : this.conditions) {
            if (!condition.test(lootContext)) return generatedLoot;
        }

        // loop generated Loot table
        for (int i = 0; i < generatedLoot.size(); i++) {
            ItemStack stack = generatedLoot.get(i);
            Item replacement = replacements.get(stack.getItem());
            // item match found
            if (replacement != null) {
                generatedLoot.set(i, new ItemStack(replacement, stack.getCount()));
            }
        }

        return generatedLoot;
    }

    @Override
    public MapCodec<? extends IGlobalLootModifier> codec() {
        return CODEC;
    }
}