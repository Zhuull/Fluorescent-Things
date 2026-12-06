package com.zhuul.fluorescentthings.events;

import com.mojang.blaze3d.shaders.FogShape;
import com.mojang.logging.LogUtils;
import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.blocks.functional.common.MachineLedRenderer;
import com.zhuul.fluorescentthings.blocks.functional.pedestal.PedestalBlockEntityRenderer;
import com.zhuul.fluorescentthings.common.SeasonalEvents;
import com.zhuul.fluorescentthings.common.SeasonalEvents.SeasonType;
import com.zhuul.fluorescentthings.effect.ModEffects;
import com.zhuul.fluorescentthings.entity.client.knife.KnifeProjectileRenderer;
import com.zhuul.fluorescentthings.entity.client.quoll.QuollRenderer;
import com.zhuul.fluorescentthings.gui.ModMenuTypes;
import com.zhuul.fluorescentthings.gui.screen.pedestal.PedestalScreen;
import com.zhuul.fluorescentthings.gui.screen.pulverizer.PulverizerScreen;
import com.zhuul.fluorescentthings.gui.screen.smelter.FluoriteSmelterScreen;
import com.zhuul.fluorescentthings.init.*;
import com.zhuul.fluorescentthings.particle.MineralParticles;
import com.zhuul.fluorescentthings.particle.ModParticles;
import com.zhuul.fluorescentthings.utils.MineralColor;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.FogParameters;
import net.minecraft.client.renderer.FogRenderer;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.ARGB;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.*;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.client.extensions.common.IClientMobEffectExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector4f;
import org.slf4j.Logger;

import java.util.Map;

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
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.FLUORESCENT_WOOD_DOOR.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.AUTUNITE_TRAPDOOR.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.SCHEELITE_TRAPDOOR.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.AGRELLITE_TRAPDOOR.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.WERNERITE_TRAPDOOR.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.FLUORESCENT_WOOD_TRAPDOOR.get(), RenderType.cutout());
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
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.FLUORESCENT_WATER.get(), RenderType.translucent());
            ItemBlockRenderTypes.setRenderLayer(ModFluids.FLUORESCENT_WATER_SOURCE.get(), RenderType.translucent());
            ItemBlockRenderTypes.setRenderLayer(ModFluids.FLUORESCENT_WATER_FLOWING.get(), RenderType.translucent());
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.PEDESTAL.get(), RenderType.cutout());
        });

        EntityRenderers.register(ModEntities.QUOLL.get(), QuollRenderer::new);
        EntityRenderers.register(ModEntities.AUTUNITE_KNIFE.get(), c -> new KnifeProjectileRenderer(MineralColor.AUTUNITE, c));
        EntityRenderers.register(ModEntities.WERNERITE_KNIFE.get(), c -> new KnifeProjectileRenderer(MineralColor.WERNERITE, c));
        EntityRenderers.register(ModEntities.SCHEELITE_KNIFE.get(), c -> new KnifeProjectileRenderer(MineralColor.SCHEELITE, c));
        EntityRenderers.register(ModEntities.AGRELLITE_KNIFE.get(), c -> new KnifeProjectileRenderer(MineralColor.AGRELLITE, c));

    }

    @SubscribeEvent
    public static void onRegisterClientExtensions(RegisterClientExtensionsEvent event) {
        event.registerFluidType(new IClientFluidTypeExtensions() {
            @Override
            public ResourceLocation getStillTexture() {
                //return ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "block/fluorescent_water_still"); // custom texture
                return ResourceLocation.withDefaultNamespace("block/water_still");
            }

            @Override
            public ResourceLocation getFlowingTexture() {
                //return ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "block/fluorescent_water_flow"); // custom texture
                return ResourceLocation.withDefaultNamespace("block/water_flow");
            }

            @Override
            public int getTintColor() {
                return 0xFF62bcbc;
            }

            @Override
            public @Nullable ResourceLocation getRenderOverlayTexture(Minecraft mc) {
                return ResourceLocation.withDefaultNamespace("textures/misc/underwater.png");
            }

            @Override
            public @NotNull Vector4f modifyFogColor(Camera camera, float partialTick, ClientLevel level, int renderDistance, float darkenWorldAmount, Vector4f fluidFogColor) {
                return new Vector4f(0.2f, 0.45f, 0.35f, 1.0f);
            }

            @Override
            public @NotNull FogParameters modifyFogRender(Camera camera, FogRenderer.FogMode mode, float renderDistance, float partialTick, FogParameters fogParameters) {
                return new FogParameters(-2.0f, 24.0f, FogShape.SPHERE,
                        fogParameters.red(), fogParameters.green(), fogParameters.blue(), fogParameters.alpha());
            }
        }, ModFluids.FLUORESCENT_WATER_TYPE.get());

        event.registerMobEffect(new IClientMobEffectExtensions() {
            private static final ResourceLocation FLUO_HALLOWEEN_ICON = ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "textures/mob_effect/fluo_halloween.png");
            private static final Map<SeasonType, ResourceLocation> FLUO_SEASONAL_ICONS = Map.of(
                    SeasonType.HALLOWEEN, ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "textures/mob_effect/fluo_halloween.png"),
                    SeasonType.APRIL_FOOLS, ResourceLocation.withDefaultNamespace("textures/mob_effect/fluo_aprilfools.png")
            );
            @Override
            public boolean renderInventoryIcon(MobEffectInstance instance, AbstractContainerScreen<?> screen, GuiGraphics guiGraphics, int x, int y, int blitOffset) {
                ResourceLocation icon = FLUO_SEASONAL_ICONS.get(SeasonalEvents.getCurrentSeason());
                if (icon == null) return false;
                guiGraphics.blit(RenderType::guiTextured, icon, x, y + 7, 0, 0, 18, 18, 18, 18);
                return true;
            }

            @Override
            public boolean renderGuiIcon(MobEffectInstance instance, Gui gui, GuiGraphics guiGraphics, int x, int y, float z, float alpha) {
                ResourceLocation icon = FLUO_SEASONAL_ICONS.get(SeasonalEvents.getCurrentSeason());
                if (icon == null) return false;
                guiGraphics.blit(RenderType::guiTextured, icon, x + 3, y + 3, 0, 0, 18, 18, 18, 18, ARGB.white(alpha));
                return true;
            }
        }, ModEffects.FLUO_EFFECT);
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

    @SubscribeEvent
    public static void registerParticleFactories(RegisterParticleProvidersEvent event) {
        event.registerSpriteSet(ModParticles.AUTUNITE.get(), MineralParticles.Provider::new);
        event.registerSpriteSet(ModParticles.WERNERITE.get(), MineralParticles.Provider::new);
        event.registerSpriteSet(ModParticles.SCHEELITE.get(), MineralParticles.Provider::new);
        event.registerSpriteSet(ModParticles.AGRELLITE.get(), MineralParticles.Provider::new);
        event.registerSpriteSet(ModParticles.FLUONETHERITE.get(), MineralParticles.Provider::new);
    }

    @SubscribeEvent
    public static void registerBlockEntityRenderer(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(ModBlockEntities.PEDESTAL_BLOCK_ENTITY.get(), PedestalBlockEntityRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.PULVERIZER_BLOCK_ENTITY.get(), MachineLedRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.FLUORITE_SMELTER_BLOCK_ENTITY.get(), MachineLedRenderer::new);
    }

    @SubscribeEvent
    public static void registerScreens(RegisterMenuScreensEvent event) {
        event.register(ModMenuTypes.PEDESTAL_MENU.get(), PedestalScreen::new);
        event.register(ModMenuTypes.PULVERIZER_MENU.get(), PulverizerScreen::new);
        event.register(ModMenuTypes.FLUORITE_SMELTER_MENU.get(), FluoriteSmelterScreen::new);

    }
}
