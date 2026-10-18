package com.zhuul.fluorescentthings.items.functional.upgrades;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;

public class UpgradeItem extends Item {
    private final UpgradeType type;

    public UpgradeItem(Properties properties, UpgradeType type) {
        super(properties.rarity(Rarity.UNCOMMON));
        this.type = type;
    }

    public UpgradeType type() {
        return type;
    }

    public static boolean isOfType(ItemStack stack, UpgradeType type) {
        return stack.getItem() instanceof UpgradeItem upgrade && upgrade.type() == type;
    }
}
