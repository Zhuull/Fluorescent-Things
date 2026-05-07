package com.zhuul.fluorescentthings.villager;

import java.util.Set;
import java.util.function.Supplier;

import javax.annotation.Nullable;

import com.google.common.collect.ImmutableSet;
import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.init.ModBlocks;
import com.zhuul.fluorescentthings.sound.ModSounds;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.ai.village.poi.PoiType;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModVillagers {
    public static final DeferredRegister<PoiType> POI_TYPES = DeferredRegister.create(BuiltInRegistries.POINT_OF_INTEREST_TYPE, FluorescentThings.MOD_ID);
    public static final DeferredRegister<VillagerProfession> VILLAGER_PROFESSION = DeferredRegister.create(BuiltInRegistries.VILLAGER_PROFESSION, FluorescentThings.MOD_ID);

    // CAUTION : a block can only be declared as a POI one time !
    public static final Holder<PoiType> FLUORESCENT_POI = POI_TYPES.register("fluorescent_poi", () -> new PoiType(getBlockStates(ModBlocks.PHOTONFARM_LENS.get()), 1, 1));
    public static final Holder<VillagerProfession> FLUORER = registerVillager("fluorer", FLUORESCENT_POI, ImmutableSet.of(), ImmutableSet.of(), ModSounds.CHISEL_USE);

    public static void register(IEventBus eventBus) {
        POI_TYPES.register(eventBus);
        VILLAGER_PROFESSION.register(eventBus);
    }

    private static Set<BlockState> getBlockStates(Block block) {
        // getStateDefinition().getPossibleStates() here is because blocks can have multiple states (orientation for example) and we need to set all of them to work
        return ImmutableSet.copyOf(block.getStateDefinition().getPossibleStates());
    }

    // function to simplify VillagerProfession registering
    private static Holder<VillagerProfession> registerVillager(
            String name,
            Holder<PoiType> jobSite,
            ImmutableSet<Item> requestedItems,
            ImmutableSet<Block> secondaryPoi,
            @Nullable Supplier<SoundEvent> workSound
    ) {
        return VILLAGER_PROFESSION.register(name, () -> new VillagerProfession(
                name,
                heldJobSite -> heldJobSite.value() == jobSite.value(),
                acquirableJobSite -> acquirableJobSite.value() == jobSite.value(),
                requestedItems,
                secondaryPoi,
                workSound != null ? workSound.get() : null
        ));
    }
}
