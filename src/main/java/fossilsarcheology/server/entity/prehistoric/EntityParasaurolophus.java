package fossilsarcheology.server.entity.prehistoric;

import com.google.common.base.Predicate;
import fossilsarcheology.client.sound.FASoundRegistry;
import fossilsarcheology.server.entity.FAEntityRegistry;
import fossilsarcheology.server.entity.ai.*;
import fossilsarcheology.server.entity.prehistoric.PrehistoricEntityTypeAI.*;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.SitWhenOrderedToGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;


public class EntityParasaurolophus extends EntityPrehistoric {

    private static final EntityDataAccessor<Boolean> STANDING = SynchedEntityData.defineId(EntityParasaurolophus.class, EntityDataSerializers.BOOLEAN);
    public float standProgress;
    private boolean isStanding;
    private int standTicks;

    public EntityParasaurolophus(Level world) {
        super(FAEntityRegistry.getSingleTypeFromClass(EntityParasaurolophus.class), world, PrehistoricEntityType.PARASAUROLOPHUS, 2, 9, 25, 70, 0.25, 0.35, 3, 12);
        this.setActualSize(2.2F, 1.9F);
        this.nearByMobsAllowed = 6;
        minSize = 0.15F;
        maxSize = 1.6F;
        teenAge = 5;
        developsResistance = true;
        breaksBlocks = true;
        this.pediaScale = 30F;
        this.ridingY = 2.5F;
    }

    public void registerGoals() {
        this.goalSelector.addGoal(0, new DinoAIFleeBattle(this, 1.0D));
        this.goalSelector.addGoal(1, new DinoMeleeAttackAI(this, 1.0D, false));
        this.goalSelector.addGoal(1, new FloatGoal(this));
        this.goalSelector.addGoal(2, new SitWhenOrderedToGoal(this));
        this.goalSelector.addGoal(3, new DinoAIWander(this, 1.0D));
        this.goalSelector.addGoal(3, new DinoAIEatFeedersAndBlocks(this));
        this.targetSelector.addGoal(0, new DinoAIEatItems(this));
        this.goalSelector.addGoal(4, new DinoAIRiding(this, 1.5F));
        this.goalSelector.addGoal(5, new DinoAIFollowOwner(this, 1.0D, 10.0F, 2.0F));
        this.goalSelector.addGoal(7, new DinoAIWatchClosest(this, Player.class, 8.0F));
        this.goalSelector.addGoal(7, new DinoAILookIdle(this));
        this.targetSelector.addGoal(1, new DinoAIOwnerHurtByTarget(this));
        this.targetSelector.addGoal(2, new DinoAIOwnerHurtTarget(this));
        this.targetSelector.addGoal(3, new DinoAIHurtByTarget(this));
        this.targetSelector.addGoal(4, new DinoAIHunt(this, LivingEntity.class, true, (Predicate<Entity>) entity -> entity instanceof LivingEntity));

    }

    @Override
    public int getSpeakLength() {
        return 40;
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(STANDING, false);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        compound.putBoolean("Standing", this.isStanding);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        this.setStanding(compound.getBoolean("Standing"));

    }

    public boolean isStanding() {
        if (level().isClientSide) {
            boolean isStanding = this.entityData.get(STANDING);
            this.isStanding = isStanding;
            return isStanding;
        }

        return isStanding;
    }

    public void setStanding(boolean standing) {
        this.entityData.set(STANDING, standing);
        if (!level().isClientSide) {
            this.isStanding = standing;
        }
    }

    @Override
    public int getAttackLength() {
        return 30;
    }

    @Override
    public int getAdultAge() {
        return 13;
    }

    @Override
    public void setSpawnValues() {
    }

    @Override
    public Activity aiActivityType() {

        return Activity.DIURINAL;
    }

    @Override
    public Attacking aiAttackType() {

        return Attacking.CHARGE;
    }

    @Override
    public Climbing aiClimbType() {

        return Climbing.NONE;
    }

    @Override
    public Following aiFollowType() {

        return Following.NONE;
    }

    @Override
    public Jumping aiJumpType() {

        return Jumping.BASIC;
    }

    @Override
    public Response aiResponseType() {

        return Response.TERITORIAL;
    }

    @Override
    public Stalking aiStalkType() {

        return Stalking.NONE;
    }

    @Override
    public Taming aiTameType() {

        return Taming.IMPRINTING;
    }

    @Override
    public Untaming aiUntameType() {

        return Untaming.STARVE;
    }

    @Override
    public Moving aiMovingType() {

        return Moving.WALK;
    }

    @Override
    public WaterAbility aiWaterAbilityType() {

        return WaterAbility.NONE;
    }

    @Override
    public boolean doesFlock() {

        return false;
    }

    @Override
    public Item getOrderItem() {

        return Items.STICK;
    }

    @Override
    public int getTailSegments() {
        return 3;
    }

    @Override
    public boolean doHurtTarget(Entity entity) {
        if (this.getAnimation() != ATTACK_ANIMATION) {
            this.setAnimation(ATTACK_ANIMATION);
        }
        return false;
    }

    @Override
    public void tick() {
        super.tick();
        boolean standing = this.isStanding();
        if (standing && standProgress < 20.0F) {
            standProgress += 0.5F;
        } else if (!standing && standProgress > 0.0F) {
            standProgress -= 0.5F;
        }
        if (standing) {
            standTicks++;
        } else if (!standing && standTicks != 0) {
            standTicks = 0;
        }
        if (this.getAnimation() == ATTACK_ANIMATION && this.getAnimationTick() == 12 && this.getTarget() != null) {
            doAttack();
            doAttackKnockback(0.5F);
        }
        if (!this.level().isClientSide && !this.isMovementBlockedSoft() && !this.isStanding() && this.getRandom().nextInt(100) == 0 && standTicks == 0) {
            this.setStanding(true);
        }
        if (!this.level().isClientSide && this.isStanding() && this.getRandom().nextInt(800) == 0 && standTicks > 800) {
            this.setStanding(false);
        }
    }

    @Override
    public void setSleeping(boolean sleeping) {
        if (sleeping) {
            this.setStanding(false);
        }
        super.setSleeping(sleeping);
    }

    @Override
    public void setInSittingPose(boolean sitting) {
        if (sitting) {
            this.setStanding(false);
        }
        super.setInSittingPose(sitting);
    }

    @Override
    public float getMaleSize() {
        return 1.15F;
    }


    @Override
    public int getMaxHunger() {
        return 175;
    }

    @Override
    public boolean canBeRidden() {
        return true;
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return FASoundRegistry.PARASAUROLOPHUS_LIVING;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return FASoundRegistry.PARASAUROLOPHUS_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return FASoundRegistry.PARASAUROLOPHUS_DEATH;
    }
}
