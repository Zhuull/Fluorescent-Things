package com.zhuul.fluorescentthings.init;

import java.util.function.Function;

import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.items.armor.*;
import com.zhuul.fluorescentthings.items.combat.FluoriteAxeItem;
import com.zhuul.fluorescentthings.items.combat.FluoriteBowItem;
import com.zhuul.fluorescentthings.items.combat.FluoriteSwordItem;
import com.zhuul.fluorescentthings.items.combat.ModArmorItem;
import com.zhuul.fluorescentthings.items.food.FluorescentBreadItem;
import com.zhuul.fluorescentthings.items.food.FluorescentMelonSeedsBlockItem;
import com.zhuul.fluorescentthings.items.food.FluorescentMelonSliceItem;
import com.zhuul.fluorescentthings.items.food.FluorescentSteakItem;
import com.zhuul.fluorescentthings.items.functional.FluorescentCoalItem;
import com.zhuul.fluorescentthings.items.ores.FluonetheriteIngotItem;
import com.zhuul.fluorescentthings.items.ores.FluoriteDustItem;
import com.zhuul.fluorescentthings.items.ores.FluoriteGemItem;
import com.zhuul.fluorescentthings.items.tools.ChiselItem;
import com.zhuul.fluorescentthings.items.tools.FluoriteHammerItem;
import com.zhuul.fluorescentthings.items.tools.FluoriteHoeItem;
import com.zhuul.fluorescentthings.items.tools.FluoriteNetheriteHammerItem;
import com.zhuul.fluorescentthings.items.tools.FluoritePickaxeItem;
import com.zhuul.fluorescentthings.items.tools.FluoriteShovelItem;
import com.zhuul.fluorescentthings.items.tools.HammerItem;

import com.zhuul.fluorescentthings.utils.FluoriteColor;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.SmithingTemplateItem;
import net.minecraft.world.item.SwordItem;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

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

    // GREEN FLUORITE ARMOR - note : only helmet have "ModArmorItem" type because it is not necessary to check if the player has the full suit if he doesn't have at least a helmet on
    public static final DeferredItem<ModArmorItem> GREEN_FLUORITE_HELMET = register("fluorite_helmet_green", p -> new FluoriteArmorFactory.Helmet(FluoriteColor.GREEN, p));
    public static final DeferredItem<ArmorItem> GREEN_FLUORITE_CHESTPLATE = register("fluorite_chestplate_green", p -> new FluoriteArmorFactory.Chestplate(FluoriteColor.GREEN, p));
    public static final DeferredItem<ArmorItem> GREEN_FLUORITE_LEGGINGS = register("fluorite_leggings_green", p -> new FluoriteArmorFactory.Leggings(FluoriteColor.GREEN, p));
    public static final DeferredItem<ArmorItem> GREEN_FLUORITE_BOOTS = register("fluorite_boots_green", p -> new FluoriteArmorFactory.Boots(FluoriteColor.GREEN, p));

    // BLUE FLUORITE ARMOR
    public static final DeferredItem<ModArmorItem> BLUE_FLUORITE_HELMET = register("fluorite_helmet_blue", p -> new FluoriteArmorFactory.Helmet(FluoriteColor.BLUE, p));
    public static final DeferredItem<ArmorItem> BLUE_FLUORITE_CHESTPLATE = register("fluorite_chestplate_blue", p -> new FluoriteArmorFactory.Chestplate(FluoriteColor.BLUE, p));
    public static final DeferredItem<ArmorItem> BLUE_FLUORITE_LEGGINGS = register("fluorite_leggings_blue", p -> new FluoriteArmorFactory.Leggings(FluoriteColor.BLUE, p));
    public static final DeferredItem<ArmorItem> BLUE_FLUORITE_BOOTS = register("fluorite_boots_blue", p -> new FluoriteArmorFactory.Boots(FluoriteColor.BLUE, p));

    // PINK FLUORITE ARMOR
    public static final DeferredItem<ModArmorItem> PINK_FLUORITE_HELMET = register("fluorite_helmet_pink", p -> new FluoriteArmorFactory.Helmet(FluoriteColor.PINK, p));
    public static final DeferredItem<ArmorItem> PINK_FLUORITE_CHESTPLATE = register("fluorite_chestplate_pink", p -> new FluoriteArmorFactory.Chestplate(FluoriteColor.PINK, p));
    public static final DeferredItem<ArmorItem> PINK_FLUORITE_LEGGINGS = register("fluorite_leggings_pink", p -> new FluoriteArmorFactory.Leggings(FluoriteColor.PINK, p));
    public static final DeferredItem<ArmorItem> PINK_FLUORITE_BOOTS = register("fluorite_boots_pink", p -> new FluoriteArmorFactory.Boots(FluoriteColor.PINK, p));

    // YELLOW FLUORITE ARMOR
    public static final DeferredItem<ModArmorItem> YELLOW_FLUORITE_HELMET = register("fluorite_helmet_yellow", p -> new FluoriteArmorFactory.Helmet(FluoriteColor.YELLOW, p));
    public static final DeferredItem<ArmorItem> YELLOW_FLUORITE_CHESTPLATE = register("fluorite_chestplate_yellow", p -> new FluoriteArmorFactory.Chestplate(FluoriteColor.YELLOW, p));
    public static final DeferredItem<ArmorItem> YELLOW_FLUORITE_LEGGINGS = register("fluorite_leggings_yellow", p -> new FluoriteArmorFactory.Leggings(FluoriteColor.YELLOW, p));
    public static final DeferredItem<ArmorItem> YELLOW_FLUORITE_BOOTS = register("fluorite_boots_yellow", p -> new FluoriteArmorFactory.Boots(FluoriteColor.YELLOW, p));

    public static final DeferredItem<ModArmorItem> FLUONETHERITE_HELMET = register("fluonetherite_helmet", FluoNetheriteArmorFactory.Helmet::new);
    public static final DeferredItem<ArmorItem> FLUONETHERITE_CHESTPLATE = register("fluonetherite_chestplate", FluoNetheriteArmorFactory.Chestplate::new);
    public static final DeferredItem<ArmorItem> FLUONETHERITE_LEGGINGS = register("fluonetherite_leggings", FluoNetheriteArmorFactory.Leggings::new);
    public static final DeferredItem<ArmorItem> FLUONETHERITE_BOOTS = register("fluonetherite_boots", FluoNetheriteArmorFactory.Boots::new);

    public static final DeferredItem<Item> FLUORITE_HORSE_ARMOR = register("fluorite_horse_armor_green", FluoriteHorseArmorItem::new);

    public static final DeferredItem<Item> FLUORITE_SMITHING_TEMPLATE = register("fluorite_smithing_template", SmithingTemplateItem::createArmorTrimTemplate);

    // Example music disc
//    public static final DeferredItem<Item> BAR_BRAWL_MUSIC_DISC = register("bar_brawl_music_disc", properties -> new Item(properties.jukeboxPlayable(ModSounds.BAR_BRAWL_KEY).stacksTo(1)));

    private static <I extends Item> DeferredItem<I> register(String name, Function<Item.Properties, ? extends I> supplier) {
        return ITEMS.registerItem(name, supplier, new Item.Properties());
    }
}
