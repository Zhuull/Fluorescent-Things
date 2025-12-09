package com.zhuul.fluorescentthings.init;

import com.zhuul.fluorescentthings.FluorescentThings;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.function.Consumer;
import java.util.function.Supplier;

public class ModFluids {
    public static final DeferredRegister<FluidType> FLUID_TYPES = DeferredRegister.create(NeoForgeRegistries.FLUID_TYPES, FluorescentThings.MOD_ID);
    public static final DeferredRegister<Fluid> FLUIDS = DeferredRegister.create(BuiltInRegistries.FLUID, FluorescentThings.MOD_ID);

    public static final Supplier<FluidType> FLUORESCENT_WATER_TYPE = FLUID_TYPES.register("fluorescent_water", () ->
            new FluidType(FluidType.Properties.create()
                    .lightLevel(10)
                    .density(1000)
                    .viscosity(1000)
                    .descriptionId("block.fluorescentthings.fluorescent_water") // Clé de traduction
            ) {
                // Configuration du visuel (Textures et couleur)
                public void initializeClient(Consumer<IClientFluidTypeExtensions> consumer) {
                    consumer.accept(new IClientFluidTypeExtensions() {
                        @Override
                        public ResourceLocation getStillTexture() {
                            return ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "block/fluorescent_water_still");
                        }

                        @Override
                        public ResourceLocation getFlowingTexture() {
                            return ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "block/fluorescent_water_flow");
                        }

                        // Optionnel : Ajouter une teinte (0xFF00FF00 pour vert par exemple)
                        // @Override
                        // public int getTintColor() {
                        //    return 0xFF00FF00;
                        // }
                    });
                }
            }
    );

    // 3. Les Fluides Physiques (Source et Flowing)
    public static final Supplier<Fluid> FLUORESCENT_WATER_SOURCE = FLUIDS.register("fluorescent_water", () -> new BaseFlowingFluid.Source(ModFluids.FLUORESCENT_WATER_PROPERTIES));
    public static final Supplier<Fluid> FLUORESCENT_WATER_FLOWING = FLUIDS.register("fluorescent_water_flowing", () -> new BaseFlowingFluid.Flowing(ModFluids.FLUORESCENT_WATER_PROPERTIES));

    // 4. Les Propriétés (Le lien entre tout)
    public static final BaseFlowingFluid.Properties FLUORESCENT_WATER_PROPERTIES = new BaseFlowingFluid.
            Properties(FLUORESCENT_WATER_TYPE, FLUORESCENT_WATER_SOURCE, FLUORESCENT_WATER_FLOWING);
//            .bucket(ModItems.FLUORESCENT_WATER_BUCKET)
//            .block(ModBlocks.FLUORESCENT_WATER_BLOCK);
    // .slopeFindDistance(2) // default 4 for water
    // .levelDecreasePerBlock(2) // default 1 for water
}
