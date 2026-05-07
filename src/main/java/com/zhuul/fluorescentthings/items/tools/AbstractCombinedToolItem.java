package com.zhuul.fluorescentthings.items.tools;

import com.zhuul.fluorescentthings.utils.MineralColor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.DiggerItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Set;

public abstract class AbstractCombinedToolItem extends DiggerItem {

    protected final MineralColor mineralColor;
    protected final ToolMaterial toolMaterial;
    protected final Set<TagKey<Block>> mineableTags;

    public static final int DEFAULT_ENCHANTABILITY = 28;

    public AbstractCombinedToolItem(MineralColor mineralColor, Set<TagKey<Block>> mineableTags, float attackDamage, float attackSpeed, Properties properties) {
        super(mineralColor.getToolMaterial(), getPrimaryTag(mineableTags), attackDamage, attackSpeed, getProperties(mineralColor, properties));
        this.mineralColor = mineralColor;
        this.toolMaterial = mineralColor.getToolMaterial();
        this.mineableTags = mineableTags;
    }

    private static TagKey<Block> getPrimaryTag(Set<TagKey<Block>> tags) {
        if (tags.contains(BlockTags.MINEABLE_WITH_PICKAXE)) {
            return BlockTags.MINEABLE_WITH_PICKAXE;
        } else if (tags.contains(BlockTags.MINEABLE_WITH_AXE)) {
            return BlockTags.MINEABLE_WITH_AXE;
        } else if (tags.contains(BlockTags.MINEABLE_WITH_SHOVEL)) {
            return BlockTags.MINEABLE_WITH_SHOVEL;
        }
        return BlockTags.MINEABLE_WITH_PICKAXE;
    }

    private static Properties getProperties(MineralColor color, Properties properties) {
        return properties
                .rarity(Rarity.RARE)
                .enchantable(DEFAULT_ENCHANTABILITY)
                .repairable(color.getRepairItem());
    }

    @Override
    public boolean isCorrectToolForDrops(ItemStack stack, BlockState state) {
        for (TagKey<Block> tag : mineableTags) {
            if (state.is(tag)) {
                return !state.is(toolMaterial.incorrectBlocksForDrops());
            }
        }
        return false;
    }

    @Override
    public float getDestroySpeed(ItemStack stack, BlockState state) {
        for (TagKey<Block> tag : mineableTags) {
            if (state.is(tag)) {
                return toolMaterial.speed();
            }
        }
        return 1.0f;
    }

    @Override
    public void appendHoverText(@NotNull ItemStack stack, Item.@NotNull TooltipContext context, @NotNull List<Component> tooltipComponents, @NotNull TooltipFlag tooltipFlag) {
        if (Screen.hasShiftDown()) {
            tooltipComponents.add(Component.translatable("tooltip.fluorescentthings.combined_tool." + getToolType()));
        } else {
            tooltipComponents.add(Component.translatable("tooltip.fluorescentthings.shift_up"));
        }
        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
    }

    protected abstract String getToolType();

    public MineralColor getMineralColor() {
        return mineralColor;
    }

    public Set<TagKey<Block>> getMineableTags() {
        return mineableTags;
    }
}
