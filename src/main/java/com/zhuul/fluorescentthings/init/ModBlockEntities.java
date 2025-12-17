package com.zhuul.fluorescentthings.init;

import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.blocks.food.FluorescentFarmlandBlockEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.Set;
import java.util.function.Supplier;

public class ModBlockEntities {

    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, FluorescentThings.MOD_ID);

    @SuppressWarnings("ConstantConditions")
    public static final Supplier<BlockEntityType<FluorescentFarmlandBlockEntity>> FLUORESCENT_FARMLAND_BLOCK_ENTITY = BLOCK_ENTITIES.register("fluorescent_farmland_block_entity",
                    () -> new BlockEntityType<>(FluorescentFarmlandBlockEntity::new, Set.of(ModBlocks.FLUORESCENT_FARMLAND.get()))
    );

    public static void register(IEventBus eventBus) {
        BLOCK_ENTITIES.register(eventBus);
    }
}
