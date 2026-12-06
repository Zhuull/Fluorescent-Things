package com.zhuul.fluorescentthings.compat.jei;

import com.mojang.blaze3d.platform.Lighting;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;

/**
 * Draws a block in 3D (isometric view, like a block item in the inventory) inside a GUI.
 */
public final class IsometricBlockRenderer {
    private static final float FLUID_HEIGHT = 14f / 16f; // a fluid source is a bit lower than a full block

    private IsometricBlockRenderer() {
    }

    /**
     * @param x     center of the block on screen
     * @param y     center of the block on screen
     * @param scale size of one block in pixels
     */
    public static void render(GuiGraphics guiGraphics, BlockState state, float x, float y, float scale) {
        Minecraft mc = Minecraft.getInstance();
        guiGraphics.flush(); // draw what JEI already queued before our own rendering

        PoseStack pose = guiGraphics.pose();
        pose.pushPose();
        pose.translate(x, y, 100);
        pose.scale(scale, -scale, scale);              // the GUI Y axis goes down, the world one goes up
        pose.mulPose(Axis.XP.rotationDegrees(30));     // same angles as a block item in the inventory
        pose.mulPose(Axis.YP.rotationDegrees(225));
        pose.translate(-0.5f, -0.5f, -0.5f);           // rotate around the center of the block

        MultiBufferSource.BufferSource buffers = mc.renderBuffers().bufferSource();
        Lighting.setupFor3DItems();

        if (state.getRenderShape() == RenderShape.MODEL) {
            mc.getBlockRenderer().renderSingleBlock(state, pose, buffers, LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY);
        } else if (!state.getFluidState().isEmpty()) {
            renderFluidCube(state.getFluidState(), pose.last(), buffers.getBuffer(Sheets.translucentItemSheet()));
        }

        buffers.endBatch();
        pose.popPose();
    }

    private static void renderFluidCube(FluidState fluid, PoseStack.Pose pose, VertexConsumer vc) {
        IClientFluidTypeExtensions ext = IClientFluidTypeExtensions.of(fluid);
        TextureAtlasSprite sprite = Minecraft.getInstance().getTextureAtlas(TextureAtlas.LOCATION_BLOCKS).apply(ext.getStillTexture());
        int color = ext.getTintColor(); // water: 0xFF3F76E4

        float h = FLUID_HEIGHT;
        float u0 = sprite.getU0(), u1 = sprite.getU1();
        float v0 = sprite.getV0(), v1 = sprite.getV1();
        float vSide = sprite.getV(h); // sides only use the height of the fluid: the texture is not stretched

        // Corners of each face: top-left, bottom-left, bottom-right, top-right, seen from outside (counter-clockwise)
        quad(vc, pose, color, 0, 1, 0, u0, v0, u1, v1, 0, h, 0, 0, h, 1, 1, h, 1, 1, h, 0);       // up
        quad(vc, pose, color, 0, -1, 0, u0, v0, u1, v1, 0, 0, 1, 0, 0, 0, 1, 0, 0, 1, 0, 1);      // down
        quad(vc, pose, color, 0, 0, -1, u0, v0, u1, vSide, 1, h, 0, 1, 0, 0, 0, 0, 0, 0, h, 0);   // north
        quad(vc, pose, color, 0, 0, 1, u0, v0, u1, vSide, 0, h, 1, 0, 0, 1, 1, 0, 1, 1, h, 1);    // south
        quad(vc, pose, color, -1, 0, 0, u0, v0, u1, vSide, 0, h, 0, 0, 0, 0, 0, 0, 1, 0, h, 1);   // west
        quad(vc, pose, color, 1, 0, 0, u0, v0, u1, vSide, 1, h, 1, 1, 0, 1, 1, 0, 0, 1, h, 0);    // east
    }

    private static void quad(VertexConsumer vc, PoseStack.Pose pose, int color, float nx, float ny, float nz,
                             float u0, float v0, float u1, float v1, float... p) {
        vertex(vc, pose, color, nx, ny, nz, p[0], p[1], p[2], u0, v0);
        vertex(vc, pose, color, nx, ny, nz, p[3], p[4], p[5], u0, v1);
        vertex(vc, pose, color, nx, ny, nz, p[6], p[7], p[8], u1, v1);
        vertex(vc, pose, color, nx, ny, nz, p[9], p[10], p[11], u1, v0);
    }

    private static void vertex(VertexConsumer vc, PoseStack.Pose pose, int color, float nx, float ny, float nz,
                               float x, float y, float z, float u, float v) {
        vc.addVertex(pose, x, y, z)
                .setColor(color)
                .setUv(u, v)
                .setOverlay(OverlayTexture.NO_OVERLAY)
                .setLight(LightTexture.FULL_BRIGHT)
                .setNormal(pose, nx, ny, nz);
    }
}
