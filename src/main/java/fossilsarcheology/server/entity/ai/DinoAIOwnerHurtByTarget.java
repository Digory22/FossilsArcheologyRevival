package fossilsarcheology.server.entity.ai;

import fossilsarcheology.server.entity.prehistoric.EntityPrehistoric;
import fossilsarcheology.server.entity.prehistoric.PrehistoricEntityTypeAI;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtByTargetGoal;

import java.util.EnumSet;

public class DinoAIOwnerHurtByTarget extends OwnerHurtByTargetGoal {
    EntityPrehistoric prehistoric;

    public DinoAIOwnerHurtByTarget(EntityPrehistoric prehistoric) {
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
