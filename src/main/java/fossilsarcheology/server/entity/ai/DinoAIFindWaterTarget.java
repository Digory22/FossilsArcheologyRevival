package fossilsarcheology.server.entity.ai;

import fossilsarcheology.server.entity.prehistoric.EntityPrehistoricSwimming;
import fossilsarcheology.server.entity.prehistoric.OrderType;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

import java.util.Comparator;

public class DinoAIFindWaterTarget extends Goal {
    protected final DinoAIFindWaterTarget.Sorter fleePosSorter;
    private final Animal mob;
    private final int range;
    private final boolean avoidAttacker;

    public DinoAIFindWaterTarget(Animal mob, int range, boolean avoidAttacker) {
        this.mob = mob;
        this.range = range;
        this.avoidAttacker = avoidAttacker;
        fleePosSorter = new Sorter(mob);
    }

    @Override
    public boolean canUse() {
        if (!this.mob.isInWater() || this.mob.isPassenger() || this.mob instanceof EntityPrehistoricSwimming && (((EntityPrehistoricSwimming) this.mob).currentOrder != OrderType.WANDER)) {
            return false;
        }
        if (this.mob.getRandom().nextFloat() < 0.5F) {
            BlockPos vec3 = this.findWaterTarget();
            if (vec3 != null) {
                this.mob.getMoveControl().setWantedPosition(vec3.getX() + 0.5D, vec3.getY() + 0.5D, vec3.getZ() + 0.5D, 1.0);
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean canContinueToUse() {
        return false;
    }

    public BlockPos findWaterTarget() {
        RandomSource rand = this.mob.getRandom();
        if (this.mob.getTarget() == null || this.mob.getTarget().isDeadOrDying()) {
            for (int i = 0; i < 20; i++) {
                BlockPos randPos = this.mob.blockPosition().offset(rand.nextInt(16) - 7, rand.nextInt(8) - 4, rand.nextInt(16) - 7);
                if (this.mob.level().getBlockState(randPos).getFluidState().is(FluidTags.WATER) && isDirectPathBetweenPoints(mob, this.mob.position(), new Vec3(randPos.getX() + 0.5, randPos.getY() + 0.5, randPos.getZ() + 0.5))) {
                    return randPos;
                }
            }
        } else {
            BlockPos blockpos1 = this.mob.getTarget().blockPosition();
            return new BlockPos(blockpos1.getX(), blockpos1.getY(), blockpos1.getZ());
        }
        return null;
    }


    public boolean isDirectPathBetweenPoints(Entity entity, Vec3 vec1, Vec3 vec2) {
        HitResult movingobjectposition = entity.level().clip(new ClipContext(vec1, new Vec3(vec2.x, vec2.y + 0.5D, vec2.z), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this.mob));
        return movingobjectposition == null || movingobjectposition.getType() != HitResult.Type.BLOCK;
    }

    public class Sorter implements Comparator<BlockPos> {
        private BlockPos pos;

        public Sorter(Entity theEntityIn) {
            this.pos = theEntityIn.blockPosition();
        }

        //further; more prefered.
        @Override
        public int compare(BlockPos p_compare_1_, BlockPos p_compare_2_) {
            this.pos = DinoAIFindWaterTarget.this.mob.blockPosition();
            double d0 = this.pos.distSqr(p_compare_1_);
            double d1 = this.pos.distSqr(p_compare_2_);
            return Double.compare(d1, d0);
        }
    }
}
