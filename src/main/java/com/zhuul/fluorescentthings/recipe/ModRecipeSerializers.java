package com.zhuul.fluorescentthings.recipe;

import com.zhuul.fluorescentthings.FluorescentThings;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModRecipeSerializers {

    public static final DeferredRegister<RecipeSerializer<?>> RECIPE_SERIALIZERS = DeferredRegister.create(Registries.RECIPE_SERIALIZER, FluorescentThings.MOD_ID);
    public static final Supplier<RecipeSerializer<CombinedToolRecipe>> COMBINED_TOOL_SERIALIZER = RECIPE_SERIALIZERS.register("combined_tool", CombinedToolRecipeSerializer::new);

    public static void register(IEventBus eventBus) {
        RECIPE_SERIALIZERS.register(eventBus);
    }
}
