package com.zhuul.fluorescentthings.datamap;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.ExtraCodecs;

public record SmelterFlux(int multiplier, int consumption) {
    public static final Codec<SmelterFlux> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            ExtraCodecs.intRange(1, 64).fieldOf("multiplier").forGetter(SmelterFlux::multiplier),
            ExtraCodecs.POSITIVE_INT.optionalFieldOf("consumption", 1).forGetter(SmelterFlux::consumption)
    ).apply(instance, SmelterFlux::new));
}
