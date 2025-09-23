package com.zhuul.fluorescentthings.items.combat;

import com.zhuul.fluorescentthings.Config;
import com.zhuul.fluorescentthings.init.ModItems;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.*;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class FluorescentBowItem extends BowItem {

    public FluorescentBowItem(Properties properties) {
        super(properties
                .durability(500)
                .enchantable(28)
                .repairable(ModItems.AUTUNITE_GEM.get())
                .rarity(Rarity.RARE)
        );
    }

    @Override
    public void appendHoverText(@NotNull ItemStack stack, Item.@NotNull TooltipContext context, @NotNull List<Component> tooltipComponents, @NotNull TooltipFlag tooltipFlag) {
        //Only if the config is enabled
        if (Config.FLUORESCENT_BOW_APPLIES_GLOWING_EFFECT.get()) {
            tooltipComponents.add(Component.translatable("tooltip.fluorescentthings.fluorite_bow.description")
                    .withStyle(style -> style.withColor(ChatFormatting.GRAY).withItalic(true)));
        }
        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
    }
}
