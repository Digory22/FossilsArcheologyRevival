package fossilsarcheology.server.entity.ai;

import fossilsarcheology.server.entity.EntityFishBase;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

public class FishAIFindWaterTarget extends Goal {
    private final EntityFishBase mob;

    public FishAIFindWaterTarget(EntityFishBase mob) {
        this.mob = mob;
    }

    @Override
    public boolean canUse() {
        if (!this.mob.isInWater()) {
            return false;
        }
        if (this.mob.getRandom().nextFloat() < 0.5F) {
            Path path = this.mob.getNavigation().getPath();
            if (!this.mob.getNavigation().isDone() && !isDirectPathBetweenPoints(this.mob, this.mob.position(), path.getTarget().getBottomCenter()) || path != null && path.getTarget() != null && this.mob.distanceToSqr(path.getTarget().getBottomCenter()) < 3) {
                this.mob.getNavigation().stop();
            }
            if (this.mob.getNavigation().isDone()) {
                BlockPos vec3 = this.findWaterTarget();
                if (vec3 != null) {
                    this.mob.getNavigation().moveTo(vec3.getX() + 0.5D, vec3.getY() + 0.5D, vec3.getZ() + 0.5D, 1.0);
                    return true;
                }
            }
        }
        return false;
    }

    public boolean isDirectPathBetweenPoints(Entity entity, Vec3 vec1, Vec3 vec2) {
        HitResult movingobjectposition = entity.level().clip(new ClipContext(vec1, new Vec3(vec2.x, vec2.y + (double) entity.getBbHeight() * 0.5D, vec2.z), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, entity));
        return movingobjectposition == null || movingobjectposition.getType() != HitResult.Type.BLOCK;
    }

    @Override
    public boolean canContinueToUse() {
        return false;
    }

    public BlockPos findWaterTarget() {
        RandomSource rand = this.mob.getRandom();
        if (this.mob.getTarget() == null) {
            for (int i = 0; i < 10; i++) {
                BlockPos randPos = this.mob.blockPosition().offset(rand.nextInt(16) - 8, rand.nextInt(8) - 4, rand.nextInt(16) - 8);
                if (this.mob.level().getBlockState(randPos).getFluidState().is(FluidTags.WATER) && this.mob.isDirectPathBetweenPoints(this.mob.position(), new Vec3(randPos.getX() + 0.5, randPos.getY() + 0.5, randPos.getZ() + 0.5))) {
                    return randPos;
                }
            }
        } else {
            BlockPos blockpos1;
            blockpos1 = new BlockPos(this.mob.getTarget().blockPosition());
            if (this.mob.level().getBlockState(blockpos1).getFluidState().is(FluidTags.WATER)) {
                return blockpos1;
            }
        }
        return null;
    }
}
