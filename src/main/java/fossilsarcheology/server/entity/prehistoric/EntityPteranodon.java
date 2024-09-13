package fossilsarcheology.server.entity.prehistoric;

import com.github.alexthe666.citadel.animation.Animation;
import com.google.common.base.Predicate;
import fossilsarcheology.client.sound.FASoundRegistry;
import fossilsarcheology.server.entity.ai.*;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.SitWhenOrderedToGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;


public class EntityPteranodon extends EntityPrehistoricFlying {

    public EntityPteranodon(Level world) {
        super(world, PrehistoricEntityType.PTEROSAUR, 2, 4, 6, 30, 0.15, 0.2, 0, 0);
        TAKEOFF_ANIMATION = Animation.create(30);
        this.setActualSize(1.1F, 1.1F);
        minSize = 0.3F;
        maxSize = 1.1F;
        teenAge = 4;
        pediaScale = 45;
    }

    public void registerGoals() {
        this.goalSelector.addGoal(1, new DinoMeleeAttackAI(this, 1.5D, false));
        this.goalSelector.addGoal(1, new FloatGoal(this));
        this.goalSelector.addGoal(2, new SitWhenOrderedToGoal(this));
        this.goalSelector.addGoal(3, new DinoAIFindAirTarget(this));
        this.goalSelector.addGoal(3, new DinoAIEatFeedersAndBlocks(this));
        this.targetSelector.addGoal(0, new DinoAIEatItems(this));
        this.goalSelector.addGoal(5, new DinoAILeapAtTarget(this));
        this.goalSelector.addGoal(6, new DinoAIFollowOwner(this, 1.0D, 10.0F, 2.0F));
        this.goalSelector.addGoal(7, new DinoAIWander(this, 1.0D));
        this.goalSelector.addGoal(8, new DinoAIWatchClosest(this, Player.class, 8.0F));
        this.goalSelector.addGoal(8, new DinoAILookIdle(this));
        this.targetSelector.addGoal(1, new DinoAIOwnerHurtByTarget(this));
        this.targetSelector.addGoal(2, new DinoAIOwnerHurtTarget(this));
        this.targetSelector.addGoal(3, new DinoAIHurtByTarget(this));
        this.targetSelector.addGoal(4, new DinoAIHunt(this, LivingEntity.class, true, (Predicate<Entity>) entity -> entity instanceof LivingEntity));

    }

    public int getAttackLength() {
        return 25;
    }

    @Override
    public int getAdultAge() {
        return 9;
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
        return PrehistoricEntityTypeAI.Following.AGRESSIVE;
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
        return PrehistoricEntityTypeAI.Taming.FEEDING;
    }

    @Override
    public PrehistoricEntityTypeAI.Untaming aiUntameType() {
        return PrehistoricEntityTypeAI.Untaming.ATTACK;
    }

    @Override
    public PrehistoricEntityTypeAI.Moving aiMovingType() {
        return PrehistoricEntityTypeAI.Moving.FLIGHT;
    }

    @Override
    public PrehistoricEntityTypeAI.WaterAbility aiWaterAbilityType() {
        return PrehistoricEntityTypeAI.WaterAbility.IGNOREANDFISH;
    }

    @Override
    public void tick() {
        super.tick();
        if (this.getAnimation() == ATTACK_ANIMATION && this.getAnimationTick() == 12 && this.getTarget() != null) {
            doAttack();
        }
        if (this.isInWater() && !this.isFlying()) {
            this.startFlying();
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
    public boolean doesFlock() {
        return false;
    }

    @Override
    public Item getOrderItem() {
        return Items.ARROW;
    }

    @Override
    protected double getFlySpeed() {
        return 1;
    }

    @Override
    public float getMaleSize() {
        return 1.3F;
    }

    @Override
    public int getMaxHunger() {
        return 50;
    }

    @Override
    public boolean canBeRidden() {
        return false;
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return FASoundRegistry.PTEROSAUR_LIVING;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return FASoundRegistry.PTEROSAUR_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return FASoundRegistry.PTEROSAUR_DEATH;
    }

    @Nullable
    @Override
    public BlockPos generateAirTarget() {
        if (this.isHungry()) {
            BlockPos groundPos = this.blockPosition();
            while (groundPos.getY() > 3 && level().isEmptyBlock(groundPos)) {
                groundPos = groundPos.below();
            }
            for (int i = 0; i < 10; i++) {
                BlockPos checkForWaterPos = groundPos.offset(getRandom().nextInt(16) - 8, 0, getRandom().nextInt(16) - 8);
                if (level().getBlockState(checkForWaterPos).getFluidState().is(FluidTags.WATER)) {
                    return checkForWaterPos.above();
                }
            }
        }
        return super.generateAirTarget();
    }

    protected void onReachAirTarget(BlockPos target) {
        if (level().getBlockState(target.below()).getFluidState().is(FluidTags.WATER) && this.isHungry()) {
            ItemStack stack2 = new ItemStack(BuiltInRegistries.ITEM.getRandomElementOf(ConventionalItemTags.RAW_FISHES_FOODS, this.getRandom()).orElseThrow().value(), 1);
            this.spawnAtLocation(stack2, 1);
            this.playSound(SoundEvents.GENERIC_SWIM, 0.7F, 1.0F + level().random.nextFloat() * 0.4F);
            this.playSound(SoundEvents.HOSTILE_SWIM, 0.4F, 1.0F + level().random.nextFloat() * 0.4F);
            if (this.level().isClientSide) {
                for (int i = 0; i < 20; ++i) {
                    double d0 = this.random.nextGaussian() * 0.02D;
                    double d1 = this.random.nextGaussian() * 0.02D;
                    double d2 = this.random.nextGaussian() * 0.02D;
                    double d3 = 10.0D;
                    this.level().addParticle(ParticleTypes.SPLASH, (target.below().getX() + 0.5D + (double) (this.random.nextFloat() * this.getBbWidth() * 2.0F) - (double) this.getBbWidth() - d0 * 10.0D), target.below().getY() + 1.0D + (double) (this.random.nextFloat() * this.getBbHeight()) - d1 * 10.0D, target.below().getZ() + 0.5D + (double) (this.random.nextFloat() * this.getBbWidth() * 2.0F) - (double) this.getBbWidth() - d2 * 10.0D, d0, d1, d2);
                }
            }
        }
    }

    public int getTakeoffTick() {
        return 6;
    }

    public boolean hasTakeoffAnimation(){
        return true;
    }
}
