package fossilsarcheology.server.entity.prehistoric;

import com.github.alexthe666.citadel.animation.Animation;
import com.google.common.base.Predicate;
import fossilsarcheology.client.sound.FASoundRegistry;
import fossilsarcheology.server.entity.FAEntityRegistry;
import fossilsarcheology.server.entity.ai.*;
import fossilsarcheology.server.item.FAItemRegistry;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.SitWhenOrderedToGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;

public class EntityTyrannosaurus extends EntityPrehistoric implements IScaryDinosaur {

    public static final Animation ROAR_ANIMATION = Animation.create(100);

    public EntityTyrannosaurus(Level world) {
        super(FAEntityRegistry.getSingleTypeFromClass(EntityTyrannosaurus.class), world, PrehistoricEntityType.TYRANNOSAURUS, 2, 14, 15, 82, 0.2, 0.3, 0, 7);
        this.setActualSize(1.3F, 1.25F);
        this.pediaScale = 40F;
        minSize = 0.2F;
        maxSize = 2.8F;
        teenAge = 5;
        developsResistance = true;
        breaksBlocks = true;
        this.nearByMobsAllowed = 2;
        this.ridingY = 1.625F;
        this.ridingXZ = -0.05F;
        this.getAttribute(Attributes.STEP_HEIGHT).setBaseValue(1);
    }

    public void registerGoals() {
        this.goalSelector.addGoal(1, new DinoMeleeAttackAI(this, 1.5D, false));
        this.goalSelector.addGoal(1, new FloatGoal(this));
        this.goalSelector.addGoal(2, new SitWhenOrderedToGoal(this));
        this.goalSelector.addGoal(3, new DinoAIWander(this, 1.0D));
        this.goalSelector.addGoal(3, new DinoAIEatFeedersAndBlocks(this));
        this.targetSelector.addGoal(0, new DinoAIEatItems(this));
        this.goalSelector.addGoal(4, new DinoAIRiding(this, 1.0F));
        this.goalSelector.addGoal(5, new DinoAIFollowOwner(this, 1.0D, 10.0F, 2.0F));
        this.goalSelector.addGoal(8, new DinoAIWatchClosest(this, Player.class, 8.0F));
        this.goalSelector.addGoal(8, new DinoAILookIdle(this));
        this.targetSelector.addGoal(1, new DinoAIOwnerHurtByTarget(this));
        this.targetSelector.addGoal(2, new DinoAIOwnerHurtTarget(this));
        this.targetSelector.addGoal(3, new DinoAIHurtByTarget(this));
        this.targetSelector.addGoal(4, new DinoAIHunt(this, LivingEntity.class, true, (Predicate<Entity>) entity -> entity instanceof LivingEntity));
    }

    public float getTargetScale() {
        return 2.0F;
    }

    @Override
    public int getAttackLength() {
        return 30;
    }

    @Override
    public int getSpeakLength() {
        return 40;
    }

    @Override
    public void tick() {
        super.tick();
        if (this.getAnimation() == ATTACK_ANIMATION && this.canReachPrey() && this.getAnimationTick() == 12 && this.getTarget() != null) {
            doAttack();
            doAttackKnockback(1F);
        }
    }

    @Override
    public boolean doHurtTarget(Entity entity) {
        if (this.getAnimation() != ATTACK_ANIMATION) {
            this.setAnimation(ATTACK_ANIMATION);
        }
        return false;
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

        return PrehistoricEntityTypeAI.Attacking.DROP;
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

        return isBaby() ? PrehistoricEntityTypeAI.Response.SCARED : PrehistoricEntityTypeAI.Response.AGRESSIVE;
    }

    @Override
    public PrehistoricEntityTypeAI.Stalking aiStalkType() {

        return PrehistoricEntityTypeAI.Stalking.STEALTH;
    }

    @Override
    public PrehistoricEntityTypeAI.Taming aiTameType() {

        return PrehistoricEntityTypeAI.Taming.GEM;
    }

    @Override
    public PrehistoricEntityTypeAI.Untaming aiUntameType() {

        return PrehistoricEntityTypeAI.Untaming.NONE;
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
    public void baseTick() {
        super.baseTick();
        if (!this.isSleeping() && this.random.nextInt(1500) == 0 && !level().isClientSide && !this.isSkeleton() && !this.isActuallyWeak() && !this.isInSittingPose() && this.getTarget() == null) {
            if (this.getAnimation() == NO_ANIMATION) {
                this.setAnimation(ROAR_ANIMATION);
            }
        }
        if (getAnimation() == EntityTyrannosaurus.ROAR_ANIMATION && getAnimationTick() == 10) {
            this.playSound(FASoundRegistry.TYRANNOSAURUS_ROAR, this.getVoicePitch(), this.getSoundVolume());
        }
    }

    private void triggerTamingAcheivement(Player player) {
        // player.addStat(FossilAchievements.THE_KING);

    }

    public AABB getAttackBoundingBox() {
        float size = (float) this.getAttributeValue(Attributes.SCALE) * 0.25F;
        return super.getAttackBoundingBox().inflate(4.0F + size, 2.0F + size, 4.0F + size);
    }


    @Override
    public int getAdultAge() {
        return 12;
    }

    @Override
    public Animation[] getAnimations() {
        return new Animation[]{SPEAK_ANIMATION, ATTACK_ANIMATION, ROAR_ANIMATION};
    }

    @Override
    public int getTailSegments() {
        return 3;
    }

    @Override
    public int getMaxHunger() {
        return 150;
    }

    @Override
    public void die(DamageSource source) {
        if (source.getDirectEntity() != null && source.getDirectEntity() instanceof Player) {
            //((Player) source.getDirectEntity()).addStat(FossilAchievements.TREX_KILL);
        }
        super.die(source);
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return this.isWeak() ? FASoundRegistry.TYRANNOSAURUS_WEAK : FASoundRegistry.TYRANNOSAURUS_LIVING;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return FASoundRegistry.TYRANNOSAURUS_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return FASoundRegistry.TYRANNOSAURUS_DEATH;
    }

    @Override
    public boolean canBeRidden() {
        return true;
    }

    public float getProximityToNextPathSkip() {
        return (float) this.getAttackBoundingBox().getSize() * 0.8F;
    }
}
