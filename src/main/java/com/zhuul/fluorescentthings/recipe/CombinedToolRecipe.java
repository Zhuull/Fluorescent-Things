package com.zhuul.fluorescentthings.recipe;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Custom recipe for combining tools (Paxel, Shaxe, Pickaxe+, Pickovel).
 * This recipe copies enchantments from the input tools to the result.
 */
public class CombinedToolRecipe extends CustomRecipe {
    private final Ingredient ingredient1;
    private final Ingredient ingredient2;
    private final Optional<Ingredient> ingredient3;
    private final ItemStack result;

    public CombinedToolRecipe(CraftingBookCategory category, Ingredient ingredient1, Ingredient ingredient2, Optional<Ingredient> ingredient3, ItemStack result) {
        super(category);
        this.ingredient1 = ingredient1;
        this.ingredient2 = ingredient2;
        this.ingredient3 = ingredient3;
        this.result = result;
    }

    @Override
    public boolean matches(@NotNull CraftingInput input, @NotNull Level level) {
        List<ItemStack> ingredients = new ArrayList<>();

        for (int i = 0; i < input.size(); i++) {
            ItemStack stack = input.getItem(i);
            if (!stack.isEmpty()) {
                ingredients.add(stack);
            }
        }

        int expectedCount = hasIngredient3() ? 3 : 2;
        if (ingredients.size() != expectedCount) {
            return false;
        }

        boolean[] matched = new boolean[ingredients.size()];

        if (!matchIngredient(ingredient1, ingredients, matched)) return false;
        if (!matchIngredient(ingredient2, ingredients, matched)) return false;
        if (hasIngredient3() && !matchIngredient(ingredient3.get(), ingredients, matched)) return false;

        return true;
    }

    private boolean matchIngredient(Ingredient ingredient, List<ItemStack> stacks, boolean[] matched) {
        for (int i = 0; i < stacks.size(); i++) {
            if (!matched[i] && ingredient.test(stacks.get(i))) {
                matched[i] = true;
                return true;
            }
        }
        return false;
    }

    public boolean hasIngredient3() {
        return ingredient3.isPresent();
    }

    @Override
    @NotNull
    public ItemStack assemble(@NotNull CraftingInput input, HolderLookup.@NotNull Provider registries) {
        ItemStack resultStack = this.result.copy();

        ItemEnchantments.Mutable resultEnchantments = new ItemEnchantments.Mutable(ItemEnchantments.EMPTY);

        for (int i = 0; i < input.size(); i++) {
            ItemStack ingredient = input.getItem(i);
            if (!ingredient.isEmpty()) {
                ItemEnchantments enchants = ingredient.getOrDefault(DataComponents.ENCHANTMENTS, ItemEnchantments.EMPTY);

                enchants.entrySet().forEach(entry -> {
                    int currentLevel = resultEnchantments.getLevel(entry.getKey());
                    int newLevel = entry.getIntValue();
                    resultEnchantments.set(entry.getKey(), Math.max(currentLevel, newLevel));
                });
            }
        }

        if (!resultEnchantments.toImmutable().isEmpty()) {
            EnchantmentHelper.setEnchantments(resultStack, resultEnchantments.toImmutable());
        }

        return resultStack;
    }

    @Override
    @NotNull
    public RecipeSerializer<? extends CombinedToolRecipe> getSerializer() {
        return ModRecipeSerializers.COMBINED_TOOL_SERIALIZER.get();
    }

    public Ingredient getIngredient1() {
        return ingredient1;
    }

    public Ingredient getIngredient2() {
        return ingredient2;
    }

    public Ingredient getIngredient3() {
        return ingredient3.orElse(null);
    }

    public Optional<Ingredient> getIngredient3Optional() {
        return ingredient3;
    }

    public ItemStack getResultItem() {
        return result;
    }
}
