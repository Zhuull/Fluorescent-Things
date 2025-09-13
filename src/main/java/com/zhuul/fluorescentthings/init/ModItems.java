package com.zhuul.fluorescentthings.init;

import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.items.armor.*;
import com.zhuul.fluorescentthings.items.combat.*;
import com.zhuul.fluorescentthings.items.food.*;
import com.zhuul.fluorescentthings.items.functional.FluorescentCoalItem;
import com.zhuul.fluorescentthings.items.ores.FluonetheriteIngotItem;
import com.zhuul.fluorescentthings.items.ores.FluoriteDustItem;
import com.zhuul.fluorescentthings.items.ores.FluoriteGemItem;
import com.zhuul.fluorescentthings.items.tools.*;
import net.minecraft.world.item.*;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Function;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(FluorescentThings.MOD_ID);

    //items
    public static final DeferredItem<Item> GREEN_FLUORITE_DUST = register("fluorite_dust_green", FluoriteDustItem::new);
    public static final DeferredItem<Item> BLUE_FLUORITE_DUST = register("fluorite_dust_blue", FluoriteDustItem::new);
    public static final DeferredItem<Item> PINK_FLUORITE_DUST = register("fluorite_dust_pink", FluoriteDustItem::new);
    public static final DeferredItem<Item> YELLOW_FLUORITE_DUST = register("fluorite_dust_yellow", FluoriteDustItem::new);

    public static final DeferredItem<Item> GREEN_FLUORITE_GEM = register("fluorite_gem_green", FluoriteGemItem::new);
    public static final DeferredItem<Item> BLUE_FLUORITE_GEM = register("fluorite_gem_blue", FluoriteGemItem::new);
    public static final DeferredItem<Item> PINK_FLUORITE_GEM = register("fluorite_gem_pink", FluoriteGemItem::new);
    public static final DeferredItem<Item> YELLOW_FLUORITE_GEM = register("fluorite_gem_yellow", FluoriteGemItem::new);

    public static final DeferredItem<Item> FLUORESCENT_COAL = register("fluorescent_coal", FluorescentCoalItem::new);
    public static final DeferredItem<Item> FLUONETHERITE_INGOT = register("fluonetherite_ingot", FluonetheriteIngotItem::new);

    public static final DeferredItem<Item> FLUORITE_CHISEL = register("fluorite_chisel", ChiselItem::new);

    public static final DeferredItem<Item> FLUORESCENT_STEAK = register("fluorescent_steak", FluorescentSteakItem::new);
    public static final DeferredItem<Item> FLUORESCENT_COOKED_STEAK = register("fluorescent_cooked_steak", FluorescentSteakItem::new);
    public static final DeferredItem<Item> FLUORESCENT_BREAD = register("fluorescent_bread", FluorescentBreadItem::new);
    public static final DeferredItem<Item> FLUORESCENT_MELON_SLICE = register("fluorescent_melon_slice", FluorescentMelonSliceItem::new);
    public static final DeferredItem<Item> FLUORESCENT_MELON_SEEDS = register("fluorescent_melon_seeds", FluorescentMelonSeedsBlockItem::new);

    public static final DeferredItem<SwordItem> FLUORITE_SWORD = register("fluorite_sword", FluoriteSwordItem::new);
    public static final DeferredItem<PickaxeItem> FLUORITE_PICKAXE = register("fluorite_pickaxe", FluoritePickaxeItem::new);
    public static final DeferredItem<ShovelItem> FLUORITE_SHOVEL = register("fluorite_shovel", FluoriteShovelItem::new);
    public static final DeferredItem<AxeItem> FLUORITE_AXE = register("fluorite_axe", FluoriteAxeItem::new);
    public static final DeferredItem<HoeItem> FLUORITE_HOE = register("fluorite_hoe", FluoriteHoeItem::new);
    public static final DeferredItem<HammerItem> FLUORITE_HAMER = register("fluorite_hammer", FluoriteHammerItem::new);
    public static final DeferredItem<HammerItem> FLUORITE_NETHERITE_HAMER = register("fluorite_netherite_hammer", FluoriteNetheriteHammerItem::new);

    public static final DeferredItem<BowItem> FLUORITE_BOW = register("fluorite_bow", FluoriteBowItem::new);

    // note : only helmet have "ModArmorItem" type because it is not necessary to check if the player has the full suit if he doesn't have at least a helmet on
    public static final DeferredItem<ModArmorItem> FLUORITE_HELMET = register("fluorite_helmet", FluoriteHelmetItem::new);
    public static final DeferredItem<ArmorItem> FLUORITE_CHESTPLATE = register("fluorite_chestplate", FluoriteChestplateItem::new);
    public static final DeferredItem<ArmorItem> FLUORITE_LEGGINGS = register("fluorite_leggings", FluoriteLeggingsItem::new);
    public static final DeferredItem<ArmorItem> FLUORITE_BOOTS = register("fluorite_boots", FluoriteBootsItem::new);

    public static final DeferredItem<ModArmorItem> FLUONETHERITE_HELMET = register("fluonetherite_helmet", FluonetheriteHelmetItem::new);
    public static final DeferredItem<ArmorItem> FLUONETHERITE_CHESTPLATE = register("fluonetherite_chestplate", FluonetheriteChestplateItem::new);
    public static final DeferredItem<ArmorItem> FLUONETHERITE_LEGGINGS = register("fluonetherite_leggings", FluonetheriteLeggingsItem::new);
    public static final DeferredItem<ArmorItem> FLUONETHERITE_BOOTS = register("fluonetherite_boots", FluonetheriteBootsItem::new);

    public static final DeferredItem<Item> FLUORITE_HORSE_ARMOR = register("fluorite_horse_armor", FluoriteHorsArmorItem::new);

    public static final DeferredItem<Item> FLUORITE_SMITHING_TEMPLATE = register("fluorite_smithing_template", SmithingTemplateItem::createArmorTrimTemplate);

    // Example music disc
//    public static final DeferredItem<Item> BAR_BRAWL_MUSIC_DISC = register("bar_brawl_music_disc", properties -> new Item(properties.jukeboxPlayable(ModSounds.BAR_BRAWL_KEY).stacksTo(1)));

    private static <I extends Item> DeferredItem<I> register(String name, Function<Item.Properties, ? extends I> supplier) {
        return ITEMS.registerItem(name, supplier, new Item.Properties());
    }
}
