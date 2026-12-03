package com.zhuul.fluorescentthings.gui;

import java.util.List;

import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.init.ModBlocks;
import com.zhuul.fluorescentthings.init.ModItems;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

@EventBusSubscriber(modid = FluorescentThings.MOD_ID, value = Dist.CLIENT)
public class ModTabs {
    //    private static final Logger LOGGER = LogUtils.getLogger();
    public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, FluorescentThings.MOD_ID);

    private static final List<String> EXCLUDED_BLOCKS = List.of(
            ModBlocks.FLUORESCENT_WALL_TORCH.getRegisteredName(),
            ModBlocks.FLUORESCENT_ATTACHED_MELON_STEM.getRegisteredName(),
            ModBlocks.FLUORESCENT_MELON_STEM.getRegisteredName(),
            ModBlocks.FLUORESCENT_BERRY_BUSH.getRegisteredName(),
            ModBlocks.FLUORESCENT_WATER.getRegisteredName()
    );

    private static final List<ItemLike> buildingBlocks = List.of(
            ModBlocks.FLUORESCENT_LAMP,
            ModBlocks.FLUORESCENT_STONE,
            ModBlocks.FLUORESCENT_COBBLESTONE,
            ModBlocks.FLUORESCENT_SMOOTH_STONE,
            ModBlocks.FLUORESCENT_BRICKS,
            ModBlocks.FLUORESCENT_CHISELED_BRICKS,
            ModBlocks.AUTUNITE_BLOCK,
            ModBlocks.SCHEELITE_BLOCK,
            ModBlocks.AGRELLITE_BLOCK,
            ModBlocks.WERNERITE_BLOCK,
            ModBlocks.RAINBOW_FLUORITE_BLOCK,
            ModBlocks.FLUONETHERITE_BLOCK,
            ModBlocks.FLUORESCENT_STAIRS,
            ModBlocks.FLUORESCENT_BRICK_SLAB,
            ModBlocks.FLUORESCENT_STONE_PRESSURE_PLATE,
            ModBlocks.FLUORESCENT_STONE_BUTTON,
            ModBlocks.FLUORESCENT_WOODEN_FENCE,
            ModBlocks.FLUORESCENT_WOODEN_FENCE_GATE,
            ModBlocks.FLUORESCENT_BRICK_WALL,
            ModBlocks.AUTUNITE_DOOR,
            ModBlocks.SCHEELITE_DOOR,
            ModBlocks.AGRELLITE_DOOR,
            ModBlocks.WERNERITE_DOOR,
            ModBlocks.AUTUNITE_TRAPDOOR,
            ModBlocks.SCHEELITE_TRAPDOOR,
            ModBlocks.AGRELLITE_TRAPDOOR,
            ModBlocks.WERNERITE_TRAPDOOR,
            ModBlocks.FLUORESCENT_SLAB,
            ModBlocks.FLUORESCENT_COBBLESTONE_STAIRS,
            ModBlocks.FLUORESCENT_COBBLESTONE_SLAB,
            ModBlocks.FLUORESCENT_COBBLESTONE_WALL,
            ModBlocks.FLUORESCENT_SMOOTH_STONE_STAIRS,
            ModBlocks.FLUORESCENT_SMOOTH_STONE_SLAB,
            ModBlocks.FLUORESCENT_SMOOTH_STONE_WALL,
            ModBlocks.FLUORESCENT_BRICK_STAIRS,
            ModBlocks.FLUORESCENT_SAPLING,
            ModBlocks.FLUORESCENT_LEAVES,
            ModBlocks.FLUORESCENT_LOG,
            ModBlocks.FLUORESCENT_STRIPPED_LOG,
            ModBlocks.FLUORESCENT_WOOD,
            ModBlocks.FLUORESCENT_STRIPPED_WOOD,
            ModBlocks.FLUORESCENT_PLANKS,
            ModBlocks.FLUORESCENT_WOOD_PRESSURE_PLATE,
            ModBlocks.FLUORESCENT_WOOD_BUTTON,
            ModBlocks.FLUORESCENT_WOOD_STAIRS,
            ModBlocks.FLUORESCENT_WOOD_SLAB,
            ModBlocks.AUTUNITE_FLUORESCENT_GLASS,
            ModBlocks.AGRELLITE_FLUORESCENT_GLASS,
            ModBlocks.SCHEELITE_FLUORESCENT_GLASS,
            ModBlocks.WERNERITE_FLUORESCENT_GLASS,
            ModBlocks.AUTUNITE_FLUORESCENT_GLASS_PANE,
            ModBlocks.AGRELLITE_FLUORESCENT_GLASS_PANE,
            ModBlocks.SCHEELITE_FLUORESCENT_GLASS_PANE,
            ModBlocks.WERNERITE_FLUORESCENT_GLASS_PANE
    );

    private static final List<ItemLike> COLORED_BLOCKS_LIST = List.of(
    );

    private static final List<ItemLike> NATURAL_BLOCKS_LIST = List.of(
            ModBlocks.AUTUNITE_ORE,
            ModBlocks.SCHEELITE_ORE,
            ModBlocks.AGRELLITE_ORE,
            ModBlocks.WERNERITE_ORE,
            ModBlocks.DEEPSLATE_AUTUNITE_ORE,
            ModBlocks.DEEPSLATE_WERNERITE_ORE,
            ModBlocks.FLUORESCENT_MELON,
            ModItems.FLUORESCENT_MELON_SEEDS,
            ModBlocks.FLUORESCENT_FARMLAND,
            ModBlocks.AUTUNITE_FARMLAND,
            ModBlocks.WERNERITE_FARMLAND,
            ModBlocks.SCHEELITE_FARMLAND,
            ModBlocks.AGRELLITE_FARMLAND,
            ModItems.FLUORESCENT_BERRY,
            ModItems.FLUORESCENT_WHEAT_SEEDS
    );

    private static final List<ItemLike> FUNCTIONAL_BLOCKS_LIST = List.of(
            ModItems.FLUORESCENT_TORCH,
            ModBlocks.PHOTONFARM_LENS,
            ModBlocks.ADVANCED_PHOTONFARM_LENS,
            ModBlocks.AUTO_ADVANCED_PHOTONFARM_LENS,
            ModBlocks.PEDESTAL,
            ModBlocks.PULVERIZER,
            ModBlocks.FLUORITE_SMELTER
    );

    private static final List<ItemLike> REDSTONE_BLOCKS_LIST = List.of(
            ModItems.SPEED_UPGRADE,
            ModItems.CAPACITY_UPGRADE,
            ModItems.EFFICIENCY_UPGRADE,
            ModItems.REDSTONE_UPGRADE
    );

    private static final List<ItemLike> TOOLS_BLOCKS_LIST = List.of(
            ModItems.AUTUNITE_CHISEL,
            ModItems.AUTUNITE_PICKAXE,
            ModItems.SCHEELITE_PICKAXE,
            ModItems.AGRELLITE_PICKAXE,
            ModItems.WERNERITE_PICKAXE,
            ModItems.AUTUNITE_SHOVEL,
            ModItems.SCHEELITE_SHOVEL,
            ModItems.AGRELLITE_SHOVEL,
            ModItems.WERNERITE_SHOVEL,
            ModItems.AUTUNITE_HOE,
            ModItems.SCHEELITE_HOE,
            ModItems.AGRELLITE_HOE,
            ModItems.WERNERITE_HOE,
            ModItems.AUTUNITE_AXE,
            ModItems.SCHEELITE_AXE,
            ModItems.AGRELLITE_AXE,
            ModItems.WERNERITE_AXE,
            ModItems.AUTUNITE_PICKOVEL,
            ModItems.WERNERITE_PICKOVEL,
            ModItems.SCHEELITE_PICKOVEL,
            ModItems.AGRELLITE_PICKOVEL,
            ModItems.AUTUNITE_PICKAXE_PLUS,
            ModItems.WERNERITE_PICKAXE_PLUS,
            ModItems.SCHEELITE_PICKAXE_PLUS,
            ModItems.AGRELLITE_PICKAXE_PLUS,
            ModItems.AUTUNITE_SHAXE,
            ModItems.WERNERITE_SHAXE,
            ModItems.SCHEELITE_SHAXE,
            ModItems.AGRELLITE_SHAXE,
            ModItems.AUTUNITE_PAXEL,
            ModItems.WERNERITE_PAXEL,
            ModItems.SCHEELITE_PAXEL,
            ModItems.AGRELLITE_PAXEL,
            ModItems.AUTUNITE_HAMMER,
            ModItems.SCHEELITE_HAMMER,
            ModItems.AGRELLITE_HAMMER,
            ModItems.WERNERITE_HAMMER,
            ModItems.FLUONETHERITE_HAMMER,
            ModItems.FLUORESCENT_WATER_BUCKET
    );

    private static final List<ItemLike> COMBAT_BLOCKS_LIST = List.of(
            ModItems.AUTUNITE_SWORD,
            ModItems.WERNERITE_SWORD,
            ModItems.SCHEELITE_SWORD,
            ModItems.AGRELLITE_SWORD,
            ModItems.AUTUNITE_KNIFE,
            ModItems.WERNERITE_KNIFE,
            ModItems.SCHEELITE_KNIFE,
            ModItems.AGRELLITE_KNIFE,
            ModItems.AUTUNITE_AXE,
            ModItems.SCHEELITE_AXE,
            ModItems.AGRELLITE_AXE,
            ModItems.WERNERITE_AXE,
            ModItems.AUTUNITE_HELMET,
            ModItems.AUTUNITE_CHESTPLATE,
            ModItems.AUTUNITE_LEGGINGS,
            ModItems.AUTUNITE_BOOTS,
            ModItems.SCHEELITE_HELMET,
            ModItems.SCHEELITE_CHESTPLATE,
            ModItems.SCHEELITE_LEGGINGS,
            ModItems.SCHEELITE_BOOTS,
            ModItems.AGRELLITE_HELMET,
            ModItems.AGRELLITE_CHESTPLATE,
            ModItems.AGRELLITE_LEGGINGS,
            ModItems.AGRELLITE_BOOTS,
            ModItems.WERNERITE_HELMET,
            ModItems.WERNERITE_CHESTPLATE,
            ModItems.WERNERITE_LEGGINGS,
            ModItems.WERNERITE_BOOTS,
            ModItems.FLUONETHERITE_HELMET,
            ModItems.FLUONETHERITE_CHESTPLATE,
            ModItems.FLUONETHERITE_LEGGINGS,
            ModItems.FLUONETHERITE_BOOTS,
            ModItems.AUTUNITE_HORSE_ARMOR,
            ModItems.FLUORESCENT_SMITHING_TEMPLATE,
            ModItems.FLUORESCENT_BOW
    );

    private static final List<ItemLike> FOOD_BLOCKS_LIST = List.of(
            ModItems.FLUORESCENT_STEAK,
            ModItems.FLUORESCENT_COOKED_STEAK,
            ModItems.FLUORESCENT_PORKCHOP,
            ModItems.FLUORESCENT_COOKED_PORKCHOP,
            ModItems.FLUORESCENT_MUTTON,
            ModItems.FLUORESCENT_COOKED_MUTTON,
            ModItems.FLUORESCENT_CHICKEN,
            ModItems.FLUORESCENT_COOKED_CHICKEN,
            ModItems.FLUORESCENT_SALMON,
            ModItems.FLUORESCENT_COOKED_SALMON,
            ModItems.FLUORESCENT_COD,
            ModItems.FLUORESCENT_COOKED_COD,
            ModItems.FLUORESCENT_RABBIT,
            ModItems.FLUORESCENT_COOKED_RABBIT,
            ModItems.FLUORESCENT_BREAD,
            ModItems.FLUORESCENT_APPLE,
            ModItems.FLUORESCENT_MELON_SLICE,
            ModItems.FLUORESCENT_WHEAT,
            ModItems.FLUORESCENT_BERRY
    );

    private static final List<ItemLike> INGREDIENTS_BLOCKS_LIST = List.of(
            ModItems.AUTUNITE_DUST,
            ModItems.SCHEELITE_DUST,
            ModItems.AGRELLITE_DUST,
            ModItems.WERNERITE_DUST,
            ModItems.FLUONETHERITE_DUST,
            ModItems.AUTUNITE_GEM,
            ModItems.SCHEELITE_GEM,
            ModItems.AGRELLITE_GEM,
            ModItems.WERNERITE_GEM,
            ModItems.RAINBOW_FLUORITE_INGOT,
            ModItems.RAINBOW_FLUORITE_NUGGET,
            ModItems.FLUORESCENT_COAL,
            ModItems.FLUONETHERITE_INGOT,
            ModItems.FLUORESCENT_SMITHING_TEMPLATE
    );

    private static final List<ItemLike> SPAWN_EGGS_BLOCKS_LIST = List.of(
            ModItems.QUOLL_SPAWN_EGG
    );

    // Creates a creative tab with the id "fluorescentthings:fluorescentthings_tab" for the example items, that is placed after the combat tab
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> TAB = REGISTRY.register("fluorescentthings_tab", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.fluorescentthings")) //The language key for the title of your CreativeModeTab
            .withTabsBefore(CreativeModeTabs.COMBAT)
            .icon(() -> new ItemStack(ModBlocks.FLUORESCENT_BRICKS))
            .displayItems((parameters, output) -> {
                // automatically get all blocks and items of the mod and ignore excluded ones
                ModBlocks.BLOCKS.getEntries().forEach(b -> {
                    if (!EXCLUDED_BLOCKS.contains(b.getRegisteredName())) output.accept(b.get());
                });
                ModItems.ITEMS.getEntries().forEach(b -> {
                    if (!EXCLUDED_BLOCKS.contains(b.getRegisteredName())) output.accept(b.get());
                });
            }).build());

    @SubscribeEvent
    private static void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {
            for (ItemLike b : buildingBlocks) event.accept(b);
        }
        if (event.getTabKey() == CreativeModeTabs.COLORED_BLOCKS) {
            for (ItemLike b : COLORED_BLOCKS_LIST) event.accept(b);
        }
        if (event.getTabKey() == CreativeModeTabs.NATURAL_BLOCKS) {
            for (ItemLike b : NATURAL_BLOCKS_LIST) event.accept(b);
        }
        if (event.getTabKey() == CreativeModeTabs.FUNCTIONAL_BLOCKS) {
            for (ItemLike b : FUNCTIONAL_BLOCKS_LIST) event.accept(b);
        }
        if (event.getTabKey() == CreativeModeTabs.REDSTONE_BLOCKS) {
            for (ItemLike b : REDSTONE_BLOCKS_LIST) event.accept(b);
        }
        if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            for (ItemLike b : TOOLS_BLOCKS_LIST) event.accept(b);
        }
        if (event.getTabKey() == CreativeModeTabs.COMBAT) {
            for (ItemLike b : COMBAT_BLOCKS_LIST) event.accept(b);
        }
        if (event.getTabKey() == CreativeModeTabs.FOOD_AND_DRINKS) {
            for (ItemLike b : FOOD_BLOCKS_LIST) event.accept(b);
        }
        if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            for (ItemLike b : INGREDIENTS_BLOCKS_LIST) event.accept(b);
        }
        if (event.getTabKey() == CreativeModeTabs.SPAWN_EGGS) {
            for (ItemLike b : SPAWN_EGGS_BLOCKS_LIST) event.accept(b);
        }
    }

}
