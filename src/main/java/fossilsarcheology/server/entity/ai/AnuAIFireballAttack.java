package fossilsarcheology.server.entity.ai;

import fossilsarcheology.server.entity.monster.EntityAnu;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.monster.RangedAttackMob;

import java.util.EnumSet;

public class AnuAIFireballAttack extends Goal {
    private final EntityAnu entityHost;
    private final RangedAttackMob rangedAttackEntityHost;
    private LivingEntity attackTarget;
    private int rangedAttackTime;
    private double entityMoveSpeed;
    private int field_75318_f;
    private int field_96561_g;
    private int maxRangedAttackTime;
    private float field_96562_i;
    private float field_82642_h;

    public AnuAIFireballAttack(EntityAnu mob, double d, int i, float f) {
        this(mob, d, i, i, f);
    }

    public AnuAIFireballAttack(EntityAnu anu, double d, int i0, int i1, float f) {
        this.rangedAttackTime = -1;

        if (!(anu instanceof LivingEntity)) {
            throw new IllegalArgumentException("ArrowAttackGoal requires Mob implements RangedAttackMob");
        } else {
            this.rangedAttackEntityHost = anu;
            this.entityHost = anu;
            this.entityMoveSpeed = d;
            this.field_96561_g = i0;
            this.maxRangedAttackTime = i1;
            this.field_96562_i = f;
            this.field_82642_h = f * f;
            this.setFlags(EnumSet.of(Flag.TARGET));
        }
    }

    /**
     * Returns whether the Goal should begin execution.
     */
    @Override
    public boolean canUse() {
        LivingEntity LivingEntity = this.entityHost.getTarget();

        if (LivingEntity == null) {
            return false;
        } else {
            this.attackTarget = LivingEntity;
            return entityHost.getAttackMode() == 1;
        }
    }

    @Override
    public boolean canContinueToUse() {
        return this.canUse() || !this.entityHost.getNavigation().isDone();
    }

    @Override
    public void stop() {
        this.attackTarget = null;
        this.field_75318_f = 0;
        this.rangedAttackTime = -1;
    }

    /**
     * Updates the task
     */
    @Override
    public void tick() {
        double d0 = this.entityHost.distanceToSqr(this.attackTarget.getX(), this.attackTarget.getBoundingBox().minY, this.attackTarget.getZ());
        boolean flag = this.entityHost.getSensing().hasLineOfSight(this.attackTarget);

        if (flag) {
            ++this.field_75318_f;
        } else {
            this.field_75318_f = 0;
        }

        if (d0 <= (double) this.field_82642_h && this.field_75318_f >= 20) {
            this.entityHost.getNavigation().stop();
        } else {
            this.entityHost.getNavigation().moveTo(this.attackTarget, this.entityMoveSpeed);
        }

        this.entityHost.getLookControl().setLookAt(this.attackTarget, 30.0F, 30.0F);
        float f;

        if (--this.rangedAttackTime == 0) {
            if (d0 > (double) this.field_82642_h || !flag) {
                return;
            }

            f = Mth.sqrt((float) d0) / this.field_96562_i;
            float f1 = f;

            if (f < 0.1F) {
                f1 = 0.1F;
            }

            if (f1 > 1.0F) {
                f1 = 1.0F;
            }

            this.rangedAttackEntityHost.performRangedAttack(this.attackTarget, f1);
            this.rangedAttackTime = Mth.floor(f * (float) (this.maxRangedAttackTime - this.field_96561_g) + (float) this.field_96561_g);
        } else if (this.rangedAttackTime < 0) {
            f = Mth.sqrt((float) d0) / this.field_96562_i;
            this.rangedAttackTime = Mth.floor(f * (float) (this.maxRangedAttackTime - this.field_96561_g) + (float) this.field_96561_g);
        }
    }
}
