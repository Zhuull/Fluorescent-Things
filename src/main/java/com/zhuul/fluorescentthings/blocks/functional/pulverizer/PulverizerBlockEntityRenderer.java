package com.zhuul.fluorescentthings.blocks.functional.pulverizer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.zhuul.fluorescentthings.FluorescentThings;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import org.joml.Matrix4f;

public class PulverizerBlockEntityRenderer implements BlockEntityRenderer<PulverizerBlockEntity> {

    private static final ResourceLocation LED_SPEED = ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "textures/block/pulverizer_led_speed.png");
    private static final ResourceLocation LED_EFFICIENCY = ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "textures/block/pulverizer_led_efficiency.png");
    private static final ResourceLocation LED_CAPACITY = ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "textures/block/pulverizer_led_capacity.png");
    private static final ResourceLocation LED_REDSTONE = ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "textures/block/pulverizer_led_redstone.png");

    // Small outward offset so the LED quad sits just in front of the block face (avoids z-fighting).
    private static final float Z_OFFSET = 0.001f;

    public PulverizerBlockEntityRenderer(BlockEntityRendererProvider.Context ctx) {
    }

    @Override
    public void render(PulverizerBlockEntity be, float partialTick, PoseStack pose,
                       MultiBufferSource buffers, int packedLight, int packedOverlay) {

        Direction facing = be.getBlockState().getValue(PulverizerBlock.FACING);

        boolean speedOn = !be.inventory.getStackInSlot(PulverizerBlockEntity.SPEED_UPGRADE_SLOT).isEmpty();
        boolean efficiencyOn = !be.inventory.getStackInSlot(PulverizerBlockEntity.EFFICIENCY_UPGRADE_SLOT).isEmpty();
        boolean capacityOn = !be.inventory.getStackInSlot(PulverizerBlockEntity.CAPACITY_UPGRADE_SLOT).isEmpty();
        boolean redstoneOn = !be.inventory.getStackInSlot(PulverizerBlockEntity.REDSTONE_UPGRADE_SLOT).isEmpty();

        if (!(speedOn || efficiencyOn || capacityOn || redstoneOn)) return;

        pose.pushPose();
        // Center on the block, then rotate so local -Z aligns with the front face.
        pose.translate(0.5f, 0.5f, 0.5f);
        pose.mulPose(Axis.YP.rotationDegrees(facingRotation(facing)));

        // LEDs glow regardless of ambient lighting.
        int ledLight = LightTexture.FULL_BRIGHT;

        if (speedOn) drawLedQuad(pose, buffers, LED_SPEED, ledLight, packedOverlay);
        if (efficiencyOn) drawLedQuad(pose, buffers, LED_EFFICIENCY, ledLight, packedOverlay);
        if (capacityOn) drawLedQuad(pose, buffers, LED_CAPACITY, ledLight, packedOverlay);
        if (redstoneOn) drawLedQuad(pose, buffers, LED_REDSTONE, ledLight, packedOverlay);

        pose.popPose();
    }

    private static float facingRotation(Direction facing) {
        return switch (facing) {
            case EAST -> -90f;
            case SOUTH -> 180f;
            case WEST -> 90f;
            default -> 0f; // NORTH (and any non-horizontal, which shouldn't happen)
        };
    }

    /**
     * Draws a 1×1 quad just in front of the local -Z face (the front of the rotated block),
     * textured with the given LED sprite. Transparent pixels of the texture are discarded so
     * only the LED pixel(s) drawn on it show up.
     */
    private void drawLedQuad(PoseStack pose, MultiBufferSource buffers, ResourceLocation texture,
                             int packedLight, int packedOverlay) {
        VertexConsumer consumer = buffers.getBuffer(RenderType.entityCutoutNoCull(texture));
        PoseStack.Pose p = pose.last();
        Matrix4f m = p.pose();
        float z = -0.5f - Z_OFFSET;

        // CCW winding when viewed from local -Z (= viewer outside the front face).
        // UVs map the texture right-side-up onto the face.
        addVertex(consumer, m, p, +0.5f, -0.5f, z, 0f, 1f, packedLight, packedOverlay);
        addVertex(consumer, m, p, -0.5f, -0.5f, z, 1f, 1f, packedLight, packedOverlay);
        addVertex(consumer, m, p, -0.5f, +0.5f, z, 1f, 0f, packedLight, packedOverlay);
        addVertex(consumer, m, p, +0.5f, +0.5f, z, 0f, 0f, packedLight, packedOverlay);
    }

    private static void addVertex(VertexConsumer c, Matrix4f m, PoseStack.Pose p,
                                  float x, float y, float z, float u, float v,
                                  int light, int overlay) {
        c.addVertex(m, x, y, z)
                .setColor(0xFFFFFFFF)
                .setUv(u, v)
                .setOverlay(overlay)
                .setLight(light)
                .setNormal(p, 0f, 0f, -1f);
    }
}
