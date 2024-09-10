package fossilsarcheology.server.entity.ai;


import fossilsarcheology.server.entity.prehistoric.EntityPrehistoric;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.entity.player.Player;

import java.util.EnumSet;

public class DinoAIWatchClosest extends Goal {
    private final EntityPrehistoric prehsitoric;
    private final float maxDistanceForPlayer;
    private final float chance;
    private final Class watchedClass;
    protected Entity closestEntity;
    private int lookTime;

    public DinoAIWatchClosest(EntityPrehistoric prehsitoric, Class watchedClass, float distance) {
        this.prehsitoric = prehsitoric;
        this.watchedClass = watchedClass;
        this.maxDistanceForPlayer = distance;
        this.chance = 0.02F;
        this.setFlags(EnumSet.of(Flag.LOOK));
    }

    public DinoAIWatchClosest(EntityPrehistoric prehsitoric, Class watchedClass, float distance, float chance) {
        this.prehsitoric = prehsitoric;
        this.watchedClass = watchedClass;
        this.maxDistanceForPlayer = distance;
        this.chance = chance;
        this.setFlags(EnumSet.of(Flag.LOOK));
    }

    @Override
    public boolean canUse() {
        if (this.prehsitoric.isSleeping()) {
            return false;
        }

        if (this.prehsitoric.getRandom().nextFloat() >= this.chance) {
            return false;
        } else {
            if (this.prehsitoric.getTarget() != null) {
                this.closestEntity = this.prehsitoric.getTarget();
            }

            if (this.watchedClass == Player.class) {
                this.closestEntity = this.prehsitoric.level().getNearestPlayer(this.prehsitoric, this.maxDistanceForPlayer);
            } else {
                this.closestEntity = this.prehsitoric.level().getNearestEntity(this.watchedClass, TargetingConditions.forNonCombat(), this.prehsitoric, this.prehsitoric.xo, this.prehsitoric.yo, this.prehsitoric.zo, this.prehsitoric.getBoundingBox().inflate(this.maxDistanceForPlayer, 3.0D, this.maxDistanceForPlayer));
            }

            return this.closestEntity != null;
        }
    }

    @Override
    public boolean canContinueToUse() {
        return this.closestEntity.isAlive() && (!(this.prehsitoric.distanceToSqr(this.closestEntity) > (double) (this.maxDistanceForPlayer * this.maxDistanceForPlayer)) && this.lookTime > 0);
    }

    @Override
    public void start() {
        this.lookTime = 40 + this.prehsitoric.getRandom().nextInt(40);
    }

    @Override
    public void stop() {
        this.closestEntity = null;
    }

    @Override
    public void tick() {
        this.prehsitoric.getLookControl().setLookAt(this.closestEntity.xo, this.closestEntity.yo + (double) this.closestEntity.getEyeHeight(), this.closestEntity.zo, 10.0F, (float) this.prehsitoric.getMaxHeadXRot());
        --this.lookTime;
    }
}
