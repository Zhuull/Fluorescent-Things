package com.zhuul.fluorescentthings.worldgen.tree;

import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.worldgen.ModConfiguredFeatures;
import net.minecraft.world.level.block.grower.TreeGrower;

import java.util.Optional;

public class ModTreeGrowers {
    public static final TreeGrower FLUORESCENT_WOOD = new TreeGrower(
            FluorescentThings.MOD_ID + ":fluorescent_wood",
            0.3F,
            Optional.empty(),
            Optional.empty(),
            Optional.of(ModConfiguredFeatures.FLUORESCENT_TREE),
            Optional.of(ModConfiguredFeatures.FLUORESCENT_FANCY_TREE),
            Optional.empty(),
            Optional.empty()
    );
}
