package com.zhuul.fluorescentthings.init;

import java.util.function.Function;

import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.items.armor.AutuniteHorseArmorItem;
import com.zhuul.fluorescentthings.items.armor.FluoNetheriteArmorFactory;
import com.zhuul.fluorescentthings.items.armor.MineralArmorFactory;
import com.zhuul.fluorescentthings.items.combat.AutuniteAxeItem;
import com.zhuul.fluorescentthings.items.combat.FluorescentBowItem;
import com.zhuul.fluorescentthings.items.combat.AutuniteSwordItem;
import com.zhuul.fluorescentthings.items.combat.ModArmorItem;
import com.zhuul.fluorescentthings.items.food.FluorescentBreadItem;
import com.zhuul.fluorescentthings.items.food.FluorescentMelonSeedsBlockItem;
import com.zhuul.fluorescentthings.items.food.FluorescentMelonSliceItem;
import com.zhuul.fluorescentthings.items.food.FluorescentSteakItem;
import com.zhuul.fluorescentthings.items.functional.FluorescentCoalItem;
import com.zhuul.fluorescentthings.items.ores.FluonetheriteIngotItem;
import com.zhuul.fluorescentthings.items.ores.MineralDustItem;
import com.zhuul.fluorescentthings.items.ores.MineralGemItem;
import com.zhuul.fluorescentthings.items.tools.AutuniteHammerItem;
import com.zhuul.fluorescentthings.items.tools.AutuniteHoeItem;
import com.zhuul.fluorescentthings.items.tools.AutuniteNetheriteHammerItem;
import com.zhuul.fluorescentthings.items.tools.AutunitePickaxeItem;
import com.zhuul.fluorescentthings.items.tools.AutuniteShovelItem;
import com.zhuul.fluorescentthings.items.tools.ChiselItem;
import com.zhuul.fluorescentthings.items.tools.HammerItem;
import com.zhuul.fluorescentthings.utils.MineralColor;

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
    public static final DeferredItem<Item> AUTUNITE_DUST = register("autunite_dust", MineralDustItem::new);
    public static final DeferredItem<Item> SCHEELITE_DUST = register("scheelite_dust", MineralDustItem::new);
    public static final DeferredItem<Item> AGRELLITE_DUST = register("agrellite_dust", MineralDustItem::new);
    public static final DeferredItem<Item> WERNERITE_DUST = register("wernerite_dust", MineralDustItem::new);

    public static final DeferredItem<Item> AUTUNITE_GEM = register("autunite_gem", MineralGemItem::new);
    public static final DeferredItem<Item> SCHEELITE_GEM = register("scheelite_gem", MineralGemItem::new);
    public static final DeferredItem<Item> AGRELLITE_GEM = register("agrellite_gem", MineralGemItem::new);
    public static final DeferredItem<Item> WERNERITE_GEM = register("wernerite_gem", MineralGemItem::new);

    public static final DeferredItem<Item> FLUORESCENT_COAL = register("fluorescent_coal", FluorescentCoalItem::new);
    public static final DeferredItem<Item> FLUONETHERITE_INGOT = register("fluonetherite_ingot", FluonetheriteIngotItem::new);

    public static final DeferredItem<Item> AUTUNITE_CHISEL = register("autunite_chisel", ChiselItem::new);

    public static final DeferredItem<Item> FLUORESCENT_STEAK = register("fluorescent_steak", FluorescentSteakItem::new);
    public static final DeferredItem<Item> FLUORESCENT_COOKED_STEAK = register("fluorescent_cooked_steak", FluorescentSteakItem::new);
    public static final DeferredItem<Item> FLUORESCENT_BREAD = register("fluorescent_bread", FluorescentBreadItem::new);
    public static final DeferredItem<Item> FLUORESCENT_MELON_SLICE = register("fluorescent_melon_slice", FluorescentMelonSliceItem::new);
    public static final DeferredItem<Item> FLUORESCENT_MELON_SEEDS = register("fluorescent_melon_seeds", FluorescentMelonSeedsBlockItem::new);

    public static final DeferredItem<SwordItem> AUTUNITE_SWORD = register("autunite_sword", AutuniteSwordItem::new);
    public static final DeferredItem<PickaxeItem> AUTUNITE_PICKAXE = register("autunite_pickaxe", AutunitePickaxeItem::new);
    public static final DeferredItem<ShovelItem> AUTUNITE_SHOVEL = register("autunite_shovel", AutuniteShovelItem::new);
    public static final DeferredItem<AxeItem> AUTUNITE_AXE = register("autunite_axe", AutuniteAxeItem::new);
    public static final DeferredItem<HoeItem> AUTUNITE_HOE = register("autunite_hoe", AutuniteHoeItem::new);
    public static final DeferredItem<HammerItem> AUTUNITE_HAMER = register("autunite_hammer", AutuniteHammerItem::new);
    public static final DeferredItem<HammerItem> AUTUNITE_NETHERITE_HAMER = register("autunite_netherite_hammer", AutuniteNetheriteHammerItem::new);

    public static final DeferredItem<BowItem> FLUORESCENT_BOW = register("fluorescent_bow", FluorescentBowItem::new);

    // AUTUNITE ARMOR - note : only helmet have "ModArmorItem" type because it is not necessary to check if the player has the full suit if he doesn't have at least a helmet on
    public static final DeferredItem<ModArmorItem> AUTUNITE_HELMET = register("autunite_helmet", p -> new MineralArmorFactory.Helmet(MineralColor.AUTUNITE, p));
    public static final DeferredItem<ArmorItem> AUTUNITE_CHESTPLATE = register("autunite_chestplate", p -> new MineralArmorFactory.Chestplate(MineralColor.AUTUNITE, p));
    public static final DeferredItem<ArmorItem> AUTUNITE_LEGGINGS = register("autunite_leggings", p -> new MineralArmorFactory.Leggings(MineralColor.AUTUNITE, p));
    public static final DeferredItem<ArmorItem> AUTUNITE_BOOTS = register("autunite_boots", p -> new MineralArmorFactory.Boots(MineralColor.AUTUNITE, p));

    // SCHEELITE ARMOR
    public static final DeferredItem<ModArmorItem> SCHEELITE_HELMET = register("scheelite_helmet", p -> new MineralArmorFactory.Helmet(MineralColor.SCHEELITE, p));
    public static final DeferredItem<ArmorItem> SCHEELITE_CHESTPLATE = register("scheelite_chestplate", p -> new MineralArmorFactory.Chestplate(MineralColor.SCHEELITE, p));
    public static final DeferredItem<ArmorItem> SCHEELITE_LEGGINGS = register("scheelite_leggings", p -> new MineralArmorFactory.Leggings(MineralColor.SCHEELITE, p));
    public static final DeferredItem<ArmorItem> SCHEELITE_BOOTS = register("scheelite_boots", p -> new MineralArmorFactory.Boots(MineralColor.SCHEELITE, p));

    // AGRELLITE ARMOR
    public static final DeferredItem<ModArmorItem> AGRELLITE_HELMET = register("agrellite_helmet", p -> new MineralArmorFactory.Helmet(MineralColor.AGRELLITE, p));
    public static final DeferredItem<ArmorItem> AGRELLITE_CHESTPLATE = register("agrellite_chestplate", p -> new MineralArmorFactory.Chestplate(MineralColor.AGRELLITE, p));
    public static final DeferredItem<ArmorItem> AGRELLITE_LEGGINGS = register("agrellite_leggings", p -> new MineralArmorFactory.Leggings(MineralColor.AGRELLITE, p));
    public static final DeferredItem<ArmorItem> AGRELLITE_BOOTS = register("agrellite_boots", p -> new MineralArmorFactory.Boots(MineralColor.AGRELLITE, p));

    // WERNERITE ARMOR
    public static final DeferredItem<ModArmorItem> WERNERITE_HELMET = register("wernerite_helmet", p -> new MineralArmorFactory.Helmet(MineralColor.WERNERITE, p));
    public static final DeferredItem<ArmorItem> WERNERITE_CHESTPLATE = register("wernerite_chestplate", p -> new MineralArmorFactory.Chestplate(MineralColor.WERNERITE, p));
    public static final DeferredItem<ArmorItem> WERNERITE_LEGGINGS = register("wernerite_leggings", p -> new MineralArmorFactory.Leggings(MineralColor.WERNERITE, p));
    public static final DeferredItem<ArmorItem> WERNERITE_BOOTS = register("wernerite_boots", p -> new MineralArmorFactory.Boots(MineralColor.WERNERITE, p));

    public static final DeferredItem<ModArmorItem> FLUONETHERITE_HELMET = register("fluonetherite_helmet", FluoNetheriteArmorFactory.Helmet::new);
    public static final DeferredItem<ArmorItem> FLUONETHERITE_CHESTPLATE = register("fluonetherite_chestplate", FluoNetheriteArmorFactory.Chestplate::new);
    public static final DeferredItem<ArmorItem> FLUONETHERITE_LEGGINGS = register("fluonetherite_leggings", FluoNetheriteArmorFactory.Leggings::new);
    public static final DeferredItem<ArmorItem> FLUONETHERITE_BOOTS = register("fluonetherite_boots", FluoNetheriteArmorFactory.Boots::new);

    public static final DeferredItem<Item> AUTUNITE_HORSE_ARMOR = register("autunite_horse_armor", AutuniteHorseArmorItem::new);

    public static final DeferredItem<Item> FLUORESCENT_SMITHING_TEMPLATE = register("fluorescent_smithing_template", SmithingTemplateItem::createArmorTrimTemplate);

    // Example music disc
//    public static final DeferredItem<Item> BAR_BRAWL_MUSIC_DISC = register("bar_brawl_music_disc", properties -> new Item(properties.jukeboxPlayable(ModSounds.BAR_BRAWL_KEY).stacksTo(1)));

    private static <I extends Item> DeferredItem<I> register(String name, Function<Item.Properties, ? extends I> supplier) {
        return ITEMS.registerItem(name, supplier, new Item.Properties());
    }
}
