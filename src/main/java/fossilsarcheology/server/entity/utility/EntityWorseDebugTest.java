package fossilsarcheology.server.entity.utility;

import fossilsarcheology.server.entity.FAEntityRegistry;
import fossilsarcheology.server.entity.prehistoric.EntityMeganeura;
import fossilsarcheology.server.entity.prehistoric.EntityPrehistoricSwimming;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.*;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.projectile.LargeFireball;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import java.util.EnumSet;

public class EntityWorseDebugTest extends PathfinderMob {

    public EntityWorseDebugTest(Level worldIn) {
        super(FAEntityRegistry.getSingleTypeFromClass(EntityWorseDebugTest.class), worldIn);
        this.moveControl = new EntityWorseDebugTest.FlightMoveHelper(this);
        this.navigation = new FlyingPathNavigation(this, worldIn);
    }

    @Override
    public boolean isNoAi() {
        return false;
    }

    protected void initEntityAI() {
        this.goalSelector.addGoal(1, new EntityWorseDebugTest.AIFireballAttack(this));
        this.goalSelector.addGoal(2, new AIWander());
        this.goalSelector.addGoal(3, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(4, new RandomLookAroundGoal(this));
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal(this, LivingEntity.class, false));
    }

    public static AttributeSupplier.Builder createWorseDebugTestAttributes() {
        return Mob.createMobAttributes()
            .add(Attributes.MAX_HEALTH, 1000.0)
            .add(Attributes.MOVEMENT_SPEED, 0.5)
            .add(Attributes.ATTACK_DAMAGE, 20.0);
    }

    public void performRangedAttack(LivingEntity target) {
        double d1 = target.xo - this.xo;
        double d2 = target.getBoundingBox().minY + (double) (target.getBbHeight() / 2.0F) - (this.yo + (double) (this.getBbHeight() / 2.0F));
        double d3 = target.zo - this.zo;
        double d0 = this.distanceToSqr(target);
        float f = Mth.sqrt(Mth.sqrt((float) d0)) * 0.5F;

        LargeFireball entitysmallfireball = new LargeFireball(this.level(), this, new Vec3(d1 + this.getRandom().nextGaussian() * (double) f, d2, d3 + this.getRandom().nextGaussian() * (double) f), 5);
        entitysmallfireball.yo = this.yo + (double) (this.getBbHeight() / 2.0F) + 0.5D;
        this.level().addFreshEntity(entitysmallfireball);
    }

    @Override
    public void die(DamageSource source) {
        level().explode(this, this.xo, this.yo, this.zo, 12, true, Level.ExplosionInteraction.MOB);
        super.die(source);
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.AMBIENT_CAVE.value();
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource damageSourceIn) {
        return SoundEvents.AMBIENT_CAVE.value();
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.ZOMBIFIED_PIGLIN_DEATH;
    }

    private boolean isDirectPathBetweenPoints(Vec3 vec3d) {
        BlockHitResult rayTrace = level().clip(new ClipContext(this.position().add(0, -0.25, 0), vec3d, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this));
        if (rayTrace != null && rayTrace.getLocation() != null) {
            BlockPos sidePos = rayTrace.getBlockPos();
            BlockPos pos = BlockPos.containing(rayTrace.getLocation());
            if (!level().isEmptyBlock(pos) || !level().isEmptyBlock(sidePos)) {
                return true;
            } else {
                return rayTrace.getType() != HitResult.Type.MISS;
            }
        }
        return true;
    }

    static class AIFireballAttack extends Goal {
        private final EntityWorseDebugTest mob;
        private int attackStep;
        private int attackTime;

        public AIFireballAttack(EntityWorseDebugTest mob) {
            this.mob = mob;
            this.setFlags(EnumSet.of(Flag.LOOK, Flag.MOVE));
        }

        public boolean canUse() {
            LivingEntity LivingEntity = this.mob.getTarget();
            return LivingEntity != null && LivingEntity.isAlive();
        }

        public void start() {
            this.attackStep = 0;
        }

        public void tick() {
            --this.attackTime;
            LivingEntity LivingEntity = this.mob.getTarget();
            double d0 = this.mob.distanceToSqr(LivingEntity);

            if (d0 < 4.0D) {
                if (this.attackTime <= 0) {
                    this.attackTime = 20;
                    this.mob.doHurtTarget(LivingEntity);
                }

                this.mob.getMoveControl().setWantedPosition(LivingEntity.xo, LivingEntity.yo, LivingEntity.zo, 1.0D);
            } else if (d0 < this.getFollowDistance() * this.getFollowDistance()) {
                double d1 = LivingEntity.xo - this.mob.xo;
                double d2 = LivingEntity.getBoundingBox().minY + (double) (LivingEntity.getBbHeight() / 2.0F) - (this.mob.yo + (double) (this.mob.getBbHeight() / 2.0F));
                double d3 = LivingEntity.zo - this.mob.zo;

                if (this.attackTime <= 0) {
                    ++this.attackStep;

                    if (this.attackStep <= 4) {
                        this.attackTime = 6;
                    } else {
                        this.attackTime = 20;
                        this.attackStep = 0;
                    }
                    this.mob.performRangedAttack(LivingEntity);
                }
                this.mob.getLookControl().setLookAt(LivingEntity, 10.0F, 10.0F);
            } else {
                this.mob.getNavigation().stop();
                this.mob.getMoveControl().setWantedPosition(LivingEntity.xo, LivingEntity.yo, LivingEntity.zo, 1.0D);
            }

            super.tick();
        }

        private double getFollowDistance() {
            AttributeInstance iattributeinstance = this.mob.getAttribute(Attributes.FOLLOW_RANGE);
            return iattributeinstance == null ? 16.0D : iattributeinstance.getValue();
        }
    }

    class FlightMoveHelper extends MoveControl {
        public FlightMoveHelper(EntityWorseDebugTest meganura) {
            super(meganura);
            this.speedModifier = 3F;
        }

        public void tick() {
            if (this.operation == Operation.MOVE_TO) {
                if (EntityWorseDebugTest.this.horizontalCollision) {
                    EntityWorseDebugTest.this.setYRot(EntityWorseDebugTest.this.getYRot() + 180.0F);
                    this.speedModifier = 0.1F;
                    BlockPos target = EntityMeganeura.getPositionRelativetoGround(EntityWorseDebugTest.this, EntityWorseDebugTest.this.level(), EntityWorseDebugTest.this.xo + EntityWorseDebugTest.this.random.nextInt(15) - 7, EntityWorseDebugTest.this.zo + EntityWorseDebugTest.this.random.nextInt(15) - 7, EntityWorseDebugTest.this.random);
                    this.wantedX = target.getX();
                    this.wantedY = target.getY();
                    this.wantedZ = target.getZ();
                }
                double d0 = this.wantedX - EntityWorseDebugTest.this.xo;
                double d1 = this.wantedY - EntityWorseDebugTest.this.yo;
                double d2 = this.wantedZ - EntityWorseDebugTest.this.zo;
                double d3 = d0 * d0 + d1 * d1 + d2 * d2;
                d3 = Mth.sqrt((float) d3);

                if (d3 < EntityWorseDebugTest.this.getAttackBoundingBox().getSize()) {
                    this.operation = Operation.WAIT;
                    EntityWorseDebugTest.this.setDeltaMovement(EntityWorseDebugTest.this.getDeltaMovement().multiply(0.5, 0.5, 0.05));
                } else {
                    EntityWorseDebugTest.this.addDeltaMovement(new Vec3(
                        d0 / d3 * 0.1D * this.speedModifier,
                        d1 / d3 * 0.1D * this.speedModifier,
                        d2 / d3 * 0.1D * this.speedModifier
                    ));

                    if (EntityWorseDebugTest.this.getTarget() == null) {
                        EntityWorseDebugTest.this.setYRot(-((float) Mth.atan2(EntityWorseDebugTest.this.getDeltaMovement().x, EntityWorseDebugTest.this.getDeltaMovement().z)) * (180F / (float) Math.PI));
                        EntityWorseDebugTest.this.yBodyRot = EntityWorseDebugTest.this.getYRot();
                    } else {
                        double d4 = EntityWorseDebugTest.this.getTarget().xo - EntityWorseDebugTest.this.xo;
                        double d5 = EntityWorseDebugTest.this.getTarget().zo - EntityWorseDebugTest.this.zo;
                        EntityWorseDebugTest.this.setYRot(-((float) Mth.atan2(d4, d5)) * (180F / (float) Math.PI));
                        EntityWorseDebugTest.this.yBodyRot = EntityWorseDebugTest.this.getYRot();
                    }
                }
            }
        }
    }

    class AIWander extends Goal {
        BlockPos target;

        public AIWander() {
            this.setFlags(EnumSet.of(Goal.Flag.MOVE));
        }

        public boolean canUse() {
            target = EntityMeganeura.getPositionRelativetoGround(EntityWorseDebugTest.this, EntityWorseDebugTest.this.level(), EntityWorseDebugTest.this.xo + EntityWorseDebugTest.this.random.nextInt(16) - 8, EntityWorseDebugTest.this.zo + EntityWorseDebugTest.this.random.nextInt(16) - 8, EntityWorseDebugTest.this.random);
            return EntityWorseDebugTest.this.random.nextInt(4) == 0;
        }

        public boolean canContinueToUse() {
            return false;
        }

        public void tick() {
            if (!EntityWorseDebugTest.this.isDirectPathBetweenPoints((target).getCenter())) {
                target = EntityMeganeura.getPositionRelativetoGround(EntityWorseDebugTest.this, EntityWorseDebugTest.this.level(), EntityWorseDebugTest.this.xo + EntityWorseDebugTest.this.random.nextInt(15) - 7, EntityWorseDebugTest.this.zo + EntityWorseDebugTest.this.random.nextInt(15) - 7, EntityWorseDebugTest.this.random);
            }
            if (EntityWorseDebugTest.this.level().isEmptyBlock(target)) {
                EntityWorseDebugTest.this.moveControl.setWantedPosition((double) target.getX() + 0.5D, (double) target.getY() + 0.5D, (double) target.getZ() + 0.5D, 0.25D);
                if (EntityWorseDebugTest.this.getTarget() == null) {
                    EntityWorseDebugTest.this.getLookControl().setLookAt((double) target.getX() + 0.5D, (double) target.getY() + 0.5D, (double) target.getZ() + 0.5D, 180.0F, 20.0F);

                }
            }
        }
    }
}
