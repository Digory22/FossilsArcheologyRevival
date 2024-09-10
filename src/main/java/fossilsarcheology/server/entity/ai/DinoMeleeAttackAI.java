package fossilsarcheology.server.entity.ai;

import fossilsarcheology.server.entity.prehistoric.EntityPrehistoric;
import fossilsarcheology.server.entity.utility.EntityToyBase;
import net.minecraft.world.Difficulty;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.pathfinder.Path;

import java.util.EnumSet;

public class DinoMeleeAttackAI extends Goal {
    private final EntityPrehistoric entity;
    private final double speed;
    private final boolean memory;
    private int attackTick;
    private Path currentPath;

    public DinoMeleeAttackAI(EntityPrehistoric entity, double speed, boolean memory) {
        this.entity = entity;
        this.speed = speed;
        this.memory = memory;
        this.setFlags(EnumSet.of(Flag.LOOK, Flag.MOVE));
    }

    @Override
    public boolean canUse() {
        LivingEntity target = this.entity.getTarget();
        if (target == null || !target.isAlive()) {
            return false;
        } else if (this.entity.isMovementBlockedSoft()) {
            return false;
        } else if (this.entity.level().getDifficulty() == Difficulty.PEACEFUL && target instanceof Player) {
            return false;
        }
        if (entity.isFleeing()) {
            return false;
        }
        this.currentPath = this.entity.getNavigation().createPath(target, 1);
        return this.currentPath != null;
    }

    @Override
    public boolean canContinueToUse() {
        LivingEntity entity = this.entity.getTarget();
        return entity != null && (entity.isAlive() && (!this.memory ? !this.entity.getNavigation().isDone() : this.entity.isWithinRestriction(entity.blockPosition())));
    }

    @Override
    public void start() {
        if (this.entity.getControllingPassenger() == null) {
            this.entity.getNavigation().moveTo(this.currentPath, this.speed);
        }
    }

    @Override
    public void stop() {
        this.entity.getNavigation().stop();
    }

    @Override
    public void tick() {
        LivingEntity target = this.entity.getTarget();
        if (target == null) {
            return;
        }
        if (target instanceof EntityToyBase && this.entity.ticksTillPlay > 0) {
            this.entity.setTarget(null);
            return;
        }
        if (this.entity.getControllingPassenger() == null) {
            this.entity.getNavigation().moveTo(target, this.speed);
        }
        this.attackTick = Math.max(this.attackTick - 1, 0);
        if (this.entity.getAttackBoundingBox().intersects(target.getBoundingBox())) {
            this.entity.swing(InteractionHand.MAIN_HAND);
            this.attackTick = 20;
            this.entity.doHurtTarget(target);
            if (target instanceof EntityToyBase && this.entity.ATTACK_ANIMATION != null) {
                this.entity.setAnimation(this.entity.ATTACK_ANIMATION);
            }
        } else {
            this.entity.getLookControl().setLookAt(target, 30.0F, 30.0F);
        }
    }
}
