package com.zhuul.fluorescentthings.compat.jade;

import com.zhuul.fluorescentthings.blocks.functional.lens.LensBlock;
import com.zhuul.fluorescentthings.blocks.functional.lens.LensBlockEntity;
import com.zhuul.fluorescentthings.blocks.functional.pedestal.PedestalBlock;
import com.zhuul.fluorescentthings.blocks.functional.pedestal.PedestalBlockEntity;
import snownee.jade.api.IWailaClientRegistration;
import snownee.jade.api.IWailaCommonRegistration;
import snownee.jade.api.IWailaPlugin;
import snownee.jade.api.WailaPlugin;

@WailaPlugin
public class JadePlugin implements IWailaPlugin {

    @Override
    public void register(IWailaCommonRegistration registration) {
        // Register server data provider to sync BlockEntity data
        registration.registerBlockDataProvider(LensBlockComponentProvider.INSTANCE, LensBlockEntity.class);
        registration.registerBlockDataProvider(PedestalBlockComponentProvider.INSTANCE, PedestalBlockEntity.class);
    }

    @Override
    public void registerClient(IWailaClientRegistration registration) {
        // Register the LensBlock component provider (client-side display)
        registration.registerBlockComponent(LensBlockComponentProvider.INSTANCE, LensBlock.class);
        registration.registerBlockComponent(PedestalBlockComponentProvider.INSTANCE, PedestalBlock.class);
    }
}

