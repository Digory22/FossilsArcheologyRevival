package fossilsarcheology.server.entity.prehistoric;

import com.google.common.base.Predicate;
import fossilsarcheology.client.render.ArthropleuraBuffer;
import fossilsarcheology.client.sound.FASoundRegistry;
import fossilsarcheology.server.entity.FAEntityRegistry;
import fossilsarcheology.server.entity.ai.*;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.BodyRotationControl;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.SitWhenOrderedToGoal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.pathfinder.NodeEvaluator;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.level.pathfinder.PathfindingContext;
import net.minecraft.world.level.storage.loot.LootTable;
import org.jetbrains.annotations.Nullable;

public class EntityArthropleura extends EntityPrehistoric {

    @Environment(EnvType.CLIENT)
    public ArthropleuraBuffer bodyBuffer;

    public EntityArthropleura(Level world) {
        super(FAEntityRegistry.getSingleTypeFromClass(EntityArthropleura.class), world, PrehistoricEntityType.ARTHROPLEURA, 1, 4, 10, 34, 0.15, 0.2, 5, 15);
        this.teenAge = 4;
        this.setActualSize(3F, 1.0F);
        minSize = 0.1F;
        maxSize = 0.4F;
        developsResistance = true;
        hasTeenTexture = true;
        pediaScale = 40;
        if (FabricLoader.getInstance().getEnvironmentType() == EnvType.CLIENT) {
            bodyBuffer = new ArthropleuraBuffer();
        }
    }

    protected BodyRotationControl createBodyControl() {
        return new EntityArthropleura.BodyHelper(this);
    }

    @Nullable
    protected ResourceKey<LootTable> getDefaultLootTable() {
        return ResourceKey.create(Registries.LOOT_TABLE, PrehistoricEntityType.BONELESS_LOOT);
    }

    @Override
    public String getTexture() {
        String gender = this.isBaby() ? "_baby" : this.getGender() == 0 ? "_female" : "_male";
        if (this.isTeen()) {
            gender = "_teen";
        }
        if (this.isSkeleton()) {
            return "fossil:textures/model/" + type.toString().toLowerCase() + "_0/" + type.toString().toLowerCase() + "_skeleton.png";
        }
        return "fossil:textures/model/" + type.toString().toLowerCase() + "_0/" + type.toString().toLowerCase() + gender + ".png";
    }

    public void registerGoals() {
        this.goalSelector.addGoal(0, new DinoAIFleeBattle(this, 1.0D));
        this.goalSelector.addGoal(1, new DinoMeleeAttackAI(this, 1.0D, false));
        this.goalSelector.addGoal(1, new FloatGoal(this));
        this.goalSelector.addGoal(2, new SitWhenOrderedToGoal(this));
        this.goalSelector.addGoal(3, new DinoAIWander(this, 1.0D, 5));
        this.goalSelector.addGoal(3, new DinoAIEatFeedersAndBlocks(this));
        this.targetSelector.addGoal(0, new DinoAIEatItems(this));
        this.goalSelector.addGoal(4, new DinoAIPanic(this, 1.5D));
        this.goalSelector.addGoal(6, new DinoAIFollowOwner(this, 1.0D, 10.0F, 2.0F));
        this.goalSelector.addGoal(7, new DinoAIWatchClosest(this, Player.class, 8.0F));
        this.goalSelector.addGoal(7, new DinoAILookIdle(this));
        this.targetSelector.addGoal(4, new DinoAIHunt(this, LivingEntity.class, true, (Predicate<Entity>) entity -> entity instanceof LivingEntity));
    }

    @Override
    public int getAttackLength() {
        return 25;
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

        return PrehistoricEntityTypeAI.Following.NORMAL;
    }

    @Override
    public PrehistoricEntityTypeAI.Jumping aiJumpType() {

        return PrehistoricEntityTypeAI.Jumping.BASIC;
    }

    @Override
    public PrehistoricEntityTypeAI.Response aiResponseType() {

        return PrehistoricEntityTypeAI.Response.SCARED;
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
        return Items.STICK;
    }

    @Override
    public int getAdultAge() {
        return 7;
    }

    @Override
    public void baseTick() {
        super.baseTick();
        if (level().isClientSide && !this.isNoAi()) {
            bodyBuffer.calculateChainSwingBuffer(120, 10, 2.5F, this);
        }
    }

    @Override
    public void tick() {
        super.tick();
        if (this.getAnimation() == ATTACK_ANIMATION && this.getAnimationTick() == 12 && this.getTarget() != null) {
            doAttack();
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
    public int getMaxHunger() {
        return 125;
    }

    @Override
    public boolean canBeRidden() {
        return false;
    }


    @Override
    protected SoundEvent getAmbientSound() {
        return FASoundRegistry.ARTHROPLEURA_LIVING;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return FASoundRegistry.ARTHROPLEURA_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return FASoundRegistry.ARTHROPLEURA_DEATH;
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState blockIn) {
        this.playSound(FASoundRegistry.ARTHROPLEURA_WALK, 0.15F, 1.0F);
    }

    public boolean isMoving() {
        double d0 = this.xo - this.xOld;
        double d1 = this.zo - this.zOld;
        return d0 * d0 + d1 * d1 > 0.500000277905201E-7D;
    }

    @Override
    public boolean isFood(ItemStack stack) {
        return false;
    }

    @Nullable
    @Override
    public AgeableMob getBreedOffspring(ServerLevel level, AgeableMob otherParent) {
        return null;
    }

    @Override
    public void onPlayerJump(int jumpPower) {

    }

    class MoveHelper extends MoveControl {

        public MoveHelper(Mob MobIn) {
            super(MobIn);
        }

        public void tick() {
            if (this.operation == Operation.STRAFE) {
                float f = (float) this.mob.getAttribute(Attributes.MOVEMENT_SPEED).getValue();
                float f1 = (float) this.speedModifier * f;
                float f2 = this.strafeForwards;
                float f3 = this.strafeRight;
                float f4 = Mth.sqrt(f2 * f2 + f3 * f3);

                if (f4 < 1.0F) {
                    f4 = 1.0F;
                }

                f4 = f1 / f4;
                f2 = f2 * f4;
                f3 = f3 * f4;
                float f5 = Mth.sin(this.mob.getYRot() * 0.017453292F);
                float f6 = Mth.cos(this.mob.getYRot() * 0.017453292F);
                float f7 = f2 * f6 - f3 * f5;
                float f8 = f3 * f6 + f2 * f5;
                PathNavigation pathnavigate = this.mob.getNavigation();

                if (pathnavigate != null) {
                    NodeEvaluator nodeprocessor = pathnavigate.getNodeEvaluator();

                    if (nodeprocessor != null && nodeprocessor.getPathType(new PathfindingContext(this.mob.level(), this.mob), Mth.floor(this.mob.xo + (double) f7), Mth.floor(this.mob.yo), Mth.floor(this.mob.zo + (double) f8)) != PathType.WALKABLE) {
                        this.strafeForwards = 1.0F;
                        this.strafeRight = 0.0F;
                        f1 = f;
                    }
                }

                this.mob.setSpeed(f1);
                this.mob.setZza(this.strafeForwards);
                this.mob.setXxa(this.strafeRight);
                this.operation = Operation.WAIT;
            } else if (this.operation == Operation.MOVE_TO) {
                this.operation = Operation.WAIT;
                double d0 = this.wantedX - this.mob.xo;
                double d1 = this.wantedZ - this.mob.zo;
                double d2 = this.wantedY - this.mob.yo;
                double d3 = d0 * d0 + d2 * d2 + d1 * d1;

                if (d3 < 2.500000277905201E-7D) {
                    this.mob.setZza(0.0F);
                    return;
                }

                float f9 = (float) (Mth.atan2(d1, d0) * (180D / Math.PI)) - 90.0F;
                this.mob.setYRot(this.rotlerp(this.mob.getYRot(), f9, 90.0F));
                this.mob.setSpeed((float) (this.getSpeedModifier() * this.mob.getAttribute(Attributes.MOVEMENT_SPEED).getValue()));

                if (d2 > (double) this.mob.maxUpStep() && d0 * d0 + d1 * d1 < (double) Math.max(1.0F, this.mob.getBbWidth())) {
                    this.mob.getJumpControl().jump();
                    this.operation = Operation.JUMPING;
                }
            } else if (this.operation == Operation.JUMPING) {
                this.mob.setSpeed((float) (this.getSpeedModifier() * this.mob.getAttribute(Attributes.MOVEMENT_SPEED).getValue()));

                if (this.mob.onGround()) {
                    this.operation = Operation.WAIT;
                }
            } else {
                this.mob.setZza(0.0F);
            }
        }

    }

    public class BodyHelper extends BodyRotationControl {
        private EntityArthropleura living;
        /**
         * Used to progressively ajust the rotation of the body to the rotation of the head
         */
        private int rotationTickCounter;
        private float prevRenderYawHead;
        public BodyHelper(EntityArthropleura arthropleura) {
            super(arthropleura);
            this.living = arthropleura;
        }

        @Override
        public void clientTick() {
            double d0 = this.living.xo - this.living.xOld;
            double d1 = this.living.zo - this.living.zOld;

            if (d0 * d0 + d1 * d1 > 1.500000277905201E-7D) {
                this.living.yBodyRot = this.living.getYRot();
                this.living.setYHeadRot(this.computeAngleWithBound(this.living.yBodyRot, this.living.getYHeadRot(), 100.0F));
                this.prevRenderYawHead = this.living.getYHeadRot();
                this.rotationTickCounter = 0;
            } else {
                if (this.living.getPassengers().isEmpty() || !(this.living.getPassengers().get(0) instanceof Mob)) {
                    float f = 75.0F;

                    if (Math.abs(this.living.getYHeadRot() - this.prevRenderYawHead) > 15.0F) {
                        this.rotationTickCounter = 0;
                        this.prevRenderYawHead = this.living.getYHeadRot();
                    } else {
                        ++this.rotationTickCounter;
                        int i = 10;

                        if (this.rotationTickCounter > 10) {
                            f = Math.max(1.0F - (float) (this.rotationTickCounter - 10) / 10.0F, 0.0F) * 75.0F;
                        }
                    }

                    this.living.yBodyRot = this.computeAngleWithBound(this.living.getYHeadRot(), this.living.yBodyRot, f);
                }
            }
        }

        private float computeAngleWithBound(float p_75665_1_, float p_75665_2_, float p_75665_3_) {
            float f = Mth.wrapDegrees(p_75665_1_ - p_75665_2_);

            if (f < -p_75665_3_) {
                f = -p_75665_3_;
            }

            if (f >= p_75665_3_) {
                f = p_75665_3_;
            }

            return p_75665_1_ - f;
        }
    }
}
