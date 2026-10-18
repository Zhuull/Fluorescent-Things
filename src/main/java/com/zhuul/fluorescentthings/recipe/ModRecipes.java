package com.zhuul.fluorescentthings.recipe;

import com.zhuul.fluorescentthings.FluorescentThings;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModRecipes {

    public static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS = DeferredRegister.create(Registries.RECIPE_SERIALIZER, FluorescentThings.MOD_ID);
    public static final DeferredRegister<RecipeType<?>> TYPES = DeferredRegister.create(Registries.RECIPE_TYPE, FluorescentThings.MOD_ID);

    public static final Supplier<RecipeSerializer<CombinedToolRecipe>> COMBINED_TOOL_SERIALIZER = SERIALIZERS.register("combined_tool", CombinedToolRecipeSerializer::new);

    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<PulverizerRecipe>> PULVERIZER_SERIALIZER = SERIALIZERS.register("pulverizer", PulverizerRecipeSerializer::new);
    public static final DeferredHolder<RecipeType<?>, RecipeType<PulverizerRecipe>> PULVERIZER_TYPE = TYPES.register("pulverizer", () -> new RecipeType<>() {
        @Override
        public String toString() {
            return "pulverizer";
        }
    });

    public static void register(IEventBus eventBus) {
        SERIALIZERS.register(eventBus);
        TYPES.register(eventBus);
    }
}
