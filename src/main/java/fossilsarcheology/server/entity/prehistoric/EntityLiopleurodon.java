package fossilsarcheology.server.entity.prehistoric;

import com.github.alexthe666.citadel.animation.Animation;
import com.google.common.base.Predicate;
import fossilsarcheology.client.sound.FASoundRegistry;
import fossilsarcheology.server.entity.ai.*;
import fossilsarcheology.server.entity.utility.EntityToyBase;
import fossilsarcheology.server.item.FAItemRegistry;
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

public class EntityLiopleurodon extends EntityPrehistoricSwimming {

    public static final Animation SHAKE_ANIMATION = Animation.create(50);

    public EntityLiopleurodon(EntityType<EntityLiopleurodon> entityType, Level world) {
        super(entityType, world, PrehistoricEntityType.LIOPLEURODON, 2, 12, 10, 45, 0.3, 0.4, 0, 0);
        this.hasBabyTexture = false;
        this.setActualSize(2.25F, 0.7F);
        minSize = 0.45F;
        maxSize = 1.6F;
        teenAge = 6;
        developsResistance = true;
        breaksBlocks = false;
        hasBabyTexture = false;
        pediaScale = 30;
        this.ridingY = 1.3F;
    }

    @Override
    public boolean canHuntMobsOnLand() {
        return false;
    }

    public void registerGoals() {
        this.goalSelector.addGoal(0, new DinoAIFindWaterTarget(this, 10, true));
        this.goalSelector.addGoal(0, new DinoAIFollowOwner(this, 1, 10, 2));
        this.goalSelector.addGoal(1, new DinoAIGetInWater(this, 1.0D));
        this.goalSelector.addGoal(1, new DinoMeleeAttackAI(this, 1.0D, false));
        this.goalSelector.addGoal(2, new SitWhenOrderedToGoal(this));
        this.goalSelector.addGoal(3, new DinoAIEatFeedersAndBlocks(this));
        this.targetSelector.addGoal(0, new DinoAIEatItems(this));
        this.goalSelector.addGoal(4, new DinoAIRiding(this, 1.5));
        this.goalSelector.addGoal(5, new DinoAIWatchClosest(this, Player.class, 8.0F));
        this.goalSelector.addGoal(5, new DinoAILookIdle(this));
        this.targetSelector.addGoal(1, new DinoAIHurtByTarget(this));
        this.targetSelector.addGoal(4, new DinoAIHunt(this, LivingEntity.class, true, (Predicate<Entity>) entity -> entity instanceof LivingEntity));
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
        return PrehistoricEntityTypeAI.Taming.IMPRINTING;
    }

    @Override
    public PrehistoricEntityTypeAI.Untaming aiUntameType() {

        return PrehistoricEntityTypeAI.Untaming.NONE;
    }

    @Override
    public PrehistoricEntityTypeAI.Moving aiMovingType() {

        return PrehistoricEntityTypeAI.Moving.AQUATIC;
    }

    @Override
    public PrehistoricEntityTypeAI.WaterAbility aiWaterAbilityType() {

        return PrehistoricEntityTypeAI.WaterAbility.ATTACK;
    }

    @Override
    public boolean doesFlock() {

        return false;
    }

    @Override
    public Item getOrderItem() {
        return FAItemRegistry.SHELL;
    }

    @Override
    public int getAdultAge() {
        return 13;
    }

    @Override
    public double swimSpeed() {
        return 6D;
    }

    @Override
    public int getMaxHunger() {
        return 125;
    }

    public boolean breaksBoats() {
        return true;
    }

    @Override
    public void tick() {
        super.tick();
        if (this.getTarget() != null) {
            if (canReachPrey()) {
                this.doHurtTarget(this.getTarget());
                if (!isEntitySmallerThan(this.getTarget(), 1.5F * (this.getAgeScale() / this.maxSize)) || this.getRandom().nextInt(5) != 0) {
                    this.setAnimation(ATTACK_ANIMATION);

                    this.lookAt(this.getTarget(), 30, 30);
                } else if (this.getAnimation() != ATTACK_ANIMATION) {
                    destroyBoat(this.getTarget());
                    this.getTarget().startRiding(this);
                    if (this.getAnimation() != SHAKE_ANIMATION) {
                        this.setAnimation(SHAKE_ANIMATION);
                    }
                }
            }
            if (this.getAnimation() == ATTACK_ANIMATION && (this.getAnimationTick() == 5 || this.getAnimationTick() == 6)) {
                this.getTarget().hurt(this.damageSources().mobAttack(this), (float) this.getAttributes().getInstance(Attributes.ATTACK_DAMAGE).getValue());
                destroyBoat(this.getTarget());
            }
        }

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
                    return;
                } else {
                    if (passenger instanceof LivingEntity) {
                        riddenByEntity.hurt(this.damageSources().mobAttack(this), (float) getStrongAttackPower());
                    }
                    if (!this.level().isClientSide())
                        this.killedEntity((ServerLevel) this.level(), (LivingEntity) riddenByEntity);
                }
            }

            float modTick_1 = 5 * Mth.sin((float) (Math.PI + (this.getAnimationTick() * 0.275F)));
            setYRot(yBodyRot);
            float radius = 0.5F * (0.7F * getAgeScale()) * -3;
            float angle = (0.01745329251F * this.yBodyRot) + 3.15F + (modTick_1 * 1.75F) * 0.05F;
            double extraX = radius * Mth.sin((float) (Math.PI + angle));
            double extraZ = radius * Mth.cos(angle);
            double extraY = 0.15F * (getAgeScale());
            super.rideTick();
            callback.accept(passenger, this.xo + extraX, this.yo + extraY, this.zo + extraZ);
        }
    }

    @Override
    public void rideTick() {
        if (this.getRidingPlayer() != null && this.isOwnedBy(this.getRidingPlayer())) {
            super.rideTick();
        }
    }

    @Override
    public boolean doHurtTarget(Entity entityIn) {
        return true;
    }

    @Override
    public boolean canBeRidden() {
        return true;
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return this.isInWater() ? FASoundRegistry.LIOPLEURODON_LIVING_INSIDE : FASoundRegistry.LIOPLEURODON_LIVING_OUTSIDE;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return FASoundRegistry.LIOPLEURODON_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return FASoundRegistry.LIOPLEURODON_DEATH;
    }

    @Override
    public Animation[] getAnimations() {
        return new Animation[]{SPEAK_ANIMATION, ATTACK_ANIMATION, SHAKE_ANIMATION};
    }

}
