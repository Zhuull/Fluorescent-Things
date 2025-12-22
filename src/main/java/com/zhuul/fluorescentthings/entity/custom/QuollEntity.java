package com.zhuul.fluorescentthings.entity.custom;

import com.zhuul.fluorescentthings.entity.QuollVariant;
import com.zhuul.fluorescentthings.init.ModEntities;
import com.zhuul.fluorescentthings.sound.ModSounds;
import com.zhuul.fluorescentthings.utils.ModTags;
import net.minecraft.Util;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.Cat;
import net.minecraft.world.entity.animal.Ocelot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class QuollEntity extends Animal {
    public static final float BABY_SCALE = 0.45F;
    public final AnimationState idleAnimationState = new AnimationState();
    private int idleAnimationTimeout = 0;

    private static final EntityDataAccessor<Integer> VARIANT = SynchedEntityData.defineId(QuollEntity.class, EntityDataSerializers.INT);

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new PanicGoal(this, 1.25F));
        this.goalSelector.addGoal(2, new BreedGoal(this, 1.0F));
        this.goalSelector.addGoal(2, new AvoidEntityGoal<>(this, Ocelot.class, 8.0F, 1.4f, 1.3f));
        this.goalSelector.addGoal(2, new AvoidEntityGoal<>(this, Cat.class, 8.0F, 1.4f, 1.3f));
        this.goalSelector.addGoal(3, new TemptGoal(this, 1.2f, stack -> stack.is(ModTags.Items.QUOLL_FOOD), false));
        this.goalSelector.addGoal(4, new FollowParentGoal(this, 1.1f));
        this.goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 1.0f));
        this.goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 6.0f));
        this.goalSelector.addGoal(7, new RandomLookAroundGoal(this));
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Animal.createLivingAttributes()
                .add(Attributes.MAX_HEALTH, 8f)
                .add(Attributes.MOVEMENT_SPEED, 0.25f)
                .add(Attributes.FOLLOW_RANGE, 15f)
                .add(Attributes.TEMPT_RANGE, 15D)
                .add(Attributes.SAFE_FALL_DISTANCE, 3.5F);
    }

    public QuollEntity(EntityType<? extends Animal> entityType, Level level) {
        super(entityType, level);
        this.getNavigation().setCanFloat(true);
    }

    public boolean isFood(ItemStack stack) {
        return stack.is(ModTags.Items.QUOLL_FOOD);
    }

    @Override
    public @Nullable AgeableMob getBreedOffspring(ServerLevel level, AgeableMob otherParent) {
        QuollEntity baby = ModEntities.QUOLL.get().create(level, EntitySpawnReason.BREEDING);
        baby.setVariant(Util.getRandom(QuollVariant.values(), this.random));
        return baby;
    }

    /* VARIANT */
    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(VARIANT, 0);
    }

    private int getTypeVariant() {
        return this.entityData.get(VARIANT);
    }

    public QuollVariant getVariant() {
        return QuollVariant.byId(this.getTypeVariant() & 255);
    }

    private void setVariant(QuollVariant variant) {
        this.entityData.set(VARIANT, variant.getId() & 255);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        compound.putInt("Variant", this.getTypeVariant());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        this.entityData.set(VARIANT, compound.getInt("Variant"));
    }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, EntitySpawnReason spawnType, @Nullable SpawnGroupData spawnGroupData) {
        this.setVariant(Util.getRandom(QuollVariant.values(), this.random));
        return super.finalizeSpawn(level, difficulty, spawnType, spawnGroupData);
    }

    /* SOUNDS */
//TODO: Change this sounds
    @Override
    protected SoundEvent getAmbientSound() {
        return ModSounds.FLUORESCENT_BLOCK_FALL.get();
    }

    @Override
    public int getAmbientSoundInterval() {
        return 900;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource damageSource) {
        return ModSounds.FLUORESCENT_BLOCK_HIT.get();
    }

    @Override
    protected SoundEvent getDeathSound() {
        return ModSounds.FLUORESCENT_BLOCK_BREAK.get();
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState block) {
        this.playSound(SoundEvents.ARMADILLO_STEP, 0.15F, 1.0F);
    }

    private void setupAnimationStates() {
        if (this.idleAnimationTimeout <= 0) {
            this.idleAnimationTimeout = 80; // 4 sec loop animation
            this.idleAnimationState.start(this.tickCount);
        } else {
            --this.idleAnimationTimeout;
        }
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide()) {
            // start animationStates ticks only on client side (only visual, no need to use server)
            this.setupAnimationStates();
        }
    }
}
