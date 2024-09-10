package fossilsarcheology.server.entity.ai;

import fossilsarcheology.server.entity.prehistoric.EntityPrehistoricFlocking;
import net.minecraft.world.entity.ai.goal.Goal;

import java.util.List;

public class DinoAIFlockWander extends Goal {
    protected final EntityPrehistoricFlocking entity;
    private int navigateTimer;
    private int groupTimer;

    public DinoAIFlockWander(EntityPrehistoricFlocking creatureIn) {
        this.entity = creatureIn;
        this.groupTimer = this.resetTimer(entity);
    }

    protected int resetTimer(EntityPrehistoricFlocking dino) {
        return 10 + dino.getRandom().nextInt(200) % 20;
    }


    public boolean canUse() {
        if (!entity.shouldWander || entity.isMovementBlockedSoft()) {
            return false;
        }
        if (this.entity.isGroupLeader()) {
            return false;
        } else if (this.entity.hasGroupLeader()) {
            return true;
        } else if (this.groupTimer > 0) {
            --this.groupTimer;
            return false;
        } else {
            this.groupTimer = this.resetTimer(this.entity);
            double dist = 100D;
            List<EntityPrehistoricFlocking> lvt_2_1_ = (List<EntityPrehistoricFlocking>) this.entity.level().getEntitiesOfClass(entity.getClass(), entity.getAttackBoundingBox().inflate(dist, dist, dist), (entity) -> {
                var dino = (EntityPrehistoricFlocking) entity;
                return dino.canGroupGrow() || !dino.hasGroupLeader();
            });
            EntityPrehistoricFlocking lvt_3_1_ = lvt_2_1_.stream().filter(EntityPrehistoricFlocking::canGroupGrow).findAny().orElse(this.entity);
            lvt_3_1_.createFromStream(lvt_2_1_.stream().filter((fish) -> {
                return !fish.hasGroupLeader();
            }));
            return this.entity.hasGroupLeader();
        }
    }

    public boolean canContinueToUse() {
        return this.entity.hasGroupLeader() && this.entity.inRangeOfGroupLeader();
    }

    public void start() {
        this.navigateTimer = 0;
    }

    public void stop() {
        this.entity.leaveGroup();
    }

    public void tick() {
        super.tick();
        if (--this.navigateTimer <= 0) {
            this.navigateTimer = 25;
            this.entity.moveToGroupLeader();
        }
    }
}