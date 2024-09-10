package fossilsarcheology.server.entity.ai;

import fossilsarcheology.server.entity.prehistoric.EntityPrehistoric;
import fossilsarcheology.server.entity.prehistoric.PrehistoricEntityTypeAI;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;

import java.util.EnumSet;

public class DinoAIHurtByTarget extends HurtByTargetGoal {
    EntityPrehistoric prehistoric;

    public DinoAIHurtByTarget(EntityPrehistoric prehistoric) {
        super(prehistoric);
        this.setFlags(EnumSet.of(Flag.MOVE));
        this.prehistoric = prehistoric;
    }

    public boolean canUse() {
        if (prehistoric.isBaby() || prehistoric.aiResponseType() == PrehistoricEntityTypeAI.Response.SCARED) {
            return false;
        }
        return super.canUse();
    }
}
