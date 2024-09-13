package fossilsarcheology.server.entity.prehistoric;

import com.github.alexthe666.citadel.animation.Animation;
import com.google.common.base.Predicate;
import fossilsarcheology.Revival;
import fossilsarcheology.client.sound.FASoundRegistry;
import fossilsarcheology.server.entity.FAEntityRegistry;
import fossilsarcheology.server.entity.ai.*;
import fossilsarcheology.server.entity.utility.EntityToyBase;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FleeSunGoal;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.RestrictSunGoal;
import net.minecraft.world.entity.ai.goal.SitWhenOrderedToGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class EntityDeinonychus extends EntityPrehistoric implements IScaryDinosaur {

    public static Animation ANIMATION_JUMPAT = Animation.create(35);
    private boolean attackDecision = true;

    public EntityDeinonychus(Level world) {
        super(FAEntityRegistry.getSingleTypeFromClass(EntityDeinonychus.class), world, PrehistoricEntityType.DEINONYCHUS, 2, 6, 10, 32, 0.23, 0.35, 0, 2);
        this.nearByMobsAllowed = 9;
        this.hasFeatherToggle = true;
        this.featherToggle = Revival.CONFIG_OPTIONS.featheredDeinonychus;
        this.setActualSize(1.8F, 1.25F);
        minSize = 0.2F;
        maxSize = 0.85F;
        teenAge = 4;
        this.ridingY = 2;
        developsResistance = false;
        breaksBlocks = false;
        this.pediaScale = 34F;
    }

    public void registerGoals() {
        this.goalSelector.addGoal(0, new DinoMeleeAttackAI(this, 1.0F, false));
        this.goalSelector.addGoal(0, new DinoAILeapAtTarget(this));
        this.goalSelector.addGoal(1, new FloatGoal(this));
        this.goalSelector.addGoal(2, new SitWhenOrderedToGoal(this));
        this.goalSelector.addGoal(3, new DinoAIWander(this, 1.0D));
        this.goalSelector.addGoal(3, new DinoAIEatFeedersAndBlocks(this));
        this.targetSelector.addGoal(0, new DinoAIEatItems(this));
        this.goalSelector.addGoal(4, new DinoAIRiding(this, 1.0F));
        this.goalSelector.addGoal(4, new DinoAILeapAtTarget(this));
        this.goalSelector.addGoal(5, new RestrictSunGoal(this));
        this.goalSelector.addGoal(6, new FleeSunGoal(this, 1.0D));
        this.goalSelector.addGoal(7, new DinoAIFollowOwner(this, 1.0D, 10.0F, 2.0F));
        this.goalSelector.addGoal(10, new DinoAIWatchClosest(this, Player.class, 8.0F));
        this.goalSelector.addGoal(10, new DinoAILookIdle(this));
        this.targetSelector.addGoal(1, new DinoAIOwnerHurtByTarget(this));
        this.targetSelector.addGoal(2, new DinoAIOwnerHurtTarget(this));
        this.targetSelector.addGoal(3, new DinoAIHurtByTarget(this));
        this.targetSelector.addGoal(4, new DinoAIHunt(this, LivingEntity.class, true, (Predicate<Entity>) entity -> entity instanceof LivingEntity));
    }

    @Override
    public int getAttackLength() {
        return 20;
    }

    @Override
    public void setSpawnValues() {
    }

    @Override
    public PrehistoricEntityTypeAI.Activity aiActivityType() {

        return PrehistoricEntityTypeAI.Activity.NOCTURNAL;
    }

    @Override
    public PrehistoricEntityTypeAI.Attacking aiAttackType() {

        return PrehistoricEntityTypeAI.Attacking.JUMP;
    }

    @Override
    public PrehistoricEntityTypeAI.Climbing aiClimbType() {

        return PrehistoricEntityTypeAI.Climbing.ARTHROPOD;
    }

    @Override
    public PrehistoricEntityTypeAI.Following aiFollowType() {

        return PrehistoricEntityTypeAI.Following.AGRESSIVE;
    }

    @Override
    public PrehistoricEntityTypeAI.Jumping aiJumpType() {

        return PrehistoricEntityTypeAI.Jumping.TWOBLOCKS;
    }

    @Override
    public PrehistoricEntityTypeAI.Response aiResponseType() {

        return PrehistoricEntityTypeAI.Response.TERITORIAL;
    }

    @Override
    public PrehistoricEntityTypeAI.Stalking aiStalkType() {

        return PrehistoricEntityTypeAI.Stalking.STEALTH;
    }

    @Override
    public PrehistoricEntityTypeAI.Taming aiTameType() {

        return PrehistoricEntityTypeAI.Taming.IMPRINTING;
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

        return Items.BONE;
    }

    @Override
    public int getAdultAge() {
        return 10;
    }

    @Override
    public void tick() {
        super.tick();
        if (attackDecision) {
            if (this.getAnimation() == ATTACK_ANIMATION && this.getAnimationTick() == 12 && this.getTarget() != null && this.distanceTo(this.getTarget()) < 6) {
                doAttack();
                attackDecision = random.nextBoolean();
                this.getTarget().knockback(0.5F, Mth.sin(this.getYRot() * 0.017453292F), -Mth.cos(this.getYRot() * 0.017453292F));
            }
        } else {
            if (this.getTarget() != null) {
                if (this.getVehicle() != null) {
                    if (this.getVehicle() == this.getTarget() && this.tickCount % 20 == 0) {
                        AttributeInstance iattributeinstance = this.getAttribute(Attributes.ATTACK_DAMAGE);
                        this.getTarget().hurt(this.damageSources().mobAttack(this), (float) iattributeinstance.getValue());
                    }
                }
                double d0 = this.distanceToSqr(this.getTarget());
                if (d0 < 20 && this.getAnimation() != this.getExtraAnimation(0)) {
                    this.setAnimation(this.getExtraAnimation(0));
                }
            }

            if (this.getTarget() != null && this.getTarget().isAlive() && this.getAnimation() == ANIMATION_JUMPAT && (this.getAnimationTick() >= 17 && this.getAnimationTick() <= 20) && this.onGround()) {
                double d0 = this.getTarget().xo - this.xo;
                double d1 = this.getTarget().zo - this.zo;
                double d2 = this.getTarget().yo - this.yo + this.getTarget().getBbHeight();
                float f = Mth.sqrt((float) (d0 * d0 + d1 * d1));
                this.addDeltaMovement(new Vec3(
                    d0 / (double) f * 0.800000011920929D + this.getDeltaMovement().x * 0.20000000298023224D,
                    d2 / (double) f * 0.800000011920929D + this.getDeltaMovement().x * 0.20000000298023224D,
                    d1 / (double) f * 0.800000011920929D + this.getDeltaMovement().x * 0.20000000298023224D
                ));
            }
        }
    }

    @Override
    public boolean doHurtTarget(Entity entity) {
        if (attackDecision) {
            if (this.getAnimation() != ATTACK_ANIMATION) {
                this.setAnimation(ATTACK_ANIMATION);
            }
        }
        return false;
    }

    @Override
    public void push(Entity entity) {
        super.push(entity);
        if (this.getTarget() != null) {
            if (this.getTarget() == entity && this.getAnimation() == ATTACK_ANIMATION && !onGround() && this.getVehicle() != entity && (entity instanceof EntityToyBase)) {
                entity.hurt(this.damageSources().mobAttack(this), 1);
            } else if (this.getTarget() == entity && this.getAnimation() == ANIMATION_JUMPAT && !onGround() && this.getVehicle() != entity) {
                attackDecision = random.nextBoolean();
                this.startRiding(entity);
            }
        }
    }

    @Override
    public boolean canAttackType(EntityType<?> entityType) {
        return entityType.getBaseClass() != EntityVelociraptor.class && super.canAttackType(entityType);
    }

    @Override
    public boolean hurt(DamageSource dmg, float i) {
        if (this.getVehicle() != null) {
            if (this.getLastHurtMob() != null) {
                if (this.getLastHurtMob() == this.getVehicle()) {
                    if (this.getRandom().nextInt(2) == 0) {
                        this.ejectPassengers();
                    }
                }
            }
        }
        return super.hurt(dmg, i);
    }

    public Animation getExtraAnimation(int i) {
        return ANIMATION_JUMPAT;
    }

    public boolean useSpecialAttack() {
        return !attackDecision;
    }

    @Override
    public Animation[] getAnimations() {
        return new Animation[]{SPEAK_ANIMATION, ATTACK_ANIMATION, ANIMATION_JUMPAT};
    }

    @Override
    public int getMaxHunger() {
        return 100;
    }

    @Override
    public boolean canBeRidden() {
        return false;
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return FASoundRegistry.DEINONYCHUS_LIVNIG;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return FASoundRegistry.DEINONYCHUS_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return FASoundRegistry.DEINONYCHUS_DEATH;
    }

    public float getTargetScale() {
        return 2.0F;
    }
}
