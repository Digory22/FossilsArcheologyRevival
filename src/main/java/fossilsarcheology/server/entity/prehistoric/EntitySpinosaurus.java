package fossilsarcheology.server.entity.prehistoric;

import com.github.alexthe666.citadel.animation.Animation;
import com.google.common.base.Predicate;
import fossilsarcheology.client.sound.FASoundRegistry;
import fossilsarcheology.server.entity.ai.*;
import fossilsarcheology.server.entity.utility.EntityToyBase;
import fossilsarcheology.server.item.FAItemRegistry;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.SitWhenOrderedToGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;

public class EntitySpinosaurus extends EntityPrehistoricSwimming implements IScaryDinosaur {
    private static final EntityDataAccessor<Boolean> SWIMMING = SynchedEntityData.defineId(EntitySpinosaurus.class, EntityDataSerializers.BOOLEAN);

    public final Animation SHAKE_ANIMATION = Animation.create(65);
    public float swimProgress;
    private boolean isSwimming;

    public EntitySpinosaurus(EntityType<EntitySpinosaurus> entityType, Level world) {
        super(entityType, world, PrehistoricEntityType.SPINOSAURUS, 2, 14, 15, 86, 0.25, 0.35, 10, 20);
        this.setActualSize(1.5F, 1.0F);
        isAmphibious = true;
        FISH_ANIMATION = Animation.create(40);
        minSize = 0.25F;
        maxSize = 3.1F;
        teenAge = 5;
        developsResistance = true;
        breaksBlocks = true;
        this.hasBabyTexture = true;
        this.ridingY = 1.21F;
        this.ridingXZ = -0.3F;
        this.pediaScale = 26F;
    }

    public float getTargetScale() {
        return 1.5F;
    }

    public void registerGoals() {
        this.goalSelector.addGoal(0, new DinoAIFindWaterTarget(this, 10, true));
        this.goalSelector.addGoal(1, new DinoMeleeAttackAI(this, 1.0D, false));
        this.goalSelector.addGoal(1, new DinoAIGetInWater(this, 1.0D));
        this.goalSelector.addGoal(1, new DinoAILeaveWater(this, 1.0D));
        this.goalSelector.addGoal(1, new SitWhenOrderedToGoal(this));
        this.goalSelector.addGoal(3, new DinoAIWander(this, 1.0D));
        this.goalSelector.addGoal(3, new DinoAIEatFeedersAndBlocks(this));
        this.targetSelector.addGoal(0, new DinoAIEatItems(this));
        this.goalSelector.addGoal(4, new DinoAIRiding(this, 1.5D));
        this.goalSelector.addGoal(5, new DinoAIFollowOwner(this, 1.0D, 10.0F, 2.0F));
        this.goalSelector.addGoal(7, new DinoAIWatchClosest(this, Player.class, 8.0F));
        this.goalSelector.addGoal(7, new DinoAILookIdle(this));
        this.targetSelector.addGoal(1, new DinoAIOwnerHurtByTarget(this));
        this.targetSelector.addGoal(2, new DinoAIOwnerHurtTarget(this));
        this.targetSelector.addGoal(3, new DinoAIHurtByTarget(this));
        this.targetSelector.addGoal(4, new DinoAIHunt(this, LivingEntity.class, true, (Predicate<Entity>) entity -> entity instanceof LivingEntity));
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(SWIMMING, false);
    }


    @Override
    public void setSpawnValues() {
    }

    @Override
    public PrehistoricEntityTypeAI.Activity aiActivityType() {

        return PrehistoricEntityTypeAI.Activity.DIURINAL;
    }

    @Override
    public PrehistoricEntityTypeAI.Attacking aiAttackType() {

        return PrehistoricEntityTypeAI.Attacking.DROWN;
    }

    @Override
    public PrehistoricEntityTypeAI.Climbing aiClimbType() {

        return PrehistoricEntityTypeAI.Climbing.NONE;
    }

    @Override
    public PrehistoricEntityTypeAI.Following aiFollowType() {

        return PrehistoricEntityTypeAI.Following.AGRESSIVE;
    }

    @Override
    public PrehistoricEntityTypeAI.Jumping aiJumpType() {

        return PrehistoricEntityTypeAI.Jumping.BASIC;
    }

    @Override
    public PrehistoricEntityTypeAI.Response aiResponseType() {

        return PrehistoricEntityTypeAI.Response.AGRESSIVE;
    }

    @Override
    public PrehistoricEntityTypeAI.Stalking aiStalkType() {

        return PrehistoricEntityTypeAI.Stalking.NONE;
    }

    @Override
    public PrehistoricEntityTypeAI.Taming aiTameType() {

        return PrehistoricEntityTypeAI.Taming.BLUEGEM;
    }

    @Override
    public PrehistoricEntityTypeAI.Untaming aiUntameType() {

        return PrehistoricEntityTypeAI.Untaming.NONE;
    }

    @Override
    public PrehistoricEntityTypeAI.Moving aiMovingType() {

        return PrehistoricEntityTypeAI.Moving.SEMIAQUATIC;
    }

    @Override
    public PrehistoricEntityTypeAI.WaterAbility aiWaterAbilityType() {

        return PrehistoricEntityTypeAI.WaterAbility.ATTACK;
    }

    @Override
    public boolean doesFlock() {
        return false;
    }

    public boolean breaksBoats() {
        return true;
    }

    @Override
    public Item getOrderItem() {
        return FAItemRegistry.SKULL_STICK;
    }

    @Override
    public int getAdultAge() {
        return 12;
    }

    @Override
    public int getTailSegments() {
        return 3;
    }

    @Override
    public int getMaxHunger() {
        return 175;
    }

    @Override
    public double swimSpeed() {
        return 1;
    }

    @Override
    protected void positionRider(Entity passenger, MoveFunction callback) {
        super.positionRider(passenger, callback);
        if (passenger instanceof LivingEntity && this.getRidingPlayer() == null || this.getRidingPlayer() != null && passenger != this.getRidingPlayer()) {
            Entity riddenByEntity = passenger;
            if ((this.getAnimationTick() > 55 || this.getAnimation() == NO_ANIMATION)) {
                if (riddenByEntity instanceof EntityToyBase) {
                    riddenByEntity.ejectPassengers();
                    this.setTarget(null);
                    this.doPlayBonus(((EntityToyBase) riddenByEntity).toyBonus);
                    callback.accept(passenger, xo, yo, zo);
                    riddenByEntity = null;
                    return;
                } else {
                    if (passenger instanceof LivingEntity) {
                        riddenByEntity.hurt(this.damageSources().mobAttack(this), (float) getStrongAttackPower());
                        riddenByEntity.ejectPassengers();
                        callback.accept(passenger, xo, yo, zo);
                    }
                    if (!this.level().isClientSide())
                        this.killedEntity((ServerLevel) this.level(), (LivingEntity) riddenByEntity);
                }
            }

            callback.accept(riddenByEntity, this.xo, this.yo + this.getPassengerAttachmentPoint(riddenByEntity, riddenByEntity.getDimensions(riddenByEntity.getPose()), 1f).y + riddenByEntity.getVehicleAttachmentPoint(this).y, this.zo);
            float modTick_0 = this.getAnimationTick() - 15;
            float modTick_1 = this.getAnimationTick() > 15 ? 6 * Mth.sin((float) (Math.PI + (modTick_0 * 0.275F))) : 0;
            float modTick_2 = this.getAnimationTick() > 15 ? 15 : this.getAnimationTick();
            this.setYRot(0);
            riddenByEntity.setYRot(this.getYRot() + this.getYHeadRot() + 180);
            setYRot(yBodyRot);
            float radius = 0.6F * (0.7F * getAgeScale()) * -3;
            float angle = (0.01745329251F * this.yBodyRot) + 3.15F + (modTick_1 * 1.75F) * 0.05F;
            double extraX = radius * Mth.sin((float) (Math.PI + angle));
            double extraZ = radius * Mth.cos(angle);
            double extraY = 0.8F * (getAgeScale() + (modTick_1 * 0.05) + (modTick_2 * 0.15) - 2.5F);
            double waterMinus = getAgeScale() * (this.swimProgress / 20) * 0.5F;
            super.rideTick();
            callback.accept(riddenByEntity, this.xo + extraX, this.yo + extraY - waterMinus, this.zo + extraZ);
        }
    }

    @Override
    public void rideTick() {
        if (this.getRidingPlayer() != null && this.isOwnedBy(this.getRidingPlayer())) {
            super.rideTick();
        }
    }

    @Override
    public void tick() {
        super.tick();
        boolean swimming = this.isSwimming();
        if (swimming && swimProgress < 20.0F) {
            swimProgress += 0.5F;
            if (sitProgress != 0)
                sitProgress = sleepProgress = 0F;
        } else if (!swimming && swimProgress > 0.0F) {
            swimProgress -= 0.5F;
            if (sitProgress != 0)
                sitProgress = sleepProgress = 0F;
        }
        if (this.isSwimming() && (this.isInSittingPose() || this.isSleeping())) {
            this.setInSittingPose(false);
            this.setSleeping(false);
        }
        if (this.getTarget() != null) {
            if (canReachPrey()) {
                this.doHurtTarget(this.getTarget());
                if (!isEntitySmallerThan(this.getTarget(), 2F * (this.getAgeScale() / this.maxSize)) || this.getRandom().nextInt(5) != 0) {
                    if (this.getAnimation() != ATTACK_ANIMATION && this.getAnimation() != SHAKE_ANIMATION) {
                        this.setAnimation(ATTACK_ANIMATION);
                    }
                    this.lookAt(this.getTarget(), 30, 30);
                    if (this.getAnimation() == ATTACK_ANIMATION && this.getAnimationTick() > 10) {
                        this.getTarget().hurt(this.damageSources().mobAttack(this), (float) this.getAttributeValue(Attributes.ATTACK_DAMAGE));
                        destroyBoat(this.getTarget());
                    }
                } else if (this.getAnimation() != ATTACK_ANIMATION) {
                    destroyBoat(this.getTarget());
                    this.getTarget().startRiding(this);
                    if (this.getAnimation() != SHAKE_ANIMATION) {
                        this.setAnimation(SHAKE_ANIMATION);
                    }
                }
            }
        }
        if (this.isInWaterMaterial()) {
            this.setSwimming(true);
        } else {
            this.setSwimming(false);
        }
    }

    @Override
    public boolean doHurtTarget(Entity entityIn) {
        return !this.isInWater();
    }

    @Override
    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        compound.putBoolean("Swimming", this.isSwimming);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        this.setSwimming(compound.getBoolean("Swimming"));

    }

    public boolean isSwimming() {
        if (level().isClientSide) {
            boolean isSwimming = this.entityData.get(SWIMMING);
            this.isSwimming = isSwimming;
            return isSwimming;
        }

        return isSwimming;
    }

    public void setSwimming(boolean swimming) {
        this.entityData.set(SWIMMING, swimming);
        if (!level().isClientSide) {
            this.isSwimming = swimming;
        }
    }

    @Override
    public int getAttackLength() {
        return 25;
    }


    @Override
    public Animation[] getAnimations() {
        return new Animation[]{SPEAK_ANIMATION, ATTACK_ANIMATION, SHAKE_ANIMATION, FISH_ANIMATION};
    }

    @Override
    public boolean canBeRidden() {
        return true;
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return FASoundRegistry.SPINOSAURUS_LIVING;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return FASoundRegistry.SPINOSAURUS_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return FASoundRegistry.SPINOSAURUS_DEATH;
    }

    public float getProximityToNextPathSkip() {
        return (float) this.getAttackBoundingBox().getSize() * 0.8F;
    }
}
