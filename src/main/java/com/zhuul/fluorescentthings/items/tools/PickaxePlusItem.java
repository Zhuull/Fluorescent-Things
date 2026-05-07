package com.zhuul.fluorescentthings.items.tools;

import com.zhuul.fluorescentthings.utils.MineralColor;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

import java.util.Set;

/**
 * Pickaxe+: Pickaxe + Axe combined tool.
 * Can mine blocks from both tool types.
 */
public class PickaxePlusItem extends AbstractCombinedToolItem {

    private static final Set<TagKey<Block>> MINEABLE_TAGS = Set.of(
            BlockTags.MINEABLE_WITH_PICKAXE,
            BlockTags.MINEABLE_WITH_AXE
    );

    private static final float BASE_ATTACK_DAMAGE = 5.0f;
    private static final float ATTACK_SPEED = -3.0f;

    public PickaxePlusItem(MineralColor mineralColor, Properties properties) {
        super(mineralColor, MINEABLE_TAGS, mineralColor.getMultiplier(BASE_ATTACK_DAMAGE), ATTACK_SPEED, properties);
    }

    @Override
    protected String getToolType() {
        return "pickaxe_plus";
    }
}
