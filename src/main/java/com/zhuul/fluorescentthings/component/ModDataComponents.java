package com.zhuul.fluorescentthings.component;

import com.mojang.serialization.Codec;
import com.zhuul.fluorescentthings.FluorescentThings;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.UnaryOperator;

public class ModDataComponents {

    public static final DeferredRegister<DataComponentType<?>> DATA_COMPONENT_TYPES = DeferredRegister.createDataComponents(Registries.DATA_COMPONENT_TYPE, FluorescentThings.MOD_ID);

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<BlockPos>> COORDINATES = register(
            "coordinates",
            builder -> builder.persistent(BlockPos.CODEC)
    );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<BlockState>> BLOCK_INTERACT = register(
            "block_interact",
            builder -> builder.persistent(BlockState.CODEC)
    );

//    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> LAST_KNIFE_USE = register(
//            "last_knife_use",
//            builder -> builder.persistent(Codec.INT)
//    );

    private static <T> DeferredHolder<DataComponentType<?>, DataComponentType<T>> register(String name, UnaryOperator<DataComponentType.Builder<T>> builderOperator) {
        return DATA_COMPONENT_TYPES.register(name, () -> builderOperator.apply(DataComponentType.builder()).build());
    }

    public static void register(IEventBus bus) {
        DATA_COMPONENT_TYPES.register(bus);
    }
}

