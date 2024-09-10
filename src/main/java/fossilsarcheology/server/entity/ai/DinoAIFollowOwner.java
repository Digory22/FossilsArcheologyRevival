package fossilsarcheology.server.entity.ai;

import fossilsarcheology.server.entity.prehistoric.EntityPrehistoric;
import fossilsarcheology.server.entity.prehistoric.EntityPrehistoricFlying;
import fossilsarcheology.server.entity.prehistoric.EntityPrehistoricSwimming;
import fossilsarcheology.server.entity.prehistoric.OrderType;
import fossilsarcheology.server.util.BlockStateUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.pathfinder.PathType;

import java.util.EnumSet;

public class DinoAIFollowOwner extends Goal {
    final Level theWorld;
    final float maxDist;
    final float minDist;
    private final EntityPrehistoric prehistoric;
    private final double speed;
    private final PathNavigation petPathfinder;
    private LivingEntity theOwner;
    private int counter;

    public DinoAIFollowOwner(EntityPrehistoric prehistoric, double speed, float minDist, float maxDist) {
        this.prehistoric = prehistoric;
        this.theWorld = prehistoric.level();
        this.speed = speed;
        this.petPathfinder = prehistoric.getNavigation();
        this.minDist = minDist;
        this.maxDist = maxDist;
        this.setFlags(EnumSet.of(Flag.LOOK, Flag.MOVE));
    }

    /**
     * Returns whether the Goal should begin execution.
     */
    @Override
    public boolean canUse() {
        LivingEntity LivingEntity = this.prehistoric.getOwner();

        if (LivingEntity == null) {
            return false;
        } else if (this.prehistoric.currentOrder != OrderType.FOLLOW) {
            return false;
        } else if (LivingEntity.isPassengerOfSameVehicle(this.prehistoric)) {
            return false;
        } else if (this.prehistoric.distanceToSqr(LivingEntity) < (double) (this.minDist * this.minDist)) {
            return false;
        } else {
            this.theOwner = LivingEntity;
            return true;
        }
    }

    @Override
    public boolean canContinueToUse() {
        return !this.petPathfinder.isDone() && this.prehistoric.distanceToSqr(this.theOwner) > (double) (this.maxDist * this.maxDist) && !this.prehistoric.isInSittingPose();
    }

    @Override
    public void start() {
        this.counter = 0;
        boolean avoidsWater = this.prehistoric.getPathfindingMalus(PathType.WATER) == 0;
        this.prehistoric.setPathfindingMalus(PathType.WATER, 0.0F);
        if (this.prehistoric.isInSittingPose()) {
            this.prehistoric.setInSittingPose(false);
        }
        if (this.prehistoric.isSleeping()) {
            this.prehistoric.setSleeping(false);
        }
    }
    
    @Override
    public void stop() {
        this.theOwner = null;
        this.petPathfinder.stop();
        this.prehistoric.setPathfindingMalus(PathType.WATER, 0.0F);
    }

    private boolean isEmptyBlock(BlockPos pos) {
        BlockState iblockstate = this.theWorld.getBlockState(pos);
        return iblockstate.isAir() || !Block.isShapeFullBlock(iblockstate.getShape(this.theWorld, pos));
    }

    @Override
    public void tick() {
        this.prehistoric.getLookControl().setLookAt(this.theOwner, 10.0F, (float) this.prehistoric.getMaxHeadXRot());

        if (!this.prehistoric.isInSittingPose()) {
            if (--this.counter <= 0) {
                this.counter = 10;
                boolean move = this.prehistoric instanceof EntityPrehistoricSwimming ? this.prehistoric.getNavigation().moveTo(this.theOwner.xo, this.theOwner.yo, this.theOwner.zo, 1.0) : this.petPathfinder.moveTo(this.theOwner, this.speed);
                if (!move) {
                    if (!this.prehistoric.isLeashed()) {
                        if (this.prehistoric.distanceToSqr(this.theOwner) >= 144.0D) {
                            int i = Mth.floor(this.theOwner.xo) - 2;
                            int j = Mth.floor(this.theOwner.zo) - 2;
                            int k = Mth.floor(this.theOwner.getBoundingBox().minY);

                            for (int l = 0; l <= 4; ++l) {
                                for (int i1 = 0; i1 <= 4; ++i1) {
                                    if (this.prehistoric instanceof EntityPrehistoricSwimming) {
                                        if ((l < 1 || i1 < 1 || l > 3 || i1 > 3) && (BlockStateUtils.isOpaqueCube(this.theWorld, (new BlockPos(i + l, k - 1, j + i1))) || this.theWorld.getBlockState(new BlockPos(i + l, k - 1, j + i1)).getFluidState().is(FluidTags.WATER)) && this.isEmptyBlock(new BlockPos(i + l, k, j + i1)) && this.isEmptyBlock(new BlockPos(i + l, k + 1, j + i1))) {
                                            this.prehistoric.absMoveTo((float) (i + l) + 0.5F, k, (float) (j + i1) + 0.5F, this.prehistoric.getYRot(), this.prehistoric.getXRot());
                                            this.petPathfinder.stop();
                                            return;
                                        }
                                    } else if (this.prehistoric instanceof EntityPrehistoricFlying) {
                                        if ((l < 1 || i1 < 1 || l > 3 || i1 > 3) && (BlockStateUtils.isOpaqueCube(this.theWorld, (new BlockPos(i + l, k - 1, j + i1))) || this.theWorld.isEmptyBlock(new BlockPos(i + l, k - 1, j + i1))) && this.isEmptyBlock(new BlockPos(i + l, k, j + i1)) && this.isEmptyBlock(new BlockPos(i + l, k + 1, j + i1))) {
                                            this.prehistoric.absMoveTo((float) (i + l) + 0.5F, k, (float) (j + i1) + 0.5F, this.prehistoric.getYRot(), this.prehistoric.getXRot());
                                            this.petPathfinder.stop();
                                            return;
                                        }
                                    } else {
                                        if ((l < 1 || i1 < 1 || l > 3 || i1 > 3) && BlockStateUtils.isOpaqueCube(this.theWorld, (new BlockPos(i + l, k - 1, j + i1))) && this.isEmptyBlock(new BlockPos(i + l, k, j + i1)) && this.isEmptyBlock(new BlockPos(i + l, k + 1, j + i1))) {
                                            this.prehistoric.absMoveTo((float) (i + l) + 0.5F, k, (float) (j + i1) + 0.5F, this.prehistoric.getYRot(), this.prehistoric.getXRot());
                                            this.petPathfinder.stop();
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
    }
}
