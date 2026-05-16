package com.zhuul.fluorescentthings.loot;

import com.mojang.serialization.MapCodec;
import com.zhuul.fluorescentthings.Config;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;

public class FluoMeatConfigEnabledCondition implements LootItemCondition {
    public static final MapCodec<FluoMeatConfigEnabledCondition> CODEC = MapCodec.unit(FluoMeatConfigEnabledCondition::new);

    @Override
    public LootItemConditionType getType() {
        return ModLootConditions.FLUO_MEAT_CONFIG_ENABLED.get();
    }

    @Override
    public boolean test(LootContext lootContext) {
        return Config.ENTITY_WITH_FLUO_EFFECT_DROP_FLUO_MEAT.get();
    }
}
