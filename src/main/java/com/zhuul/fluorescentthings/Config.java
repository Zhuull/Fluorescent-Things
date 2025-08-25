package com.zhuul.fluorescentthings;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.neoforge.common.ModConfigSpec;
import net.neoforged.neoforge.common.NeoForgeConfig;

// An example config class. This is not required, but it's a good idea to have one to keep your config organized.
// Demonstrates how to use Neo's config APIs
@EventBusSubscriber(modid = FluorescentThings.MOD_ID)
public class Config {
    private static final ModConfigSpec.Builder builder = new ModConfigSpec.Builder();

    public static final ModConfigSpec.BooleanValue FLUORITE_BOW_APPLIES_GLOWING_EFFECT = builder
            .comment("Whether the Fluorite Bow should apply the glowing effect on arrows")
            .define("fluoriteBowGlowingEffect", true);

    public static final ModConfigSpec.IntValue DEFAULT_LIGHT_LEVEL = builder
            .comment("The amount of light emitted by fluorescent blocks by default between 0 (no lights) to 16 (bright)",
                    "Note: This is the default value, but it does not mean that all blocks will have this exact brightness.",
                    "Some blocks have fixed values (torches, lamps), others use ratios (e.g., 75% of the value).")
            .defineInRange("defaultLightLevel", 10, 0, 16);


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
