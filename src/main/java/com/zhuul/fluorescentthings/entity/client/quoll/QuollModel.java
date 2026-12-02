package com.zhuul.fluorescentthings.entity.client.quoll;

import com.zhuul.fluorescentthings.FluorescentThings;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public class QuollModel extends EntityModel<QuollRenderState> {
    // This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "quoll"), "main");
    private final ModelPart body;
    private final ModelPart body2;
    private final ModelPart head;
    private final ModelPart hat;
    private final ModelPart moustacheL;
    private final ModelPart moustacheR;
    private final ModelPart tail;
    private final ModelPart subTail;
    private final ModelPart frontLegL;
    private final ModelPart backLegL;
    private final ModelPart backLegR2;
    private final ModelPart frontLegL2;

    public QuollModel(ModelPart root) {
        super(root);
        this.body = root.getChild("body");
        this.body2 = this.body.getChild("body2");
        this.head = this.body.getChild("head");
        this.moustacheL = this.head.getChild("moustacheL");
        this.moustacheR = this.head.getChild("moustacheR");
        this.hat = this.head.getChild("hat");
        this.tail = this.body.getChild("tail");
        this.subTail = this.tail.getChild("subTail");
        this.frontLegL = root.getChild("frontLegL");
        this.backLegL = root.getChild("backLegL");
        this.backLegR2 = root.getChild("backLegR2");
        this.frontLegL2 = root.getChild("frontLegL2");
    }

    public static LayerDefinition createbodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, 21.5F, 1.0F));

        PartDefinition body2 = body.addOrReplaceChild("body2", CubeListBuilder.create().texOffs(16, 0).addBox(-2.25F, -4.0F, -1.5F, 4.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-2.75F, -4.75F, 1.5F, 5.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.25F, 1.75F, -4.75F));

        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create().texOffs(22, 6).addBox(-1.0F, -1.0623F, -1.9587F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(24, 10).addBox(-0.5F, -0.0623F, -2.9087F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(1, 2).addBox(0.75F, -0.75F, -1.5F, 0.5F, 0.5F, 0.5F, new CubeDeformation(0.0F))
                .texOffs(1, 1).mirror().addBox(-1.25F, -0.75F, -1.5F, 0.5F, 0.5F, 0.5F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(3, 1).addBox(-0.25F, -0.05F, -3.25F, 0.5F, 0.5F, 0.5F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -0.75F, -6.25F));

        PartDefinition EarR_r1 = head.addOrReplaceChild("EarR_r1", CubeListBuilder.create().texOffs(28, 10).mirror().addBox(0.5F, -0.5F, -0.25F, 0.0F, 0.75F, 0.75F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.25F, -0.8123F, -0.9587F, 1.4133F, -1.4152F, -0.638F));

        PartDefinition earL_r1 = head.addOrReplaceChild("earL_r1", CubeListBuilder.create().texOffs(28, 10).addBox(-0.5F, -0.5F, -0.25F, 0.0F, 0.75F, 0.75F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.25F, -0.8123F, -0.9587F, 1.4133F, 1.4152F, 0.638F));

        PartDefinition moustacheL = head.addOrReplaceChild("moustacheL", CubeListBuilder.create().texOffs(3, 2).addBox(-0.5F, -1.05F, 1.0F, 0.5F, 0.5F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(3, 2).addBox(-1.0F, -1.55F, 1.0F, 0.5F, 0.5F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(3, 2).addBox(-0.5F, -2.05F, 1.0F, 0.5F, 0.5F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(1.5F, 1.75F, -3.75F));

        PartDefinition moustacheR = head.addOrReplaceChild("moustacheR", CubeListBuilder.create().texOffs(3, 2).mirror().addBox(0.0F, -1.05F, 1.0F, 0.5F, 0.5F, 0.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(3, 2).mirror().addBox(0.5F, -1.55F, 1.0F, 0.5F, 0.5F, 0.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(3, 2).mirror().addBox(0.0F, -2.05F, 1.0F, 0.5F, 0.5F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(-1.5F, 1.75F, -3.75F));

        PartDefinition hat = head.addOrReplaceChild("hat", CubeListBuilder.create().texOffs(0, 17).addBox(-1.5F, -2.75F, -8.75F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.75F, 6.25F));

        PartDefinition cube_r1 = hat.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(3, 19).addBox(-1.0F, -1.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -4.3F, -5.1F, -1.3614F, 0.0F, 0.0F));

        PartDefinition cube_r2 = hat.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(2, 22).addBox(-1.0F, -1.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -4.2F, -6.0F, -0.8814F, 0.0F, 0.0F));

        PartDefinition cube_r3 = hat.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(0, 21).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.2F, -6.5F, -0.8814F, 0.0F, 0.0F));

        PartDefinition cube_r4 = hat.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(0, 21).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.8F, -7.0F, -0.6196F, 0.0F, 0.0F));

        PartDefinition cube_r5 = hat.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(0, 21).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.3F, -7.4F, -0.4276F, 0.0F, 0.0F));

        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(4, 12).addBox(-0.5F, -0.1F, 1.25F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -1.0F, 1.5F));

        PartDefinition subTail = tail.addOrReplaceChild("subTail", CubeListBuilder.create().texOffs(15, 16).addBox(-1.0F, -1.1F, -4.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.5F, 1.0F, 9.25F));

        PartDefinition frontLegL = partdefinition.addOrReplaceChild("frontLegL", CubeListBuilder.create().texOffs(1, 10).addBox(-0.5F, -0.0092F, -0.25F, 1.0F, 1.3457F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(2.5F, 21.6636F, -3.0F));

        PartDefinition BLegL_r1 = frontLegL.addOrReplaceChild("BLegL_r1", CubeListBuilder.create().texOffs(0, 13).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 2.3364F, -0.25F, 0.0F, 1.5708F, 1.5708F));

        PartDefinition backLegL = partdefinition.addOrReplaceChild("backLegL", CubeListBuilder.create().texOffs(13, 11).addBox(-1.0F, -0.1851F, -0.5F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(1.75F, 21.1851F, 2.5F));

        PartDefinition BLegL_r2 = backLegL.addOrReplaceChild("BLegL_r2", CubeListBuilder.create().texOffs(21, 13).addBox(-1.0F, -1.0F, -1.0F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 2.8149F, 0.5F, 0.0F, 1.5708F, 1.5708F));

        PartDefinition backLegR2 = partdefinition.addOrReplaceChild("backLegR2", CubeListBuilder.create().texOffs(13, 11).mirror().addBox(-1.0F, -0.1851F, -0.5F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(-1.75F, 21.1851F, 2.5F));

        PartDefinition BLegL_r3 = backLegR2.addOrReplaceChild("BLegL_r3", CubeListBuilder.create().texOffs(21, 13).mirror().addBox(-3.0F, -1.0F, -1.0F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.5F, 2.8149F, 0.5F, 0.0F, -1.5708F, -1.5708F));

        PartDefinition BLegL_r4 = backLegR2.addOrReplaceChild("BLegL_r4", CubeListBuilder.create().texOffs(21, 13).addBox(-1.0F, -1.0F, -1.0F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 2.8149F, 0.5F, 0.0F, 1.5708F, 1.5708F));

        PartDefinition frontLegL2 = partdefinition.addOrReplaceChild("frontLegL2", CubeListBuilder.create().texOffs(1, 10).addBox(-0.5F, -0.0092F, -0.25F, 1.0F, 1.3457F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.5F, 21.6636F, -3.0F));

        PartDefinition BLegL_r5 = frontLegL2.addOrReplaceChild("BLegL_r5", CubeListBuilder.create().texOffs(0, 13).mirror().addBox(-1.0F, -1.0F, -1.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.5F, 2.3364F, -0.25F, 0.0F, -1.5708F, -1.5708F));

        return LayerDefinition.create(meshdefinition, 32, 32);
    }

    @Override
    public void setupAnim(QuollRenderState state) {
        this.root().getAllParts().forEach(ModelPart::resetPose);
        this.hat.visible = state.hasChristmasHat;
        this.applyheadRotation(state.yRot, state.xRot);

        this.animateWalk(QuollAnimations.QUOLL_WALK, state.walkAnimationPos, state.walkAnimationSpeed, 10f, 10f);
        this.animate(state.idleAnimationState, QuollAnimations.QUOLL_IDLE, state.ageInTicks, 1f);
    }

    public void applyheadRotation(float headYaw, float headPitch) {
        headYaw = Mth.clamp(headYaw, -30f,30f);
        headPitch = Mth.clamp(headPitch, -25f,45f);

        this.head.yRot = headYaw * ((float)Math.PI / 180f);
        this.head.xRot = headPitch * ((float)Math.PI / 180f);
    }
}
