package fossilsarcheology.server.entity.ai;

import fossilsarcheology.server.entity.prehistoric.EntityPrehistoric;
import fossilsarcheology.server.entity.prehistoric.PrehistoricEntityTypeAI;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtTargetGoal;

import java.util.EnumSet;

public class DinoAIOwnerHurtTarget extends OwnerHurtTargetGoal {
    EntityPrehistoric prehistoric;

    public DinoAIOwnerHurtTarget(EntityPrehistoric prehistoric) {
        super(prehistoric);
        this.setFlags(EnumSet.noneOf(Flag.class));
        this.prehistoric = prehistoric;
    }

    public boolean canUse() {
        if (prehistoric.isBaby() || prehistoric.aiResponseType() == PrehistoricEntityTypeAI.Response.SCARED) {
            return false;
        }

        return super.canUse();
    }
}
