package fossilsarcheology.client.model;

import com.github.alexthe666.citadel.animation.IAnimatedEntity;
import com.github.alexthe666.citadel.client.model.AdvancedModelBox;
import com.github.alexthe666.citadel.client.model.ModelAnimator;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import fossilsarcheology.server.entity.prehistoric.EntityPrehistoric;
import fossilsarcheology.server.entity.prehistoric.EntitySarcosuchus;
import net.minecraft.world.entity.Entity;

import java.util.List;

public class ModelSarcosuchus extends ModelPrehistoric {
    public AdvancedModelBox rightHindThigh;
    public AdvancedModelBox lowerBody;
    public AdvancedModelBox rightFrontThigh;
    public AdvancedModelBox leftFrontThigh;
    public AdvancedModelBox leftHindThigh;
    public AdvancedModelBox rightHindLeg;
    public AdvancedModelBox rightHindFoot;
    public AdvancedModelBox upperBody;
    public AdvancedModelBox tail1;
    public AdvancedModelBox OsteodermLowerRight;
    public AdvancedModelBox OsteodermLowerLeft;
    public AdvancedModelBox neck;
    public AdvancedModelBox OsteodermUpper;
    public AdvancedModelBox head;
    public AdvancedModelBox upperJaw;
    public AdvancedModelBox EyeRidgeR;
    public AdvancedModelBox EyeRidgeR_1;
    public AdvancedModelBox LowerJaw;
    public AdvancedModelBox upperJawBulb;
    public AdvancedModelBox OsteodermTail1;
    public AdvancedModelBox tail1_1;
    public AdvancedModelBox tail2;
    public AdvancedModelBox OsteodermTail1_1;
    public AdvancedModelBox tail3;
    public AdvancedModelBox OsteodermTail2;
    public AdvancedModelBox OsteodermTail3;
    public AdvancedModelBox rightFrontLeg;
    public AdvancedModelBox rightFrontFoot;
    public AdvancedModelBox leftFrontLeg;
    public AdvancedModelBox leftFrontFoot;
    public AdvancedModelBox leftHindLeg;
    public AdvancedModelBox leftHindFoot;
    ModelAnimator animator;

    public ModelSarcosuchus() {
        this.textureWidth = this.texWidth = 128;
        this.textureHeight = this.texHeight = 128;
        this.rightHindLeg = new AdvancedModelBox(this, 70, 10);
        this.rightHindLeg.mirror = true;
        this.rightHindLeg.setRotationPoint(-0.3F, 3.7F, -0.6F);
        this.rightHindLeg.addBox(-1.5F, 0.0F, -1.5F, 3, 5, 3, 0.0F);
        this.setRotateAngle(rightHindLeg, 0.0F, 0.0F, -0.17453292519943295F);
        this.OsteodermTail1_1 = new AdvancedModelBox(this, 80, 107);
        this.OsteodermTail1_1.mirror = true;
        this.OsteodermTail1_1.setRotationPoint(0.0F, -1.7F, 4.0F);
        this.OsteodermTail1_1.addBox(-2.5F, -1.4F, -4.3F, 5, 2, 11, 0.0F);
        this.setRotateAngle(OsteodermTail1_1, -0.045553093477052F, 0.0F, 0.0F);
        this.leftFrontLeg = new AdvancedModelBox(this, 70, 0);
        this.leftFrontLeg.setRotationPoint(0.3F, 3.5F, 1.2F);
        this.leftFrontLeg.addBox(-1.5F, 0.0F, -2.5F, 3, 5, 3, 0.0F);
        this.setRotateAngle(leftFrontLeg, -0.18203784098300857F, 0.0F, 0.45378560551852565F);
        this.LowerJaw = new AdvancedModelBox(this, 0, 43);
        this.LowerJaw.setRotationPoint(0.0F, 0.8F, -0.8F);
        this.LowerJaw.addBox(-2.5F, 0.4F, -17.7F, 5, 2, 19, 0.0F);
        this.setRotateAngle(LowerJaw, -0.136659280431156F, 0.0F, 0.0F);
        this.leftHindThigh = new AdvancedModelBox(this, 90, 12);
        this.leftHindThigh.setRotationPoint(5.5F, 14.8F, 16.0F);
        this.leftHindThigh.addBox(-2.0F, 0.0F, -3.5F, 4, 5, 4, 0.0F);
        this.setRotateAngle(leftHindThigh, 0.0F, 0.0F, -0.17453292519943295F);
        this.leftHindLeg = new AdvancedModelBox(this, 70, 10);
        this.leftHindLeg.setRotationPoint(0.3F, 3.7F, -0.6F);
        this.leftHindLeg.addBox(-1.5F, 0.0F, -1.5F, 3, 5, 3, 0.0F);
        this.setRotateAngle(leftHindLeg, 0.0F, 0.0F, 0.17453292519943295F);
        this.rightHindThigh = new AdvancedModelBox(this, 90, 12);
        this.rightHindThigh.mirror = true;
        this.rightHindThigh.setRotationPoint(-5.5F, 14.8F, 16.0F);
        this.rightHindThigh.addBox(-2.0F, 0.0F, -3.5F, 4, 5, 4, 0.0F);
        this.setRotateAngle(rightHindThigh, 0.0F, 0.0F, 0.17453292519943295F);
        this.OsteodermLowerLeft = new AdvancedModelBox(this, 80, 90);
        this.OsteodermLowerLeft.mirror = true;
        this.OsteodermLowerLeft.setRotationPoint(0.0F, 0.2F, 4.7F);
        this.OsteodermLowerLeft.addBox(1.0F, -1.2F, -4.3F, 4, 2, 13, 0.0F);
        this.OsteodermLowerRight = new AdvancedModelBox(this, 80, 90);
        this.OsteodermLowerRight.setRotationPoint(0.0F, 0.2F, 4.7F);
        this.OsteodermLowerRight.addBox(-5.0F, -1.2F, -4.3F, 4, 2, 13, 0.0F);
        this.tail1_1 = new AdvancedModelBox(this, 60, 57);
        this.tail1_1.mirror = true;
        this.tail1_1.setRotationPoint(0.0F, 0.4F, 9.4F);
        this.tail1_1.addBox(-4.0F, -2.0F, 0.0F, 8, 7, 10, 0.0F);
        this.setRotateAngle(tail1_1, -0.136659280431156F, 0.0F, 0.0F);
        this.leftFrontFoot = new AdvancedModelBox(this, 107, 2);
        this.leftFrontFoot.setRotationPoint(0.0F, 4.6F, -2.0F);
        this.leftFrontFoot.addBox(-2.0F, -0.7F, -3.0F, 4, 2, 5, 0.0F);
        this.setRotateAngle(leftFrontFoot, 0.17453292519943295F, 0.0F, 0.0F);
        this.lowerBody = new AdvancedModelBox(this, 35, 34);
        this.lowerBody.mirror = true;
        this.lowerBody.setRotationPoint(0.0F, 12.4F, -3.5F);
        this.lowerBody.addBox(-6.0F, 0.0F, 0.0F, 12, 9, 13, 0.0F);
        this.rightHindFoot = new AdvancedModelBox(this, 107, 10);
        this.rightHindFoot.mirror = true;
        this.rightHindFoot.setRotationPoint(0.0F, 4.6F, -1.0F);
        this.rightHindFoot.addBox(-2.0F, -0.7F, -3.0F, 4, 2, 5, 0.0F);
        this.EyeRidgeR_1 = new AdvancedModelBox(this, 0, 28);
        this.EyeRidgeR_1.mirror = true;
        this.EyeRidgeR_1.setRotationPoint(-3.0F, -0.9F, 0.6F);
        this.EyeRidgeR_1.addBox(-1.0F, -3.7F, -6.5F, 2, 2, 6, 0.0F);
        this.setRotateAngle(EyeRidgeR_1, 0.03490658503988659F, -0.08726646259971647F, -0.08726646259971647F);
        this.tail3 = new AdvancedModelBox(this, 28, 75);
        this.tail3.mirror = true;
        this.tail3.setRotationPoint(0.0F, 1.4F, 13.1F);
        this.tail3.addBox(-2.5F, -1.7F, 0.0F, 5, 4, 21, 0.0F);
        this.setRotateAngle(tail3, 0.045553093477052F, 0.0F, 0.0F);
        this.upperBody = new AdvancedModelBox(this, 75, 27);
        this.upperBody.mirror = true;
        this.upperBody.setRotationPoint(0.0F, 4.4F, 0.1F);
        this.upperBody.addBox(-5.0F, -4.1F, -8.9F, 10, 8, 10, 0.0F);
        this.upperJaw = new AdvancedModelBox(this, 0, 13);
        this.upperJaw.mirror = true;
        this.upperJaw.setRotationPoint(0.0F, -1.6F, -4.8F);
        this.upperJaw.addBox(-2.5F, -1.3F, -11.1F, 5, 4, 11, 0.0F);
        this.setRotateAngle(upperJaw, -0.136659280431156F, 0.0F, 0.0F);
        this.EyeRidgeR = new AdvancedModelBox(this, 0, 28);
        this.EyeRidgeR.setRotationPoint(3.0F, -0.9F, 0.6F);
        this.EyeRidgeR.addBox(-1.0F, -3.7F, -6.5F, 2, 2, 6, 0.0F);
        this.setRotateAngle(EyeRidgeR, 0.03490658503988659F, 0.08726646259971647F, 0.08726646259971647F);
        this.tail1 = new AdvancedModelBox(this, 87, 46);
        this.tail1.mirror = true;
        this.tail1.setRotationPoint(0.0F, 2.1F, 12.4F);
        this.tail1.addBox(-4.5F, -2.0F, 0.0F, 9, 8, 10, 0.0F);
        this.setRotateAngle(tail1, -0.091106186954104F, 0.0F, 0.0F);
        this.leftFrontThigh = new AdvancedModelBox(this, 90, 0);
        this.leftFrontThigh.setRotationPoint(5.0F, 15.8F, -10.0F);
        this.leftFrontThigh.addBox(-2.0F, 0.0F, -1.6F, 4, 5, 4, 0.0F);
        this.setRotateAngle(leftFrontThigh, 0.0F, 0.0F, -0.45378560551852565F);
        this.leftHindFoot = new AdvancedModelBox(this, 107, 10);
        this.leftHindFoot.setRotationPoint(0.0F, 4.6F, -1.0F);
        this.leftHindFoot.addBox(-2.0F, -0.7F, -3.0F, 4, 2, 5, 0.0F);
        this.tail2 = new AdvancedModelBox(this, 2, 67);
        this.tail2.mirror = true;
        this.tail2.setRotationPoint(0.0F, 1.1F, 9.2F);
        this.tail2.addBox(-3.5F, -1.9F, 0.0F, 7, 6, 15, 0.0F);
        this.setRotateAngle(tail2, 0.136659280431156F, 0.0F, 0.0F);
        this.rightFrontFoot = new AdvancedModelBox(this, 107, 2);
        this.rightFrontFoot.mirror = true;
        this.rightFrontFoot.setRotationPoint(0.0F, 4.6F, -2.0F);
        this.rightFrontFoot.addBox(-2.0F, -0.7F, -3.0F, 4, 2, 5, 0.0F);
        this.setRotateAngle(rightFrontFoot, 0.17453292519943295F, 0.0F, 0.0F);
        this.head = new AdvancedModelBox(this, 0, 0);
        this.head.mirror = true;
        this.head.setRotationPoint(0.0F, 1.0F, -6.3F);
        this.head.addBox(-4.0F, -3.8F, -6.4F, 8, 5, 7, 0.0F);
        this.OsteodermTail1 = new AdvancedModelBox(this, 80, 107);
        this.OsteodermTail1.mirror = true;
        this.OsteodermTail1.setRotationPoint(0.0F, -1.7F, 4.0F);
        this.OsteodermTail1.addBox(-2.5F, -1.4F, -4.3F, 5, 2, 11, 0.0F);
        this.setRotateAngle(OsteodermTail1, -0.045553093477052F, 0.0F, 0.0F);
        this.upperJawBulb = new AdvancedModelBox(this, 32, 0);
        this.upperJawBulb.mirror = true;
        this.upperJawBulb.setRotationPoint(0.0F, -1.3F, -10.4F);
        this.upperJawBulb.addBox(-3.5F, -1.3F, -5.0F, 7, 5, 5, 0.0F);
        this.setRotateAngle(upperJawBulb, 0.36425021489121656F, 0.0F, 0.0F);
        this.OsteodermUpper = new AdvancedModelBox(this, 91, 72);
        this.OsteodermUpper.mirror = true;
        this.OsteodermUpper.setRotationPoint(0.0F, -3.8F, -5.2F);
        this.OsteodermUpper.addBox(-2.5F, -1.0F, -4.7F, 5, 2, 10, 0.0F);
        this.setRotateAngle(OsteodermUpper, 0.091106186954104F, 0.0F, 0.0F);
        this.rightFrontThigh = new AdvancedModelBox(this, 90, 0);
        this.rightFrontThigh.mirror = true;
        this.rightFrontThigh.setRotationPoint(-5.0F, 15.7F, -10.0F);
        this.rightFrontThigh.addBox(-2.0F, 0.0F, -1.6F, 4, 5, 4, 0.0F);
        this.setRotateAngle(rightFrontThigh, 0.0F, 0.0F, 0.45378560551852565F);
        this.OsteodermTail3 = new AdvancedModelBox(this, 0, 90);
        this.OsteodermTail3.mirror = true;
        this.OsteodermTail3.setRotationPoint(0.0F, -0.8F, 5.3F);
        this.OsteodermTail3.addBox(-1.0F, -4.2F, -3.5F, 1, 4, 19, 0.0F);
        this.neck = new AdvancedModelBox(this, 35, 11);
        this.neck.mirror = true;
        this.neck.setRotationPoint(0.0F, -1.4F, -7.8F);
        this.neck.addBox(-3.5F, -2.5F, -7.0F, 7, 7, 9, 0.0F);
        this.setRotateAngle(neck, 0.136659280431156F, 0.0F, 0.0F);
        this.rightFrontLeg = new AdvancedModelBox(this, 70, 0);
        this.rightFrontLeg.mirror = true;
        this.rightFrontLeg.setRotationPoint(-0.3F, 3.5F, 1.2F);
        this.rightFrontLeg.addBox(-1.5F, 0.0F, -2.5F, 3, 5, 3, 0.0F);
        this.setRotateAngle(rightFrontLeg, -0.18203784098300857F, 0.0F, -0.45378560551852565F);
        this.OsteodermTail2 = new AdvancedModelBox(this, 50, 100);
        this.OsteodermTail2.mirror = true;
        this.OsteodermTail2.setRotationPoint(0.0F, -1.7F, 4.0F);
        this.OsteodermTail2.addBox(-1.5F, -1.8F, -2.8F, 3, 2, 14, 0.0F);
        this.setRotateAngle(OsteodermTail2, 0.045553093477052F, 0.0F, 0.0F);
        this.rightHindThigh.addChild(this.rightHindLeg);
        this.tail1_1.addChild(this.OsteodermTail1_1);
        this.leftFrontThigh.addChild(this.leftFrontLeg);
        this.head.addChild(this.LowerJaw);
        this.leftHindThigh.addChild(this.leftHindLeg);
        this.lowerBody.addChild(this.OsteodermLowerLeft);
        this.lowerBody.addChild(this.OsteodermLowerRight);
        this.tail1.addChild(this.tail1_1);
        this.leftFrontLeg.addChild(this.leftFrontFoot);
        this.rightHindLeg.addChild(this.rightHindFoot);
        this.head.addChild(this.EyeRidgeR_1);
        this.tail2.addChild(this.tail3);
        this.lowerBody.addChild(this.upperBody);
        this.head.addChild(this.upperJaw);
        this.head.addChild(this.EyeRidgeR);
        this.lowerBody.addChild(this.tail1);
        this.leftHindLeg.addChild(this.leftHindFoot);
        this.tail1_1.addChild(this.tail2);
        this.rightFrontLeg.addChild(this.rightFrontFoot);
        this.neck.addChild(this.head);
        this.tail1.addChild(this.OsteodermTail1);
        this.upperJaw.addChild(this.upperJawBulb);
        this.upperBody.addChild(this.OsteodermUpper);
        this.tail3.addChild(this.OsteodermTail3);
        this.upperBody.addChild(this.neck);
        this.rightFrontThigh.addChild(this.rightFrontLeg);
        this.tail2.addChild(this.OsteodermTail2);
        this.updateDefaultPose();
        animator = ModelAnimator.create();
    }

    @Override
    protected List<AdvancedModelBox> getAdvancedRootParts() {
        return List.of(lowerBody, rightFrontThigh, leftFrontThigh, rightHindThigh, leftHindThigh, upperJaw);
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay, int color) {
        this.lowerBody.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.rightFrontThigh.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.leftFrontThigh.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.rightHindThigh.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.leftHindThigh.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.upperJaw.setScale(1.01F, 1.01F, 1.01F);
    }

    public void animate(IAnimatedEntity entity, float f, float f1, float f2, float f3, float f4, float f5) {
        EntitySarcosuchus sarcosuchus = (EntitySarcosuchus) entity;

        animator.setAnimation(sarcosuchus.SPEAK_ANIMATION);
        animator.startKeyframe(10);
        ModelUtils.rotate(animator, head, -15, 0, 0);
        ModelUtils.rotate(animator, LowerJaw, 25, 0, 0);
        animator.endKeyframe();
        animator.resetKeyframe(10);
        animator.setAnimation(sarcosuchus.ATTACK_ANIMATION);
        animator.startKeyframe(5);
        ModelUtils.rotate(animator, head, -31F, 0, 0);
        ModelUtils.rotate(animator, LowerJaw, 44F, 0, 0);
        ModelUtils.rotate(animator, neck, 5F, 0, 0);
        animator.endKeyframe();
        animator.resetKeyframe(10);

    }

    @Override
    public void setupAnim(Entity entity, float f, float f1, float f2, float f3, float f4) {
        AdvancedModelBox[] tailParts = {this.tail1, this.tail2, this.tail3};
        AdvancedModelBox[] hindRParts = {rightHindThigh};
        AdvancedModelBox[] hindLParts = {leftHindThigh};
        AdvancedModelBox[] neckParts = {this.neck, this.head};
        float speed = 0.1F;
        float speed2 = entity.isInWater() ? 0.35F : 1.2F;
        float degree = 0.5F;
        float degree2 = 1.0F;
        if (((EntityPrehistoric) entity).isSkeleton() || ((EntityPrehistoric) entity).isNoAi()) {
            return;
        }
        animator.update((EntityPrehistoric) entity);
        blockMovement(f, f1, f2, f3, f4, 1f, (Entity) entity);
        this.resetToDefaultPose();
        this.bob(lowerBody, speed, degree * 0.7F, false, f2, 1);
        this.chainSwing(tailParts, speed, degree * 0.15F, -3, f2, 1);
        this.chainSwing(tailParts, speed2, degree * 0.5F, -3, f, f1);
        this.chainSwing(hindRParts, speed, degree * 0.15F, -3, f2, 1);
        this.chainSwing(hindRParts, speed2, degree * 0.5F, -3, f, f1);
        this.chainSwing(hindLParts, speed, degree * 0.15F, -3, f2, 1);
        this.chainSwing(hindLParts, speed2, degree * 0.5F, -3, f, f1);

        this.chainWave(neckParts, speed, degree * 0.15F, 3, f2, 1);
        ((EntityPrehistoric) entity).chainBuffer.applyChainSwingBuffer(tailParts);
        if (entity.getPassengers().isEmpty()) {
            ModelUtils.faceTargetMod(neck, f3, f4, 0.5F);
            ModelUtils.faceTargetMod(head, f3, f4, 0.5F);
        }
        {
            float sitProgress = ((EntitySarcosuchus) entity).sitProgress;
            sitAnimationRotationPrev(rightHindLeg, sitProgress, (float) Math.toRadians(68.0D), 0, 0);
            sitAnimationRotationPrev(rightHindFoot, sitProgress, (float) Math.toRadians(38.0D), 0, 0);
            sitAnimationRotationPrev(rightFrontFoot, sitProgress, (float) Math.toRadians(40.0D), 0, 0);
            sitAnimationRotationPrev(leftFrontFoot, sitProgress, (float) Math.toRadians(40.0D), 0, 0);
            sitAnimationRotationPrev(rightHindThigh, sitProgress, (float) Math.toRadians(26.09D), 0, 0);
            sitAnimationRotationPrev(neck, sitProgress, (float) Math.toRadians(2.61D), 0, 0);
            sitAnimationRotationPrev(upperBody, sitProgress, (float) Math.toRadians(5.22D), 0, 0);
            sitAnimationRotationPrev(tail1, sitProgress, -((float) Math.toRadians(5.22D)), 0, 0);
            sitAnimationRotationPrev(leftHindFoot, sitProgress, (float) Math.toRadians(38.0D), 0, 0);
            sitAnimationRotationPrev(leftHindThigh, sitProgress, (float) Math.toRadians(26.0D), 0, 0);
            sitAnimationRotationPrev(LowerJaw, sitProgress, -((float) Math.toRadians(7.83D)), 0, 0);
            sitAnimationRotationPrev(rightFrontLeg, sitProgress, -((float) Math.toRadians(40.43D)), 0, 0);
            sitAnimationRotationPrev(upperJaw, sitProgress, -((float) Math.toRadians(2.61D)), 0, 0);
            sitAnimationRotationPrev(tail3, sitProgress, (float) Math.toRadians(5.22D), 0, 0);
            sitAnimationRotationPrev(head, sitProgress, -((float) Math.toRadians(2.61D)), 0, 0);
            sitAnimationRotationPrev(leftFrontLeg, sitProgress, -((float) Math.toRadians(40.0D)), 0, 0);
            sitAnimationRotationPrev(leftHindLeg, sitProgress, (float) Math.toRadians(68.0D), 0, 0);
            sitAnimationPos(lowerBody, sitProgress, 0, 3, 0);
            sitAnimationPos(rightHindThigh, sitProgress, 0, 3, 0);
            sitAnimationPos(leftHindThigh, sitProgress, 0, 3, 0);
            sitAnimationPos(leftFrontThigh, sitProgress, 0, 3, 0);
            sitAnimationPos(rightFrontThigh, sitProgress, 0, 3, 0);

        }
        {
            float sitProgress = ((EntitySarcosuchus) entity).sleepProgress;
            sitAnimationRotationPrev(leftHindFoot, sitProgress, (float) Math.toRadians(38.0D), 0, 0);
            sitAnimationRotationPrev(upperBody, sitProgress, (float) Math.toRadians(5.22D), 0, 0);
            sitAnimationRotationPrev(tail3, sitProgress, (float) Math.toRadians(5.22D), (float) Math.toRadians(13.04D), (float) Math.toRadians(7.83D));
            sitAnimationRotationPrev(leftHindLeg, sitProgress, (float) Math.toRadians(68.0D), 0, 0);
            sitAnimationRotationPrev(leftFrontFoot, sitProgress, (float) Math.toRadians(40.0D), 0, 0);
            sitAnimationRotationPrev(leftHindThigh, sitProgress, (float) Math.toRadians(26.0D), (float) Math.toRadians(15.65D), 0);
            sitAnimationRotationPrev(tail1, sitProgress, -((float) Math.toRadians(5.22D)), (float) Math.toRadians(10.43D), 0);
            sitAnimationRotationPrev(rightFrontThigh, sitProgress, 0, 0, (float) Math.toRadians(18.26D));
            sitAnimationRotationPrev(upperJaw, sitProgress, -((float) Math.toRadians(2.61D)), 0, 0);
            sitAnimationRotationPrev(leftFrontLeg, sitProgress, -((float) Math.toRadians(40.0D)), 0, 0);
            sitAnimationRotationPrev(rightFrontLeg, sitProgress, -((float) Math.toRadians(40.43D)), 0, 0);
            sitAnimationRotationPrev(LowerJaw, sitProgress, -((float) Math.toRadians(7.83D)), 0, 0);
            sitAnimationRotationPrev(neck, sitProgress, (float) Math.toRadians(2.61D), (float) Math.toRadians(7.83D), 0);
            sitAnimationRotationPrev(head, sitProgress, -((float) Math.toRadians(2.61D)), (float) Math.toRadians(15.65D), 0);
            sitAnimationRotationPrev(rightHindLeg, sitProgress, (float) Math.toRadians(68.0D), 0, 0);
            sitAnimationRotationPrev(leftFrontThigh, sitProgress, 0, (float) Math.toRadians(13.04D), 0);
            sitAnimationRotationPrev(rightFrontFoot, sitProgress, (float) Math.toRadians(40.0D), (float) Math.toRadians(20.87D), 0);
            sitAnimationRotationPrev(rightHindThigh, sitProgress, (float) Math.toRadians(26.09D), -((float) Math.toRadians(2.61D)), (float) Math.toRadians(18.26D));
            sitAnimationRotationPrev(rightHindFoot, sitProgress, (float) Math.toRadians(38.0D), 0, 0);
            sitAnimationPos(lowerBody, sitProgress, 0, 3, 0);
            sitAnimationPos(rightHindThigh, sitProgress, 3, 3, 0);
            sitAnimationPos(leftHindThigh, sitProgress, 0, 3, 0);
            sitAnimationPos(leftFrontThigh, sitProgress, 0, 3, 0);
            sitAnimationPos(rightFrontThigh, sitProgress, 0, 3, 0);
        }
        {
            float sitProgress = ((EntitySarcosuchus) entity).weakProgress;
            sitAnimationRotationPrev(leftHindLeg, sitProgress, (float) Math.toRadians(68.0D), 0, 0);
            sitAnimationRotationPrev(leftFrontFoot, sitProgress, (float) Math.toRadians(40.0D), 0, 0);
            sitAnimationRotationPrev(leftHindThigh, sitProgress, (float) Math.toRadians(26.0D), (float) Math.toRadians(15.65D), 0);
            sitAnimationRotationPrev(leftHindFoot, sitProgress, (float) Math.toRadians(38.0D), 0, 0);
            sitAnimationRotationPrev(rightFrontThigh, sitProgress, 0, 0, (float) Math.toRadians(18.26D));
            sitAnimationRotationPrev(leftFrontLeg, sitProgress, -((float) Math.toRadians(40.0D)), 0, 0);
            sitAnimationRotationPrev(rightFrontLeg, sitProgress, -((float) Math.toRadians(40.43D)), 0, 0);
            sitAnimationRotationPrev(rightHindLeg, sitProgress, (float) Math.toRadians(68.0D), 0, 0);
            sitAnimationRotationPrev(leftFrontThigh, sitProgress, 0, (float) Math.toRadians(13.04D), 0);
            sitAnimationRotationPrev(rightFrontFoot, sitProgress, (float) Math.toRadians(40.0D), (float) Math.toRadians(20.87D), 0);
            sitAnimationRotationPrev(rightHindThigh, sitProgress, (float) Math.toRadians(26.09D), -((float) Math.toRadians(2.61D)), (float) Math.toRadians(18.26D));
            sitAnimationRotationPrev(rightHindFoot, sitProgress, (float) Math.toRadians(38.0D), 0, 0);

            sitAnimationRotationPrev(upperBody, sitProgress, (float) Math.toRadians(5.22D), 0, 0);
            sitAnimationRotationPrev(tail3, sitProgress, (float) Math.toRadians(5.22D), (float) Math.toRadians(13.04D), (float) Math.toRadians(7.83D));
            sitAnimationRotationPrev(tail1, sitProgress, -((float) Math.toRadians(5.22D)), (float) Math.toRadians(10.43D), 0);
            sitAnimationRotationPrev(upperJaw, sitProgress, -((float) Math.toRadians(2.61D)), 0, 0);
            sitAnimationRotationPrev(LowerJaw, sitProgress, -((float) Math.toRadians(7.83D)), 0, 0);
            sitAnimationRotationPrev(neck, sitProgress, (float) Math.toRadians(2.61D), (float) Math.toRadians(7.83D), 0);
            sitAnimationRotationPrev(head, sitProgress, -((float) Math.toRadians(2.61D)), (float) Math.toRadians(15.65D), 0);
            sitAnimationPos(lowerBody, sitProgress, 0, 3, 0);
            sitAnimationPos(rightHindThigh, sitProgress, 0, 3, 0);
            sitAnimationPos(leftHindThigh, sitProgress, 0, 3, 0);
            sitAnimationPos(leftFrontThigh, sitProgress, 0, 3, 0);
            sitAnimationPos(rightFrontThigh, sitProgress, 0, 3, 0);
        }
        {
            float sitProgress = ((EntitySarcosuchus) entity).swimProgress;
            sitAnimationRotationPrev(tail1, sitProgress, -((float) Math.toRadians(5.22D)), 0, 0);
            sitAnimationRotationPrev(rightFrontFoot, sitProgress, (float) Math.toRadians(90.0D), (float) Math.toRadians(90.0D), 0);
            sitAnimationRotationPrev(rightFrontThigh, sitProgress, (float) Math.toRadians(90.0D), -((float) Math.toRadians(23.0D)), 0);
            sitAnimationRotationPrev(leftFrontLeg, sitProgress, 0, 0, (float) Math.toRadians(20.0D));
            sitAnimationRotationPrev(rightHindThigh, sitProgress, (float) Math.toRadians(90.0D), -((float) Math.toRadians(23.0D)), 0);
            sitAnimationRotationPrev(rightHindLeg, sitProgress, 0, 0, -((float) Math.toRadians(20.0D)));
            sitAnimationRotationPrev(rightFrontLeg, sitProgress, -((float) Math.toRadians(10.43D)), 0, -((float) Math.toRadians(20.0D)));
            sitAnimationRotationPrev(leftHindThigh, sitProgress, (float) Math.toRadians(90.0D), (float) Math.toRadians(23.0D), 0);
            sitAnimationRotationPrev(LowerJaw, sitProgress, -((float) Math.toRadians(7.83D)), 0, 0);
            sitAnimationRotationPrev(tail3, sitProgress, (float) Math.toRadians(2.61D), 0, 0);
            sitAnimationRotationPrev(head, sitProgress, -((float) Math.toRadians(5.22D)), 0, 0);
            sitAnimationRotationPrev(upperJaw, sitProgress, -((float) Math.toRadians(2.61D)), 0, 0);
            sitAnimationRotationPrev(leftFrontFoot, sitProgress, (float) Math.toRadians(90.0D), -(float) Math.toRadians(90.0D), 0);
            sitAnimationRotationPrev(leftHindFoot, sitProgress, (float) Math.toRadians(90.0D), -(float) Math.toRadians(90.0D), 0);
            sitAnimationRotationPrev(rightHindFoot, sitProgress, (float) Math.toRadians(90.0D), (float) Math.toRadians(90.0D), 0);
            sitAnimationRotationPrev(neck, sitProgress, (float) Math.toRadians(5.22D), 0, 0);
            sitAnimationRotationPrev(leftFrontThigh, sitProgress, (float) Math.toRadians(90.0D), (float) Math.toRadians(23.0D), 0);
            sitAnimationRotationPrev(leftHindLeg, sitProgress, 0, 0, (float) Math.toRadians(20.0D));
            sitAnimationPos(rightFrontThigh, sitProgress, 0, 3, 0);
            sitAnimationPos(leftFrontThigh, sitProgress, 0, 3, 0);
            sitAnimationPos(rightHindThigh, sitProgress, 1, 1, -2);
            sitAnimationPos(leftHindThigh, sitProgress, -1, 1, -2);
            if (sitProgress < 10) {
                this.walk(leftFrontThigh, speed2, degree2 * 0.6F, false, 0F, 0.4F, f, f1);
                this.walk(leftFrontLeg, speed2, degree2 * 0.2F, false, 0F, -0.6F, f, f1);
                this.walk(leftFrontFoot, speed2, degree2 * -0.6F, true, 2.5F, -0.4F, f, f1);
                this.walk(rightFrontThigh, speed2, degree2 * 0.6F, true, 0F, -0.4F, f, f1);
                this.walk(rightFrontLeg, speed2, degree2 * 0.2F, true, 0F, 0.6F, f, f1);
                this.walk(rightFrontFoot, speed2, degree2 * -0.6F, false, 2.5F, 0.4F, f, f1);
                this.walk(leftHindThigh, speed2, degree2 * 0.6F, true, 0F, 0.4F, f, f1);
                this.walk(leftHindLeg, speed2, degree2 * 0.2F, true, 0F, -0.6F, f, f1);
                this.walk(leftHindFoot, speed2, degree2 * -0.6F, false, 2.5F, -0.4F, f, f1);
                this.walk(rightHindThigh, speed2, degree2 * 0.6F, false, 0F, -0.4F, f, f1);
                this.walk(rightHindLeg, speed2, degree2 * 0.2F, false, 0F, 0.6F, f, f1);
                this.walk(rightHindFoot, speed2, degree2 * -0.6F, true, 2.5F, 0.4F, f, f1);
            }
        }

        animate((IAnimatedEntity) entity, f, f1, f2, f3, f4, 1f);
    }
}
