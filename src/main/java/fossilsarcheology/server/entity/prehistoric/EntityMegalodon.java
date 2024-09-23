package fossilsarcheology.server.entity.prehistoric;

import com.github.alexthe666.citadel.animation.Animation;
import com.google.common.base.Predicate;
import fossilsarcheology.client.sound.FASoundRegistry;
import fossilsarcheology.server.entity.ai.*;
import fossilsarcheology.server.entity.utility.EntityToyBase;
import fossilsarcheology.server.item.FAItemRegistry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.RandomSwimmingGoal;
import net.minecraft.world.entity.ai.goal.SitWhenOrderedToGoal;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.loot.LootTable;
import org.jetbrains.annotations.Nullable;

public class EntityMegalodon extends EntityPrehistoricSwimming {

    public static final Animation SHAKE_ANIMATION = Animation.create(50);

    public EntityMegalodon(EntityType<EntityMegalodon> entityType, Level world) {
        super(entityType, world, PrehistoricEntityType.MEGALODON, 4, 15, 10, 80, 0.3, 0.35, 4, 10);
        this.hasBabyTexture = false;
        this.setActualSize(1.5F, 1.1F);
        minSize = 0.9F;
        maxSize = 4.4F;
        teenAge = 7;
        developsResistance = true;
        breaksBlocks = true;
        hasBabyTexture = false;
        pediaScale = 40;
        pediaY = 10;
        this.ridingY = 0.95F;
        this.ridingXZ = -0.2F;
    }

    public boolean doesBreachAttack(){ return true; }

    @Override
    public boolean canHuntMobsOnLand() {
        return false;
    }

    public float getTargetScale() {
        return 2.0F;
    }

    public void registerGoals() {
        this.goalSelector.addGoal(0, new DinoAIFindWaterTarget(this, 10, true));
        this.goalSelector.addGoal(1, new DinoMeleeAttackAI(this, 1.0D, false));
        this.goalSelector.addGoal(0, new DinoAIFollowOwner(this, 1, 10, 2));
        this.goalSelector.addGoal(1, new SitWhenOrderedToGoal(this));
        this.goalSelector.addGoal(2, new DinoAIEatFeedersAndBlocks(this));
        this.targetSelector.addGoal(0, new DinoAIEatItems(this));
        this.goalSelector.addGoal(4, new DinoAIRiding(this, 1.0F));
        this.goalSelector.addGoal(5, new DinoAILookIdle(this));
        this.goalSelector.addGoal(6, new RandomSwimmingGoal(this, 1, 75));
        this.targetSelector.addGoal(1, new DinoAIHurtByTarget(this));
        this.targetSelector.addGoal(4, new DinoAIHunt(this, LivingEntity.class, true, (Predicate<Entity>) entity -> entity instanceof LivingEntity));
    }

    @Override
    public void setSpawnValues() {
    }

    @Nullable
    public ResourceKey<LootTable> getDefaultLootTable() {
        return ResourceKey.create(Registries.LOOT_TABLE, PrehistoricEntityType.BONELESS_LOOT);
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

        return FAItemRegistry.SKULL_STICK;
    }

    @Override
    public int getAdultAge() {
        return 13;
    }

    @Override
    public double swimSpeed() {
        return 1D;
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
        int i = this.getAirSupply();
        if (this.isAlive() && !this.isInWater() && !this.isSkeleton()) {
            --i;
            this.setAirSupply(i);

            if (this.getAirSupply() == -20) {
                this.setAirSupply(0);
                this.hurt(this.damageSources().drown(), 2.0F);
            }
        } else {
            this.setAirSupply(1000);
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
                    riddenByEntity.ejectPassengers();
                    if (!this.level().isClientSide())
                        this.killedEntity((ServerLevel) this.level(), (LivingEntity) riddenByEntity);
                }
            }
            float modTick_1 = 5 * Mth.sin((float) (Math.PI + (this.getAnimationTick() * 0.275F)));
            setYRot(yBodyRot);
            float radius = 0.35F * (0.7F * getAgeScale()) * -3;
            float angle = (0.01745329251F * this.yBodyRot) + 3.15F + (modTick_1 * 1.75F) * 0.05F;
            double extraX = radius * Mth.sin((float) (Math.PI + angle));
            double extraZ = radius * Mth.cos(angle);
            double extraY = 0.065F * (getAgeScale());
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
    public float getMaleSize() {
        return 0.8F;
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return this.isInWater() ? FASoundRegistry.MEGALODON_LIVING : FASoundRegistry.MOSASAURUS_LIVING_OUTSIDE;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return this.isInWater() ? FASoundRegistry.MEGALODON_HURT : FASoundRegistry.MEGALODON_HURT_OUTSIDE;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return FASoundRegistry.MEGALODON_DEATH;
    }

    public float getDeathRotation() {
        return this.isWeak() ? 0.0F : 90.0F;
    }

    public boolean canBreathOnLand() {
        return false;
    }
}