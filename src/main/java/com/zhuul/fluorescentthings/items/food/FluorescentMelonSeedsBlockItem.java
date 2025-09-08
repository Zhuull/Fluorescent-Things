package com.zhuul.fluorescentthings.items.food;

import com.zhuul.fluorescentthings.init.ModBlocks;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Rarity;

public class FluorescentMelonSeedsBlockItem extends BlockItem {

    public FluorescentMelonSeedsBlockItem(Properties properties) {
        super(ModBlocks.FLUORESCENT_MELON_STEM.get(), properties
                .rarity(Rarity.COMMON)
                .stacksTo(64)
        );
    }
}
