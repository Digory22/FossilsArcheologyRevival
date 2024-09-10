package fossilsarcheology.server.entity.ai;

import fossilsarcheology.Revival;
import fossilsarcheology.server.entity.prehistoric.EntityPrehistoric;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.level.Level;

import java.util.EnumSet;

public abstract class DinoAIMoveToBlock extends Goal {
    private final EntityPrehistoric creature;
    private final double movementSpeed;
    private final int searchLength;
    /**
     * Controls task execution delay
     */
    protected int runDelay;
    /**
     * Block to move to
     */
    protected BlockPos destinationBlock = BlockPos.ZERO;
    private int timeoutCounter;
    private int maxStayTicks;
    private boolean isAboveDestination;

    public DinoAIMoveToBlock(EntityPrehistoric creature, double speedIn, int length) {
        this.creature = creature;
        this.movementSpeed = speedIn;
        this.searchLength = length;
        this.setFlags(EnumSet.of(Flag.LOOK));
    }

    /**
     * Returns whether the Goal should begin execution.
     */
    public boolean canUse() {
        if (overrideDelay()) {
            runDelay = 0;
        }
        if (this.runDelay > 0) {
            --this.runDelay;
            return false;
        } else {
            this.runDelay = Revival.CONFIG_OPTIONS.dinoUpdateDelay + this.creature.getRandom().nextInt(Revival.CONFIG_OPTIONS.dinoUpdateDelay);
            return this.searchForDestination();
        }
    }

    public void stop() {
        destinationBlock = BlockPos.ZERO;
    }

    /**
     * Returns whether an in-progress Goal should continue executing
     */
    public boolean canContinueToUse() {
        return this.timeoutCounter >= -this.maxStayTicks && this.timeoutCounter <= 1200 && this.shouldMoveTo(this.creature.level(), this.destinationBlock);
    }

    /**
     * Execute a one shot task or start executing a continuous task
     */
    public void start() {
        this.creature.getNavigation().moveTo((double) ((float) this.destinationBlock.getX()) + 0.5D, this.destinationBlock.getY() + 1, (double) ((float) this.destinationBlock.getZ()) + 0.5D, this.movementSpeed);
        this.timeoutCounter = 0;
        this.maxStayTicks = this.creature.getRandom().nextInt(this.creature.getRandom().nextInt(1200) + 1200) + 1200;
    }

    /**
     * Keep ticking a continuous task that has already been started
     */
    public void tick() {
        double dist = this.creature.distanceToSqr(this.destinationBlock.above().getCenter());
        double requiredDistance = Math.max(this.getRequiredDistance(2F), 1.5F);
        if (dist > requiredDistance) {
            this.isAboveDestination = false;
            ++this.timeoutCounter;
            if (this.timeoutCounter % 40 == 0) {
                this.creature.getNavigation().moveTo((double) ((float) this.destinationBlock.getX()) + 0.5D, this.destinationBlock.getY() + 1, (double) ((float) this.destinationBlock.getZ()) + 0.5D, this.movementSpeed);
            }
        } else {
            this.isAboveDestination = true;
            --this.timeoutCounter;
        }
    }

    public double getRequiredDistance(double extra) {
        double avg = creature.getBoundingBox().getSize();
        return Math.max(avg * avg + extra, 1D + extra);
    }

    protected boolean getIsAboveDestination() {
        return this.isAboveDestination;
    }

    private boolean searchForDestination() {
        int i = this.searchLength;
        int j = 1;
        BlockPos blockpos = this.creature.blockPosition();

        for (int k = 0; k <= 1; k = k > 0 ? -k : 1 - k) {
            for (int l = 0; l < i; ++l) {
                for (int i1 = 0; i1 <= l; i1 = i1 > 0 ? -i1 : 1 - i1) {
                    for (int j1 = i1 < l && i1 > -l ? l : 0; j1 <= l; j1 = j1 > 0 ? -j1 : 1 - j1) {
                        BlockPos blockpos1 = blockpos.offset(i1, k - 1, j1);

                        if (this.creature.isWithinRestriction(blockpos1) && this.shouldMoveTo(this.creature.level(), blockpos1)) {
                            this.destinationBlock = blockpos1;
                            return true;
                        }
                    }
                }
            }
        }

        return false;
    }

    /**
     * Return true to set given position as destination
     */
    protected abstract boolean shouldMoveTo(Level worldIn, BlockPos pos);

    protected abstract boolean overrideDelay();
}