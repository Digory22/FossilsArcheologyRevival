package fossilsarcheology.server.entity.prehistoric;

import com.github.alexthe666.citadel.animation.Animation;
import com.google.common.base.Predicate;
import fossilsarcheology.client.sound.FASoundRegistry;
import fossilsarcheology.server.entity.FAEntityRegistry;
import fossilsarcheology.server.entity.ai.*;
import fossilsarcheology.server.item.FAItemRegistry;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.SitWhenOrderedToGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class EntityMegalania extends EntityPrehistoric implements IScaryDinosaur {

    public static final Animation ANIMATION_FIGHT = Animation.create(40);
    private int ticksSinceLastFight;

    public EntityMegalania(Level world) {
        super(FAEntityRegistry.getSingleTypeFromClass(EntityMegalania.class), world, PrehistoricEntityType.MEGALANIA, 2, 10, 10, 50, 0.25, 0.5, 4, 8);
        this.setActualSize(2.1F, 1.2F);
        this.pediaScale = 35F;
        this.nearByMobsAllowed = 5;
        minSize = 0.2F;
        maxSize = 0.95F;
        developsResistance = true;
        this.teenAge = 5;
        this.ridingY = 1.7F;
    }

    public float getTargetScale() {
        return 1.5F;
    }

    public void registerGoals() {
        this.goalSelector.addGoal(1, new FloatGoal(this));
        this.goalSelector.addGoal(1, new DinoMeleeAttackAI(this, 1.0D, false));
        this.goalSelector.addGoal(2, new SitWhenOrderedToGoal(this));
        this.goalSelector.addGoal(3, new DinoAIWander(this, 1.0D));
        this.goalSelector.addGoal(3, new DinoAIEatFeedersAndBlocks(this));
        this.targetSelector.addGoal(0, new DinoAIEatItems(this));
        this.goalSelector.addGoal(4, new DinoAIRiding(this, 1.0F));
        this.goalSelector.addGoal(6, new DinoAIFollowOwner(this, 1.0D, 10.0F, 2.0F));
        this.goalSelector.addGoal(8, new DinoAIWatchClosest(this, Player.class, 8.0F));
        this.goalSelector.addGoal(8, new DinoAILookIdle(this));
        this.targetSelector.addGoal(1, new DinoAIOwnerHurtByTarget(this));
        this.targetSelector.addGoal(2, new DinoAIOwnerHurtTarget(this));
        this.targetSelector.addGoal(3, new DinoAIHurtByTarget(this));
        this.targetSelector.addGoal(4, new DinoAIHunt(this, LivingEntity.class, true, (Predicate<Entity>) entity -> entity instanceof LivingEntity));
    }

    @Override
    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        compound.putInt("FightTicks", ticksSinceLastFight);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        this.ticksSinceLastFight = compound.getInt("FightTicks");
    }

    protected void doPush(Entity entityIn) {
        if (this.canFight() && entityIn instanceof EntityMegalania && ((EntityMegalania) entityIn).canFight()) {
            this.setAnimation(ANIMATION_FIGHT);
            EntityMegalania megalania = ((EntityMegalania) entityIn);
            this.ticksSinceLastFight = 0;
            megalania.ticksSinceLastFight = 0;
            megalania.setAnimation(ANIMATION_FIGHT);
            this.lookAt(entityIn, 180, 180);
            megalania.lookAt(this, 180, 180);
            this.setYHeadRot(getYRot());
        }
        super.doPush(entityIn);
    }

    public boolean canFight() {
        return !this.isBaby() && this.ticksSinceLastFight > 600 && !this.isMovementBlockedSoft();
    }

    @Override
    public int getAttackLength() {
        return 30;
    }

    @Override
    public int getAdultAge() {
        return 10;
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
        return PrehistoricEntityTypeAI.Attacking.BASIC;
    }

    @Override
    public PrehistoricEntityTypeAI.Climbing aiClimbType() {
        return PrehistoricEntityTypeAI.Climbing.NONE;
    }

    @Override
    public PrehistoricEntityTypeAI.Following aiFollowType() {
        return PrehistoricEntityTypeAI.Following.NONE;
    }

    @Override
    public PrehistoricEntityTypeAI.Jumping aiJumpType() {
        return PrehistoricEntityTypeAI.Jumping.BASIC;
    }

    @Override
    public PrehistoricEntityTypeAI.Response aiResponseType() {
        return PrehistoricEntityTypeAI.Response.TERITORIAL;
    }

    @Override
    public PrehistoricEntityTypeAI.Stalking aiStalkType() {
        return PrehistoricEntityTypeAI.Stalking.NONE;
    }

    @Override
    public PrehistoricEntityTypeAI.Taming aiTameType() {
        return PrehistoricEntityTypeAI.Taming.GEM;
    }

    @Override
    public PrehistoricEntityTypeAI.Untaming aiUntameType() {
        return PrehistoricEntityTypeAI.Untaming.ATTACK;
    }

    @Override
    public PrehistoricEntityTypeAI.Moving aiMovingType() {
        return PrehistoricEntityTypeAI.Moving.WALK;
    }

    @Override
    public PrehistoricEntityTypeAI.WaterAbility aiWaterAbilityType() {
        return PrehistoricEntityTypeAI.WaterAbility.NONE;
    }

    @Override
    public boolean doesFlock() {
        return false;
    }

    @Override
    public Item getOrderItem() {
        return FAItemRegistry.SKULL_STICK;
    }

    @Override
    public int getTailSegments() {
        return 3;
    }

    @Override
    public float getMaleSize() {
        return 1.15F;
    }

    @Override
    public boolean isImmobile() {
        return this.getAnimation() == ANIMATION_FIGHT || super.isImmobile();
    }

    @Override
    public void tick() {
        super.tick();
        if (this.getAnimation() == ANIMATION_FIGHT) {
            this.setDeltaMovement(0, this.getDeltaMovement().y, 0);
            this.yBodyRot = this.getYRot();
        }
        ticksSinceLastFight++;
        if (this.getAnimation() == ATTACK_ANIMATION && this.getAnimationTick() == 12 && this.getTarget() != null) {
            doAttack();
            this.getTarget().addEffect(new MobEffectInstance(MobEffects.POISON, 200));
            this.getTarget().addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 600));
        }
    }

    public AABB getAttackBoundingBox() {
        return this.getBoundingBox().inflate(4.0F, 4.0F, 4.0F);
    }

    @Override
    public boolean doHurtTarget(Entity entity) {
        if (this.getAnimation() == NO_ANIMATION) {
            this.setAnimation(ATTACK_ANIMATION);
            return false;
        }
        if (this.getAnimation() == ATTACK_ANIMATION && this.getAnimationTick() > 10 && this.getAnimationTick() < 13) {
            AttributeInstance iattributeinstance = this.getAttribute(Attributes.ATTACK_DAMAGE);
            boolean flag = entity.hurt(this.damageSources().mobAttack(this), (float) iattributeinstance.getValue());
            if (entity.getVehicle() != null) {
                if (entity.getVehicle() == this) {
                    entity.ejectPassengers();
                }
            }
            if (entity instanceof LivingEntity) {
                ((LivingEntity) entity).addEffect(new MobEffectInstance(MobEffects.POISON, 200));
                ((LivingEntity) entity).addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 600));
            }
            entity.addDeltaMovement(new Vec3(
                0,
                0.1000000059604645D,
                0
            ));
            entity.hasImpulse = false;
            return flag;
        }
        return false;
    }

    @Override
    public int getMaxHunger() {
        return 125;
    }

    @Override
    public boolean canBeRidden() {
        return true;
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return FASoundRegistry.MEGALANIA_LIVING;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return FASoundRegistry.MEGALANIA_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return FASoundRegistry.MEGALANIA_DEATH;
    }

    @Override
    public Animation[] getAnimations() {
        return new Animation[]{SPEAK_ANIMATION, ATTACK_ANIMATION, ANIMATION_FIGHT};
    }

}
