package com.zhuul.fluorescentthings.entity.client.quoll;

import com.google.common.collect.Maps;
import com.mojang.blaze3d.vertex.PoseStack;
import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.common.SeasonalEvents;
import com.zhuul.fluorescentthings.entity.QuollVariant;
import com.zhuul.fluorescentthings.entity.custom.QuollEntity;
import net.minecraft.Util;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.LightLayer;

import java.util.Map;

public class QuollRenderer extends MobRenderer<QuollEntity, QuollRenderState, QuollModel> {
    private static final int GLOW_LIGHT_THRESHOLD = 7;

    private static final Map<QuollVariant, String> TEXTURE_BY_VARIANT = Util.make(Maps.newEnumMap(QuollVariant.class), map -> {
        map.put(QuollVariant.BROWN, "textures/entity/quoll/quoll_brown");
        map.put(QuollVariant.BLACK, "textures/entity/quoll/quoll_black");
    });

    public QuollRenderer(EntityRendererProvider.Context context) {
        super(context, new QuollModel(context.bakeLayer(QuollModel.LAYER_LOCATION)), 0.25f);
        this.addLayer(new QuollGlowLayer(this)); // Add glow layer
    }

    @Override
    public ResourceLocation getTextureLocation(QuollRenderState quollRendererState) {
        String texture = TEXTURE_BY_VARIANT.get(quollRendererState.variant);
        return ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, texture + (quollRendererState.shouldGlow ? "_night.png" : ".png"));
    }

    @Override
    public void render(QuollRenderState renderState, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight) {
        if (renderState.isBaby) {
            poseStack.scale(QuollEntity.BABY_SCALE, QuollEntity.BABY_SCALE, QuollEntity.BABY_SCALE);
        } else {
            poseStack.scale(1f, 1f, 1f);
        }

        super.render(renderState, poseStack, bufferSource, packedLight);
    }

    @Override
    public QuollRenderState createRenderState() {
        return new QuollRenderState();
    }

    @Override
    public void extractRenderState(QuollEntity entity, QuollRenderState reusedState, float partialTick) {
        super.extractRenderState(entity, reusedState, partialTick);
        reusedState.idleAnimationState.copyFrom(entity.idleAnimationState);
        reusedState.variant = entity.getVariant();

        // Quoll  glow when he is lighted in the night
        // get light from block source at this pos (not sky light)
        reusedState.shouldGlow = entity.level().getBrightness(LightLayer.BLOCK, entity.blockPosition()) >= GLOW_LIGHT_THRESHOLD && entity.level().isNight();
        reusedState.hasChristmasHat = SeasonalEvents.isChristmas();
    }
}
