package fossilsarcheology.server.entity.ai;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.goal.AvoidEntityGoal;

import java.util.function.Predicate;

public class AnimalAIFearDinosaur extends AvoidEntityGoal<LivingEntity> {
    public AnimalAIFearDinosaur(PathfinderMob mob, Class<LivingEntity> entityClassToAvoid, float maxDistance, double walkSpeedModifier, double sprintSpeedModifier) {
        super(mob, entityClassToAvoid, maxDistance, walkSpeedModifier, sprintSpeedModifier);
    }

    public AnimalAIFearDinosaur(PathfinderMob mob, Class<LivingEntity> entityClassToAvoid, Predicate<LivingEntity> avoidPredicate, float maxDistance, double walkSpeedModifier, double sprintSpeedModifier, Predicate<LivingEntity> predicateOnAvoidEntity) {
        super(mob, entityClassToAvoid, avoidPredicate, maxDistance, walkSpeedModifier, sprintSpeedModifier, predicateOnAvoidEntity);
    }

    public AnimalAIFearDinosaur(PathfinderMob mob, Class<LivingEntity> entityClassToAvoid, float maxDistance, double walkSpeedModifier, double sprintSpeedModifier, Predicate<LivingEntity> predicateOnAvoidEntity) {
        super(mob, entityClassToAvoid, maxDistance, walkSpeedModifier, sprintSpeedModifier, predicateOnAvoidEntity);
    }

    @Override
    public boolean canUse() {
        boolean should = super.canUse();
        if (should && this.toAvoid != null) {
            if (toAvoid instanceof TamableAnimal tamable && tamable.isTame()) {
                return false;
            }
        }
        return should;
    }
}
