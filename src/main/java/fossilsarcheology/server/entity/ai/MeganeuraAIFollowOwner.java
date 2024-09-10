package fossilsarcheology.server.entity.ai;

import fossilsarcheology.mixin.MoveControlAccessor;
import fossilsarcheology.server.entity.prehistoric.EntityMeganeura;
import fossilsarcheology.server.entity.prehistoric.OrderType;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.pathfinder.PathType;

import java.util.EnumSet;

public class MeganeuraAIFollowOwner extends Goal {
    private final EntityMeganeura tameable;
    private final double followSpeed;
    Level world;
    float maxDist;
    float minDist;
    private LivingEntity owner;
    private int timeToRecalcPath;
    private float oldWaterCost;

    public MeganeuraAIFollowOwner(EntityMeganeura tameableIn, double followSpeedIn, float minDistIn, float maxDistIn) {
        this.tameable = tameableIn;
        this.world = tameableIn.level();
        this.followSpeed = followSpeedIn;
        this.minDist = minDistIn;
        this.maxDist = maxDistIn;
        this.setFlags(EnumSet.of(Flag.LOOK, Flag.MOVE));
    }

    public boolean canUse() {
        LivingEntity LivingEntity = this.tameable.getOwner();

        if (LivingEntity == null) {
            return false;
        } else if (LivingEntity instanceof Player && ((Player) LivingEntity).isSpectator()) {
            return false;
        }
        if (this.tameable.currentOrder != OrderType.FOLLOW) {
            return false;
        } else if (this.tameable.distanceToSqr(LivingEntity) < (double) (this.minDist * this.minDist)) {
            return false;
        } else {
            this.owner = LivingEntity;
            return true;
        }
    }

    public boolean canContinueToUse() {
        return ((MoveControlAccessor) this.tameable.getMoveControl()).getOperation() != MoveControl.Operation.WAIT || this.tameable.distanceToSqr(this.owner) > (double) (this.maxDist * this.maxDist) && !this.tameable.isInSittingPose();
    }

    public void start() {
        this.timeToRecalcPath = 0;
        this.oldWaterCost = this.tameable.getPathfindingMalus(PathType.WATER);
        this.tameable.setPathfindingMalus(PathType.WATER, 0.0F);
    }

    public void stop() {
        this.owner = null;
        this.tameable.setPathfindingMalus(PathType.WATER, this.oldWaterCost);
        ((MoveControlAccessor) this.tameable.getMoveControl()).setOperation(MoveControl.Operation.WAIT);
    }

    private boolean isEmptyBlock(BlockPos pos) {
        BlockState iblockstate = this.world.getBlockState(pos);
        return iblockstate.isAir() || !Block.isShapeFullBlock(iblockstate.getShape(this.world, pos));
    }

    @SuppressWarnings("deprecation")
    public void tick() {
        this.tameable.getLookControl().setLookAt(this.owner, 10.0F, (float) this.tameable.getMaxHeadXRot());

        if (!this.tameable.isInSittingPose()) {
            if (--this.timeToRecalcPath <= 0) {
                this.timeToRecalcPath = 10;

                this.tameable.getMoveControl().setWantedPosition(this.owner.xo, this.owner.yo + this.owner.getEyeHeight(), this.owner.zo, 0.25D);
                if (!this.tameable.isLeashed()) {
                    if (this.tameable.distanceToSqr(this.owner) >= 50.0D) {
                        int i = Mth.floor(this.owner.xo) - 2;
                        int j = Mth.floor(this.owner.zo) - 2;
                        int k = Mth.floor(this.owner.getBoundingBox().minY);

                        for (int l = 0; l <= 4; ++l) {
                            for (int i1 = 0; i1 <= 4; ++i1) {
                                if ((l < 1 || i1 < 1 || l > 3 || i1 > 3) && this.isEmptyBlock(new BlockPos(i + l, k, j + i1)) && this.isEmptyBlock(new BlockPos(i + l, k + 1, j + i1))) {
                                    this.tameable.absMoveTo((float) (i + l) + 0.5F, (double) k + 1.5, (float) (j + i1) + 0.5F, this.tameable.getYRot(), this.tameable.getXRot());
                                    ((MoveControlAccessor) this.tameable.getMoveControl()).setOperation(MoveControl.Operation.WAIT);
                                    return;
                                }
                            }
                        }
                    }
                }

            }
        }
    }
}