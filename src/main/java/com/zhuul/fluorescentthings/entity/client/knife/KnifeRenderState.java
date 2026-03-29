package com.zhuul.fluorescentthings.entity.client.knife;

import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.world.entity.AnimationState;

public class KnifeRenderState extends EntityRenderState {
    public final AnimationState spinAnimationState = new AnimationState();
    public final AnimationState impactAnimationState = new AnimationState();

    public float xRot;
    public float yRot;
}
