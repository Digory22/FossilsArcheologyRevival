package fossilsarcheology.server.entity.ai;

import fossilsarcheology.server.entity.prehistoric.EntityPrehistoric;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.level.pathfinder.NodeEvaluator;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.level.pathfinder.PathfindingContext;

public class DinoMoveHelper extends MoveControl {

    public DinoMoveHelper(Mob MobIn) {
        super(MobIn);
    }

    @Override
    public void tick() {
        if (this.operation == Operation.STRAFE) {
            float f = (float) this.mob.getAttribute(Attributes.MOVEMENT_SPEED).getValue();
            float f1 = (float) this.speedModifier * f;
            float f2 = this.mob.zza;
            float f3 = this.mob.xxa;
            float f4 = Mth.sqrt(f2 * f2 + f3 * f3);

            if (f4 < 1.0F) {
                f4 = 1.0F;
            }

            f4 = f1 / f4;
            f2 = f2 * f4;
            f3 = f3 * f4;
            float f5 = Mth.sin(this.mob.getYRot() * 0.017453292F);
            float f6 = Mth.cos(this.mob.getYRot() * 0.017453292F);
            float f7 = f2 * f6 - f3 * f5;
            float f8 = f3 * f6 + f2 * f5;
            PathNavigation pathnavigate = this.mob.getNavigation();

            if (pathnavigate != null) {
                NodeEvaluator nodeprocessor = pathnavigate.getNodeEvaluator();

                if (nodeprocessor != null && nodeprocessor.getPathType(new PathfindingContext(this.mob.level(), this.mob), Mth.floor(this.mob.xo + (double) f7), Mth.floor(this.mob.yo), Mth.floor(this.mob.zo + (double) f8)) != PathType.WALKABLE) {
                    this.mob.setZza(1.0F);
                    this.mob.xxa = 0.0F;
                    f1 = f;
                }
            }

            this.mob.setSpeed(f1);
            this.mob.setZza(this.mob.zza);
            this.mob.setXxa(this.mob.xxa);
            this.operation = Operation.WAIT;
        } else if (this.operation == Operation.MOVE_TO) {
            this.operation = Operation.WAIT;
            double d0 = this.wantedX - this.mob.xo;
            double d1 = this.wantedZ - this.mob.zo;
            double d2 = this.wantedY - this.mob.yo;
            double d3 = d0 * d0 + d2 * d2 + d1 * d1;

            if (d3 < 2.500000277905201E-7D) {
                this.mob.setZza(0.0F);
                return;
            }

            float turn = ((EntityPrehistoric) this.mob).getMaxTurnDistancePerTick();
            float f9 = (float) (Mth.atan2(d1, d0) * (180D / Math.PI)) - 90;
            this.mob.setYRot(this.rotlerp(this.mob.getYRot(), f9, turn));
            this.mob.setSpeed((float) (this.getSpeedModifier() * this.mob.getAttribute(Attributes.MOVEMENT_SPEED).getValue()));

            if (d2 > (double) this.mob.maxUpStep() && d0 * d0 + d1 * d1 < (double) Math.max(1.0F, this.mob.getBbWidth())) {
                this.mob.getJumpControl().jump();
                this.operation = Operation.JUMPING;
            }
        } else if (this.operation == Operation.JUMPING) {
            this.mob.setSpeed((float) (this.speedModifier * this.mob.getAttribute(Attributes.MOVEMENT_SPEED).getValue()));

            if (this.mob.onGround()) {
                this.operation = Operation.WAIT;
            }
        } else {
            this.mob.setZza(0.0F);
        }
    }
}
