package com.zhuul.fluorescentthings.blocks.functional.common;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.blocks.functional.AbstractEnergyBlockEntity;
import com.zhuul.fluorescentthings.items.functional.upgrades.UpgradeType;
import net.minecraft.Util;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.joml.Matrix4f;

import java.util.EnumMap;
import java.util.Locale;
import java.util.Map;

/**
 * Draws one LED on the front face of a machine for each type of upgrade installed.
 * Works for any machine: the texture of an upgrade type is textures/common/machine_led_<type>.png.
 */
public class MachineLedRenderer<T extends AbstractEnergyBlockEntity> implements BlockEntityRenderer<T> {

    private static final Map<UpgradeType, ResourceLocation> LED_TEXTURES = Util.make(new EnumMap<>(UpgradeType.class), map -> {
        for (UpgradeType type : UpgradeType.values()) {
            map.put(type, ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID,
                    "textures/common/machine_led_" + type.name().toLowerCase(Locale.ROOT) + ".png"));
        }
    });

    // Small outward offset so the LED quad sits just in front of the block face (avoids z-fighting).
    private static final float Z_OFFSET = 0.001f;

    public MachineLedRenderer(BlockEntityRendererProvider.Context ctx) {
    }

    @Override
    public void render(T be, float partialTick, PoseStack pose, MultiBufferSource buffers, int packedLight, int packedOverlay) {
        BlockState state = be.getBlockState();
        if (!state.hasProperty(HorizontalDirectionalBlock.FACING)) return;

        boolean poseApplied = false;
        for (UpgradeType type : UpgradeType.values()) {
            if (be.upgradeCount(type) == 0) continue; // not installed, or not accepted by this machine

            // Center on the block and rotate so local -Z is the front face, only once and only if a LED is drawn
            if (!poseApplied) {
                pose.pushPose();
                pose.translate(0.5f, 0.5f, 0.5f);
                pose.mulPose(Axis.YP.rotationDegrees(facingRotation(state.getValue(HorizontalDirectionalBlock.FACING))));
                poseApplied = true;
            }
            // LEDs glow regardless of ambient lighting.
            drawLedQuad(pose, buffers, LED_TEXTURES.get(type), LightTexture.FULL_BRIGHT, packedOverlay);
        }

        if (poseApplied) {
            pose.popPose();
        }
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