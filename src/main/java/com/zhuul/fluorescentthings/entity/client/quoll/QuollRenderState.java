package com.zhuul.fluorescentthings.entity.client.quoll;

import com.zhuul.fluorescentthings.entity.QuollVariant;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.AnimationState;

public class QuollRenderState extends LivingEntityRenderState {
    public final AnimationState idleAnimationState = new AnimationState();
    public QuollVariant variant;
    public boolean shouldGlow;
    public boolean hasChristmasHat;
}
