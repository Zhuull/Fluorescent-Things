package com.zhuul.fluorescentthings.init;

import com.zhuul.fluorescentthings.blocks.functional.pulverizer.PulverizerBlockEntity;
import com.zhuul.fluorescentthings.blocks.functional.smelter.FluoriteSmelterBlockEntity;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;

public final class ModCapabilities {

    private ModCapabilities() {
    }

    public static void register(IEventBus modEventBus) {
        modEventBus.addListener(ModCapabilities::onRegisterCapabilities);
    }

    private static void onRegisterCapabilities(RegisterCapabilitiesEvent event) {
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, ModBlockEntities.PULVERIZER_BLOCK_ENTITY.get(), PulverizerBlockEntity::getItemHandlerForSide);
        event.registerBlockEntity(Capabilities.EnergyStorage.BLOCK, ModBlockEntities.PULVERIZER_BLOCK_ENTITY.get(), PulverizerBlockEntity::getEnergyStorage);
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, ModBlockEntities.FLUORITE_SMELTER_BLOCK_ENTITY.get(), FluoriteSmelterBlockEntity::getItemHandlerForSide);
        event.registerBlockEntity(Capabilities.EnergyStorage.BLOCK, ModBlockEntities.FLUORITE_SMELTER_BLOCK_ENTITY.get(), FluoriteSmelterBlockEntity::getEnergyStorage);

    }
}
