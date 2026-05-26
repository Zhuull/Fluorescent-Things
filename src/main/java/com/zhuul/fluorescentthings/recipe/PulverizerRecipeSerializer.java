package com.zhuul.fluorescentthings.recipe;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.neoforged.neoforge.common.crafting.SizedIngredient;
import net.neoforged.neoforge.common.util.NeoForgeExtraCodecs;

import java.util.Optional;

public class PulverizerRecipeSerializer implements RecipeSerializer<PulverizerRecipe> {

    public static final MapCodec<PulverizerRecipe> CODEC = RecordCodecBuilder.mapCodec(inst -> inst.group(
            Ingredient.CODEC.fieldOf("ingredient").forGetter(r -> r.inputItem().ingredient()),
            NeoForgeExtraCodecs.optionalFieldAlwaysWrite(Codec.INT, "count", 1).forGetter(r -> r.inputItem().count()),
            Codec.INT.optionalFieldOf("processingTime").forGetter(PulverizerRecipe::processingTime),
            ItemStack.CODEC.fieldOf("result").forGetter(PulverizerRecipe::output)
    ).apply(inst, (ingredient, count, processingTime, output) -> new PulverizerRecipe(new SizedIngredient(ingredient, count), output, processingTime)));

    public static final StreamCodec<RegistryFriendlyByteBuf, PulverizerRecipe> STREAM_CODEC = StreamCodec.composite(
            SizedIngredient.STREAM_CODEC, PulverizerRecipe::inputItem,
            ItemStack.STREAM_CODEC, PulverizerRecipe::output,
            ByteBufCodecs.optional(ByteBufCodecs.INT), PulverizerRecipe::processingTime, //Todo:  fix codec
            PulverizerRecipe::new
    );

    @Override
    public MapCodec<PulverizerRecipe> codec() {
        return CODEC;
    }

    @Override
    public StreamCodec<RegistryFriendlyByteBuf, PulverizerRecipe> streamCodec() {
        return STREAM_CODEC;
    }
}
