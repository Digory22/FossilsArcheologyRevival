package fossilsarcheology.server.entity.ai;

import fossilsarcheology.server.entity.prehistoric.EntityMegalania;
import fossilsarcheology.server.entity.prehistoric.EntityPrehistoric;
import net.minecraft.world.entity.ai.goal.Goal;

import java.util.EnumSet;

public class DinoAILookIdle extends Goal {
    private final EntityPrehistoric prehistoric;
    private double lookX;
    private double lookZ;
    private int idleTime;

    public DinoAILookIdle(EntityPrehistoric prehistoric) {
        this.prehistoric = prehistoric;
        this.setFlags(EnumSet.of(Flag.LOOK, Flag.MOVE));
    }

    @Override
    public boolean canUse() {
        if (this.prehistoric.isSleeping() || this.prehistoric instanceof EntityMegalania && this.prehistoric.getAnimation() == EntityMegalania.ANIMATION_FIGHT) {
            return false;
        }
        return this.prehistoric.getRandom().nextFloat() < 0.02F;
    }

    @Override
    public boolean canContinueToUse() {
        return this.idleTime >= 0;
    }

    @Override
    public void start() {
        double d0 = (Math.PI * 2D) * this.prehistoric.getRandom().nextDouble();
        this.lookX = Math.cos(d0);
        this.lookZ = Math.sin(d0);
        this.idleTime = 20 + this.prehistoric.getRandom().nextInt(20);
    }

    @Override
    public void tick() {
        --this.idleTime;
        this.prehistoric.getLookControl().setLookAt(this.prehistoric.xo + this.lookX, this.prehistoric.yo + (double) this.prehistoric.getEyeHeight(), this.prehistoric.zo + this.lookZ, 10.0F, (float) this.prehistoric.getMaxHeadXRot());
    }
}
