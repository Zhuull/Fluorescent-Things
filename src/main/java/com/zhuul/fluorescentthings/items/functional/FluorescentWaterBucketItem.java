package com.zhuul.fluorescentthings.items.functional;

import com.zhuul.fluorescentthings.init.ModFluids;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Items;

public class FluorescentWaterBucketItem extends BucketItem {
    public FluorescentWaterBucketItem(Properties properties) {
        super(ModFluids.FLUORESCENT_WATER_SOURCE.get(), properties
                .craftRemainder(Items.BUCKET)
                .stacksTo(1)
        );
    }
}
