package fossilsarcheology.client.model;

import com.github.alexthe666.citadel.animation.IAnimatedEntity;
import com.github.alexthe666.citadel.client.model.AdvancedModelBox;
import com.github.alexthe666.citadel.client.model.ModelAnimator;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import fossilsarcheology.server.entity.prehistoric.EntityCrassigyrinus;
import fossilsarcheology.server.entity.prehistoric.EntityPrehistoric;
import net.minecraft.world.entity.Entity;

import java.util.List;

public class ModelCrassigyrinus extends ModelPrehistoric {
    private final ModelAnimator animator;
    public AdvancedModelBox Body;
    public AdvancedModelBox Tail1;
    public AdvancedModelBox LeftArm;
    public AdvancedModelBox RightArm;
    public AdvancedModelBox Head;
    public AdvancedModelBox Tail2;
    public AdvancedModelBox LeftLeg;
    public AdvancedModelBox RightLeg;
    public AdvancedModelBox TailFin;
    public AdvancedModelBox shape22;
    public AdvancedModelBox shape23;
    public AdvancedModelBox LeftFoot;
    public AdvancedModelBox RightFoot;
    public AdvancedModelBox Jaw;
    public AdvancedModelBox Snout1;
    public AdvancedModelBox shape31;
    public AdvancedModelBox Snout2;

    public ModelCrassigyrinus() {
        this.textureWidth = this.texWidth = 64;
        this.textureHeight = this.texHeight = 32;
        this.RightArm = new AdvancedModelBox(this, 20, 19);
        this.RightArm.mirror = true;
        this.RightArm.setRotationPoint(-2.5F, 3.7F, 1.0F);
        this.RightArm.addBox(-0.2F, 0.0F, -1.0F, 1, 2, 1, 0.0F);
        this.setRotateAngle(RightArm, 0.7285004297824331F, 0.0F, 0.0F);
        this.RightLeg = new AdvancedModelBox(this, 52, 17);
        this.RightLeg.mirror = true;
        this.RightLeg.setRotationPoint(-1.5F, 3.0F, 6.5F);
        this.RightLeg.addBox(-1.0F, 0.0F, 0.0F, 1, 1, 4, 0.0F);
        this.setRotateAngle(RightLeg, -0.22759093446006054F, -0.27314402793711257F, 0.0F);
        this.LeftFoot = new AdvancedModelBox(this, 20, 17);
        this.LeftFoot.setRotationPoint(0.0F, 1.0F, 4.0F);
        this.LeftFoot.addBox(-0.5F, -1.0F, 0.0F, 2, 2, 0, 0.0F);
        this.setRotateAngle(LeftFoot, 0.4553564018453205F, 0.0F, 0.0F);
        this.Body = new AdvancedModelBox(this, 32, 15);
        this.Body.setRotationPoint(0.0F, 20.0F, -3.0F);
        this.Body.addBox(-2.5F, 0.0F, 0.0F, 5, 5, 8, 0.0F);
        this.setRotateAngle(Body, -0.045553093477052F, 0.0F, 0.0F);
        this.Head = new AdvancedModelBox(this, 0, 10);
        this.Head.setRotationPoint(0.0F, 0.1F, 0.5F);
        this.Head.addBox(-2.0F, 0.0F, -3.8F, 4, 4, 4, 0.0F);
        this.setRotateAngle(Head, 0.091106186954104F, 0.0F, 0.0F);
        this.Snout2 = new AdvancedModelBox(this, 12, 7);
        this.Snout2.setRotationPoint(0.0F, 0.0F, -3.5F);
        this.Snout2.addBox(-1.5F, 0.0F, 0.0F, 3, 2, 4, 0.0F);
        this.setRotateAngle(Snout2, -0.5113814708343385F, 0.0F, 0.0F);
        this.LeftArm = new AdvancedModelBox(this, 20, 19);
        this.LeftArm.setRotationPoint(2.0F, 3.7F, 1.0F);
        this.LeftArm.addBox(-0.2F, 0.0F, -1.0F, 1, 2, 1, 0.0F);
        this.setRotateAngle(LeftArm, 0.7285004297824331F, 0.0F, 0.0F);
        this.Snout1 = new AdvancedModelBox(this, 12, 0);
        this.Snout1.setRotationPoint(0.0F, 0.3F, -3.4F);
        this.Snout1.addBox(-1.5F, 0.0F, -3.5F, 3, 2, 4, 0.0F);
        this.setRotateAngle(Snout1, 0.5113814708343385F, 0.0F, 0.0F);
        this.shape31 = new AdvancedModelBox(this, 22, 0);
        this.shape31.setRotationPoint(0.0F, 0.0F, -1.0F);
        this.shape31.addBox(-4.5F, 0.0F, 0.0F, 9, 4, 0, 0.0F);
        this.Tail2 = new AdvancedModelBox(this, 13, 17);
        this.Tail2.setRotationPoint(0.0F, 0.3F, 7.0F);
        this.Tail2.addBox(-1.5F, 0.0F, 0.0F, 3, 3, 12, 0.0F);
        this.setRotateAngle(Tail2, -0.045553093477052F, 0.0F, 0.0F);
        this.shape23 = new AdvancedModelBox(this, 0, 12);
        this.shape23.setRotationPoint(0.0F, 0.0F, 0.5F);
        this.shape23.addBox(0.0F, -1.5F, 0.0F, 0, 5, 12, 0.0F);
        this.TailFin = new AdvancedModelBox(this, 0, 9);
        this.TailFin.setRotationPoint(0.0F, 0.0F, 3.0F);
        this.TailFin.addBox(0.0F, -1.5F, 0.0F, 0, 6, 9, 0.0F);
        this.Tail1 = new AdvancedModelBox(this, 33, 0);
        this.Tail1.setRotationPoint(0.0F, 0.0F, 6.5F);
        this.Tail1.addBox(-2.0F, 0.0F, 0.0F, 4, 5, 8, 0.0F);
        this.setRotateAngle(Tail1, 0.091106186954104F, 0.0F, 0.0F);
        this.Jaw = new AdvancedModelBox(this, 0, 0);
        this.Jaw.setRotationPoint(0.0F, 3.7F, -1.0F);
        this.Jaw.addBox(-1.0F, 0.0F, -5.0F, 2, 1, 6, 0.0F);
        this.setRotateAngle(Jaw, -0.091106186954104F, 0.0F, 0.0F);
        this.LeftLeg = new AdvancedModelBox(this, 52, 17);
        this.LeftLeg.setRotationPoint(1.5F, 3.0F, 6.5F);
        this.LeftLeg.addBox(0.0F, 0.0F, 0.0F, 1, 1, 4, 0.0F);
        this.setRotateAngle(LeftLeg, -0.22759093446006054F, 0.27314402793711257F, 0.0F);
        this.shape22 = new AdvancedModelBox(this, 16, 4);
        this.shape22.setRotationPoint(0.0F, 0.5F, 11.0F);
        this.shape22.addBox(-1.0F, 0.0F, 0.0F, 2, 2, 10, 0.0F);
        this.setRotateAngle(shape22, -0.045553093477052F, 0.0F, 0.0F);
        this.RightFoot = new AdvancedModelBox(this, 20, 17);
        this.RightFoot.mirror = true;
        this.RightFoot.setRotationPoint(0.0F, 1.0F, 4.0F);
        this.RightFoot.addBox(-1.5F, -1.0F, 0.0F, 2, 2, 0, 0.0F);
        this.setRotateAngle(RightFoot, 0.4553564018453205F, 0.0F, 0.0F);
        this.Body.addChild(this.RightArm);
        this.Tail1.addChild(this.RightLeg);
        this.LeftLeg.addChild(this.LeftFoot);
        this.Body.addChild(this.Head);
        this.Snout1.addChild(this.Snout2);
        this.Body.addChild(this.LeftArm);
        this.Head.addChild(this.Snout1);
        this.Head.addChild(this.shape31);
        this.Tail1.addChild(this.Tail2);
        this.shape22.addChild(this.shape23);
        this.Tail2.addChild(this.TailFin);
        this.Body.addChild(this.Tail1);
        this.Head.addChild(this.Jaw);
        this.Tail1.addChild(this.LeftLeg);
        this.Tail2.addChild(this.shape22);
        this.RightLeg.addChild(this.RightFoot);
        this.updateDefaultPose();
        animator = ModelAnimator.create();
    }

    @Override
    protected List<AdvancedModelBox> getAdvancedRootParts() {
        return List.of(Body);
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay, int color) {
        var f5 = 1f;

        poseStack.pushPose();
        poseStack.translate(0, 0, -0.3F);

        poseStack.translate(this.Body.offsetX, this.Body.offsetY, this.Body.offsetZ);
        poseStack.translate(this.Body.rotationPointX * f5, this.Body.rotationPointY * f5, this.Body.rotationPointZ * f5);
        poseStack.scale(0.7f, 0.7f, 0.7f);
        poseStack.translate(-this.Body.offsetX, -this.Body.offsetY, -this.Body.offsetZ);
        poseStack.translate(-this.Body.rotationPointX * f5, -this.Body.rotationPointY * f5, -this.Body.rotationPointZ * f5);
        this.Body.render(poseStack, buffer, packedLight, packedOverlay, color);
        poseStack.popPose();
    }

    public void animate(IAnimatedEntity entity, float f, float f1, float f2, float f3, float f4, float f5) {
        EntityCrassigyrinus prehistoric = (EntityCrassigyrinus) entity;

        animator.setAnimation(prehistoric.ATTACK_ANIMATION);
        animator.startKeyframe(5);
        ModelUtils.rotate(animator, Jaw, 50, 0, 0);
        ModelUtils.rotate(animator, Head, -20, 0, 0);
        animator.move(Head, 0, 0, 1);
        animator.endKeyframe();
        animator.resetKeyframe(5);
        animator.setAnimation(prehistoric.SPEAK_ANIMATION);
        animator.startKeyframe(10);
        ModelUtils.rotate(animator, Jaw, 30, 0, 0);
        ModelUtils.rotate(animator, Head, -10, 0, 0);
        animator.move(Head, 0, 0, 0.5F);
        animator.endKeyframe();
        animator.resetKeyframe(10);
    }

    @Override
    public void setupAnim(Entity entity, float f, float f1, float f2, float f3, float f4) {
        float speed_swim = 0.6F;
        float speed_idle = 0.1F;
        float degree_idle = 0.2F;
        float degree_swim = 0.35F;
        AdvancedModelBox[] lowerBodyParts = {Head, Body, Tail1, Tail2, shape22};
        AdvancedModelBox[] tailParts = {Tail2, shape22};
        EntityCrassigyrinus prehistoric = (EntityCrassigyrinus) entity;
        if (prehistoric.isSkeleton() || prehistoric.isNoAi()) {
            return;
        }
        animator.update((EntityPrehistoric) entity);
        blockMovement(f, f1, f2, f3, f4, 1f, (Entity) entity);
        this.resetToDefaultPose();
        this.faceTarget(f3, f4, 2, Head);
        this.chainSwing(lowerBodyParts, speed_swim, degree_swim, -3, f, f1);
        this.chainSwing(tailParts, speed_idle, degree_idle, -3, f2, 1);
        float sleepProgress = prehistoric.sleepProgress;
        this.sitAnimationRotation(Body, sleepProgress, 0, (float) Math.toRadians(25), 0);
        this.sitAnimationRotation(Tail1, sleepProgress, 0, (float) Math.toRadians(35), 0);
        this.sitAnimationRotation(Tail2, sleepProgress, 0, (float) Math.toRadians(25), 0);
        this.sitAnimationRotation(Head, sleepProgress, 0, (float) Math.toRadians(-35), (float) Math.toRadians(10));
        float sitProgress = prehistoric.sitProgress;
        this.sitAnimationRotation(Body, sitProgress, 0, (float) Math.toRadians(25), 0);
        this.sitAnimationRotation(Tail1, sitProgress, 0, (float) Math.toRadians(35), 0);
        this.sitAnimationRotation(Tail2, sitProgress, 0, (float) Math.toRadians(25), 0);
        this.sitAnimationRotation(shape22, sitProgress, 0, (float) Math.toRadians(25), 0);
    }
}
