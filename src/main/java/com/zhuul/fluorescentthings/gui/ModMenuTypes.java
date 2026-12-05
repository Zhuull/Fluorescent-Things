package com.zhuul.fluorescentthings.gui;

import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.gui.screen.pedestal.PedestalMenu;
import com.zhuul.fluorescentthings.gui.screen.pulverizer.PulverizerMenu;
import com.zhuul.fluorescentthings.gui.screen.smelter.FluoriteSmelterMenu;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.network.IContainerFactory;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModMenuTypes {
    public static final DeferredRegister<MenuType<?>> MENUS = DeferredRegister.create(Registries.MENU, FluorescentThings.MOD_ID);

    public static final DeferredHolder<MenuType<?>, MenuType<PedestalMenu>> PEDESTAL_MENU = registerMenu("pedestal_menu", PedestalMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<PulverizerMenu>> PULVERIZER_MENU = registerMenu("pulverizer_menu", PulverizerMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<FluoriteSmelterMenu>> FLUORITE_SMELTER_MENU = registerMenu("fluorite_smelter_menu", FluoriteSmelterMenu::new);


    private static <T extends AbstractContainerMenu>DeferredHolder<MenuType<?>, MenuType<T>> registerMenu(String name, IContainerFactory<T> factory){
        return  MENUS.register(name, () -> IMenuTypeExtension.create(factory));
    }

    public static void register(IEventBus eventBus) {
        MENUS.register(eventBus);
    }
}
