package com.zhuul.fluorescentthings;

import com.zhuul.fluorescentthings.gui.ModMenuTypes;
import com.zhuul.fluorescentthings.init.*;
import com.zhuul.fluorescentthings.loot.ModLootConditions;
import com.zhuul.fluorescentthings.loot.ModLootModifiers;
import com.zhuul.fluorescentthings.particle.ModParticles;
import com.zhuul.fluorescentthings.villager.ModVillagers;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;
import com.zhuul.fluorescentthings.common.SeasonalEvents;
import com.zhuul.fluorescentthings.component.ModDataComponents;
import com.zhuul.fluorescentthings.effect.ModEffects;
import com.zhuul.fluorescentthings.enchantment.ModEnchantmentEffects;
import com.zhuul.fluorescentthings.gui.ModTabs;
import com.zhuul.fluorescentthings.potion.ModPotions;
import com.zhuul.fluorescentthings.recipe.ModRecipeSerializers;
import com.zhuul.fluorescentthings.sound.ModSounds;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;


// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(FluorescentThings.MOD_ID) //Defines this class as the Entrypoint for the mod
public class FluorescentThings {

    public static final String MOD_ID = "fluorescentthings"; // Define mod id in a common place for everything to reference
    private static final Logger LOGGER = LogUtils.getLogger(); // Directly reference a slf4j logger

    // The constructor for the mod class is the first code that is run when your mod is loaded.
    // FML will recognize some parameter types like IEventBus or ModContainer and pass them in automatically.
    public FluorescentThings(IEventBus modEventBus, ModContainer modContainer) {
        // Register our mod's ModConfigSpec so that FML can create and load the config file for us
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);

        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);

        // Register the Deferred Register to the mod event bus so tabs get registered
        ModTabs.REGISTRY.register(modEventBus);
        ModFluids.FLUID_TYPES.register(modEventBus);
        ModFluids.FLUIDS.register(modEventBus);
        ModEntities.register(modEventBus);
        ModBlocks.BLOCKS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        ModBlockEntities.register(modEventBus);
        ModDataComponents.register(modEventBus);
        ModSounds.register(modEventBus);
        ModEffects.register(modEventBus);
        ModPotions.register(modEventBus);
        ModVillagers.register(modEventBus);
        ModEnchantmentEffects.register(modEventBus);
        ModRecipeSerializers.register(modEventBus);
        ModParticles.register(modEventBus);
        ModLootModifiers.register(modEventBus);
        ModLootConditions.register(modEventBus);
        ModMenuTypes.register(modEventBus);
        ModCapabilities.register(modEventBus);

        // Register ourselves for server and other game events we are interested in.
        // Note that this is necessary if and only if we want *this* class (ExampleMod) to respond directly to events.
//        NeoForge.EVENT_BUS.register(this);

        //If you want to specifically register an event handler class, you can do so like this:
        //NeoForge.EVENT_BUS.register(new EventHandler());

    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        LOGGER.info(">> Fluorescent Things SETUP <<");

        LOGGER.info("Default light level for fluorescent blocks set to "+ Config.DEFAULT_LIGHT_LEVEL.get());

        if (Config.FLUORESCENT_BOW_APPLIES_GLOWING_EFFECT.get()){
            LOGGER.info("Fluorite Bow applies glowing effect");
        }

        if(Config.ENABLE_SEASONAL_EVENTS.get()){
            LOGGER.info("FluorescentThings seasonal events are enabled by config");
            if(SeasonalEvents.isNewYear()){
                LOGGER.info("HAPPY NEW YEAR -- By FluorescentThings mod team");
            }
            if(SeasonalEvents.isChristmas()){
                LOGGER.info("WE WISH YOU A MERRY CHRISTMAS -- By FluorescentThings mod team");
            }
        }else {
            LOGGER.info("FluorescentThings seasonal events are disabled by config");
        }

    }

}
