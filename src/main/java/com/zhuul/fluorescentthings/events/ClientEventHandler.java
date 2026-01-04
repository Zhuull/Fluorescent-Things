package com.zhuul.fluorescentthings.events;

import com.zhuul.fluorescentthings.entity.client.quoll.QuollRenderer;
import com.zhuul.fluorescentthings.entity.client.knife.KnifeProjectileRenderer;
import com.zhuul.fluorescentthings.init.ModEntities;
import com.zhuul.fluorescentthings.utils.MineralColor;
import net.minecraft.client.renderer.entity.EntityRenderers;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;
import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.init.ModBlocks;
import com.zhuul.fluorescentthings.init.ModItems;

import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.ComputeFovModifierEvent;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;

// You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
@EventBusSubscriber(modid = FluorescentThings.MOD_ID, value = Dist.CLIENT)
public class ClientEventHandler {

    private static final Logger LOGGER = LogUtils.getLogger();

    @SubscribeEvent
    public static void onComputeFovModifierEvent(ComputeFovModifierEvent event) {
        //Adjust FOV on using a FLUORESCENT_BOW
        if (event.getPlayer().isUsingItem() && event.getPlayer().getUseItem().getItem() == ModItems.FLUORESCENT_BOW.get()) {
            float fovModifier = 1f;
            int ticksUsingItem = event.getPlayer().getTicksUsingItem();
            float deltaTicks = (float) ticksUsingItem / 20f; // divide by 20 ticks = 1 second
            if (deltaTicks > 1f) {
                deltaTicks = 1f;
            } else {
                deltaTicks *= deltaTicks;
            }
            fovModifier *= 1f - deltaTicks * 0.15f;
            event.setNewFovModifier(fovModifier);
        }
    }

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        // Configure render types for blocks with transparency
        // Note: Even though setRenderLayer is deprecated, it still works for now
        // This is the simplest way to set cutout render type for transparency
        // but the best way to do it is to Set your render type in your block model's JSON (eg. "render_type": "cutout")
        event.enqueueWork(() -> {
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.AUTUNITE_DOOR.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.SCHEELITE_DOOR.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.AGRELLITE_DOOR.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.WERNERITE_DOOR.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.AUTUNITE_TRAPDOOR.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.SCHEELITE_TRAPDOOR.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.AGRELLITE_TRAPDOOR.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.WERNERITE_TRAPDOOR.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.FLUORESCENT_MELON_STEM.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.FLUORESCENT_ATTACHED_MELON_STEM.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.AUTUNITE_FLUORESCENT_GLASS.get(), RenderType.translucent());
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.AGRELLITE_FLUORESCENT_GLASS.get(), RenderType.translucent());
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.SCHEELITE_FLUORESCENT_GLASS.get(), RenderType.translucent());
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.WERNERITE_FLUORESCENT_GLASS.get(), RenderType.translucent());
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.AUTUNITE_FLUORESCENT_GLASS_PANE.get(), RenderType.translucent());
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.AGRELLITE_FLUORESCENT_GLASS_PANE.get(), RenderType.translucent());
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.SCHEELITE_FLUORESCENT_GLASS_PANE.get(), RenderType.translucent());
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.WERNERITE_FLUORESCENT_GLASS_PANE.get(), RenderType.translucent());
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.FLUORESCENT_WHEAT.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.FLUORESCENT_BERRY_BUSH.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.FLUORESCENT_LEAVES.get(), RenderType.cutoutMipped());
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.FLUORESCENT_SAPLING.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.PHOTONFARM_LENS.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.ADVANCED_PHOTONFARM_LENS.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.AUTO_ADVANCED_PHOTONFARM_LENS.get(), RenderType.cutout());
        });

        EntityRenderers.register(ModEntities.QUOLL.get(), QuollRenderer::new);
        EntityRenderers.register(ModEntities.AUTUNITE_KNIFE.get(), c -> new KnifeProjectileRenderer(MineralColor.AUTUNITE, c));
        EntityRenderers.register(ModEntities.WERNERITE_KNIFE.get(), c -> new KnifeProjectileRenderer(MineralColor.WERNERITE, c));
        EntityRenderers.register(ModEntities.SCHEELITE_KNIFE.get(), c -> new KnifeProjectileRenderer(MineralColor.SCHEELITE, c));
        EntityRenderers.register(ModEntities.AGRELLITE_KNIFE.get(), c -> new KnifeProjectileRenderer(MineralColor.AGRELLITE, c));

    }

    @SubscribeEvent
    public static void onRegisterBlockColors(RegisterColorHandlersEvent.Block event) {
        // Register color handlers for fluorescent melon stems
        // This mimics the vanilla melon stem coloration behavior
        event.register((state, level, pos, tintIndex) -> {
            int age = state.getValue(BlockStateProperties.AGE_7); // Get the age property from the block state (0-7)
            // RGB values for interpolation
            int startR = 0xa2;
            int startG = 0xfe;
            int startB = 0xa8;
            int endR = 0x4a;
            int endG = 0xff;
            int endB = 0x52;
            // Interpolate between start and end colors based on age
            float progress = age / 7.0f;
            int r = (int) (startR + (endR - startR) * progress);
            int g = (int) (startG + (endG - startG) * progress);
            int b = (int) (startB + (endB - startB) * progress);
            return (r << 16) | (g << 8) | b;
        }, ModBlocks.FLUORESCENT_MELON_STEM.get());
        event.register((state, level, pos, tintIndex) -> 0x00ff88, ModBlocks.FLUORESCENT_ATTACHED_MELON_STEM.get());
    }
}
