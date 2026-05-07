package com.zhuul.fluorescentthings.items.tools;

import com.zhuul.fluorescentthings.utils.MineralColor;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

import java.util.Set;

/**
 * Pickovel: Pickaxe + Shovel combined tool.
 * Can mine blocks from both tool types.
 */
public class PickovelItem extends AbstractCombinedToolItem {

    private static final Set<TagKey<Block>> MINEABLE_TAGS = Set.of(
            BlockTags.MINEABLE_WITH_PICKAXE,
            BlockTags.MINEABLE_WITH_SHOVEL
    );

    private static final float BASE_ATTACK_DAMAGE = 3.0f;
    private static final float ATTACK_SPEED = -2.8f;

    public PickovelItem(MineralColor mineralColor, Properties properties) {
        super(mineralColor, MINEABLE_TAGS, mineralColor.getMultiplier(BASE_ATTACK_DAMAGE), ATTACK_SPEED, properties);
    }

    @Override
    protected String getToolType() {
        return "pickovel";
    }
}
