package com.zhuul.fluorescentthings.entity.client.knife;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.entity.custom.KnifeProjectileEntity;
import com.zhuul.fluorescentthings.utils.MineralColor;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import org.joml.Quaternionf;

public class KnifeProjectileRenderer extends EntityRenderer<KnifeProjectileEntity, KnifeRenderState> {
    private final KnifeProjectileModel model;
    public final MineralColor color;

    public KnifeProjectileRenderer(MineralColor color, EntityRendererProvider.Context context) {
        super(context);
        this.model = new KnifeProjectileModel(context.bakeLayer(getKnifeModel(color)));
        this.color = color;
    }

    private ModelLayerLocation getKnifeModel(MineralColor color) {
        return switch (color) {
            case AUTUNITE -> KnifeProjectileModel.AUTUNITE_LAYER_LOCATION;
            case WERNERITE -> KnifeProjectileModel.WERNERITE_LAYER_LOCATION;
            case SCHEELITE -> KnifeProjectileModel.SCHEELITE_LAYER_LOCATION;
            case AGRELLITE -> KnifeProjectileModel.AGRELLITE_LAYER_LOCATION;
            case FLUONETHERITE -> throw new IllegalArgumentException("No model for FLUONETHERITE KNIFE");
        };
    }

    @Override
    public KnifeRenderState createRenderState() {
        return new KnifeRenderState();
    }

    @Override
    public void extractRenderState(KnifeProjectileEntity p_entity, KnifeRenderState reusedState, float partialTick) {
        super.extractRenderState(p_entity, reusedState, partialTick);

        // Copy entity rotation to the state
        reusedState.xRot = p_entity.getXRot(partialTick);
        reusedState.yRot = p_entity.getYRot(partialTick);

//        //copy animationstates
//        reusedState.spinAnimationState.copyFrom(p_entity.spinAnimationState);
//        reusedState.impactAnimationState.copyFrom(p_entity.impactAnimationState);
    }

    @Override
    public void render(KnifeRenderState state, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        poseStack.pushPose();

        // apply rotation from the state
        poseStack.mulPose(new Quaternionf().rotationY((float) Math.toRadians(state.yRot)));
        poseStack.mulPose(new Quaternionf().rotationX((float) Math.toRadians(-(state.xRot + 90.0f))));
        poseStack.translate(0.0f, -0.52f, 0.0f);

        VertexConsumer vertexconsumer = ItemRenderer.getFoilBuffer(buffer, this.model.renderType(this.getTextureLocation()), false, false);
        this.model.renderToBuffer(poseStack, vertexconsumer, packedLight, OverlayTexture.NO_OVERLAY);
        poseStack.popPose();
        super.render(state, poseStack, buffer, packedLight);
    }

    public ResourceLocation getTextureLocation() {
        return ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, getTexture());
    }

    private String getTexture() {
        return switch (this.color) {
            case AUTUNITE -> "textures/entity/knife/autunite_knife.png";
            case WERNERITE -> "textures/entity/knife/wernerite_knife.png";
            case SCHEELITE -> "textures/entity/knife/scheelite_knife.png";
            case AGRELLITE -> "textures/entity/knife/agrellite_knife.png";
            case FLUONETHERITE -> throw new IllegalArgumentException("No texture for FLUONETHERITE KNIFE");
        };
    }
}