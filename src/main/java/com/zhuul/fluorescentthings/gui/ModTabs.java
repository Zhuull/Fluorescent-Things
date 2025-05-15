package com.zhuul.fluorescentthings.gui;

import com.mojang.logging.LogUtils;
import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.init.ModItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.slf4j.Logger;

@EventBusSubscriber(modid = FluorescentThings.MOD_ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ModTabs {
    private static final Logger LOGGER = LogUtils.getLogger();
    public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, FluorescentThings.MOD_ID);

    // Creates a creative tab with the id "fluorescentthings:example_tab" for the example item, that is placed after the combat tab
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> TAB = REGISTRY.register("example_tab", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.fluorescentthings")) //The language key for the title of your CreativeModeTab
            .withTabsBefore(CreativeModeTabs.COMBAT)
            .icon(() -> ModItems.FLUORESCENT_BRICK.get().getDefaultInstance())
            .displayItems((parameters, output) -> {
                output.accept(ModItems.FLUORESCENT_LAMP.get());
                output.accept(ModItems.FLUORESCENT_BRICK.get());
                output.accept(ModItems.FLUORESCENT_STEAK.get());
                output.accept(ModItems.FLUORESCENT_BREAD.get());
                output.accept(ModItems.FLUORITE_GEM.get());
                output.accept(ModItems.FLUORITE_DUST.get());
                output.accept(ModItems.FLUORITE_ORE.get());
                output.accept(ModItems.DEEPSLATE_FLUORITE_ORE.get());
                output.accept(ModItems.FLUORITE_BLOCK.get());
            }).build());

    // Add the example block item to the building blocks tab
    @SubscribeEvent
    private static void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {
            event.accept(ModItems.FLUORESCENT_LAMP);
            event.accept(ModItems.FLUORESCENT_BRICK);//TODO: use a constant array of items
            event.accept(ModItems.FLUORITE_ORE);
            event.accept(ModItems.DEEPSLATE_FLUORITE_ORE);
            event.accept(ModItems.FLUORITE_BLOCK);
        }
        if (event.getTabKey() == CreativeModeTabs.FOOD_AND_DRINKS) {
            event.accept(ModItems.FLUORESCENT_STEAK);
            event.accept(ModItems.FLUORESCENT_BREAD);
        }
        if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            event.accept(ModItems.FLUORITE_DUST);
            event.accept(ModItems.FLUORITE_GEM);
        }
    }

}
