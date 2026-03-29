package com.zhuul.fluorescentthings.blocks.fluid;

import com.zhuul.fluorescentthings.Config;
import com.zhuul.fluorescentthings.effect.ModEffects;
import com.zhuul.fluorescentthings.init.ModFluids;
import net.minecraft.core.BlockPos;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

public class FluorescentWaterSource extends LiquidBlock {

    public FluorescentWaterSource(BlockBehaviour.Properties properties) {
        super((FlowingFluid) ModFluids.FLUORESCENT_WATER_SOURCE.get(), properties
                .noCollission()
                .replaceable()
                .pushReaction(PushReaction.DESTROY)
                .liquid()
                .strength(100.0F)
                .lightLevel(state -> 15)
                .mapColor(MapColor.TERRACOTTA_YELLOW)
                .noLootTable()
        );
    }

    /**
     * Apply fluo_effect on entity inside the Water
     */
    @Override
    protected void entityInside(BlockState state, Level level, BlockPos pos, Entity entity) {
        super.entityInside(state, level, pos, entity);
        if (!level.isClientSide() && entity instanceof LivingEntity livingEntity && Config.FLUORESCENT_WATER_APPLIES_FLUO_EFFECT.get()) {
            livingEntity.addEffect(new MobEffectInstance(ModEffects.FLUO_EFFECT, Config.FLUORESCENT_WATER_FLUO_DURATION.get(), 0, false, true));
        }
    }
}
