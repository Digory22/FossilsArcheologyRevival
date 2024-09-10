package fossilsarcheology.server.entity.ai;

import fossilsarcheology.server.entity.prehistoric.EntityPrehistoricSwimming;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.EnumSet;

public class DinoAIGetInWater extends Goal {
    protected final EntityPrehistoricSwimming dino;
    private final double movementSpeed;
    private final Level world;
    private double shelterX;
    private double shelterY;
    private double shelterZ;

    public DinoAIGetInWater(EntityPrehistoricSwimming dino, double movementSpeedIn) {
        this.dino = dino;
        this.movementSpeed = movementSpeedIn;
        this.world = dino.level();
        this.setFlags(EnumSet.of(Flag.MOVE));
    }

    @Override
    public boolean canUse() {
        if (dino.hasControllingPassenger() || !dino.shouldEnterWater() || dino instanceof TamableAnimal && ((TamableAnimal) dino).isInSittingPose() || dino.isInWater() || dino.getTarget() != null && !dino.getTarget().isInWater()) {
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

    /**
     * Returns whether an in-progress Goal should continue executing
     */
    @Override
    public boolean canContinueToUse() {
        return !this.dino.getNavigation().isDone();
    }

    /**
     * Execute a one shot task or start executing a continuous task
     */
    @Override
    public void start() {
        this.dino.getNavigation().moveTo(this.shelterX, this.shelterY, this.shelterZ, this.movementSpeed);
    }

    @Nullable
    protected Vec3 findPossibleShelter() {
        RandomSource random = this.dino.getRandom();
        BlockPos blockpos = BlockPos.containing(this.dino.xo, this.dino.getBoundingBox().minY, this.dino.zo);

        for (int i = 0; i < 10; ++i) {
            BlockPos blockpos1 = blockpos.offset(random.nextInt(20) - 10, random.nextInt(6) - 3, random.nextInt(20) - 10);

            if (this.world.getBlockState(blockpos1).getFluidState().is(FluidTags.WATER)) {
                return new Vec3((double) blockpos1.getX() + 0.5D, blockpos1.getY(), (double) blockpos1.getZ() + 0.5D);
            }
        }

        return null;
    }
}
