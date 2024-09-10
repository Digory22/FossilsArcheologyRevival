package fossilsarcheology.server.entity.ai;

import fossilsarcheology.server.entity.prehistoric.EntityPrehistoricFlying;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;


public class DinoAIFindAirTarget extends Goal {
    private final EntityPrehistoricFlying prehistoric;

    public DinoAIFindAirTarget(EntityPrehistoricFlying prehistoric) {
        this.prehistoric = prehistoric;
    }

    @Override
    public boolean canUse() {
        if (prehistoric != null) {
            if (!prehistoric.isFlying()) {
                return false;
            }
            if (prehistoric.isInSittingPose()) {
                return false;
            }
            if (prehistoric.isBaby()) {
                return false;
            }
            if (prehistoric.getOwner() != null && prehistoric.getPassengers().contains(prehistoric.getOwner())) {
                return false;
            }
            if (prehistoric.airTarget != null && (prehistoric.distanceToSqr(new Vec3(prehistoric.airTarget.getX(), prehistoric.yo, prehistoric.airTarget.getZ())) > 3 || EntityPrehistoricFlying.isTargetBlocked(prehistoric, prehistoric.airTarget.getCenter()))) {
                prehistoric.airTarget = null;
            }

            if (prehistoric.airTarget != null) {
                return false;
            } else {
                BlockPos pos = this.findAirTarget();

                if (pos == null) {
                    return false;
                } else {
                    prehistoric.airTarget = pos;
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public boolean canContinueToUse() {
        return prehistoric.airTarget != null && !EntityPrehistoricFlying.isTargetBlocked(prehistoric, prehistoric.airTarget.getCenter());
    }

    public BlockPos findAirTarget() {
        if (prehistoric.canSleep() && !prehistoric.isInWaterOrRain()) {
            for (int i = 0; i < 10; i++) {
                BlockPos pos = EntityPrehistoricFlying.getBlockInView(prehistoric);
                if (pos != null && prehistoric.level().getBlockState(pos).isAir() && !EntityPrehistoricFlying.isTargetBlocked(prehistoric, (pos.getCenter()))) {
                    while (prehistoric.level().getBlockState(pos).isAir() && pos.getY() > 3) {
                        pos = pos.below();
                    }
                    return pos.above();
                }
            }
        }
        if (prehistoric.getTarget() == null) {
            return prehistoric.generateAirTarget();
        } else {
            BlockPos pos = new BlockPos((int) prehistoric.getTarget().xo, (int) prehistoric.getTarget().yo, (int) prehistoric.getTarget().zo);
            if (prehistoric.level().getBlockState(pos).isAir()) {
                return pos;
            }
        }
        return prehistoric.blockPosition();
    }
}
