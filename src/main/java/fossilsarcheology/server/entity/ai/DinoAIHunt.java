package fossilsarcheology.server.entity.ai;

import fossilsarcheology.server.entity.FoodHelper;
import fossilsarcheology.server.entity.prehistoric.*;
import fossilsarcheology.server.entity.utility.EntityToyBase;
import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;

import java.util.function.Predicate;

public class DinoAIHunt<T extends LivingEntity> extends NearestAttackableTargetGoal<T> {
    private final EntityPrehistoric dino;

    public DinoAIHunt(EntityPrehistoric entityIn, Class<T> classTarget, boolean checkSight, Predicate<LivingEntity> targetSelector) {
        super(entityIn, classTarget, 0, checkSight, true, targetSelector);
        this.dino = entityIn;
    }

    @Override
    public boolean canUse() {
        if (this.dino.hasControllingPassenger() || this.dino.isMovementBlockedSoft()) {
            return false;
        }
        if (super.canUse() && this.target != null && !this.target.getClass().equals(this.dino.getClass())) {
            if(target instanceof EntityToyBase && dino.ticksTillPlay == 0){
                return true;
            }
            double targetWidth = this.target.getBbWidth();
            if(this.target.getBoundingBox() != null){
                targetWidth = this.target.getBoundingBox().getSize();
            }
            if (this.dino.getAttackBoundingBox().getSize() * dino.getTargetScale() >= targetWidth || (dino.getMoodFace() == PrehistoricMoodType.ANGRY || dino.getMoodFace() == PrehistoricMoodType.SAD) && this.target instanceof Player) {
                if (!dino.isMovementBlockedSoft()) {
                    if (target instanceof Player && ((Player) target).isCreative()) {
                        return false;
                    }
                    if (target instanceof Player) {
                        if (dino.level().getDifficulty() == Difficulty.PEACEFUL) {
                            return false;
                        }
                        if (dino.getMoodFace() == PrehistoricMoodType.ANGRY || dino.getMoodFace() == PrehistoricMoodType.SAD && !dino.isOwnedBy(target)) {
                            return true;
                        } else if (dino.getMood() > 25 && dino.getMoodFace() != PrehistoricMoodType.CALM) {
                            return false;
                        } else {
                            return !dino.isOwnedBy(target) && dino.canDinoHunt(target, true);
                        }
                    }

                    if (FoodHelper.getMobFoodPoints(target, dino.type.diet) > 0 || dino.aiResponseType() == PrehistoricEntityTypeAI.Response.AGRESSIVE) {
                        return !dino.isOwnedBy(target) && dino.canDinoHunt(target, true);
                    }
					return target instanceof EntityToyBase && dino.ticksTillPlay == 0 && dino.getMood() < 100;
                }
            }
        }
        return false;
    }

    @Override
    protected AABB getTargetSearchArea(double targetDistance) {
        double yDist = 4.0D;
        if(dino instanceof EntityPrehistoricFlying){
            yDist = targetDistance;
        }else if(dino instanceof EntityPrehistoricSwimming){
            yDist = ((EntityPrehistoricSwimming) dino).doesBreachAttack() ? 50 : targetDistance;
        }
        return this.mob.getBoundingBox().inflate(targetDistance, yDist, targetDistance);
    }
}
