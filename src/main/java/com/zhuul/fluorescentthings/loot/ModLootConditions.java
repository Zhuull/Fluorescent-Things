package com.zhuul.fluorescentthings.loot;

import com.zhuul.fluorescentthings.FluorescentThings;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModLootConditions {
    public static final DeferredRegister<LootItemConditionType> LOOT_CONDITION_TYPES = DeferredRegister.create(Registries.LOOT_CONDITION_TYPE, FluorescentThings.MOD_ID);

    public static final Supplier<LootItemConditionType> FLUO_MEAT_CONFIG_ENABLED = LOOT_CONDITION_TYPES.register("fluo_meat_config_enabled", () -> new LootItemConditionType(FluoMeatConfigEnabledCondition.CODEC));

    public static void register(IEventBus eventBus) {
        LOOT_CONDITION_TYPES.register(eventBus);
    }
}