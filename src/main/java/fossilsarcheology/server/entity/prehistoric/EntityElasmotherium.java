package fossilsarcheology.server.entity.prehistoric;

import com.google.common.base.Predicate;
import fossilsarcheology.client.sound.FASoundRegistry;
import fossilsarcheology.server.entity.FAEntityRegistry;
import fossilsarcheology.server.entity.ai.*;
import fossilsarcheology.server.entity.prehistoric.PrehistoricEntityTypeAI.*;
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

public class EntityElasmotherium extends EntityPrehistoric {

    public EntityElasmotherium(Level world) {
        super(FAEntityRegistry.getSingleTypeFromClass(EntityElasmotherium.class), world, PrehistoricEntityType.ELASMOTHERIUM, 1, 9, 12, 62, 0.1, 0.35, 1, 6);
        this.setActualSize(1F, 1F);
        this.nearByMobsAllowed = 9;
        this.pediaScale = 54;
        minSize = 0.6F;
        maxSize = 3F;
        teenAge = 4;
        developsResistance = true;
        breaksBlocks = true;
        hasBabyTexture = true;
        this.ridingY = 1.45F;
    }

    public void registerGoals() {
        this.goalSelector.addGoal(0, new DinoAIFleeBattle(this, 1.0D));
        this.goalSelector.addGoal(1, new DinoMeleeAttackAI(this, 1.0D, false));
        this.goalSelector.addGoal(1, new FloatGoal(this));
        this.goalSelector.addGoal(2, new SitWhenOrderedToGoal(this));
        this.goalSelector.addGoal(3, new DinoAIWander(this, 1.0D));
        this.goalSelector.addGoal(3, new DinoAIEatFeedersAndBlocks(this));
        this.targetSelector.addGoal(0, new DinoAIEatItems(this));
        this.goalSelector.addGoal(4, new DinoAIRiding(this, 1.0F));
        this.goalSelector.addGoal(6, new DinoAIFollowOwner(this, 1.0D, 10.0F, 2.0F));
        this.goalSelector.addGoal(7, new DinoAIWatchClosest(this, Player.class, 8.0F));
        this.goalSelector.addGoal(7, new DinoAILookIdle(this));
        this.targetSelector.addGoal(1, new DinoAIOwnerHurtByTarget(this));
        this.targetSelector.addGoal(2, new DinoAIOwnerHurtTarget(this));
        this.targetSelector.addGoal(3, new DinoAIHurtByTarget(this));
        this.targetSelector.addGoal(4, new DinoAIHunt(this, LivingEntity.class, true, (Predicate<Entity>) entity -> entity instanceof LivingEntity));
    }

    @Override
    public int getAttackLength() {
        return 30;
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

        return Attacking.KNOCKUP;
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

        return Untaming.ATTACK;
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
    public void tick() {
        super.tick();
        if (this.getAnimation() == ATTACK_ANIMATION && this.getAnimationTick() == 15 && this.getTarget() != null) {
            doAttack();
            doAttackKnockback(2F);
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
    public Item getOrderItem() {

        return Items.STICK;
    }

    @Override
    public int getAdultAge() {
        return 9;
    }

    @Override
    public float getMaleSize() {
        return 1.2F;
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
        return FASoundRegistry.ELASMOTHERIUM_LIVING;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return FASoundRegistry.ELASMOTHERIUM_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return FASoundRegistry.ELASMOTHERIUM_DEATH;
    }
}
