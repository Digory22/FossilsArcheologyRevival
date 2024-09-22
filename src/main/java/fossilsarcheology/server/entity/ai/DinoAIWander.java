package fossilsarcheology.server.entity.ai;

import fossilsarcheology.server.entity.prehistoric.EntityPrehistoric;
import fossilsarcheology.server.entity.prehistoric.EntityPrehistoricFlocking;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.util.DefaultRandomPos;
import net.minecraft.world.entity.ai.util.LandRandomPos;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.EnumSet;

public class DinoAIWander extends Goal {
    protected final EntityPrehistoric entity;
    protected final double speed;
    protected double x;
    protected double y;
    protected double z;
    protected int executionChance;
    protected boolean mustUpdate;

    public DinoAIWander(EntityPrehistoric creatureIn, double speedIn) {
        this(creatureIn, speedIn, 30);
    }

    public DinoAIWander(EntityPrehistoric creatureIn, double speedIn, int chance) {
        this.entity = creatureIn;
        this.speed = speedIn;
        this.executionChance = chance;
        this.setFlags(EnumSet.of(Flag.MOVE));
    }

    /**
     * Returns whether the Goal should begin execution.
     */
    public boolean canUse() {
        if (!entity.shouldWander || entity.isMovementBlockedSoft()) {
            return false;
        }
        if(entity instanceof EntityPrehistoricFlocking && !((EntityPrehistoricFlocking) entity).isGroupLeader() && ((EntityPrehistoricFlocking) entity).hasGroupLeader()){
            return false;
        }
        if (!this.mustUpdate) {
            if (this.entity.getNoActionTime() >= 100) {
                return false;
            }

            if (this.entity.getRandom().nextInt(reducedTickDelay(this.executionChance)) != 0) {
                return false;
            }
        }

        Vec3 vec3d = this.getPosition();

        if (vec3d == null) {
            return false;
        } else {
            this.x = vec3d.x;
            this.y = vec3d.y;
            this.z = vec3d.z;
            this.mustUpdate = false;
            return true;
        }
    }

    @Nullable
    protected Vec3 getPosition() {
        if (this.entity.isInWater()) {
            Vec3 vec3d = LandRandomPos.getPos(this.entity, 30, 8);
            return vec3d == null ? DefaultRandomPos.getPos(this.entity, 10, 7) : vec3d;
        } else {
            return this.entity.getRandom().nextFloat() >= 0.001D ? LandRandomPos.getPos(this.entity, 10, 7) : DefaultRandomPos.getPos(this.entity, 10, 7);
        }
    }

    /**
     * Returns whether an in-progress Goal should continue executing
     */
    public boolean canContinueToUse() {
        return !this.entity.getNavigation().isDone();
    }

    /**
     * Execute a one shot task or start executing a continuous task
     */
    @Override
    public void start() {
        this.entity.getNavigation().moveTo(this.x, this.y, this.z, this.speed);
    }

    @Override
    public void stop() {
        this.entity.getNavigation().stop();
        super.stop();
    }

    /**
     * Makes task to bypass chance
     */
    public void makeUpdate() {
        this.mustUpdate = true;
    }

    /**
     * Changes task random possibility for execution
     */
    public void setExecutionChance(int newchance) {
        this.executionChance = newchance;
    }
}