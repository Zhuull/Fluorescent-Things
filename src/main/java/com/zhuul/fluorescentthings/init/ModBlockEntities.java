package com.zhuul.fluorescentthings.init;

import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.blocks.food.FluorescentFarmlandBlockEntity;
import com.zhuul.fluorescentthings.blocks.functional.lens.AdvancedLensBlockEntity;
import com.zhuul.fluorescentthings.blocks.functional.lens.AutoAdvancedLensBlockEntity;
import com.zhuul.fluorescentthings.blocks.functional.lens.LensBlockEntity;
import com.zhuul.fluorescentthings.blocks.functional.pedestal.PedestalBlockEntity;
import com.zhuul.fluorescentthings.blocks.functional.pulverizer.PulverizerBlockEntity;
import com.zhuul.fluorescentthings.blocks.functional.smelter.FluoriteSmelterBlockEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.Set;
import java.util.function.Supplier;

public class ModBlockEntities {

    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, FluorescentThings.MOD_ID);


    public static final Supplier<BlockEntityType<FluorescentFarmlandBlockEntity>> FLUORESCENT_FARMLAND_BLOCK_ENTITY = BLOCK_ENTITIES.register("fluorescent_farmland_block_entity",
            () -> new BlockEntityType<>(FluorescentFarmlandBlockEntity::new, Set.of(ModBlocks.FLUORESCENT_FARMLAND.get()))
    );

    public static final Supplier<BlockEntityType<LensBlockEntity>> LENS_BLOCK_ENTITY = BLOCK_ENTITIES.register("lens_block_entity",
            () -> new BlockEntityType<>(LensBlockEntity::new, ModBlocks.PHOTONFARM_LENS.get())
    );

    public static final Supplier<BlockEntityType<AdvancedLensBlockEntity>> ADVANCED_LENS_BLOCK_ENTITY = BLOCK_ENTITIES.register("advanced_lens_block_entity",
            () -> new BlockEntityType<>(AdvancedLensBlockEntity::new, ModBlocks.ADVANCED_PHOTONFARM_LENS.get())
    );

    public static final Supplier<BlockEntityType<AutoAdvancedLensBlockEntity>> AUTO_ADVANCED_LENS_BLOCK_ENTITY = BLOCK_ENTITIES.register("auto_advanced_lens_block_entity",
            () -> new BlockEntityType<>(AutoAdvancedLensBlockEntity::new, ModBlocks.AUTO_ADVANCED_PHOTONFARM_LENS.get())
    );

    public static final Supplier<BlockEntityType<PedestalBlockEntity>> PEDESTAL_BLOCK_ENTITY = BLOCK_ENTITIES.register("pedestal_block_entity",
            () -> new BlockEntityType<>(PedestalBlockEntity::new, ModBlocks.PEDESTAL.get())
    );
    public static final Supplier<BlockEntityType<PulverizerBlockEntity>> PULVERIZER_BLOCK_ENTITY = BLOCK_ENTITIES.register("pulverizer_block_entity",
            () -> new BlockEntityType<>(PulverizerBlockEntity::new, ModBlocks.PULVERIZER.get())
    );
    public static final Supplier<BlockEntityType<FluoriteSmelterBlockEntity>> FLUORITE_SMELTER_BLOCK_ENTITY = BLOCK_ENTITIES.register("fluorite_smelter_block_entity",
            () -> new BlockEntityType<>(FluoriteSmelterBlockEntity::new, ModBlocks.FLUORITE_SMELTER.get())
    );

    public static void register(IEventBus eventBus) {
        BLOCK_ENTITIES.register(eventBus);
    }
}
