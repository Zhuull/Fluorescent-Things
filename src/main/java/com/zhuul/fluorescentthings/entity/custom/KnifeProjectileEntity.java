package com.zhuul.fluorescentthings.entity.custom;

import com.zhuul.fluorescentthings.entity.client.knife.KnifeAnimations;
import com.zhuul.fluorescentthings.init.ModEntities;
import com.zhuul.fluorescentthings.init.ModItems;
import com.zhuul.fluorescentthings.items.combat.MineralToolFactory;
import com.zhuul.fluorescentthings.utils.MineralColor;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;

import java.util.function.Supplier;

public class KnifeProjectileEntity extends AbstractArrow {
    private ItemLike referencedItem;
    private static final int ticklife =  60; //3sec
    public final AnimationState spinAnimationState = new AnimationState();
    public final AnimationState impactAnimationState = new AnimationState();
    private int spinAnimationTimeout = 0;

    public KnifeProjectileEntity(EntityType<? extends AbstractArrow> entityType, Level level) {
        super(entityType, level);
        this.pickup = AbstractArrow.Pickup.DISALLOWED;
    }

    public KnifeProjectileEntity(EntityType<KnifeProjectileEntity> entityType, ItemLike item, LivingEntity shooter, Level level) {
        super(entityType, shooter, level, new ItemStack(item), null);
        this.referencedItem = item;
        this.pickup = AbstractArrow.Pickup.DISALLOWED;
        this.xRotO = shooter.getXRot();
        this.setXRot(shooter.getXRot());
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
    protected void onHitEntity(EntityHitResult result) {
        super.onHitEntity(result);
        Entity entity = result.getEntity();
        float damage;
        final float damagemultiplier = 1.5f; // deals more damage by throwing rather than a classical attack


        if (this.referencedItem instanceof MineralToolFactory.Knife knife) {
            damage = knife.getAttackDamage() * damagemultiplier;
        } else {
            Item knifeItem = getKnifeItem(getMineralColor()).get();
            damage = ((MineralToolFactory.Knife) knifeItem).getAttackDamage() * damagemultiplier;
        }

        if (!this.level().isClientSide) {
            entity.hurtServer((ServerLevel) this.level(), this.damageSources().thrown(this, this.getOwner()), damage);
            this.level().broadcastEntityEvent(this, (byte) 3);
            this.discard();
        }
    }

    @Override
    protected void onHitBlock(BlockHitResult result) {
        super.onHitBlock(result);

        if (result.getDirection() == Direction.SOUTH) {
            this.setRot(215f, 180f);
        }
        if (result.getDirection() == Direction.NORTH) {
            this.setRot(215f, 0f);
        }
        if (result.getDirection() == Direction.EAST) {
            this.setRot(215f, -90f);
        }
        if (result.getDirection() == Direction.WEST) {
            this.setRot(215f, 90f);
        }

        if (result.getDirection() == Direction.DOWN) {
            this.setRot(115f, 180f);
        }
        if (result.getDirection() == Direction.UP) {
            this.setRot(285f, 180f);
        }
    }

    @Override
    protected ItemStack getDefaultPickupItem() {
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
            this.spinAnimationTimeout = (int) (20/3); // 1/3 sec loop animation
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
                if (this.inGroundTime >= ticklife) {
                    this.discard(); // discard after 3s to avoid entity spam
                }
            }
        }
    }
}
