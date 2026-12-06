package com.zhuul.fluorescentthings;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.neoforge.common.ModConfigSpec;

@EventBusSubscriber(modid = FluorescentThings.MOD_ID)
public class Config {
    private static final ModConfigSpec.Builder builder = new ModConfigSpec.Builder();

    public static final ModConfigSpec.IntValue DEFAULT_LIGHT_LEVEL = builder
            .comment("The amount of light emitted by fluorescent blocks by default between 0 (no lights) to 16 (bright)",
                    "Note: This is the default value, but it does not mean that all blocks will have this exact brightness.",
                    "Some blocks have fixed values (torches, lamps), others use ratios (e.g., 75% of this value).")
            .defineInRange("defaultLightLevel", 10, 0, 16);

    // Mineral Farmland Growth Boost Settings
    public static final ModConfigSpec.BooleanValue FARMLAND_GROWTH_BOOST_ENABLED = builder
            .comment("Enable or disable the growth boost feature for mineral farmlands.",
                    "When disabled, all mineral farmlands will behave like regular farmlands (no growth bonus).")
            .define("farmlandGrowthBoostEnabled", true);

    public static final ModConfigSpec.BooleanValue ENABLE_SEASONAL_EVENTS = builder
            .comment("Enable or disable the seasonal events like the christmas ester egg.")
            .define("enableSeasonalEvents", true);

    public static final ModConfigSpec.IntValue AUTUNITE_FARMLAND_BONUS_TICKS = builder
            .comment("Number of bonus growth ticks for Autunite Farmland (0-100).",
                    "Default: 1 (x2 growth speed - crops grow in ~15min instead of ~30min)")
            .defineInRange("autuniteFarmlandBonusTicks", 1, 0, 100);

    public static final ModConfigSpec.IntValue WERNERITE_FARMLAND_BONUS_TICKS = builder
            .comment("Number of bonus growth ticks for Wernerite Farmland (0-100).",
                    "Default: 1 (x2 growth speed - crops grow in ~15min instead of ~30min)")
            .defineInRange("werneriteFarmlandBonusTicks", 1, 0, 100);

    public static final ModConfigSpec.IntValue SCHEELITE_FARMLAND_BONUS_TICKS = builder
            .comment("Number of bonus growth ticks for Scheelite Farmland (0-100).",
                    "Default: 5 (x6 growth speed - crops grow in ~5min)")
            .defineInRange("scheeliteFarmlandBonusTicks", 5, 0, 100);

    public static final ModConfigSpec.IntValue AGRELLITE_FARMLAND_BONUS_TICKS = builder
            .comment("Number of bonus growth ticks for Agrellite Farmland (0-100).",
                    "Default: 11 (x12 growth speed - crops grow in ~2.5min)")
            .defineInRange("agrelliteFarmlandBonusTicks", 11, 0, 100);

    public static final ModConfigSpec.IntValue FLUORESCENT_FARMLAND_TICK_INTERVAL = builder
            .comment("Tick interval for Fluorescent (Fluonetherite) Farmland growth (1-1200). Crops grow 1 stage every X ticks. Default: 30 (1 stage per 1.5seconds).",
                    "Lower values = faster growth. Set to 1 for instant growth per tick.")
            .defineInRange("fluorescentFarmlandTickInterval", 20, 1, 1200);

    public static final ModConfigSpec.IntValue LENS_TICK_INTERVAL = builder
            .comment("Base tick interval for Lens block crop growth (1-1200). Crops grow 1 stage every X ticks at 100% light efficiency.",
                    "This value is adjusted dynamically based on ambient light (block light + sky light).",
                    "At 100% light (day with clear sky), uses this value. At 50% light, uses 2x this value, etc.",
                    "Default: 100 (1 stage per 5 seconds at full light)")
            .defineInRange("lensTickInterval", 100, 1, 1200);

    public static final ModConfigSpec.BooleanValue FLUORESCENT_BOW_APPLIES_GLOWING_EFFECT = builder
            .comment("Whether the Fluorescent Bow should apply the glowing effect on arrows")
            .define("fluorescentBowGlowingEffect", true);

    public static final ModConfigSpec.BooleanValue FLUORESCENT_WATER_APPLIES_FLUO_EFFECT = builder
            .comment("Whether entities swimming in Fluorescent Water should receive the Fluo effect")
            .define("fluorescentWaterFluoEffect", true);

    public static final ModConfigSpec.IntValue FLUORESCENT_WATER_FLUO_DURATION = builder
            .comment("Duration in ticks of the Fluo effect applied by Fluorescent Water (20 ticks = 1 second).",
                    "This is refreshed while in the water, so it acts as the remaining duration after leaving.",
                    "Default: 100 (5 seconds)")
            .defineInRange("fluorescentWaterFluoDuration", 100, 20, Integer.MAX_VALUE);

    public static final ModConfigSpec.BooleanValue ENTITY_WITH_FLUO_EFFECT_DROP_FLUO_MEAT = builder
            .comment("Whether entities dying with the 'Fluo' effect active, should drop fluorescent vairiant of their meat.")
            .define("EntityDropFluoMeat", true);

    public static final ModConfigSpec.IntValue PULVERIZER_DEFAULT_PROCESSING_TIME = builder
            .comment("Default processing time (in ticks) for a Pulverizer recipe that does not specify its own duration.",
                    "note : Each recipe can override this value, so it applies only on recipe that are using the default value without overriding it.",
                    "Default: 70 (3.5 seconds)")
            .defineInRange("pulverizerDefaultProcessingTime", 70, 1, 2000);

    public static final ModConfigSpec.IntValue PULVERIZER_BASE_ENERGY_PER_TICK = builder
            .comment("Base energy consumption (RF/tick) of the Pulverizer when running without any upgrade.")
            .defineInRange("pulverizerBaseEnergyPerTick", 20, 0, Integer.MAX_VALUE);

    public static final ModConfigSpec.IntValue MAX_SPEED_UPGRADE = builder
            .comment("Maximum number of Speed Upgrades that can fit in a machine's Speed slot.",
                    "Warning : Increasing this value only gives finer control over the upgrades but does NOT increase the maximum achievable speed")
            .defineInRange("maxSpeedUpgrades", 4, 1, 100);

    public static final ModConfigSpec.IntValue MAX_EFFICIENCY_UPGRADE = builder
            .comment("Maximum number of Efficiency Upgrades that can fit in a machine's Efficiency slot")
            .defineInRange("maxEfficiencyUpgrades", 4, 1, 100);

    public static final ModConfigSpec.IntValue MAX_CAPACITY_UPGRADE = builder
            .comment("Maximum number of Capacity Upgrades that can fit in a machine's Capacity slot")
            .defineInRange("maxCapacityUpgrades", 4, 1, 100);

    public static final ModConfigSpec.DoubleValue MACHINE_UPGRADE_MULTIPLIER = builder
            .comment("Controls how powerful upgrades are at maximum stack.",
                    "Lower values = stronger upgrades and higher peak energy draw. The total energy per operation stays roughly constant",
                    "Default: 10.0 (machine runs 10x faster at max speed and pulls 10x RF/tick).",
                    "Example : with a value of 1 processingTime is divided by 100 and RF/tick is multiplied by 100")
            .defineInRange("machineUpgradeMultiplier", 10.0, 1.0, 100.0);

    public static final ModConfigSpec.IntValue MACHINE_BASE_ENERGY_CAPACITY = builder
            .comment("Internal energy buffer (RF) of the machines when running without any upgrade.")
            .defineInRange("pulverizerBaseEnergyCapacity", 10000, 1, Integer.MAX_VALUE);

    public static final ModConfigSpec.IntValue MACHINE_BASE_ENERGY_MAX_RECEIVE = builder
            .comment("Maximum energy transfer rate (RF/tick) the machines can accept from external sources")
            .defineInRange("pulverizerBaseEnergyMaxReceive", 256, 1, Integer.MAX_VALUE);

    public static final ModConfigSpec.BooleanValue MACHINE_AUTO_OUTPUT_ENABLED = builder
            .comment("Activate the auto-output toggle in the machines")
            .define("machineAutoOutputEnabled", true);

    public static final ModConfigSpec.BooleanValue MACHINE_AUTO_INPUT_ENABLED = builder
            .comment("Activate the auto-input toggle in the machines")
            .define("machineAutoInputEnabled", true);

    public static final ModConfigSpec.BooleanValue SMELTER_FLUX_ENABLED = builder
            .comment("Enable or disable the flux multiplier of the Fluorite Smelter.",
                    "When disabled, the smelter works 1:1 like a regular furnace and never consumes flux.",
                    "The multiplier and consumption of each flux are defined in the data map 'fluorescentthings:smelter_flux' (editable by datapack).")
            .define("smelterFluxEnabled", true);

    public static final ModConfigSpec.IntValue SMELTER_BASE_ENERGY_PER_TICK = builder
            .comment("Base energy consumption (RF/tick) of the Fluorite Smelter when running on RF without any upgrade.",
                    "Default: 10 (2000 RF per item for a 200 ticks recipe)")
            .defineInRange("smelterBaseEnergyPerTick", 10, 0, Integer.MAX_VALUE);


    public static final ModConfigSpec SPEC = builder.build();

    private static boolean validateItemName(final Object obj) {
        return obj instanceof String itemName && BuiltInRegistries.ITEM.containsKey(ResourceLocation.parse(itemName));
    }

    @SubscribeEvent
    static void onLoad(final ModConfigEvent event) {
        // convert the list of strings into a set of items
//        items = ITEM_STRINGS.get().stream()
//                .map(itemName -> BuiltInRegistries.ITEM.getValue(ResourceLocation.parse(itemName)))
//                .collect(Collectors.toSet());
    }
}
