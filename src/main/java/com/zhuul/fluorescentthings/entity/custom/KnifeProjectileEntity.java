package com.zhuul.fluorescentthings.entity.custom;

import com.mojang.logging.LogUtils;
import com.zhuul.fluorescentthings.init.ModEntities;
import com.zhuul.fluorescentthings.init.ModItems;
import com.zhuul.fluorescentthings.items.combat.MineralToolFactory;
import com.zhuul.fluorescentthings.utils.MineralColor;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;

import java.util.function.Supplier;

public class KnifeProjectileEntity extends AbstractArrow {
    private ItemLike referencedItem;
    private final float attackDamage;
    private static final int TICKLIFE = 60; //3sec
    public final AnimationState spinAnimationState = new AnimationState();
    public final AnimationState impactAnimationState = new AnimationState();
    private int spinAnimationTimeout = 0;
    private static final Logger LOGGER = LogUtils.getLogger(); // Directly reference a slf4j logger

    public KnifeProjectileEntity(EntityType<? extends AbstractArrow> entityType, Level level) {
        super(entityType, level);
        this.pickup = AbstractArrow.Pickup.DISALLOWED;
        this.attackDamage = 0;
    }

    public KnifeProjectileEntity(EntityType<KnifeProjectileEntity> entityType, ItemStack itemStack, LivingEntity shooter, Level level, float attackDamage) {
        super(entityType, shooter, level, itemStack, itemStack);
        this.referencedItem = itemStack.getItem();
        this.pickup = AbstractArrow.Pickup.DISALLOWED;
        this.setPos(shooter.getX(), shooter.getY(0.7),shooter.getZ());
        this.attackDamage = attackDamage;
    }

    public MineralColor getMineralColor() {
        EntityType<?> type = this.getType();
        if (type == ModEntities.AUTUNITE_KNIFE.get()) return MineralColor.AUTUNITE;
        if (type == ModEntities.WERNERITE_KNIFE.get()) return MineralColor.WERNERITE;
        if (type == ModEntities.SCHEELITE_KNIFE.get()) return MineralColor.SCHEELITE;
        if (type == ModEntities.AGRELLITE_KNIFE.get()) return MineralColor.AGRELLITE;
        return MineralColor.AUTUNITE; // fallback
    }

    @Override
    protected double getDefaultGravity() {
        return 0.05; // AbstractArrow uses 0.05
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        super.onHitEntity(result); // Double damage ??
        Entity entity = result.getEntity();
        float damage = attackDamage == 0 && this.referencedItem instanceof MineralToolFactory.Knife knife
                ? knife.getAttackDamage()
                : attackDamage;

        if (!this.level().isClientSide && entity instanceof LivingEntity target) {
            ServerLevel serverLevel = (ServerLevel) this.level();
            target.hurtServer(serverLevel, this.damageSources().thrown(this, this.getOwner()), damage);

            // Apply enchantments
            ItemStack weaponStack = this.getWeaponItem();
            if(weaponStack != null && !weaponStack.isEmpty() && this.getOwner() instanceof LivingEntity attacker){
                EnchantmentHelper.doPostAttackEffectsWithItemSource(
                        serverLevel,
                        target,
                        this.damageSources().thrown(this, attacker),
                        weaponStack
                );
            }

            this.level().broadcastEntityEvent(this, (byte) 3);
            this.discard();
        }
    }

    @Override
    protected void onHitBlock(BlockHitResult result) {
        super.onHitBlock(result);
//        LogUtils.getLogger().info(result.getDirection().toString());
//        LogUtils.getLogger().info(this.getYRot()+ " / "+ this.getXRot());
//
//        if (result.getDirection() == Direction.SOUTH) {
//            this.setXRot(-30f);
//        }
//        if (result.getDirection() == Direction.NORTH) {
//            this.setXRot(30f);
//        }
//        if (result.getDirection() == Direction.EAST) {
//            this.setXRot(30f);
//        }
//        if (result.getDirection() == Direction.WEST) {
//            this.setXRot(-30f);
//        }
//
//        if (result.getDirection() == Direction.DOWN) {
//            this.setXRot(115f, 30f);
//        }
//        if (result.getDirection() == Direction.UP) {
//            this.setXRot(285f, 30f);
//        }
    }

    // TODO: I think this method is not used anymore. Need to check
    @Override
    protected @NotNull ItemStack getDefaultPickupItem() {
        if (this.referencedItem != null) {
            return new ItemStack(this.referencedItem);
        }
        return new ItemStack(getKnifeItem(getMineralColor()).get());
    }

    private static Supplier<Item> getKnifeItem(MineralColor color) {
        return switch (color) {
            case AUTUNITE -> ModItems.AUTUNITE_KNIFE::get;
            case WERNERITE -> ModItems.WERNERITE_KNIFE::get;
            case SCHEELITE -> ModItems.SCHEELITE_KNIFE::get;
            case AGRELLITE -> ModItems.AGRELLITE_KNIFE::get;
            case FLUONETHERITE -> throw new IllegalArgumentException("No knife for FLUONETHERITE KNIFE");
        };
    }

    private void setupAnimationStates() {
        this.impactAnimationState.stop();
        if (this.spinAnimationTimeout <= 0) {
            this.spinAnimationTimeout = (int) (20 / 3); // 1/3 sec loop animation
            this.spinAnimationState.start(this.tickCount);
        } else {
            --this.spinAnimationTimeout;
        }
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide) {
            this.setupAnimationStates();
            if (this.isInGround()) {
                this.spinAnimationState.stop();
                this.impactAnimationState.start(this.tickCount);
                if (this.inGroundTime >= TICKLIFE) {
                    this.discard(); // discard after 3s to avoid entity spam
                }
            }
        }
    }
}
