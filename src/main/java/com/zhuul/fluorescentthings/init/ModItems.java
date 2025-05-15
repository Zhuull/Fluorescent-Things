package com.zhuul.fluorescentthings.init;

import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.item.FluorescentSteakItem;
import com.zhuul.fluorescentthings.item.FluorescentBreadItem;
import com.zhuul.fluorescentthings.item.FluoriteDustItem;
import com.zhuul.fluorescentthings.item.FluoriteGemItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Function;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(FluorescentThings.MOD_ID);

    //items
    public static final DeferredItem<Item> FLUORESCENT_STEAK = register("fluorescent_steak", FluorescentSteakItem::new);
    public static final DeferredItem<Item> FLUORESCENT_BREAD = register("fluorescent_bread", FluorescentBreadItem::new);
    public static final DeferredItem<Item> FLUORITE_DUST = register("fluorite_dust", FluoriteDustItem::new);
    public static final DeferredItem<Item> FLUORITE_GEM = register("fluorite_gem", FluoriteGemItem::new);

    //blocks items
    public static final DeferredItem<Item> FLUORESCENT_LAMP = registerBlockItem(ModBlocks.FLUORESCENT_LAMP);
    public static final DeferredItem<Item> FLUORESCENT_BRICK = registerBlockItem(ModBlocks.FLUORESCENT_BRICK);
    public static final DeferredItem<Item> FLUORITE_ORE = registerBlockItem(ModBlocks.FLUORITE_ORE);
    public static final DeferredItem<Item> DEEPSLATE_FLUORITE_ORE = registerBlockItem(ModBlocks.DEEPSLATE_FLUORITE_ORE);
    public static final DeferredItem<Item> FLUORITE_BLOCK = registerBlockItem(ModBlocks.FLUORITE_BLOCK);


    private static <I extends Item> DeferredItem<I> register(String name, Function<Item.Properties, ? extends I> supplier) {
        return ITEMS.registerItem(name, supplier, new Item.Properties());
    }

    private static DeferredItem<Item> registerBlockItem(DeferredHolder<Block, Block> block) {
        return ITEMS.registerItem(block.getId().getPath(), properties -> new BlockItem(block.get(), properties), new Item.Properties());
    }
}
