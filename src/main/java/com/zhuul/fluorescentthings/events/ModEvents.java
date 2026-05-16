package com.zhuul.fluorescentthings.events;

import com.mojang.logging.LogUtils;
import com.zhuul.fluorescentthings.Config;
import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.effect.FluoEffect;
import com.zhuul.fluorescentthings.effect.ModEffects;
import com.zhuul.fluorescentthings.init.ModBlocks;
import com.zhuul.fluorescentthings.init.ModItems;
import com.zhuul.fluorescentthings.items.combat.FluorescentBowItem;
import com.zhuul.fluorescentthings.items.tools.HammerItem;
import com.zhuul.fluorescentthings.potion.ModPotions;
import com.zhuul.fluorescentthings.villager.ModVillagers;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.*;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.entity.npc.VillagerTrades;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionBrewing;
import net.minecraft.world.item.alchemy.Potions;

import net.minecraft.world.item.trading.ItemCost;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.brewing.RegisterBrewingRecipesEvent;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import net.neoforged.neoforge.event.entity.ProjectileImpactEvent;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.entity.living.LivingDropsEvent;
import net.neoforged.neoforge.event.entity.living.MobEffectEvent;
import net.neoforged.neoforge.event.entity.player.ArrowLooseEvent;
import net.neoforged.neoforge.event.level.BlockEvent;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import net.neoforged.neoforge.event.village.VillagerTradesEvent;
import net.neoforged.neoforge.event.village.WandererTradesEvent;
import org.slf4j.Logger;

@EventBusSubscriber(modid = FluorescentThings.MOD_ID) //, bus = EventBusSubscriber.Bus.GAME)
public class ModEvents {
    private static final Set<BlockPos> HARVESTED_BLOCKS = new HashSet<>();
    protected static final String PLAYER_BOW_TAG = "fired_fluorescent_arrow";
    protected static final String ARROW_TAG = "is_fluorescent_arrow";
    private static final String FLUO_DEATH_TAG = "fluorescentthings:fluo_death";


    private static final Logger LOGGER = LogUtils.getLogger();

    // Done with the help of https://github.com/CoFH/CoFHCore/blob/1.19.x/src/main/java/cofh/core/event/AreaEffectEvents.java
    // Don't be a jerk License
    @SubscribeEvent
    public static void onHammerUsage(BlockEvent.BreakEvent e) {
        Player p = e.getPlayer();
        ItemStack mainHandItem = p.getMainHandItem();

        if (mainHandItem.getItem() instanceof HammerItem hammer && p instanceof ServerPlayer serverPlayer) {
            BlockPos initialPos = e.getPos();
            if (HARVESTED_BLOCKS.contains(initialPos)) {
                return;
            }

            for (BlockPos pos : HammerItem.getBlocksToMine(hammer.getRange(), initialPos, serverPlayer)) {
                // ignore intialPos as it has alreeady been destroyed and ignore blocks that are not correct for this tool.
                // eg : we should absolutly not destroyed a bedrock block that is next to the initali block
                if (pos.equals(initialPos) || !hammer.isCorrectToolForDrops(mainHandItem, e.getLevel().getBlockState(pos))) {
                    continue;
                }

                //NOTES : destroyBlock() method will trigger this event and so this onHammerUsage method
                // So to avoid recursive loop, we used HARVESTED_BLOCKS list and add the blocks we are currently destroying to it
                // that way, even if the event is triggered we will stop propagation thanks to the first "if" statement above
                // Once the block is effectively destroyed, we can remove it from the list and go on
                HARVESTED_BLOCKS.add(pos);
                serverPlayer.gameMode.destroyBlock(pos);
                HARVESTED_BLOCKS.remove(pos);
            }
        }
    }

    @SubscribeEvent
    public static void fluorescentBowProjectileHit(ProjectileImpactEvent e) {
        //check if projectile were thrown by a player
        if (e.getProjectile().getOwner() instanceof Player) {
            CompoundTag persistentData = e.getProjectile().getPersistentData();
            if (persistentData.contains(ARROW_TAG) && persistentData.getBoolean(ARROW_TAG)) {
                if (e.getRayTraceResult().getType() == HitResult.Type.ENTITY) {
                    // If the target hit is a living entity : give effect glowing for 3 sec
                    EntityHitResult entityHitResult = (EntityHitResult) e.getRayTraceResult();
                    if (entityHitResult.getEntity() instanceof LivingEntity livingEntity) {
                        //Only if the config is enabled
                        if (Config.FLUORESCENT_BOW_APPLIES_GLOWING_EFFECT.get()) {
                            livingEntity.addEffect(new MobEffectInstance(MobEffects.GLOWING, 60, 0));
                        }
                    }
                }
            }
        }
    }

    @SubscribeEvent
    public static void onArrowSummoned(EntityJoinLevelEvent e) {
        if (e.getEntity() instanceof AbstractArrow arrow && arrow.getOwner() instanceof Player player) {
            // Player used fluorite bow to launch an arrow ?
            if (player.getPersistentData().contains(PLAYER_BOW_TAG) && player.getPersistentData().getBoolean(PLAYER_BOW_TAG)) {
                arrow.getPersistentData().putBoolean(ARROW_TAG, true);
                player.getPersistentData().remove(PLAYER_BOW_TAG); // doesn't need the tag anymore from here
            }
        }
    }

    @SubscribeEvent
    public static void onBowShoot(ArrowLooseEvent e) {
        // Add a component to "tag" if a player is using a fluorite bow
        if (e.getBow().getItem() instanceof FluorescentBowItem && e.getEntity() instanceof Player && e.hasAmmo()) {
            e.getEntity().getPersistentData().putBoolean(PLAYER_BOW_TAG, true);
        }
    }

    /**
     * Clean FluoEffect on effect removal
     */
    @SubscribeEvent
    public static void onMobEffectRemoved(MobEffectEvent.Remove e) {
        if (e.getEffect().value().equals(ModEffects.FLUO_EFFECT.value()) && e.getEntity() instanceof LivingEntity livingEntity) {
            if (e.getEntity().level() instanceof ServerLevel serverLevel) {
                livingEntity.setGlowingTag(false);
                FluoEffect.cleanupLightBlock(serverLevel, livingEntity);
            }
        }
    }

    /**
     * Clean FluoEffect on Expire
     */
    @SubscribeEvent
    public static void onMobEffectExpired(MobEffectEvent.Expired e) {
        if (e.getEffectInstance().getEffect().value().equals(ModEffects.FLUO_EFFECT.value()) && e.getEntity() instanceof LivingEntity livingEntity) {
            if (e.getEntity().level() instanceof ServerLevel serverLevel) {
                livingEntity.setGlowingTag(false);
                FluoEffect.cleanupLightBlock(serverLevel, livingEntity);
            }
        }
    }

    @SubscribeEvent
    public static void onBrewingRecipeRegister(RegisterBrewingRecipesEvent e) {
        PotionBrewing.Builder builder = e.getBuilder();

        builder.addMix(Potions.AWKWARD, ModItems.AUTUNITE_DUST.get(), ModPotions.FLUORESCENCE_POTION);
        builder.addMix(Potions.AWKWARD, ModItems.SCHEELITE_DUST.get(), ModPotions.FLUORESCENCE_POTION);
        builder.addMix(Potions.AWKWARD, ModItems.AGRELLITE_DUST.get(), ModPotions.FLUORESCENCE_POTION);
        builder.addMix(Potions.AWKWARD, ModItems.WERNERITE_DUST.get(), ModPotions.FLUORESCENCE_POTION);
        builder.addMix(ModPotions.FLUORESCENCE_POTION, Items.REDSTONE, ModPotions.LONG_FLUORESCENCE_POTION);
        builder.addMix(ModPotions.FLUORESCENCE_POTION, Items.GLOWSTONE_DUST, ModPotions.STRONG_FLUORESCENCE_POTION);
    }

//    @SubscribeEvent
//    public static void onLivingDeathEvent(LivingDeathEvent e) {
//        LivingEntity entity = e.getEntity();
//        // Do I really needs to filter this list ? Maybe let it open for mods compatibility ??
//        if (entity instanceof Cow || entity instanceof Pig || entity instanceof Sheep || entity instanceof Chicken
//                || entity instanceof Salmon || entity instanceof Cod || entity instanceof Rabbit) {
//            // If the entity has the Fluo effect, set the death tag to true
//            if (entity.hasEffect(ModEffects.FLUO_EFFECT)) {
//                entity.getPersistentData().putBoolean(FLUO_DEATH_TAG, true);
//            }
//        }
//    }
//
//    @SubscribeEvent
//    public static void onLivingDropsEvent(LivingDropsEvent e) {
//        LivingEntity entity = e.getEntity();
//        // If the death tag is not set, return because that means the entity didn't have the Fluo effect
//        if (!entity.getPersistentData().getBoolean(FLUO_DEATH_TAG)) {
//            return;
//        }
//
//        final Map<Item, Item> FLUO_MEAT_MAP = Map.ofEntries(
//                Map.entry(Items.BEEF, ModItems.FLUORESCENT_STEAK.get()),
//                Map.entry(Items.COOKED_BEEF, ModItems.FLUORESCENT_COOKED_STEAK.get()),
//                Map.entry(Items.PORKCHOP, ModItems.FLUORESCENT_PORKCHOP.get()),
//                Map.entry(Items.COOKED_PORKCHOP, ModItems.FLUORESCENT_COOKED_PORKCHOP.get()),
//                Map.entry(Items.MUTTON, ModItems.FLUORESCENT_MUTTON.get()),
//                Map.entry(Items.COOKED_MUTTON, ModItems.FLUORESCENT_COOKED_MUTTON.get()),
//                Map.entry(Items.CHICKEN, ModItems.FLUORESCENT_CHICKEN.get()),
//                Map.entry(Items.COOKED_CHICKEN, ModItems.FLUORESCENT_COOKED_CHICKEN.get()),
//                Map.entry(Items.SALMON, ModItems.FLUORESCENT_SALMON.get()),
//                Map.entry(Items.COOKED_SALMON, ModItems.FLUORESCENT_COOKED_SALMON.get()),
//                Map.entry(Items.COD, ModItems.FLUORESCENT_COD.get()),
//                Map.entry(Items.COOKED_COD, ModItems.FLUORESCENT_COOKED_COD.get()),
//                Map.entry(Items.RABBIT, ModItems.FLUORESCENT_RABBIT.get()),
//                Map.entry(Items.COOKED_RABBIT, ModItems.FLUORESCENT_COOKED_RABBIT.get())
//        );
//
//        // Replace the drops with the fluorescent version of the item
//        for (ItemEntity itemEntity : e.getDrops()) {
//            ItemStack stack = itemEntity.getItem();
//            Item fluorescentVersion = FLUO_MEAT_MAP.get(stack.getItem());
//            if (fluorescentVersion != null) {
//                itemEntity.setItem(new ItemStack(fluorescentVersion, stack.getCount()));
//            }
//        }
//    }

    @SubscribeEvent
    public static void addCustomTrades(VillagerTradesEvent e) {
        if (e.getType() == VillagerProfession.FARMER) {
            // get farmer trades
            Int2ObjectMap<List<VillagerTrades.ItemListing>> trades = e.getTrades();
            // Add trades to farmer. "get(X)" is the level of the villager (novice, apprentice, journeyman, expert, master)
            trades.get(1).add((entity, randomSource) -> new MerchantOffer(new ItemCost(Items.EMERALD, 2), new ItemStack(ModItems.FLUORESCENT_WHEAT.get(), 20), 16, 2, 0.05f));
            trades.get(1).add((entity, randomSource) -> new MerchantOffer(new ItemCost(Items.EMERALD, 2), new ItemStack(ModItems.FLUORESCENT_BERRY.get(), 15), 16, 2, 0.05f));
            trades.get(2).add((entity, randomSource) -> new MerchantOffer(new ItemCost(ModItems.FLUORESCENT_APPLE.get(), 4), new ItemStack(Items.EMERALD, 2), 16, 5, 0.05f));
            trades.get(3).add((entity, randomSource) -> new MerchantOffer(new ItemCost(Items.EMERALD, 2), new ItemStack(ModBlocks.FLUORESCENT_MELON.get(), 4), 12, 20, 0.05f));
            trades.get(4).add((entity, randomSource) -> new MerchantOffer(new ItemCost(ModItems.FLUORESCENT_MELON_SLICE.get(), 3), new ItemStack(Items.EMERALD, 6), 12, 15, 0.05f));
        }

        if (e.getType() == ModVillagers.FLUORER.value()) {
            Int2ObjectMap<List<VillagerTrades.ItemListing>> trades = e.getTrades();
            trades.get(1).add((entity, randomSource) -> new MerchantOffer(new ItemCost(Items.EMERALD, 2), new ItemStack(ModBlocks.FLUORESCENT_TORCH.get(), 16), 16, 3, 0.05f));
            trades.get(1).add((entity, randomSource) -> new MerchantOffer(new ItemCost(Items.EMERALD, 1), new ItemStack(ModBlocks.FLUORESCENT_SAPLING.get(), 4), 16, 2, 0.05f));
            trades.get(2).add((entity, randomSource) -> new MerchantOffer(new ItemCost(Items.EMERALD, 4), new ItemStack(ModItems.FLUORESCENT_COAL.get(), 10), 16, 5, 0.05f));
            trades.get(2).add((entity, randomSource) -> new MerchantOffer(new ItemCost(ModItems.FLUORESCENT_STEAK.get(), 1), new ItemStack(Items.EMERALD, 2), 16, 5, 0.05f));
            trades.get(3).add((entity, randomSource) -> new MerchantOffer(new ItemCost(ModItems.AUTUNITE_GEM.get(), 3), new ItemStack(Items.EMERALD, 6), 16, 8, 0.05f));
            trades.get(3).add((entity, randomSource) -> new MerchantOffer(new ItemCost(Items.EMERALD, 8), new ItemStack(ModItems.AUTUNITE_KNIFE.get(), 1), 12, 12, 0.05f));
            trades.get(4).add((entity, randomSource) -> new MerchantOffer(new ItemCost(ModItems.WERNERITE_DUST.get(), 2), new ItemStack(Items.EMERALD, 5), 12, 12, 0.05f));
            trades.get(4).add((entity, randomSource) -> new MerchantOffer(new ItemCost(Items.EMERALD, 12), new ItemStack(ModItems.FLUORESCENT_BOW.get(), 1), 12, 20, 0.05f));
            trades.get(5).add((entity, randomSource) -> new MerchantOffer(new ItemCost(Items.EMERALD, 10), new ItemStack(ModItems.AUTUNITE_HORSE_ARMOR.get(), 1), 12, 20, 0.05f));
            trades.get(5).add((entity, randomSource) -> new MerchantOffer(new ItemCost(Items.EMERALD, 20), new ItemStack(ModItems.AUTUNITE_PAXEL.get(), 1), 12, 20, 0.05f));
        }
    }

    @SubscribeEvent
    public static void addWanderingTrades(WandererTradesEvent e) {
        List<VillagerTrades.ItemListing> genericTrades = e.getGenericTrades();
        List<VillagerTrades.ItemListing> rareTrades = e.getRareTrades();

        genericTrades.add((entity, randomSource) -> new MerchantOffer(new ItemCost(Items.EMERALD, 4), new ItemStack(ModBlocks.FLUORESCENT_SAPLING.get(), 1), 8, 0, 0.05f));
        genericTrades.add((entity, randomSource) -> new MerchantOffer(new ItemCost(Items.EMERALD, 1), new ItemStack(ModBlocks.FLUORESCENT_LEAVES.get(), 1), 12, 0, 0.05f));
        genericTrades.add((entity, randomSource) -> new MerchantOffer(new ItemCost(Items.EMERALD, 1), new ItemStack(ModItems.FLUORESCENT_WHEAT_SEEDS.get(), 1), 12, 0, 0.05f));
        genericTrades.add((entity, randomSource) -> new MerchantOffer(new ItemCost(Items.EMERALD, 1), new ItemStack(ModItems.FLUORESCENT_MELON_SEEDS.get(), 1), 12, 0, 0.05f));

        rareTrades.add((entity, randomSource) -> new MerchantOffer(new ItemCost(Items.EMERALD, 6), new ItemStack(ModBlocks.AUTUNITE_FLUORESCENT_GLASS.get(), 1), 4, 0, 0.05f));
        rareTrades.add((entity, randomSource) -> new MerchantOffer(new ItemCost(Items.EMERALD, 6), new ItemStack(ModBlocks.WERNERITE_FLUORESCENT_GLASS.get(), 1), 4, 0, 0.05f));
        rareTrades.add((entity, randomSource) -> new MerchantOffer(new ItemCost(Items.EMERALD, 6), new ItemStack(ModBlocks.SCHEELITE_FLUORESCENT_GLASS.get(), 1), 4, 0, 0.05f));
        rareTrades.add((entity, randomSource) -> new MerchantOffer(new ItemCost(Items.EMERALD, 6), new ItemStack(ModBlocks.AGRELLITE_FLUORESCENT_GLASS.get(), 1), 4, 0, 0.05f));
    }
}
