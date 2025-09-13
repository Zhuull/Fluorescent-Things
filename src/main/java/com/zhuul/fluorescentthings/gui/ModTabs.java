package com.zhuul.fluorescentthings.gui;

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

import java.util.List;

@EventBusSubscriber(modid = FluorescentThings.MOD_ID, value = Dist.CLIENT)
public class ModTabs {
    //    private static final Logger LOGGER = LogUtils.getLogger();
    public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, FluorescentThings.MOD_ID);

    private static final List<String> EXCLUDED_BLOCKS = List.of(
            ModBlocks.FLUORESCENT_WALL_TORCH.getRegisteredName(),
            ModBlocks.FLUORESCENT_ATTACHED_MELON_STEM.getRegisteredName(),
            ModBlocks.FLUORESCENT_MELON_STEM.getRegisteredName()
    );

    private static final List<ItemLike> buildingBlocks = List.of(
            ModBlocks.FLUORESCENT_LAMP,
            ModBlocks.FLUORESCENT_STONE,
            ModBlocks.FLUORESCENT_COBBLESTONE,
            ModBlocks.FLUORESCENT_SMOOTH_STONE,
            ModBlocks.FLUORESCENT_BRICKS,
            ModBlocks.FLUORESCENT_CHISELED_BRICKS,
            ModBlocks.GREEN_FLUORITE_BLOCK,
            ModBlocks.BLUE_FLUORITE_BLOCK,
            ModBlocks.PINK_FLUORITE_BLOCK,
            ModBlocks.YELLOW_FLUORITE_BLOCK,
            ModBlocks.FLUONETHERITE_BLOCK,
            ModBlocks.FLUORESCENT_STAIRS,
            ModBlocks.FLUORESCENT_BRICK_SLAB,
            ModBlocks.FLUORESCENT_STONE_PRESSURE_PLATE,
            ModBlocks.FLUORESCENT_STONE_BUTTON,
            ModBlocks.FLUORESCENT_WOODEN_FENCE,
            ModBlocks.FLUORESCENT_WOODEN_FENCE_GATE,
            ModBlocks.FLUORESCENT_BRICK_WALL,
            ModBlocks.GREEN_FLUORESCENT_DOOR,
            ModBlocks.BLUE_FLUORESCENT_DOOR,
            ModBlocks.PINK_FLUORESCENT_DOOR,
            ModBlocks.YELLOW_FLUORESCENT_DOOR,
            ModBlocks.GREEN_FLUORESCENT_TRAPDOOR,
            ModBlocks.BLUE_FLUORESCENT_TRAPDOOR,
            ModBlocks.PINK_FLUORESCENT_TRAPDOOR,
            ModBlocks.YELLOW_FLUORESCENT_TRAPDOOR,
            ModBlocks.FLUORESCENT_SLAB,
            ModBlocks.FLUORESCENT_COBBLESTONE_STAIRS,
            ModBlocks.FLUORESCENT_COBBLESTONE_SLAB,
            ModBlocks.FLUORESCENT_COBBLESTONE_WALL,
            ModBlocks.FLUORESCENT_SMOOTH_STONE_STAIRS,
            ModBlocks.FLUORESCENT_SMOOTH_STONE_SLAB,
            ModBlocks.FLUORESCENT_SMOOTH_STONE_WALL,
            ModBlocks.FLUORESCENT_BRICK_STAIRS,
            ModBlocks.FLUORESCENT_WOOD,
            ModBlocks.FLUORESCENT_PLANKS,
            ModBlocks.FLUORESCENT_WOOD_PRESSURE_PLATE,
            ModBlocks.FLUORESCENT_WOOD_BUTTON,
            ModBlocks.FLUORESCENT_WOOD_STAIRS,
            ModBlocks.FLUORESCENT_WOOD_SLAB

    );

    private static final List<ItemLike> COLORED_BLOCKS_LIST = List.of(
    );

    private static final List<ItemLike> NATURAL_BLOCKS_LIST = List.of(
            ModBlocks.GREEN_FLUORITE_ORE,
            ModBlocks.BLUE_FLUORITE_ORE,
            ModBlocks.PINK_FLUORITE_ORE,
            ModBlocks.YELLOW_FLUORITE_ORE,
            ModBlocks.GREEN_DEEPSLATE_FLUORITE_ORE,
            ModBlocks.BLUE_DEEPSLATE_FLUORITE_ORE,
            ModBlocks.PINK_DEEPSLATE_FLUORITE_ORE,
            ModBlocks.YELLOW_DEEPSLATE_FLUORITE_ORE,
            ModBlocks.FLUORESCENT_MELON,
            ModItems.FLUORESCENT_MELON_SEEDS
    );

    private static final List<ItemLike> FUNCTIONAL_BLOCKS_LIST = List.of(
            ModBlocks.FLUORESCENT_TORCH
    );

    private static final List<ItemLike> REDSTONE_BLOCKS_LIST = List.of(
    );

    private static final List<ItemLike> TOOLS_BLOCKS_LIST = List.of(
            ModItems.FLUORITE_CHISEL,
            ModItems.FLUORITE_PICKAXE,
            ModItems.FLUORITE_SHOVEL,
            ModItems.FLUORITE_HOE,
            ModItems.FLUORITE_AXE,
            ModItems.FLUORITE_HAMER,
            ModItems.FLUORITE_NETHERITE_HAMER
    );

    private static final List<ItemLike> COMBAT_BLOCKS_LIST = List.of(
            ModItems.FLUORITE_SWORD,
            ModItems.FLUORITE_AXE,
            ModItems.GREEN_FLUORITE_HELMET,
            ModItems.GREEN_FLUORITE_CHESTPLATE,
            ModItems.GREEN_FLUORITE_LEGGINGS,
            ModItems.GREEN_FLUORITE_BOOTS,
            ModItems.BLUE_FLUORITE_HELMET,
            ModItems.BLUE_FLUORITE_CHESTPLATE,
            ModItems.BLUE_FLUORITE_LEGGINGS,
            ModItems.BLUE_FLUORITE_BOOTS,
            ModItems.PINK_FLUORITE_HELMET,
            ModItems.PINK_FLUORITE_CHESTPLATE,
            ModItems.PINK_FLUORITE_LEGGINGS,
            ModItems.PINK_FLUORITE_BOOTS,
            ModItems.YELLOW_FLUORITE_HELMET,
            ModItems.YELLOW_FLUORITE_CHESTPLATE,
            ModItems.YELLOW_FLUORITE_LEGGINGS,
            ModItems.YELLOW_FLUORITE_BOOTS,
            ModItems.FLUONETHERITE_HELMET,
            ModItems.FLUONETHERITE_CHESTPLATE,
            ModItems.FLUONETHERITE_LEGGINGS,
            ModItems.FLUONETHERITE_BOOTS,
            ModItems.FLUORITE_HORSE_ARMOR,
            ModItems.FLUORITE_SMITHING_TEMPLATE,
            ModItems.FLUORITE_BOW
    );

    private static final List<ItemLike> FOOD_BLOCKS_LIST = List.of(
            ModItems.FLUORESCENT_STEAK,
            ModItems.FLUORESCENT_COOKED_STEAK,
            ModItems.FLUORESCENT_BREAD,
            ModItems.FLUORESCENT_MELON_SLICE
    );

    private static final List<ItemLike> INGREDIENTS_BLOCKS_LIST = List.of(
            ModItems.GREEN_FLUORITE_DUST,
            ModItems.BLUE_FLUORITE_DUST,
            ModItems.PINK_FLUORITE_DUST,
            ModItems.YELLOW_FLUORITE_DUST,
            ModItems.GREEN_FLUORITE_GEM,
            ModItems.BLUE_FLUORITE_GEM,
            ModItems.PINK_FLUORITE_GEM,
            ModItems.YELLOW_FLUORITE_GEM,
            ModItems.FLUORESCENT_COAL,
            ModItems.FLUONETHERITE_INGOT,
            ModItems.FLUORITE_SMITHING_TEMPLATE
    );

    private static final List<ItemLike> SPAWN_EGGS_BLOCKS_LIST = List.of(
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
