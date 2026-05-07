package com.zhuul.fluorescentthings.recipe;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import org.jetbrains.annotations.NotNull;

public class CombinedToolRecipeSerializer implements RecipeSerializer<CombinedToolRecipe> {

    public static final MapCodec<CombinedToolRecipe> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            CraftingBookCategory.CODEC.fieldOf("category").orElse(CraftingBookCategory.EQUIPMENT).forGetter(r -> CraftingBookCategory.EQUIPMENT),
            Ingredient.CODEC.fieldOf("ingredient1").forGetter(CombinedToolRecipe::getIngredient1),
            Ingredient.CODEC.fieldOf("ingredient2").forGetter(CombinedToolRecipe::getIngredient2),
            Ingredient.CODEC.optionalFieldOf("ingredient3").forGetter(r -> r.getIngredient3Optional()),
            ItemStack.CODEC.fieldOf("result").forGetter(CombinedToolRecipe::getResultItem)
    ).apply(instance, CombinedToolRecipe::new));

    @Override
    public @NotNull MapCodec<CombinedToolRecipe> codec() {
        return CODEC;
    }

    @Override
    public @NotNull StreamCodec<RegistryFriendlyByteBuf, CombinedToolRecipe> streamCodec() {
        return new StreamCodec<>() {
            @Override
            public void encode(RegistryFriendlyByteBuf buf, CombinedToolRecipe recipe) {
                ByteBufCodecs.fromCodec(CraftingBookCategory.CODEC).encode(buf, CraftingBookCategory.EQUIPMENT);
                Ingredient.CONTENTS_STREAM_CODEC.encode(buf, recipe.getIngredient1());
                Ingredient.CONTENTS_STREAM_CODEC.encode(buf, recipe.getIngredient2());
                buf.writeBoolean(recipe.hasIngredient3());
                if (recipe.hasIngredient3()) {
                    Ingredient.CONTENTS_STREAM_CODEC.encode(buf, recipe.getIngredient3());
                }
                ItemStack.STREAM_CODEC.encode(buf, recipe.getResultItem());
            }

            @Override
            public @NotNull CombinedToolRecipe decode(RegistryFriendlyByteBuf buf) {
                CraftingBookCategory category = ByteBufCodecs.fromCodec(CraftingBookCategory.CODEC).decode(buf);
                Ingredient ingredient1 = Ingredient.CONTENTS_STREAM_CODEC.decode(buf);
                Ingredient ingredient2 = Ingredient.CONTENTS_STREAM_CODEC.decode(buf);
                boolean hasIngredient3 = buf.readBoolean();
                java.util.Optional<Ingredient> ingredient3 = hasIngredient3
                        ? java.util.Optional.of(Ingredient.CONTENTS_STREAM_CODEC.decode(buf))
                        : java.util.Optional.empty();
                ItemStack result = ItemStack.STREAM_CODEC.decode(buf);
                return new CombinedToolRecipe(category, ingredient1, ingredient2, ingredient3, result);
            }
        };
    }
}
