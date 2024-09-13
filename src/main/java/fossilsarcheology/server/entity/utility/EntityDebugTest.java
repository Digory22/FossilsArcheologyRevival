package fossilsarcheology.server.entity.utility;

import fossilsarcheology.server.entity.FAEntityRegistry;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.LargeFireball;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import java.util.EnumSet;

public class EntityDebugTest extends PathfinderMob {

    public EntityDebugTest(Level worldIn) {
        super(FAEntityRegistry.getSingleTypeFromClass(EntityDebugTest.class), worldIn);
    }

    @Override
    public boolean isNoAi() {
        return false;
    }

    protected void registerGoals() {
        this.goalSelector.addGoal(1, new FloatGoal(this));
        this.goalSelector.addGoal(2, new RestrictSunGoal(this));
        this.goalSelector.addGoal(3, new FleeSunGoal(this, 1.0D));
        this.goalSelector.addGoal(4, new EntityDebugTest.AIFireballAttack(this));
        this.goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 1.0D));
        this.goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(6, new RandomLookAroundGoal(this));
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal(this, LivingEntity.class, false));
    }

    public static AttributeSupplier.Builder createDebugTestAttributes() {
        return PathfinderMob.createMobAttributes()
            .add(Attributes.MAX_HEALTH, 800)
            .add(Attributes.MOVEMENT_SPEED, 0.5)
            .add(Attributes.ATTACK_DAMAGE, 20);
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

    /*public void shoot(Entity entity, double x, double y, double z, float velocity, float inaccuracy) {
        float f = Mth.sqrt((float) (x * x + y * y + z * z));
        x = x / (double) f;
        y = y / (double) f;
        z = z / (double) f;
        x = x + this.random.nextGaussian() * 0.007499999832361937D * (double) inaccuracy;
        y = y + this.random.nextGaussian() * 0.007499999832361937D * (double) inaccuracy;
        z = z + this.random.nextGaussian() * 0.007499999832361937D * (double) inaccuracy;
        x = x * (double) velocity;
        y = y * (double) velocity;
        z = z * (double) velocity;
        entity.getDeltaMovement().x = x;
        entity.getDeltaMovement().y = y;
        entity.getDeltaMovement().z = z;
        float f1 = Mth.sqrt(x * x + z * z);
        entity.setYRot((float) (Mth.atan2(x, z) * (180D / Math.PI));
        entity.getXRot() = (float) (Mth.atan2(y, f1) * (180D / Math.PI));
        entity.prevRotationYaw = entity.getYRot();
        entity.xRotO = entity.getXRot();
    }*/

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


    static class AIFireballAttack extends Goal {
        private final EntityDebugTest mob;
        private int attackStep;
        private int attackTime;

        public AIFireballAttack(EntityDebugTest mob) {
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
}
