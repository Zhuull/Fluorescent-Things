package com.zhuul.fluorescentthings.datamap;

import com.zhuul.fluorescentthings.FluorescentThings;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.datamaps.DataMapType;

import javax.annotation.Nullable;

public class ModDataMaps {
    public static final DataMapType<Item, SmelterFlux> SMELTER_FLUX = DataMapType.builder(
            ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "smelter_flux"),
            Registries.ITEM,
            SmelterFlux.CODEC
    ).synced(SmelterFlux.CODEC, false).build();

    /**
     * @return the flux values of this item, or null if it is not a flux
     */
    public static @Nullable SmelterFlux getFlux(ItemStack stack) {
        return stack.getItemHolder().getData(SMELTER_FLUX);
    }
}

