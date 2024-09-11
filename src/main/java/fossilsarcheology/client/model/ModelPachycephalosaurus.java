package fossilsarcheology.client.model;


import com.github.alexthe666.citadel.animation.IAnimatedEntity;
import com.github.alexthe666.citadel.client.model.AdvancedModelBox;
import com.github.alexthe666.citadel.client.model.ModelAnimator;
import com.github.alexthe666.citadel.client.model.basic.BasicModelPart;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import fossilsarcheology.server.entity.prehistoric.EntityPachycephalosaurus;
import fossilsarcheology.server.entity.prehistoric.EntityPrehistoric;
import net.minecraft.world.entity.Entity;

import java.util.List;

public class ModelPachycephalosaurus extends ModelPrehistoric {

    public final AdvancedModelBox leftThigh;
    public final AdvancedModelBox rightThigh;
    public final AdvancedModelBox tail1;
    public final AdvancedModelBox upperBody;
    public final AdvancedModelBox tail2;
    public final AdvancedModelBox tail3;
    public final AdvancedModelBox leftUpperArm;
    public final AdvancedModelBox rightUpperArm;
    public final AdvancedModelBox neck;
    public final AdvancedModelBox leftLowerArm;
    public final AdvancedModelBox rightLowerArm;
    public final AdvancedModelBox head;
    public final AdvancedModelBox dome1;
    public final AdvancedModelBox hornBumps;
    public final AdvancedModelBox beaklower;
    public final AdvancedModelBox beak;
    public final AdvancedModelBox dome2_l;
    public final AdvancedModelBox dome2_r;
    public final AdvancedModelBox leftLeg;
    public final AdvancedModelBox leftFoot;
    public final AdvancedModelBox rightLeg;
    public final AdvancedModelBox rightFoot;
    public final AdvancedModelBox lowerBody;
    public final AdvancedModelBox headPivot;
    private final ModelAnimator animator;

    public ModelPachycephalosaurus() {
        this.textureWidth = 64;
        this.textureHeight = 64;
        this.leftUpperArm = new AdvancedModelBox(this, 20, 6);
        this.leftUpperArm.setRotationPoint(2.5F, 1.0F, -5.0F);
        this.leftUpperArm.addBox(0.0F, 0.0F, -1.0F, 2, 4, 2, 0.0F);
        this.setRotateAngle(leftUpperArm, 0.15707963267948966F, -0.0F, 0.0F);
        this.dome1 = new AdvancedModelBox(this, 0, 11);
        this.dome1.mirror = true;
        this.dome1.setRotationPoint(0.0F, 3.5F, -1.6F);
        this.dome1.addBox(-2.5F, -2.8F, -2.0F, 4, 4, 2, 0.0F);
        this.setRotateAngle(dome1, -0.36425021489121656F, -0.0F, 0.0F);
        this.tail2 = new AdvancedModelBox(this, 42, 23);
        this.tail2.setRotationPoint(0.0F, 0.5F, 5.5F);
        this.tail2.addBox(-2.0F, -1.7F, 0.0F, 4, 4, 7, 0.0F);
        this.setRotateAngle(tail2, 0.017453292519943295F, -0.0F, 0.0F);
        this.tail1 = new AdvancedModelBox(this, 40, 50);
        this.tail1.setRotationPoint(0.0F, 2.3F, 7.5F);
        this.tail1.addBox(-3.0F, -1.8F, 0.0F, 6, 6, 6, 0.0F);
        this.setRotateAngle(tail1, -0.045553093477052F, -0.0F, 0.0F);
        this.tail3 = new AdvancedModelBox(this, 31, 37);
        this.tail3.setRotationPoint(0.0F, 0.1F, 6.5F);
        this.tail3.addBox(-1.5F, -1.3F, 0.0F, 3, 3, 8, 0.0F);
        this.setRotateAngle(tail3, 0.03490658503988659F, -0.0F, 0.0F);
        this.neck = new AdvancedModelBox(this, 10, 32);
        this.neck.setRotationPoint(0.0F, 0.6F, -5.4F);
        this.neck.addBox(-2.0F, -2.0F, -6.1F, 4, 5, 7, 0.0F);
        this.setRotateAngle(neck, -0.5235987755982988F, -0.0F, 0.0F);
        this.leftThigh = new AdvancedModelBox(this, 30, 20);
        this.leftThigh.mirror = true;
        this.leftThigh.setRotationPoint(3.0F, 12.0F, -1.0F);
        this.leftThigh.addBox(0.0F, 0.0F, -1.8F, 3, 6, 4, 0.0F);
        this.rightThigh = new AdvancedModelBox(this, 30, 20);
        this.rightThigh.setRotationPoint(-3.0F, 12.0F, -1.0F);
        this.rightThigh.addBox(-3.0F, 0.0F, -1.8F, 3, 6, 4, 0.0F);
        this.beaklower = new AdvancedModelBox(this, 28, 15);
        this.beaklower.setRotationPoint(-0.5F, 5.6F, 1.4F);
        this.beaklower.addBox(-1.5F, 0.0F, -3.3F, 3, 1, 3, 0.0F);
        this.setRotateAngle(beaklower, 1.4570008595648662F, 0.0F, 0.0F);
        this.hornBumps = new AdvancedModelBox(this, 21, 2);
        this.hornBumps.setRotationPoint(-0.5F, 1.1F, -0.6F);
        this.hornBumps.addBox(-3.0F, -1.0F, 0.5F, 6, 2, 2, 0.0F);
        this.setRotateAngle(hornBumps, 2.0943951023931953F, -0.0F, 0.0F);
        this.rightFoot = new AdvancedModelBox(this, 16, 15);
        this.rightFoot.setRotationPoint(0.1F, 5.5F, 0.5F);
        this.rightFoot.addBox(-2.0F, 0.0F, -3.0F, 3, 2, 4, 0.0F);
        this.setRotateAngle(rightFoot, 0.2617993877991494F, 0.0F, 0.0F);
        this.rightLowerArm = new AdvancedModelBox(this, 28, 6);
        this.rightLowerArm.setRotationPoint(-0.9F, 2.5F, -0.5F);
        this.rightLowerArm.addBox(-1.0F, 0.0F, 0.0F, 2, 3, 2, 0.0F);
        this.setRotateAngle(rightLowerArm, -0.7291985614832309F, -0.0F, 0.0F);
        this.leftLowerArm = new AdvancedModelBox(this, 28, 6);
        this.leftLowerArm.mirror = true;
        this.leftLowerArm.setRotationPoint(0.9F, 2.5F, -0.5F);
        this.leftLowerArm.addBox(-1.0F, 0.0F, 0.0F, 2, 3, 2, 0.0F);
        this.setRotateAngle(leftLowerArm, -0.7291985614832309F, -0.0F, 0.0F);
        this.headPivot = new AdvancedModelBox(this, 0, 0);
        this.headPivot.setRotationPoint(0.5F, -0.5F, -5.4F);
        this.setRotateAngle(headPivot, -0.8196066167365371F, -0.0F, 0.0F);
        this.head = new AdvancedModelBox(this, 0, 0);
        this.head.addBox(-3.0F, -0.1F, -1.8F, 5, 6, 5, 0.0F);
        this.leftLeg = new AdvancedModelBox(this, 0, 25);
        this.leftLeg.setRotationPoint(1.1F, 4.0F, 1.8F);
        this.leftLeg.addBox(-1.0F, 0.0F, -1.0F, 2, 7, 3, 0.0F);
        this.setRotateAngle(leftLeg, -0.2617993877991494F, -0.0F, 0.0F);
        this.leftFoot = new AdvancedModelBox(this, 16, 15);
        this.leftFoot.mirror = true;
        this.leftFoot.setRotationPoint(-0.1F, 5.5F, 0.5F);
        this.leftFoot.addBox(-1.0F, 0.0F, -3.0F, 3, 2, 4, 0.0F);
        this.setRotateAngle(leftFoot, 0.2617993877991494F, -0.0F, 0.0F);
        this.rightLeg = new AdvancedModelBox(this, 0, 25);
        this.rightLeg.setRotationPoint(-1.1F, 4.0F, 1.8F);
        this.rightLeg.addBox(-1.0F, 0.0F, -1.0F, 2, 7, 3, 0.0F);
        this.setRotateAngle(rightLeg, -0.2617993877991494F, -0.0F, 0.0F);
        this.lowerBody = new AdvancedModelBox(this, 0, 47);
        this.lowerBody.setRotationPoint(0.0F, 8.6F, -6.5F);
        this.lowerBody.addBox(-3.5F, 0.0F, 0.0F, 7, 8, 8, 0.0F);
        this.setRotateAngle(lowerBody, -0.017453292519943295F, -0.0F, 0.0F);
        this.beak = new AdvancedModelBox(this, 0, 17);
        this.beak.setRotationPoint(-1.0F, 5.6F, -0.6F);
        this.beak.addBox(-1.5F, -1.1F, -4.4F, 4, 3, 5, 0.0F);
        this.setRotateAngle(beak, 1.6845917940249266F, 0.0F, 0.0F);
        this.rightUpperArm = new AdvancedModelBox(this, 20, 6);
        this.rightUpperArm.mirror = true;
        this.rightUpperArm.setRotationPoint(-2.5F, 1.0F, -5.0F);
        this.rightUpperArm.addBox(-2.0F, 0.0F, -1.0F, 2, 4, 2, 0.0F);
        this.setRotateAngle(rightUpperArm, 0.15707963267948966F, -0.0F, 0.0F);
        this.dome2_l = new AdvancedModelBox(this, 0, 11);
        this.dome2_l.mirror = true;
        this.dome2_l.setRotationPoint(0.0F, 4.0F, -0.5F);
        this.dome2_l.addBox(-1.51F, -2.0F, -2.8F, 3, 4, 2, 0.0F);
        this.setRotateAngle(dome2_l, 0.5918411493512771F, -0.0F, 0.0F);
        this.upperBody = new AdvancedModelBox(this, 39, 0);
        this.upperBody.setRotationPoint(0.0F, 2.2F, 1.0F);
        this.upperBody.addBox(-2.5F, -2.0F, -6.0F, 5, 7, 6, 0.0F);
        this.setRotateAngle(upperBody, 0.05585053606381855F, -0.0F, 0.0F);
        this.dome2_r = new AdvancedModelBox(this, 0, 11);
        this.dome2_r.setRotationPoint(0.0F, 4.0F, -0.5F);
        this.dome2_r.addBox(-2.49F, -2.0F, -2.8F, 3, 4, 2, 0.0F);
        this.setRotateAngle(dome2_r, 0.5918411493512771F, -0.0F, 0.0F);
        this.upperBody.addChild(this.leftUpperArm);
        this.head.addChild(this.dome1);
        this.tail1.addChild(this.tail2);
        this.lowerBody.addChild(this.tail1);
        this.tail2.addChild(this.tail3);
        this.upperBody.addChild(this.neck);
        this.head.addChild(this.beaklower);
        this.head.addChild(this.hornBumps);
        this.rightLeg.addChild(this.rightFoot);
        this.rightUpperArm.addChild(this.rightLowerArm);
        this.leftUpperArm.addChild(this.leftLowerArm);
        this.neck.addChild(this.headPivot);
        this.headPivot.addChild(this.head);
        this.leftThigh.addChild(this.leftLeg);
        this.leftLeg.addChild(this.leftFoot);
        this.rightThigh.addChild(this.rightLeg);
        this.head.addChild(this.beak);
        this.upperBody.addChild(this.rightUpperArm);
        this.head.addChild(this.dome2_l);
        this.lowerBody.addChild(this.upperBody);
        this.head.addChild(this.dome2_r);
        this.updateDefaultPose();
        animator = ModelAnimator.create();
    }

    @Override
    public Iterable<BasicModelPart> parts() {
        return List.of(leftThigh, rightThigh, tail1, upperBody, tail2, tail3, leftUpperArm, rightUpperArm, neck, leftLowerArm, rightLowerArm, head, dome1, hornBumps, beaklower, beak, dome2_l, dome2_r, leftLeg, leftFoot, rightLeg, rightFoot, lowerBody, headPivot);
    }

    @Override
    public Iterable<AdvancedModelBox> getAllParts() {
        return List.of(leftThigh, rightThigh, tail1, upperBody, tail2, tail3, leftUpperArm, rightUpperArm, neck, leftLowerArm, rightLowerArm, head, dome1, hornBumps, beaklower, beak, dome2_l, dome2_r, leftLeg, leftFoot, rightLeg, rightFoot, lowerBody, headPivot);
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay, int color) {
        this.leftThigh.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.rightThigh.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.lowerBody.render(poseStack, buffer, packedLight, packedOverlay, color);
    }

    public void animate(IAnimatedEntity entity, float f, float f1, float f2, float f3, float f4, float f5) {
        EntityPachycephalosaurus pachycephalosaurus = (EntityPachycephalosaurus) entity;
        animator.update(entity);
        blockMovement(f, f1, f2, f3, f4, f5, (Entity) entity);

        animator.setAnimation(pachycephalosaurus.SPEAK_ANIMATION);
        animator.startKeyframe(10);
        ModelUtils.rotate(animator, beaklower, 30, 0, 0);
        animator.endKeyframe();
        animator.resetKeyframe(10);
        animator.setAnimation(pachycephalosaurus.ATTACK_ANIMATION);
        animator.startKeyframe(5);
        animator.move(lowerBody, 0, 5, -2);
        ModelUtils.rotate(animator, lowerBody, 20, 0, 0);
        ModelUtils.rotate(animator, head, 30, 0, 0);
        ModelUtils.rotate(animator, neck, -50, 0, 0);
        animator.endKeyframe();
        animator.setStaticKeyframe(5);
        animator.startKeyframe(10);
        animator.move(lowerBody, 0, -2, 2);
        ModelUtils.rotate(animator, lowerBody, -20, 0, 0);
        ModelUtils.rotate(animator, head, -10, 0, 0);
        animator.endKeyframe();
        animator.setStaticKeyframe(5);
        animator.resetKeyframe(5);
    }

    @Override
    public void setupAnim(Entity entity, float f, float f1, float f2, float f3, float f4) {
        AdvancedModelBox[] tailParts = {this.tail1, this.tail2, this.tail3};
        AdvancedModelBox[] neckParts = {this.neck, this.head};
        AdvancedModelBox[] leftArmParts = {this.leftUpperArm, this.leftLowerArm};
        AdvancedModelBox[] rightArmParts = {this.rightUpperArm, this.rightLowerArm};
        if (((EntityPrehistoric) entity).isSkeleton() || ((EntityPrehistoric) entity).isNoAi()) {
            return;
        }
        this.resetToDefaultPose();
        head.rotateAngleZ += (f3 / (180f / (float) Math.PI)) * 0.5F;
        head.rotateAngleX += (f4 / (180f / (float) Math.PI)) * 0.5F;
        ModelUtils.faceTargetMod(neck, f3, f4, 0.5F);
        float speed = 0.1F;
        float speed2 = 0.3F;
        float degree = 0.5F;
        this.walk(upperBody, speed, degree * 0.1F, false, 1F, 0F, f2, 1);
        this.bob(lowerBody, speed, degree * 0.7F, false, f2, 1);
        this.walk(leftThigh, speed2, 0.6F, false, 0F, 0.4F, f, f1);
        this.walk(leftLeg, speed2, 0.2F, false, 0F, -0.6F, f, f1);
        this.walk(leftFoot, speed2, -0.6F, true, 2.5F, -0.4F, f, f1);
        this.walk(rightThigh, speed2, 0.6F, true, 0F, -0.4F, f, f1);
        this.walk(rightLeg, speed2, 0.2F, true, 0F, 0.6F, f, f1);
        this.walk(rightFoot, speed2, -0.6F, false, 2.5F, 0.4F, f, f1);
        this.chainWave(tailParts, speed, degree * 0.05F, -3, f2, 1);
        this.chainWave(leftArmParts, speed, degree * 0.15F, -3, f2, 1);
        this.chainWave(rightArmParts, speed, degree * 0.15F, -3, f2, 1);
        this.chainSwing(tailParts, speed, degree * 0.15F, -3, f2, 1);
        this.chainSwing(tailParts, speed2, degree * 0.25F, -3, f, f1);
        this.chainWave(neckParts, speed, degree * 0.15F, 3, f2, 1);
        {
            float sitProgress = ((EntityPrehistoric) (entity)).sitProgress;
            sitAnimationRotation(lowerBody, sitProgress, -((float) Math.toRadians(18.26D)), 0, 0);
            sitAnimationRotation(leftFoot, sitProgress, (float) Math.toRadians(80.0D), 0, 0);
            sitAnimationRotation(tail3, sitProgress, (float) Math.toRadians(18.26D), 0, 0);
            sitAnimationRotation(upperBody, sitProgress, (float) Math.toRadians(10.43D), 0, 0);
            sitAnimationRotation(rightFoot, sitProgress, (float) Math.toRadians(80.0D), 0, 0);
            sitAnimationRotation(leftUpperArm, sitProgress, (float) Math.toRadians(9.0D), 0, 0);
            sitAnimationRotation(headPivot, sitProgress, ((float) Math.toRadians(33.91D)), 0, 0);
            sitAnimationRotation(rightThigh, sitProgress, -((float) Math.toRadians(65.0D)), 0, 0);
            sitAnimationRotation(leftThigh, sitProgress, -((float) Math.toRadians(65.0D)), 0, 0);
            sitAnimationRotation(rightUpperArm, sitProgress, (float) Math.toRadians(9.0D), 0, 0);
            sitAnimationRotation(rightLowerArm, sitProgress, -((float) Math.toRadians(41.78D)), 0, 0);
            sitAnimationRotation(tail2, sitProgress, (float) Math.toRadians(1.0D), 0, 0);
            sitAnimationRotation(tail1, sitProgress, -((float) Math.toRadians(2.61D)), 0, 0);
            sitAnimationRotation(rightLeg, sitProgress, -((float) Math.toRadians(15.0D)), 0, 0);
            sitAnimationRotation(neck, sitProgress, -((float) Math.toRadians(15.0D)), 0, 0);
            sitAnimationRotation(leftLowerArm, sitProgress, -((float) Math.toRadians(41.78D)), 0, 0);
            sitAnimationRotation(leftLeg, sitProgress, -((float) Math.toRadians(15.0D)), 0, 0);
            sitAnimationPos(lowerBody, sitProgress, 0, 4.1F, 0);
            sitAnimationPos(rightThigh, sitProgress, 0, 5F, 0);
            sitAnimationPos(leftThigh, sitProgress, 0, 5F, 0);
        }
        {
            float sitProgress = ((EntityPrehistoric) (entity)).sleepProgress;
            sitAnimationRotation(upperBody, sitProgress, (float) Math.toRadians(10.43D), 0, 0);
            sitAnimationRotation(rightLeg, sitProgress, -((float) Math.toRadians(15.0D)), 0, 0);
            sitAnimationRotation(leftFoot, sitProgress, (float) Math.toRadians(80.0D), 0, 0);
            sitAnimationRotation(tail3, sitProgress, (float) Math.toRadians(18.26D), (float) Math.toRadians(33.91D), (float) Math.toRadians(15.65D));
            sitAnimationRotation(head, sitProgress, -((float) Math.toRadians(20.3D)), -((float) Math.toRadians(62.61D)), -(float) Math.toRadians(28.7D));
            sitAnimationRotation(lowerBody, sitProgress, -((float) Math.toRadians(2.61D)), 0, 0);
            sitAnimationRotation(tail2, sitProgress, -((float) Math.toRadians(7.83D)), (float) Math.toRadians(15.65D), 0);
            sitAnimationRotation(leftLowerArm, sitProgress, -((float) Math.toRadians(114.78D)), (float) Math.toRadians(2.61D), -((float) Math.toRadians(5.22D)));
            sitAnimationRotation(rightUpperArm, sitProgress, (float) Math.toRadians(9.0D), 0, 0);
            sitAnimationRotation(tail1, sitProgress, -((float) Math.toRadians(10.43D)), 0, 0);
            sitAnimationRotation(neck, sitProgress, (float) Math.toRadians(19.83D), -((float) Math.toRadians(13.04D)), -((float) Math.toRadians(15.65D)));
            sitAnimationRotation(leftThigh, sitProgress, (float) Math.toRadians(85.0D), -((float) Math.toRadians(10.43D)), -((float) Math.toRadians(39.13D)));
            sitAnimationRotation(leftLeg, sitProgress, -((float) Math.toRadians(15.0D)), 0, 0);
            sitAnimationRotation(rightFoot, sitProgress, (float) Math.toRadians(80.0D), 0, 0);
            sitAnimationRotation(leftUpperArm, sitProgress, (float) Math.toRadians(9.0D), 0, 0);
            sitAnimationRotation(rightThigh, sitProgress, (float) Math.toRadians(85.0D), (float) Math.toRadians(2.61D), (float) Math.toRadians(41.74D));
            sitAnimationRotation(rightLowerArm, sitProgress, -((float) Math.toRadians(109.57D)), 0, 0);
            sitAnimationPos(lowerBody, sitProgress, 0, 8F, 0);
            sitAnimationPos(rightThigh, sitProgress, 0, 8F, 0);
            sitAnimationPos(leftThigh, sitProgress, 0, 8F, 0);
        }
        ((EntityPrehistoric) entity).chainBuffer.applyChainSwingBuffer(tailParts);
        animate((IAnimatedEntity) entity, f, f1, f2, f3, f4, 1f);
    }
}
