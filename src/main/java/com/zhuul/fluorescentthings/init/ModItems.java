package com.zhuul.fluorescentthings.init;

import java.util.function.Function;

import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.items.armor.AutuniteHorseArmorItem;
import com.zhuul.fluorescentthings.items.armor.FluoNetheriteArmorFactory;
import com.zhuul.fluorescentthings.items.armor.MineralArmorFactory;
import com.zhuul.fluorescentthings.items.combat.*;
import com.zhuul.fluorescentthings.items.food.*;
import com.zhuul.fluorescentthings.items.functional.FluorescentCoalItem;
import com.zhuul.fluorescentthings.items.functional.FluorescentWaterBucketItem;
import com.zhuul.fluorescentthings.items.functional.upgrades.CapacityUpgrade;
import com.zhuul.fluorescentthings.items.functional.upgrades.EfficiencyUpgrade;
import com.zhuul.fluorescentthings.items.functional.upgrades.RedstoneUpgrade;
import com.zhuul.fluorescentthings.items.functional.upgrades.SpeedUpgrade;
import com.zhuul.fluorescentthings.items.ores.*;
import com.zhuul.fluorescentthings.items.tools.AutuniteHammerItem;
import com.zhuul.fluorescentthings.items.tools.AgrelliteHammerItem;
import com.zhuul.fluorescentthings.items.tools.FluonetheriteHammerItem;
import com.zhuul.fluorescentthings.items.tools.ChiselItem;
import com.zhuul.fluorescentthings.items.tools.HammerItem;
import com.zhuul.fluorescentthings.items.tools.PaxelItem;
import com.zhuul.fluorescentthings.items.tools.ScheeliteHammerItem;
import com.zhuul.fluorescentthings.items.tools.WerneriteHammerItem;
import com.zhuul.fluorescentthings.items.tools.ShaxeItem;
import com.zhuul.fluorescentthings.items.tools.PickaxePlusItem;
import com.zhuul.fluorescentthings.items.tools.PickovelItem;
import com.zhuul.fluorescentthings.utils.MineralColor;

import net.minecraft.core.Direction;
import net.minecraft.world.item.*;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(FluorescentThings.MOD_ID);

    //items
    public static final DeferredItem<Item> AUTUNITE_DUST = register("autunite_dust", p -> new MineralDustItem(MineralColor.AUTUNITE, p));
    public static final DeferredItem<Item> SCHEELITE_DUST = register("scheelite_dust", p -> new MineralDustItem(MineralColor.SCHEELITE, p));
    public static final DeferredItem<Item> AGRELLITE_DUST = register("agrellite_dust", p -> new MineralDustItem(MineralColor.AGRELLITE, p));
    public static final DeferredItem<Item> WERNERITE_DUST = register("wernerite_dust", p -> new MineralDustItem(MineralColor.WERNERITE, p));
    public static final DeferredItem<Item> FLUONETHERITE_DUST = register("fluonetherite_dust", p -> new MineralDustItem(MineralColor.FLUONETHERITE, p));

    public static final DeferredItem<Item> AUTUNITE_GEM = register("autunite_gem", MineralGemItem::new);
    public static final DeferredItem<Item> SCHEELITE_GEM = register("scheelite_gem", MineralGemItem::new);
    public static final DeferredItem<Item> AGRELLITE_GEM = register("agrellite_gem", MineralGemItem::new);
    public static final DeferredItem<Item> WERNERITE_GEM = register("wernerite_gem", MineralGemItem::new);

    public static final DeferredItem<Item> RAINBOW_FLUORITE_INGOT = register("rainbow_fluorite_ingot", RainbowIngotItem::new);
    public static final DeferredItem<Item> RAINBOW_FLUORITE_NUGGET = register("rainbow_fluorite_nugget", RainbowNuggetItem::new);

    public static final DeferredItem<Item> FLUORESCENT_COAL = register("fluorescent_coal", FluorescentCoalItem::new);
    public static final DeferredItem<Item> FLUONETHERITE_INGOT = register("fluonetherite_ingot", FluonetheriteIngotItem::new);

    public static final DeferredItem<Item> AUTUNITE_CHISEL = register("autunite_chisel", ChiselItem::new);

    public static final DeferredItem<Item> FLUORESCENT_BREAD = register("fluorescent_bread", FluorescentBreadItem::new);
    public static final DeferredItem<Item> FLUORESCENT_MELON_SLICE = register("fluorescent_melon_slice", FluorescentMelonSliceItem::new);
    public static final DeferredItem<Item> FLUORESCENT_MELON_SEEDS = register("fluorescent_melon_seeds", FluorescentMelonSeedsBlockItem::new);
    public static final DeferredItem<Item> FLUORESCENT_WHEAT = register("fluorescent_wheat", FluorescentWheatItem::new);
    public static final DeferredItem<Item> FLUORESCENT_WHEAT_SEEDS = register("fluorescent_wheat_seeds", p -> new BlockItem(ModBlocks.FLUORESCENT_WHEAT.get(), p));
    public static final DeferredItem<Item> FLUORESCENT_BERRY = register("fluorescent_berry", FluorescentBerryItem::new);
    public static final DeferredItem<Item> FLUORESCENT_APPLE = register("fluorescent_apple", FluorescentAppleItem::new);

    public static final DeferredItem<Item> FLUORESCENT_STEAK = register("fluorescent_steak", FluorescentSteakItem::new);
    public static final DeferredItem<Item> FLUORESCENT_COOKED_STEAK = register("fluorescent_cooked_steak", FluorescentCookedSteakItem::new);
    public static final DeferredItem<Item> FLUORESCENT_PORKCHOP = register("fluorescent_porkchop", FluorescentPorkchopItem::new);
    public static final DeferredItem<Item> FLUORESCENT_COOKED_PORKCHOP = register("fluorescent_cooked_porkchop", FluorescentCookedPorkchopItem::new);
    public static final DeferredItem<Item> FLUORESCENT_MUTTON = register("fluorescent_mutton", FluorescentMuttonItem::new);
    public static final DeferredItem<Item> FLUORESCENT_COOKED_MUTTON = register("fluorescent_cooked_mutton", FluorescentCookedMuttonItem::new);
    public static final DeferredItem<Item> FLUORESCENT_CHICKEN = register("fluorescent_chicken", FluorescentChickenItem::new);
    public static final DeferredItem<Item> FLUORESCENT_COOKED_CHICKEN = register("fluorescent_cooked_chicken", FluorescentCookedChickenItem::new);
    public static final DeferredItem<Item> FLUORESCENT_SALMON = register("fluorescent_salmon", FluorescentSalmonItem::new);
    public static final DeferredItem<Item> FLUORESCENT_COOKED_SALMON = register("fluorescent_cooked_salmon", FluorescentCookedSalmonItem::new);
    public static final DeferredItem<Item> FLUORESCENT_COD = register("fluorescent_cod", FluorescentCodItem::new);
    public static final DeferredItem<Item> FLUORESCENT_COOKED_COD = register("fluorescent_cooked_cod", FluorescentCookedCodItem::new);
    public static final DeferredItem<Item> FLUORESCENT_RABBIT = register("fluorescent_rabbit", FluorescentRabbitItem::new);
    public static final DeferredItem<Item> FLUORESCENT_COOKED_RABBIT = register("fluorescent_cooked_rabbit", FluorescentCookedRabbitItem::new);

    //Swords
    public static final DeferredItem<SwordItem> AUTUNITE_SWORD = register("autunite_sword", p -> new MineralToolFactory.Sword(MineralColor.AUTUNITE, p));
    public static final DeferredItem<SwordItem> SCHEELITE_SWORD = register("scheelite_sword", p -> new MineralToolFactory.Sword(MineralColor.SCHEELITE, p));
    public static final DeferredItem<SwordItem> AGRELLITE_SWORD = register("agrellite_sword", p -> new MineralToolFactory.Sword(MineralColor.AGRELLITE, p));
    public static final DeferredItem<SwordItem> WERNERITE_SWORD = register("wernerite_sword", p -> new MineralToolFactory.Sword(MineralColor.WERNERITE, p));

    //Pickaxe
    public static final DeferredItem<PickaxeItem> AUTUNITE_PICKAXE = register("autunite_pickaxe", p -> new MineralToolFactory.Pickaxe(MineralColor.AUTUNITE, p));
    public static final DeferredItem<PickaxeItem> SCHEELITE_PICKAXE = register("scheelite_pickaxe", p -> new MineralToolFactory.Pickaxe(MineralColor.SCHEELITE, p));
    public static final DeferredItem<PickaxeItem> AGRELLITE_PICKAXE = register("agrellite_pickaxe", p -> new MineralToolFactory.Pickaxe(MineralColor.AGRELLITE, p));
    public static final DeferredItem<PickaxeItem> WERNERITE_PICKAXE = register("wernerite_pickaxe", p -> new MineralToolFactory.Pickaxe(MineralColor.WERNERITE, p));

    //Shovel
    public static final DeferredItem<ShovelItem> AUTUNITE_SHOVEL = register("autunite_shovel", p -> new MineralToolFactory.Shovel(MineralColor.AUTUNITE, p));
    public static final DeferredItem<ShovelItem> SCHEELITE_SHOVEL = register("scheelite_shovel", p -> new MineralToolFactory.Shovel(MineralColor.SCHEELITE, p));
    public static final DeferredItem<ShovelItem> AGRELLITE_SHOVEL = register("agrellite_shovel", p -> new MineralToolFactory.Shovel(MineralColor.AGRELLITE, p));
    public static final DeferredItem<ShovelItem> WERNERITE_SHOVEL = register("wernerite_shovel", p -> new MineralToolFactory.Shovel(MineralColor.WERNERITE, p));

    //Axe
    public static final DeferredItem<AxeItem> AUTUNITE_AXE = register("autunite_axe", p -> new MineralToolFactory.Axe(MineralColor.AUTUNITE, p));
    public static final DeferredItem<AxeItem> SCHEELITE_AXE = register("scheelite_axe", p -> new MineralToolFactory.Axe(MineralColor.SCHEELITE, p));
    public static final DeferredItem<AxeItem> AGRELLITE_AXE = register("agrellite_axe", p -> new MineralToolFactory.Axe(MineralColor.AGRELLITE, p));
    public static final DeferredItem<AxeItem> WERNERITE_AXE = register("wernerite_axe", p -> new MineralToolFactory.Axe(MineralColor.WERNERITE, p));

    //Hoe
    public static final DeferredItem<HoeItem> AUTUNITE_HOE = register("autunite_hoe", p -> new MineralToolFactory.Hoe(MineralColor.AUTUNITE, p));
    public static final DeferredItem<HoeItem> SCHEELITE_HOE = register("scheelite_hoe", p -> new MineralToolFactory.Hoe(MineralColor.SCHEELITE, p));
    public static final DeferredItem<HoeItem> AGRELLITE_HOE = register("agrellite_hoe", p -> new MineralToolFactory.Hoe(MineralColor.AGRELLITE, p));
    public static final DeferredItem<HoeItem> WERNERITE_HOE = register("wernerite_hoe", p -> new MineralToolFactory.Hoe(MineralColor.WERNERITE, p));

    public static final DeferredItem<HammerItem> AUTUNITE_HAMMER = register("autunite_hammer", AutuniteHammerItem::new);
    public static final DeferredItem<HammerItem> SCHEELITE_HAMMER = register("scheelite_hammer", ScheeliteHammerItem::new);
    public static final DeferredItem<HammerItem> AGRELLITE_HAMMER = register("agrellite_hammer", AgrelliteHammerItem::new);
    public static final DeferredItem<HammerItem> WERNERITE_HAMMER = register("wernerite_hammer", WerneriteHammerItem::new);
    public static final DeferredItem<HammerItem> FLUONETHERITE_HAMMER = register("fluonetherite_hammer", FluonetheriteHammerItem::new);

    // Paxels (Pickaxe + Axe + Shovel)
    public static final DeferredItem<PaxelItem> AUTUNITE_PAXEL = register("autunite_paxel", p -> new PaxelItem(MineralColor.AUTUNITE, p));
    public static final DeferredItem<PaxelItem> WERNERITE_PAXEL = register("wernerite_paxel", p -> new PaxelItem(MineralColor.WERNERITE, p));
    public static final DeferredItem<PaxelItem> SCHEELITE_PAXEL = register("scheelite_paxel", p -> new PaxelItem(MineralColor.SCHEELITE, p));
    public static final DeferredItem<PaxelItem> AGRELLITE_PAXEL = register("agrellite_paxel", p -> new PaxelItem(MineralColor.AGRELLITE, p));

    // Shaxes (Shovel + Axe)
    public static final DeferredItem<ShaxeItem> AUTUNITE_SHAXE = register("autunite_shaxe", p -> new ShaxeItem(MineralColor.AUTUNITE, p));
    public static final DeferredItem<ShaxeItem> WERNERITE_SHAXE = register("wernerite_shaxe", p -> new ShaxeItem(MineralColor.WERNERITE, p));
    public static final DeferredItem<ShaxeItem> SCHEELITE_SHAXE = register("scheelite_shaxe", p -> new ShaxeItem(MineralColor.SCHEELITE, p));
    public static final DeferredItem<ShaxeItem> AGRELLITE_SHAXE = register("agrellite_shaxe", p -> new ShaxeItem(MineralColor.AGRELLITE, p));

    // Pickaxe+ (Pickaxe + Axe)
    public static final DeferredItem<PickaxePlusItem> AUTUNITE_PICKAXE_PLUS = register("autunite_pickaxe_plus", p -> new PickaxePlusItem(MineralColor.AUTUNITE, p));
    public static final DeferredItem<PickaxePlusItem> WERNERITE_PICKAXE_PLUS = register("wernerite_pickaxe_plus", p -> new PickaxePlusItem(MineralColor.WERNERITE, p));
    public static final DeferredItem<PickaxePlusItem> SCHEELITE_PICKAXE_PLUS = register("scheelite_pickaxe_plus", p -> new PickaxePlusItem(MineralColor.SCHEELITE, p));
    public static final DeferredItem<PickaxePlusItem> AGRELLITE_PICKAXE_PLUS = register("agrellite_pickaxe_plus", p -> new PickaxePlusItem(MineralColor.AGRELLITE, p));

    // Pickovels (Pickaxe + Shovel)
    public static final DeferredItem<PickovelItem> AUTUNITE_PICKOVEL = register("autunite_pickovel", p -> new PickovelItem(MineralColor.AUTUNITE, p));
    public static final DeferredItem<PickovelItem> WERNERITE_PICKOVEL = register("wernerite_pickovel", p -> new PickovelItem(MineralColor.WERNERITE, p));
    public static final DeferredItem<PickovelItem> SCHEELITE_PICKOVEL = register("scheelite_pickovel", p -> new PickovelItem(MineralColor.SCHEELITE, p));
    public static final DeferredItem<PickovelItem> AGRELLITE_PICKOVEL = register("agrellite_pickovel", p -> new PickovelItem(MineralColor.AGRELLITE, p));

    public static final DeferredItem<BowItem> FLUORESCENT_BOW = register("fluorescent_bow", FluorescentBowItem::new);

    //Knifes
    public static final DeferredItem<SwordItem> AUTUNITE_KNIFE = register("autunite_knife", p -> new MineralToolFactory.Knife(MineralColor.AUTUNITE, p));
    public static final DeferredItem<SwordItem> SCHEELITE_KNIFE = register("scheelite_knife", p -> new MineralToolFactory.Knife(MineralColor.SCHEELITE, p));
    public static final DeferredItem<SwordItem> AGRELLITE_KNIFE = register("agrellite_knife", p -> new MineralToolFactory.Knife(MineralColor.AGRELLITE, p));
    public static final DeferredItem<SwordItem> WERNERITE_KNIFE = register("wernerite_knife", p -> new MineralToolFactory.Knife(MineralColor.WERNERITE, p));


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

    public static final DeferredItem<Item> FLUORESCENT_TORCH = register("fluorescent_torch", p -> new StandingAndWallBlockItem(ModBlocks.FLUORESCENT_TORCH.get(), ModBlocks.FLUORESCENT_WALL_TORCH.get(), Direction.DOWN, p));

    public static final DeferredItem<Item> QUOLL_SPAWN_EGG = register("quoll_spawn_egg", p -> new SpawnEggItem(ModEntities.QUOLL.get(), p));

    public static final DeferredItem<BucketItem> FLUORESCENT_WATER_BUCKET = register("fluorescent_water_bucket", FluorescentWaterBucketItem::new);

    // UPGRADES
    public static final DeferredItem<Item> SPEED_UPGRADE= register("speed_upgrade", SpeedUpgrade::new);
    public static final DeferredItem<Item> EFFICIENCY_UPGRADE= register("efficiency_upgrade", EfficiencyUpgrade::new);
    public static final DeferredItem<Item> CAPACITY_UPGRADE= register("capacity_upgrade", CapacityUpgrade::new);
    public static final DeferredItem<Item> REDSTONE_UPGRADE= register("redstone_upgrade", RedstoneUpgrade::new);


    private static <I extends Item> DeferredItem<I> register(String name, Function<Item.Properties, ? extends I> supplier) {
        return ITEMS.registerItem(name, supplier, new Item.Properties());
    }
}
