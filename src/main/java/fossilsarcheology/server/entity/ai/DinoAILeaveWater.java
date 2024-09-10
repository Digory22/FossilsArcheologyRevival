package fossilsarcheology.server.entity.ai;

import fossilsarcheology.server.entity.prehistoric.EntityPrehistoricSwimming;
import fossilsarcheology.server.util.BlockStateUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.EnumSet;

public class DinoAILeaveWater extends Goal {
    private final EntityPrehistoricSwimming dino;
    private final double movementSpeed;
    private final Level world;
    private double shelterX;
    private double shelterY;
    private double shelterZ;

    public DinoAILeaveWater(EntityPrehistoricSwimming thedinoIn, double movementSpeedIn) {
        this.dino = thedinoIn;
        this.movementSpeed = movementSpeedIn;
        this.world = thedinoIn.level();
        this.setFlags(EnumSet.of(Flag.MOVE));
    }

    public boolean canUse() {
        if (!dino.isInWater() || !dino.shouldLeaveWater()) {
            return false;
        } else {
            Vec3 vec3d = this.findPossibleShelter();

            if (vec3d == null) {
                return false;
            } else {
                this.shelterX = vec3d.x;
                this.shelterY = vec3d.y;
                this.shelterZ = vec3d.z;
                return true;
            }
        }
    }

    public void tick() {
        double dist = this.dino.distanceToSqr(this.shelterX + 0.5F, this.shelterY + 1.5F, this.shelterZ + 0.5F);
        BlockPos blockpos = BlockPos.containing(this.shelterX, this.shelterY, this.shelterZ);
        if (shelterY > this.dino.getAttackBoundingBox().minY) {
            this.dino.getJumpControl().jump();
            this.dino.addDeltaMovement(new Vec3(
                (Math.signum(blockpos.getX() + 0.5D - this.dino.xo) * 0.5D - this.dino.getDeltaMovement().x) * 0.100000000372529,
                0.25f,
                (Math.signum(blockpos.getZ() + 0.5D - this.dino.zo) * 0.5D - this.dino.getDeltaMovement().z) * 0.100000000372529
            ));
        }
        this.dino.getMoveControl().setWantedPosition(this.shelterX + 0.5F, this.shelterY + 1.5F, this.shelterZ + 0.5F, this.movementSpeed);
    }

    public boolean canContinueToUse() {
        return this.dino.isInWater();
    }

    public void start() {
        this.dino.getNavigation().moveTo(this.shelterX + 0.5F, this.shelterY + 1.5F, this.shelterZ + 0.5F, this.movementSpeed);
    }

    @Nullable
    private Vec3 findPossibleShelter() {
        RandomSource random = this.dino.getRandom();
        BlockPos blockpos = BlockPos.containing(this.dino.xo, this.dino.yo, this.dino.zo);

        for (int i = 0; i < 10; ++i) {
            BlockPos blockpos1 = blockpos.offset(random.nextInt(20) - 10, 1 + random.nextInt(6), random.nextInt(20) - 10);
            if (BlockStateUtils.isOpaqueCube(this.world, blockpos1) && world.isEmptyBlock(blockpos1.above()) && blockpos1.getY() >= blockpos.getY()) {
                return new Vec3(blockpos1.getX(), blockpos1.getY(), blockpos1.getZ());
            }
        }

        return null;
    }
}