package fossilsarcheology.server.entity.ai;

import fossilsarcheology.server.entity.prehistoric.EntityPrehistoric;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;

import java.util.EnumSet;

public class DinoAILeapAtTarget extends Goal {
    final EntityPrehistoric dino;
    LivingEntity leapTarget;

    public DinoAILeapAtTarget(EntityPrehistoric dino) {
        this.dino = dino;
        this.setFlags(EnumSet.of(Flag.LOOK, Flag.MOVE));
    }

    @Override
    public boolean canUse() {
        this.leapTarget = this.dino.getTarget();
        if (!dino.useSpecialAttack()) {
            return false;
        }
        if (dino.getAnimation() == dino.getExtraAnimation(0)) {
            return false;
        }
        if (dino.isInSittingPose()) {
            return false;
        }
        if (dino.isPassenger()) {
            return false;
        }
        if (this.leapTarget == null) {
            return false;
        } else {
            double d0 = this.dino.distanceToSqr(this.leapTarget);
            return (d0 <= 16.0D) && this.dino.onGround() && !dino.isMovementBlockedSoft();
        }
    }

    @Override
    public boolean canContinueToUse() {
        return !this.dino.onGround();
    }

    @Override
    public void start() {
        if (dino.getAnimation() != dino.getExtraAnimation(0)) {
            dino.setAnimation(dino.getExtraAnimation(0));
        }
        dino.lookAt(this.leapTarget, 100.0F, 100.0F);
    }

}
