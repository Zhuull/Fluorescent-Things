package com.zhuul.fluorescentthings.blocks.building;

import com.zhuul.fluorescentthings.FluorescentThings;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;

/**
 * Wood type of the fluorescent tree. Sounds are the cherry ones (same SoundType as every fluorescent wood block).
 * The name is used by the signs to find their texture: entity/signs/fluorescent.png
 */
public final class ModWoodTypes {
    public static final WoodType FLUORESCENT = WoodType.register(new WoodType(
            FluorescentThings.MOD_ID + ":fluorescent",
            BlockSetType.CHERRY,
            SoundType.CHERRY_WOOD,
            SoundType.CHERRY_WOOD_HANGING_SIGN,
            SoundEvents.CHERRY_WOOD_FENCE_GATE_CLOSE,
            SoundEvents.CHERRY_WOOD_FENCE_GATE_OPEN
    ));

    private ModWoodTypes() {
    }
}
