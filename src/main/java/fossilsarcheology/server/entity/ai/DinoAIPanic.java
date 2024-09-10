package fossilsarcheology.server.entity.ai;

import fossilsarcheology.server.entity.prehistoric.EntityPrehistoric;
import fossilsarcheology.server.entity.prehistoric.PrehistoricEntityTypeAI;
import net.minecraft.world.entity.ai.goal.PanicGoal;

public class DinoAIPanic extends PanicGoal {
    EntityPrehistoric prehistoric;

    public DinoAIPanic(EntityPrehistoric prehistoric, double speed) {
        super(prehistoric, speed);
        this.prehistoric = prehistoric;
    }

    public boolean canUse() {
        if (prehistoric.aiResponseType() != PrehistoricEntityTypeAI.Response.SCARED) {
            return false;
        }
        return super.canUse();
    }

    public void start() {
        super.start();
        prehistoric.isRunningAway = true;
    }
}
