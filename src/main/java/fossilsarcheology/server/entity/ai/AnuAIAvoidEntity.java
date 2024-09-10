package fossilsarcheology.server.entity.ai;

import fossilsarcheology.server.entity.monster.EntityAnu;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.AvoidEntityGoal;

public class AnuAIAvoidEntity<T extends LivingEntity> extends AvoidEntityGoal<T> {
    private final EntityAnu anu;

    public AnuAIAvoidEntity(EntityAnu anu, Class<T> clazz, float maxDistance, double walkSpeedModifier, double sprintSpeedModifier) {
        super(anu, clazz, maxDistance, walkSpeedModifier, sprintSpeedModifier);
        this.anu = anu;
    }

    @Override
    public boolean canUse() {
        return this.anu.getAttackMode() == 2 && super.canUse();
    }
}
