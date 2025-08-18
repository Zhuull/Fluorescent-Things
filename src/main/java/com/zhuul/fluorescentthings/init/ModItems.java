package com.zhuul.fluorescentthings.init;

import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.items.FluorescentSteakItem;
import com.zhuul.fluorescentthings.items.FluorescentBreadItem;
import com.zhuul.fluorescentthings.items.FluoriteDustItem;
import com.zhuul.fluorescentthings.items.FluoriteGemItem;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Function;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(FluorescentThings.MOD_ID);

    //items
    public static final DeferredItem<Item> FLUORESCENT_STEAK = register("fluorescent_steak", FluorescentSteakItem::new);
    public static final DeferredItem<Item> FLUORESCENT_COOKED_STEAK = register("fluorescent_cooked_steak", FluorescentSteakItem::new);
    public static final DeferredItem<Item> FLUORESCENT_BREAD = register("fluorescent_bread", FluorescentBreadItem::new);
    public static final DeferredItem<Item> FLUORITE_DUST = register("fluorite_dust", FluoriteDustItem::new);
    public static final DeferredItem<Item> FLUORITE_GEM = register("fluorite_gem", FluoriteGemItem::new);

    private static <I extends Item> DeferredItem<I> register(String name, Function<Item.Properties, ? extends I> supplier) {
        return ITEMS.registerItem(name, supplier, new Item.Properties());
    }
}
