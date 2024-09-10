package fossilsarcheology.server.entity.ai;

import fossilsarcheology.server.entity.prehistoric.EntityPrehistoric;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.util.LandRandomPos;
import net.minecraft.world.phys.Vec3;

import java.util.EnumSet;

public class DinoAIFleeBattle extends Goal {
    protected final EntityPrehistoric prehistoric;
    protected double speed;
    protected double randPosX;
    protected double randPosY;
    protected double randPosZ;

    public DinoAIFleeBattle(EntityPrehistoric prehistoric, double speedIn) {
        this.prehistoric = prehistoric;
        this.speed = speedIn;
        this.setFlags(EnumSet.noneOf(Flag.class));
    }

    public boolean canUse() {
        if (this.prehistoric.getLastHurtByMob() == null || !this.prehistoric.isFleeing()) {
            return false;
        } else {
            return this.findRandomPosition();
        }
    }

    protected boolean findRandomPosition() {
        Entity e = this.prehistoric.getLastHurtByMob();
        Vec3 vec3d = LandRandomPos.getPosAway(this.prehistoric, 25, 10, new Vec3(e.xo, e.yo, e.zo));

        if (vec3d == null) {
            return false;
        } else {
            this.randPosX = vec3d.x;
            this.randPosY = vec3d.y;
            this.randPosZ = vec3d.z;
            return true;
        }
    }

    public void start() {
        this.prehistoric.getNavigation().moveTo(this.randPosX, this.randPosY, this.randPosZ, this.speed + 0.25D);
    }

    public boolean canContinueToUse() {
        return !this.prehistoric.getNavigation().isDone() && prehistoric.isFleeing();
    }
}