package fossilsarcheology.server.entity.prehistoric;

import com.github.alexthe666.citadel.animation.Animation;
import com.google.common.base.Predicate;
import fossilsarcheology.client.sound.FASoundRegistry;
import fossilsarcheology.server.entity.FAEntityRegistry;
import fossilsarcheology.server.entity.ai.*;
import fossilsarcheology.server.util.FoodMappings;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.SitWhenOrderedToGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.AABB;

public class EntityDiplodocus extends EntityPrehistoric {

    public static final Animation ANIMATION_EATLEAVES = Animation.create(50);

    public EntityDiplodocus(Level world) {
        super(FAEntityRegistry.getSingleTypeFromClass(EntityDiplodocus.class), world, PrehistoricEntityType.DIPLODOCUS, 2, 40, 15, 170, 0.2, 0.3, 0, 15);
        this.setActualSize(1.85F, 1.85F);
        this.nearByMobsAllowed = 8;
        minSize = 0.2F;
        maxSize = 2.9F;
        teenAge = 9;
        developsResistance = true;
        breaksBlocks = true;
        this.ridingY = 2.0F;
        this.ridingXZ = -0.2F;
        this.pediaScale = 30F;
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
        this.goalSelector.addGoal(5, new DinoAIFollowOwner(this, 1.0D, 10.0F, 2.0F));
        this.goalSelector.addGoal(6, new DinoAIWatchClosest(this, Player.class, 8.0F));
        this.goalSelector.addGoal(6, new DinoAILookIdle(this));
        this.targetSelector.addGoal(1, new DinoAIOwnerHurtByTarget(this));
        this.targetSelector.addGoal(2, new DinoAIOwnerHurtTarget(this));
        this.targetSelector.addGoal(3, new DinoAIHurtByTarget(this));
        this.targetSelector.addGoal(4, new DinoAIHunt(this, LivingEntity.class, true, (Predicate<Entity>) entity -> entity instanceof LivingEntity));
    }

    @Override
    public int getAttackLength() {
        return 40;
    }

    @Override
    public void setSpawnValues() {
    }

    @Override
    public PrehistoricEntityTypeAI.Activity aiActivityType() {
        return PrehistoricEntityTypeAI.Activity.BOTH;
    }

    @Override
    public PrehistoricEntityTypeAI.Attacking aiAttackType() {
        return PrehistoricEntityTypeAI.Attacking.TAILSWING;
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
        return PrehistoricEntityTypeAI.Taming.IMPRINTING;
    }

    @Override
    public PrehistoricEntityTypeAI.Untaming aiUntameType() {
        return PrehistoricEntityTypeAI.Untaming.STARVE;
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
        return Items.STICK;
    }

    @Override
    public int getAdultAge() {
        return 20;
    }

    @Override
    public int getTailSegments() {
        return 4;
    }

    @Override
    public void tick() {
        super.tick();
        if(this.isHungry() && !this.isMovementBlockedSoft() && this.getAnimation() == NO_ANIMATION && random.nextInt(100) == 0 && this.yo < level().getHeight(Heightmap.Types.WORLD_SURFACE, (int)xo, (int)zo)){
            BlockPos pos = this.blockPosition().above((int) this.getBbHeight());
            float scale = this.getAgeScale() / maxSize;
            while(pos.getY() < 256 && pos.getY() - this.yo <= 19F * scale){
                if(level().getBlockState(pos).is(BlockTags.LEAVES)){
                    break;
                }
                pos = pos.above();
            }
            if(level().getBlockState(pos).is(BlockTags.LEAVES)){
                this.setAnimation(ANIMATION_EATLEAVES);
            }
        }
        if(this.getAnimation() == ANIMATION_EATLEAVES){
            this.setDeltaMovement(0, this.getDeltaMovement().y, 0);
        }
        if(this.getAnimation() == ANIMATION_EATLEAVES && this.getAnimationTick() == 16){
            BlockPos pos = this.blockPosition().above((int) this.getBbHeight());
            while(pos.getY() < 256 && pos.getY() - this.yo <= 19F){
                if(level().getBlockState(pos).is(BlockTags.LEAVES)){
                    break;
                }
                pos = pos.above();
            }
            if(level().getBlockState(pos).is(BlockTags.LEAVES)){
                int range = 2;
                for(int i = -range; i < range; i++){
                    for(int j = -range; j < range; j++){
                        for(int k = -range; k < range; k++){
                            BlockPos leafPos = pos.offset(i, j, k);
                            if(level().getBlockState(leafPos).is(BlockTags.LEAVES)) {
                                this.setHunger(Math.min(this.getMaxHunger(), this.getHunger() + FoodMappings.INSTANCE.getBlockFoodAmount(level().getBlockState(leafPos).getBlock(), this.type.diet)));
                                level().destroyBlock(leafPos, false);
                            }
                        }
                    }
                }
            }
        }
        if (this.getAnimation() == ATTACK_ANIMATION && this.getAnimationTick() == 19 && this.getTarget() != null) {
            doAttack();
            doAttackKnockback(0.5F);
        }
    }

    @Override
    public AABB getAttackBoundingBox() {
        return this.getAttackBoundingBox().inflate(6.0F, 6.0F, 6.0F);
    }


    @Override
    public boolean doHurtTarget(Entity entity) {
        if (this.getAnimation() != ATTACK_ANIMATION) {
            this.setAnimation(ATTACK_ANIMATION);
        }
        return false;
    }

    @Override
    public int getMaxHunger() {
        return 275;
    }

    @Override
    public boolean canBeRidden() {
        return true;
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return FASoundRegistry.DIPLODOCUS_LIVING;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return FASoundRegistry.DIPLODOCUS_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return FASoundRegistry.DIPLODOCUS_DEATH;
    }

    @Override
    public Animation[] getAnimations() {
        return new Animation[]{SPEAK_ANIMATION, ATTACK_ANIMATION, ANIMATION_EATLEAVES};
    }

}
