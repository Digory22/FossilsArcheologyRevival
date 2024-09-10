package fossilsarcheology.server.entity.ai;

import fossilsarcheology.server.entity.monster.EntityAnu;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;

public class AnuAIAttackOnCollide extends MeleeAttackGoal {
    private final EntityAnu theEntity;

    public AnuAIAttackOnCollide(EntityAnu mob, Class<? extends Entity> clazz, double speedModifier, boolean followingTargetEvenIfNotSeen) {
        super(mob, speedModifier, followingTargetEvenIfNotSeen);
        this.theEntity = mob;
    }

    @Override
    public boolean canUse() {
        return theEntity.getAttackMode() == 0 && super.canUse();
    }

}
