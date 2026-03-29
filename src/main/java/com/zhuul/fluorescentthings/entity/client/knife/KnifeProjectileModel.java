package com.zhuul.fluorescentthings.entity.client.knife;

import com.zhuul.fluorescentthings.FluorescentThings;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;

public class KnifeProjectileModel extends EntityModel<KnifeRenderState> {
    public static final ModelLayerLocation AUTUNITE_LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "autunite_knife"), "main");
    public static final ModelLayerLocation WERNERITE_LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "wernerite_knife"), "main");
    public static final ModelLayerLocation SCHEELITE_LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "scheelite_knife"), "main");
    public static final ModelLayerLocation AGRELLITE_LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "agrellite_knife"), "main");
    private final ModelPart knife;
    private final ModelPart handle;
    private final ModelPart blade;
    private final ModelPart blad_top;
    private final ModelPart blade_bottom;


    public KnifeProjectileModel(ModelPart root) {
        super(root);
        root.xScale = 0.5f;
        root.yScale = 0.5f;
        root.zScale = 0.5f;
//        root.setPos(0f,-1.8f,-5.5f);
//        root.xRot = -30f;
        this.knife = root.getChild("knife");
        this.handle = this.knife.getChild("handle");
        this.blade = this.knife.getChild("blade");
        this.blad_top = this.blade.getChild("blad_top");
        this.blade_bottom = this.blade.getChild("blade_bottom");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition knife = partdefinition.addOrReplaceChild("knife", CubeListBuilder.create().texOffs(0, 10).addBox(-1.0F, -0.9167F, -0.75F, 1.5F, 3.5F, 1.5F, new CubeDeformation(0.0F)), PartPose.offset(0.25F, 19.4167F, 0.0F));

        PartDefinition handle = knife.addOrReplaceChild("handle", CubeListBuilder.create().texOffs(11, 14).addBox(-1.25F, -0.5F, -1.0F, 1.0F, 0.5F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(16, 8).mirror().addBox(-1.75F, -0.5F, -1.0F, 0.5F, 2.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(6, 12).mirror().addBox(-0.25F, -0.5F, -1.0F, 0.5F, 2.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(16, 13).mirror().addBox(-1.25F, 1.0F, -1.0F, 1.0F, 0.5F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(0.5F, 3.0833F, 0.0F));

        PartDefinition blade = knife.addOrReplaceChild("blade", CubeListBuilder.create(), PartPose.offset(-0.25F, -3.9167F, 0.0F));

        PartDefinition blad_top = blade.addOrReplaceChild("blad_top", CubeListBuilder.create().texOffs(0, 0).addBox(-0.75F, -11.5F, -0.74F, 1.45F, 3.05F, 1.47F, new CubeDeformation(0.0F))
                .texOffs(6, 0).addBox(-0.4F, -14.5F, -0.74F, 0.75F, 3.0F, 1.47F, new CubeDeformation(0.0F)), PartPose.offset(0.025F, 8.5F, 0.0F));

        PartDefinition blade_r1 = blad_top.addOrReplaceChild("blade_r1", CubeListBuilder.create().texOffs(16, 0).mirror().addBox(-0.375F, -3.0F, -0.75F, 0.75F, 6.0F, 1.5F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.5021F, -11.4817F, 0.0F, 0.0F, 0.0F, -0.1745F));

        PartDefinition blade_r2 = blad_top.addOrReplaceChild("blade_r2", CubeListBuilder.create().texOffs(11, 0).addBox(0.0F, -6.5F, -0.75F, 0.75F, 6.0F, 1.51F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.525F, -8.1F, 0.0F, 0.0F, 0.0F, 0.1745F));

        PartDefinition blade_bottom = blade.addOrReplaceChild("blade_bottom", CubeListBuilder.create().texOffs(0, 5).addBox(-0.7514F, -3.0122F, -0.74F, 1.45F, 3.0F, 1.47F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0236F, 0.0122F, 0.0F, 0.0F, 0.0F, -3.1416F));

        PartDefinition blade_r3 = blade_bottom.addOrReplaceChild("blade_r3", CubeListBuilder.create().texOffs(11, 8).addBox(-0.3995F, -1.6323F, -0.75F, 0.75F, 3.275F, 1.51F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.7127F, -1.4107F, 0.0F, 0.0F, 0.0F, 0.2094F));

        PartDefinition blade_r4 = blade_bottom.addOrReplaceChild("blade_r4", CubeListBuilder.create().texOffs(6, 6).addBox(-0.375F, -1.6375F, -0.75F, 0.75F, 3.275F, 1.51F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6873F, -1.4107F, 0.0F, 0.0F, 0.0F, -0.2094F));

        return LayerDefinition.create(meshdefinition, 32, 32);
    }

    @Override
    public void setupAnim(KnifeRenderState state) {
        this.animate(state.spinAnimationState, KnifeAnimations.SPINNING, state.ageInTicks, 1f);
        this.animate(state.impactAnimationState, KnifeAnimations.IMPACT, state.ageInTicks, 1f);
    }
}