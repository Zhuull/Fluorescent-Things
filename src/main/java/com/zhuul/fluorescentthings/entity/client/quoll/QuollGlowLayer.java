package com.zhuul.fluorescentthings.entity.client.quoll;

import com.google.common.collect.Maps;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.entity.QuollVariant;
import net.minecraft.Util;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;

import java.util.Map;

public class QuollGlowLayer extends RenderLayer<QuollRenderState, QuollModel> {
    
    private static final Map<QuollVariant, ResourceLocation> GLOW_TEXTURES = Util.make(Maps.newEnumMap(QuollVariant.class), map -> {
        map.put(QuollVariant.BROWN, ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "textures/entity/quoll/quoll_brown_night_glow.png"));
        map.put(QuollVariant.BLACK, ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "textures/entity/quoll/quoll_black_night_glow.png"));
    });

    public QuollGlowLayer(RenderLayerParent<QuollRenderState, QuollModel> renderer) {
        super(renderer);
    }

    @Override
    public void render(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, QuollRenderState renderState, float yRot, float xRot) {
        if (!renderState.shouldGlow) {
            return;
        }

        ResourceLocation glowTexture = GLOW_TEXTURES.get(renderState.variant);
        if (glowTexture == null) {
            return;
        }

        VertexConsumer vertexConsumer = bufferSource.getBuffer(RenderType.entityTranslucentEmissive(glowTexture));
        
        // Render with maximum brightness (15 << 4 | 15 << 20 = fullbright) to ignore ambiant light
        this.getParentModel().renderToBuffer(poseStack, vertexConsumer, 0xF000F0, OverlayTexture.NO_OVERLAY);
    }
}
