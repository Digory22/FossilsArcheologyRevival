package fossilsarcheology.server.entity.prehistoric;

import com.github.alexthe666.citadel.animation.Animation;
import com.google.common.base.Predicate;
import fossilsarcheology.client.sound.FASoundRegistry;
import fossilsarcheology.server.entity.ai.*;
import fossilsarcheology.server.entity.prehistoric.PrehistoricEntityTypeAI.*;
import fossilsarcheology.server.entity.utility.EntityToyBase;
import fossilsarcheology.server.item.FAItemRegistry;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.SitWhenOrderedToGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;

public class EntityMosasaurus extends EntityPrehistoricSwimming {

    public static final Animation SHAKE_ANIMATION = Animation.create(50);

    public EntityMosasaurus(EntityType<EntityMosasaurus> entityType, Level world) {
        super(entityType, world, PrehistoricEntityType.MOSASAURUS, 2, 9, 12, 70, 0.3, 0.35, 4, 10);
        this.hasBabyTexture = false;
        this.setActualSize(1.5F, 0.6F);
        minSize = 0.6F;
        maxSize = 3.4F;
        teenAge = 5;
        developsResistance = true;
        breaksBlocks = true;
        hasBabyTexture = false;
        pediaScale = 30;
        this.ridingY = 0.8F;
    }

    public static AttributeSupplier.Builder createMosasaurusAttributes() {
        return EntityPrehistoricSwimming.createPrehistoricSwimmingAttribute()
            .add(Attributes.FOLLOW_RANGE, 64);
    }

    @Override
    public boolean canHuntMobsOnLand() {
        return false;
    }

    public boolean canDinoHunt(Entity target, boolean hunger) {
        return super.canDinoHunt(target, hunger);
    }

    public float getTargetScale() {
        return 2.0F;
    }

    public void registerGoals() {
        this.goalSelector.addGoal(1, new DinoMeleeAttackAI(this, 1.0D, false));
        this.goalSelector.addGoal(1, new DinoAIGetInWater(this, 1.0D));
        this.goalSelector.addGoal(0, new DinoAIFindWaterTarget(this, 10, true));
        this.goalSelector.addGoal(0, new DinoAIFollowOwner(this, 1, 10, 2));
        this.goalSelector.addGoal(2, new SitWhenOrderedToGoal(this));
        this.goalSelector.addGoal(3, new DinoAIEatFeedersAndBlocks(this));
        this.targetSelector.addGoal(0, new DinoAIEatItems(this));
        this.goalSelector.addGoal(4, new DinoAIRiding(this, 1.0F));
        this.goalSelector.addGoal(5, new DinoAIWatchClosest(this, Player.class, 8.0F));
        this.goalSelector.addGoal(5, new DinoAILookIdle(this));
        this.targetSelector.addGoal(1, new DinoAIHurtByTarget(this));
        this.targetSelector.addGoal(2, new DinoAIHunt(this, LivingEntity.class, true, (Predicate<Entity>) entity -> entity instanceof LivingEntity));
    }

    public boolean doesBreachAttack(){ return true; }

    @Override
    public void setSpawnValues() {
    }

    @Override
    public Activity aiActivityType() {

        return Activity.DIURINAL;
    }

    @Override
    public Attacking aiAttackType() {

        return Attacking.DROWN;
    }

    @Override
    public Climbing aiClimbType() {

        return Climbing.NONE;
    }

    @Override
    public Following aiFollowType() {

        return Following.AGRESSIVE;
    }

    @Override
    public Jumping aiJumpType() {

        return Jumping.BASIC;
    }

    @Override
    public Response aiResponseType() {
        return Response.AGRESSIVE;
    }

    @Override
    public Stalking aiStalkType() {
        return Stalking.NONE;
    }

    @Override
    public Taming aiTameType() {

        return Taming.BLUEGEM;
    }

    @Override
    public Untaming aiUntameType() {

        return Untaming.NONE;
    }

    @Override
    public Moving aiMovingType() {

        return Moving.AQUATIC;
    }

    @Override
    public WaterAbility aiWaterAbilityType() {

        return WaterAbility.ATTACK;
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
    public int getAdultAge() {
        return 11;
    }

    @Override
    public double swimSpeed() {
        return 1.2D;
    }

    public boolean breaksBoats() {
        return true;
    }

    @Override
    public void tick() {
        super.tick();
        this.setHunger(1);
        if (this.getTarget() != null) {
            if (canReachPrey()) {
                this.doHurtTarget(this.getTarget());
                if (!isEntitySmallerThan(this.getTarget(), 2F * (this.getAgeScale() / this.maxSize)) || this.getRandom().nextInt(5) != 0) {
                    if (this.getAnimation() != ATTACK_ANIMATION && this.getAnimation() != SHAKE_ANIMATION) {
                        this.setAnimation(ATTACK_ANIMATION);
                    }
                    this.lookAt(this.getTarget(), 30, 30);
                    if (this.getAnimation() == ATTACK_ANIMATION && (this.getAnimationTick() == 5 || this.getAnimationTick() == 6)) {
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
            double extraY = 0.05F * (getAgeScale());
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
    public int getMaxHunger() {
        return 125;
    }

    @Override
    public Animation[] getAnimations() {
        return new Animation[]{SPEAK_ANIMATION, ATTACK_ANIMATION, SHAKE_ANIMATION};
    }

    @Override
    public boolean canBeRidden() {
        return true;
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return this.isInWater() ? FASoundRegistry.MOSASAURUS_LIVING_INSIDE : FASoundRegistry.MOSASAURUS_LIVING_OUTSIDE;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return FASoundRegistry.MOSASAURUS_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return FASoundRegistry.MOSASAURUS_DEATH;
    }
}
