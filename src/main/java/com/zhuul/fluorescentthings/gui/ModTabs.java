package com.zhuul.fluorescentthings.gui;

import com.mojang.logging.LogUtils;
import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.init.ModBlocks;
import com.zhuul.fluorescentthings.init.ModItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.slf4j.Logger;

@EventBusSubscriber(modid = FluorescentThings.MOD_ID, value = Dist.CLIENT)
public class ModTabs {
    private static final Logger LOGGER = LogUtils.getLogger();
    public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, FluorescentThings.MOD_ID);

    //TODO: use a constant array of items ?

    // Creates a creative tab with the id "fluorescentthings:fluorescentthings_tab" for the example items, that is placed after the combat tab
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> TAB = REGISTRY.register("fluorescentthings_tab", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.fluorescentthings")) //The language key for the title of your CreativeModeTab
            .withTabsBefore(CreativeModeTabs.COMBAT)
            .icon(() -> new ItemStack(ModBlocks.FLUORESCENT_BRICKS))
            .displayItems((parameters, output) -> {
                output.accept(ModBlocks.FLUORESCENT_LAMP.get());
                output.accept(ModBlocks.FLUORESCENT_STONE.get());
                output.accept(ModBlocks.FLUORESCENT_COBBLESTONE.get());
                output.accept(ModBlocks.FLUORESCENT_SMOOTH_STONE.get());
                output.accept(ModBlocks.FLUORESCENT_BRICKS.get());
                output.accept(ModBlocks.FLUORESCENT_CHISELED_BRICKS.get());
                output.accept(ModItems.FLUORESCENT_STEAK.get());
                output.accept(ModItems.FLUORESCENT_COOKED_STEAK.get());
                output.accept(ModItems.FLUORESCENT_BREAD.get());
                output.accept(ModItems.FLUORITE_GEM.get());
                output.accept(ModItems.FLUORITE_DUST.get());
                output.accept(ModBlocks.FLUORITE_ORE.get());
                output.accept(ModBlocks.DEEPSLATE_FLUORITE_ORE.get());
                output.accept(ModBlocks.FLUORITE_BLOCK.get());
                output.accept(ModItems.FLUORITE_CHISEL.get());
                output.accept(ModItems.FLUORESCENT_WATER.get());
                output.accept(ModItems.FLUORESCENT_COAL.get());
                output.accept(ModBlocks.FLUORESCENT_TORCH.get());
            }).build());

    // Add the example block items to the building blocks tab
    @SubscribeEvent
    private static void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {
            event.accept(ModBlocks.FLUORESCENT_LAMP);
            event.accept(ModBlocks.FLUORESCENT_STONE);
            event.accept(ModBlocks.FLUORESCENT_COBBLESTONE);
            event.accept(ModBlocks.FLUORESCENT_SMOOTH_STONE);
            event.accept(ModBlocks.FLUORESCENT_BRICKS);
            event.accept(ModBlocks.FLUORESCENT_CHISELED_BRICKS);
            event.accept(ModBlocks.FLUORITE_ORE);
            event.accept(ModBlocks.DEEPSLATE_FLUORITE_ORE);
            event.accept(ModBlocks.FLUORITE_BLOCK);
        }

        if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            event.accept(ModItems.FLUORITE_CHISEL);
            event.accept(ModBlocks.FLUORESCENT_TORCH);
        }

        if (event.getTabKey() == CreativeModeTabs.FOOD_AND_DRINKS) {
            event.accept(ModItems.FLUORESCENT_STEAK);
            event.accept(ModItems.FLUORESCENT_COOKED_STEAK);
            event.accept(ModItems.FLUORESCENT_BREAD);
            event.accept(ModItems.FLUORESCENT_WATER);
        }

        if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            event.accept(ModItems.FLUORITE_DUST);
            event.accept(ModItems.FLUORITE_GEM);
            event.accept(ModItems.FLUORESCENT_COAL);
        }
    }

}
