package fossilsarcheology.client.model;

import fossilsarcheology.server.entity.monster.EntityFriendlyPigZombie;
import net.minecraft.client.model.PiglinModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.HumanoidArm;

public class ModelFriendlyPigZombie extends PiglinModel<EntityFriendlyPigZombie> {

    public ModelFriendlyPigZombie(ModelPart root) {
        super(root);
    }

    @Override
    public void setupAnim(EntityFriendlyPigZombie entity, float f, float f1, float f2, float f3, float f4) {
        super.setupAnim(entity, f, f1, f2, f3, f4);
        float f6 = Mth.sin(0 * (float) Math.PI);
        float f7 = Mth.sin((1.0F - (1.0F - 0) * (1.0F - 0)) * (float) Math.PI);
        this.rightArm.zRot = 0.0F;
        this.leftArm.zRot = 0.0F;
        this.rightArm.yRot = -(0.1F - f6 * 0.6F);
        this.leftArm.yRot = 0.1F - f6 * 0.6F;
        this.rightArm.xRot = -((float) Math.PI / 2F);
        this.leftArm.xRot = -((float) Math.PI / 2F);
        this.rightArm.xRot -= f6 * 1.2F - f7 * 0.4F;
        this.leftArm.xRot -= f6 * 1.2F - f7 * 0.4F;
        this.rightArm.zRot += Mth.cos(f2 * 0.09F) * 0.05F + 0.05F;
        this.leftArm.zRot -= Mth.cos(f2 * 0.09F) * 0.05F + 0.05F;
        this.rightArm.xRot += Mth.sin(f2 * 0.067F) * 0.05F;
        this.leftArm.xRot -= Mth.sin(f2 * 0.067F) * 0.05F;
        if (((EntityFriendlyPigZombie) entity).isInSittingPose()) {
            this.rightLeg.xRot = -((float) Math.PI * 2F / 5F);
            this.leftLeg.xRot = -((float) Math.PI * 2F / 5F);
            this.rightLeg.yRot = ((float) Math.PI / 10F);
            this.leftLeg.yRot = -((float) Math.PI / 10F);
        }
        if (this.attackTime > 0.0F) {
            HumanoidArm enumhandside = (entity).getMainArm();
            ModelPart modelrenderer = this.getArm(enumhandside);
            float swingProg = this.attackTime;
            this.body.yRot = Mth.sin(Mth.sqrt(swingProg) * ((float) Math.PI * 2F)) * 0.2F;

            if (enumhandside == HumanoidArm.LEFT) {
                this.body.yRot *= -1.0F;
            }

            this.rightArm.zRot = Mth.sin(this.body.yRot) * 5.0F;
            this.rightArm.xRot = -Mth.cos(this.body.yRot) * 5.0F;
            this.leftArm.zRot = -Mth.sin(this.body.yRot) * 5.0F;
            this.leftArm.xRot = Mth.cos(this.body.yRot) * 5.0F;
            this.rightArm.yRot += this.body.yRot;
            this.leftArm.yRot += this.body.yRot;
            this.leftArm.xRot += this.body.yRot;
            swingProg = 1.0F - this.attackTime;
            swingProg = swingProg * swingProg;
            swingProg = swingProg * swingProg;
            swingProg = 1.0F - swingProg;
            float f12 = Mth.sin(swingProg * (float) Math.PI);
            float f13 = Mth.sin(this.attackTime * (float) Math.PI) * -(this.head.xRot - 0.7F) * 0.75F;
            modelrenderer.xRot = (float) ((double) modelrenderer.xRot - ((double) f12 * 1.2D + (double) f13));
            modelrenderer.yRot += this.body.yRot * 2.0F;
            modelrenderer.zRot += Mth.sin(this.attackTime * (float) Math.PI) * -0.4F;
        }
    }
}