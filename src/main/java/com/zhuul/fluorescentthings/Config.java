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
            .defineInRange("fluorescentWaterFluoDuration", 100, 20, 6000);

    public static final ModConfigSpec.BooleanValue ENTITY_WITH_FLUO_EFFECT_DROP_FLUO_MEAT = builder
            .comment("Whether entities dying with the 'Fluo' effect active, should drop fluorescent vairiant of their meat.")
            .define("EntityDropFluoMeat", true);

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
