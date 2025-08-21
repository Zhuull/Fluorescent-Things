package com.zhuul.fluorescentthings;

import com.zhuul.fluorescentthings.component.ModDataComponents;
import com.zhuul.fluorescentthings.gui.ModTabs;
import com.zhuul.fluorescentthings.init.ModBlocks;
import com.zhuul.fluorescentthings.init.ModItems;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;


// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(FluorescentThings.MOD_ID) //Defines this class as the Entrypoint for the mod
public class FluorescentThings {

    public static final String MOD_ID = "fluorescentthings"; // Define mod id in a common place for everything to reference
    public static final int DEFAULT_LIGHT_LEVEL = 10;
    private static final Logger LOGGER = LogUtils.getLogger(); // Directly reference a slf4j logger

    // The constructor for the mod class is the first code that is run when your mod is loaded.
    // FML will recognize some parameter types like IEventBus or ModContainer and pass them in automatically.
    public FluorescentThings(IEventBus modEventBus, ModContainer modContainer) {
        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);

        // Register the Deferred Register to the mod event bus so tabs get registered
        ModTabs.REGISTRY.register(modEventBus);
        ModBlocks.BLOCKS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        ModDataComponents.register(modEventBus);


        // Register ourselves for server and other game events we are interested in.
        // Note that this is necessary if and only if we want *this* class (ExampleMod) to respond directly to events.
//        NeoForge.EVENT_BUS.register(this);

        //If you want to specifically register an event handler class, you can do so like this:
        //NeoForge.EVENT_BUS.register(new EventHandler());

        // Register our mod's ModConfigSpec so that FML can create and load the config file for us
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        // Some common setup code
        LOGGER.info("HELLO FROM COMMON SETUP");

        if (Config.logDirtBlock)
            LOGGER.info("DIRT BLOCK >> {}", BuiltInRegistries.BLOCK.getKey(Blocks.DIRT));

        LOGGER.info(Config.magicNumberIntroduction + Config.magicNumber);

//        Config.items.forEach((item) -> LOGGER.info("ITEM >> {}", item.toString()));
    }

}
