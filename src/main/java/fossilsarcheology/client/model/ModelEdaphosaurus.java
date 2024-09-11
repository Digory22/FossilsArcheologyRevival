package fossilsarcheology.client.model;

import com.github.alexthe666.citadel.animation.IAnimatedEntity;
import com.github.alexthe666.citadel.client.model.AdvancedModelBox;
import com.github.alexthe666.citadel.client.model.ModelAnimator;
import com.github.alexthe666.citadel.client.model.basic.BasicModelPart;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import fossilsarcheology.server.entity.prehistoric.EntityEdaphosaurus;
import fossilsarcheology.server.entity.prehistoric.EntityPrehistoric;
import net.minecraft.world.entity.Entity;

import java.util.List;

public class ModelEdaphosaurus extends ModelPrehistoric {
    private final ModelAnimator animator;
    public AdvancedModelBox BodyFront;
    public AdvancedModelBox LeftUpperArm;
    public AdvancedModelBox RightUpperArm;
    public AdvancedModelBox LeftThigh;
    public AdvancedModelBox RightThigh;
    public AdvancedModelBox Neck;
    public AdvancedModelBox SailSpine1;
    public AdvancedModelBox SailSpine2;
    public AdvancedModelBox SailSpine3;
    public AdvancedModelBox SailSpine4;
    public AdvancedModelBox BodyBack;
    public AdvancedModelBox SailSkin1;
    public AdvancedModelBox SailSkin2;
    public AdvancedModelBox SailSkin3;
    public AdvancedModelBox SailSkin4;
    public AdvancedModelBox SailSpine45;
    public AdvancedModelBox SailSkin45;
    public AdvancedModelBox Head;
    public AdvancedModelBox UpperJaw;
    public AdvancedModelBox LowerJaw;
    public AdvancedModelBox TailStart;
    public AdvancedModelBox SailSpine6;
    public AdvancedModelBox SailSpine5;
    public AdvancedModelBox SailSpine7;
    public AdvancedModelBox SailSpine8;
    public AdvancedModelBox SailSpine9;
    public AdvancedModelBox SailSpine10;
    public AdvancedModelBox SailSkin5;
    public AdvancedModelBox SailSkin6;
    public AdvancedModelBox SailSkin7;
    public AdvancedModelBox SailSkin8;
    public AdvancedModelBox SailSkin9;
    public AdvancedModelBox TailMiddle;
    public AdvancedModelBox TailEnd;
    public AdvancedModelBox LeftLowerArm;
    public AdvancedModelBox LeftFrontFoot;
    public AdvancedModelBox LeftLowerArm_1;
    public AdvancedModelBox LeftFrontFoot_1;
    public AdvancedModelBox LeftShin;
    public AdvancedModelBox LeftHindFoot;
    public AdvancedModelBox RightShin;
    public AdvancedModelBox RightHindFoot;

    public ModelEdaphosaurus() {
        this.textureWidth = 64;
        this.textureHeight = 64;
        this.BodyFront = new AdvancedModelBox(this, 24, 43);
        this.BodyFront.setRotationPoint(0.0F, 15.5F, -5.0F);
        this.BodyFront.addBox(-4.0F, -3.0F, -10.5F, 8, 9, 12, 0.0F);
        this.LeftUpperArm = new AdvancedModelBox(this, 16, 49);
        this.LeftUpperArm.setRotationPoint(3.0F, 18.5F, -13.2F);
        this.LeftUpperArm.addBox(-0.5F, -1.5F, -1.5F, 6, 3, 3, 0.0F);
        this.setRotateAngle(LeftUpperArm, -0.091106186954104F, -0.5462880558742251F, 0.27314402793711257F);
        this.SailSkin8 = new AdvancedModelBox(this, 11, 23);
        this.SailSkin8.setRotationPoint(0.0F, -3.5F, 9.0F);
        this.SailSkin8.addBox(-0.5F, -12.5F, -2.3F, 1, 13, 4, 0.0F);
        this.setRotateAngle(SailSkin8, -0.9105382707654417F, 0.0F, 0.0F);
        this.BodyBack = new AdvancedModelBox(this, 0, 0);
        this.BodyBack.setRotationPoint(0.0F, 1.1F, 1.0F);
        this.BodyBack.addBox(-3.5F, -4.0F, 0.0F, 7, 8, 14, 0.0F);
        this.setRotateAngle(BodyBack, -0.04241150082346221F, 0.0F, 0.0F);
        this.SailSkin2 = new AdvancedModelBox(this, 12, 24);
        this.SailSkin2.setRotationPoint(0.0F, -4.0F, -9.0F);
        this.SailSkin2.addBox(-0.5F, -10.5F, 0.0F, 1, 12, 3, 0.0F);
        this.RightThigh = new AdvancedModelBox(this, 0, 57);
        this.RightThigh.mirror = true;
        this.RightThigh.setRotationPoint(-3.0F, 18.7F, 7.5F);
        this.RightThigh.addBox(-4.5F, -1.5F, -2.0F, 5, 3, 4, 0.0F);
        this.setRotateAngle(RightThigh, 0.0F, -0.27314402793711257F, -0.27314402793711257F);
        this.SailSpine2 = new AdvancedModelBox(this, 0, 22);
        this.SailSpine2.setRotationPoint(0.0F, -2.5F, -7.8F);
        this.SailSpine2.addBox(-1.0F, -10.6F, -1.0F, 2, 11, 2, 0.0F);
        this.setRotateAngle(SailSpine2, 0.16982053621904827F, 0.0F, 0.0F);
        this.SailSkin1 = new AdvancedModelBox(this, 12, 24);
        this.SailSkin1.setRotationPoint(0.0F, -3.5F, -10.5F);
        this.SailSkin1.addBox(-0.5F, -6.8F, -1.0F, 1, 8, 3, 0.0F);
        this.setRotateAngle(SailSkin1, 0.045553093477052F, 0.0F, 0.0F);
        this.LeftThigh = new AdvancedModelBox(this, 0, 57);
        this.LeftThigh.setRotationPoint(3.0F, 18.7F, 7.5F);
        this.LeftThigh.addBox(-0.5F, -1.5F, -2.0F, 5, 3, 4, 0.0F);
        this.setRotateAngle(LeftThigh, 0.0F, 0.27314402793711257F, 0.27314402793711257F);
        this.SailSpine4 = new AdvancedModelBox(this, 0, 22);
        this.SailSpine4.setRotationPoint(0.0F, -2.0F, -2.6F);
        this.SailSpine4.addBox(-1.0F, -16.3F, -1.0F, 2, 17, 2, 0.0F);
        this.LeftHindFoot = new AdvancedModelBox(this, 0, 51);
        this.LeftHindFoot.setRotationPoint(0.0F, 4.2F, 1.2F);
        this.LeftHindFoot.addBox(-2.7F, 0.0F, -4.0F, 4, 1, 5, 0.0F);
        this.setRotateAngle(LeftHindFoot, 0.0F, -0.31869712141416456F, 0.045553093477052F);
        this.LeftFrontFoot_1 = new AdvancedModelBox(this, 0, 0);
        this.LeftFrontFoot_1.setRotationPoint(0.0F, 4.3F, 0.5F);
        this.LeftFrontFoot_1.addBox(-0.9F, 0.0F, -3.4F, 3, 1, 4, 0.0F);
        this.setRotateAngle(LeftFrontFoot_1, 0.045553093477052F, -0.40980330836826856F, 0.0F);
        this.LeftLowerArm = new AdvancedModelBox(this, 55, 5);
        this.LeftLowerArm.setRotationPoint(4.5F, -1.0F, 0.0F);
        this.LeftLowerArm.addBox(-1.0F, 0.0F, -1.0F, 2, 5, 2, 0.0F);
        this.setRotateAngle(LeftLowerArm, -0.091106186954104F, 0.0F, -0.22759093446006054F);
        this.TailEnd = new AdvancedModelBox(this, 14, 37);
        this.TailEnd.setRotationPoint(0.0F, 0.0F, 8.5F);
        this.TailEnd.addBox(-1.0F, -1.5F, 0.0F, 2, 2, 9, 0.0F);
        this.setRotateAngle(TailEnd, 0.15027284859671178F, 0.0F, 0.0F);
        this.LowerJaw = new AdvancedModelBox(this, 46, 0);
        this.LowerJaw.setRotationPoint(0.0F, 2.5F, -3.5F);
        this.LowerJaw.addBox(-1.5F, 0.0F, -2.5F, 3, 1, 3, 0.0F);
        this.Neck = new AdvancedModelBox(this, 43, 14);
        this.Neck.setRotationPoint(0.0F, 1.5F, -8.5F);
        this.Neck.addBox(-2.0F, -2.5F, -6.0F, 4, 5, 6, 0.0F);
        this.setRotateAngle(Neck, -0.6373942428283291F, 0.017453292519943295F, 0.0F);
        this.LeftFrontFoot = new AdvancedModelBox(this, 0, 0);
        this.LeftFrontFoot.setRotationPoint(0.0F, 4.5F, 0.5F);
        this.LeftFrontFoot.addBox(-1.2F, 0.0F, -3.0F, 3, 1, 4, 0.0F);
        this.setRotateAngle(LeftFrontFoot, 0.045553093477052F, 0.40980330836826856F, 0.0F);
        this.SailSkin6 = new AdvancedModelBox(this, 11, 23);
        this.SailSkin6.setRotationPoint(0.0F, -3.8F, 5.2F);
        this.SailSkin6.addBox(-0.5F, -16.5F, -2.0F, 1, 17, 4, 0.0F);
        this.setRotateAngle(SailSkin6, -0.36425021489121656F, 0.0F, 0.0F);
        this.SailSpine9 = new AdvancedModelBox(this, 0, 22);
        this.SailSpine9.setRotationPoint(0.0F, -3.5F, 8.8F);
        this.SailSpine9.addBox(-1.0F, -12.2F, -1.0F, 2, 13, 2, 0.0F);
        this.setRotateAngle(SailSpine9, -1.0927506446736497F, 0.0F, 0.0F);
        this.LeftLowerArm_1 = new AdvancedModelBox(this, 55, 5);
        this.LeftLowerArm_1.mirror = true;
        this.LeftLowerArm_1.setRotationPoint(-5.5F, -1.0F, 0.0F);
        this.LeftLowerArm_1.addBox(0.0F, 0.0F, -1.0F, 2, 5, 2, 0.0F);
        this.setRotateAngle(LeftLowerArm_1, -0.091106186954104F, 0.0F, 0.22759093446006054F);
        this.SailSpine1 = new AdvancedModelBox(this, 0, 22);
        this.SailSpine1.setRotationPoint(0.0F, -2.5F, -10.5F);
        this.SailSpine1.addBox(-1.0F, -5.8F, -1.0F, 2, 6, 2, 0.0F);
        this.setRotateAngle(SailSpine1, 0.31869712141416456F, 0.0F, 0.0F);
        this.SailSpine8 = new AdvancedModelBox(this, 0, 22);
        this.SailSpine8.setRotationPoint(0.0F, -3.2F, 6.7F);
        this.SailSpine8.addBox(-1.0F, -14.9F, -1.0F, 2, 16, 2, 0.0F);
        this.setRotateAngle(SailSpine8, -0.7740535232594852F, 0.0F, 0.0F);
        this.SailSpine45 = new AdvancedModelBox(this, 0, 22);
        this.SailSpine45.setRotationPoint(0.0F, -2.0F, 0.0F);
        this.SailSpine45.addBox(-1.0F, -17.3F, -1.0F, 2, 18, 2, 0.0F);
        this.setRotateAngle(SailSpine45, -0.091106186954104F, 0.0F, 0.0F);
        this.RightHindFoot = new AdvancedModelBox(this, 0, 51);
        this.RightHindFoot.setRotationPoint(0.0F, 4.2F, 1.2F);
        this.RightHindFoot.addBox(-1.3F, 0.0F, -4.0F, 4, 1, 5, 0.0F);
        this.setRotateAngle(RightHindFoot, 0.0F, 0.31869712141416456F, -0.045553093477052F);
        this.TailMiddle = new AdvancedModelBox(this, 29, 0);
        this.TailMiddle.setRotationPoint(0.0F, 0.5F, 9.5F);
        this.TailMiddle.addBox(-2.0F, -2.5F, 0.0F, 4, 4, 9, 0.0F);
        this.SailSkin9 = new AdvancedModelBox(this, 12, 24);
        this.SailSkin9.setRotationPoint(0.0F, -4.5F, 11.2F);
        this.SailSkin9.addBox(-0.5F, -9.0F, -1.5F, 1, 9, 3, 0.0F);
        this.setRotateAngle(SailSkin9, -1.3203415791337103F, 0.0F, 0.0F);
        this.SailSpine7 = new AdvancedModelBox(this, 0, 22);
        this.SailSpine7.setRotationPoint(0.0F, -2.5F, 4.8F);
        this.SailSpine7.addBox(-1.0F, -17.5F, -1.0F, 2, 18, 2, 0.0F);
        this.setRotateAngle(SailSpine7, -0.5009094953223726F, 0.0F, 0.0F);
        this.SailSkin4 = new AdvancedModelBox(this, 12, 24);
        this.SailSkin4.setRotationPoint(0.0F, -3.0F, -1.0F);
        this.SailSkin4.addBox(-0.5F, -15.8F, -1.5F, 1, 17, 3, 0.0F);
        this.setRotateAngle(SailSkin4, -0.045553093477052F, 0.0F, 0.0F);
        this.UpperJaw = new AdvancedModelBox(this, 0, 7);
        this.UpperJaw.setRotationPoint(0.0F, 1.5F, -4.0F);
        this.UpperJaw.addBox(-1.5F, -1.0F, -2.5F, 3, 2, 3, 0.0F);
        this.setRotateAngle(UpperJaw, 0.136659280431156F, 0.0F, 0.0F);
        this.RightUpperArm = new AdvancedModelBox(this, 16, 49);
        this.RightUpperArm.mirror = true;
        this.RightUpperArm.setRotationPoint(-3.0F, 18.5F, -13.2F);
        this.RightUpperArm.addBox(-5.5F, -1.5F, -1.5F, 6, 3, 3, 0.0F);
        this.setRotateAngle(RightUpperArm, -0.091106186954104F, 0.5462880558742251F, -0.27314402793711257F);
        this.SailSpine5 = new AdvancedModelBox(this, 0, 22);
        this.SailSpine5.setRotationPoint(0.0F, -3.5F, 1.6F);
        this.SailSpine5.addBox(-1.0F, -17.7F, -1.0F, 2, 18, 2, 0.0F);
        this.setRotateAngle(SailSpine5, -0.136659280431156F, 0.0F, 0.0F);
        this.SailSpine10 = new AdvancedModelBox(this, 0, 22);
        this.SailSpine10.setRotationPoint(0.0F, -3.7F, 11.7F);
        this.SailSpine10.addBox(-1.0F, -8.0F, -1.0F, 2, 9, 2, 0.0F);
        this.setRotateAngle(SailSpine10, -1.5025539530419183F, 0.0F, 0.0F);
        this.RightShin = new AdvancedModelBox(this, 53, 45);
        this.RightShin.mirror = true;
        this.RightShin.setRotationPoint(-4.0F, -1.0F, 0.0F);
        this.RightShin.addBox(-0.5F, 0.0F, -1.5F, 2, 5, 3, 0.0F);
        this.setRotateAngle(RightShin, 0.091106186954104F, 0.0F, 0.31869712141416456F);
        this.SailSkin3 = new AdvancedModelBox(this, 12, 24);
        this.SailSkin3.setRotationPoint(0.0F, -3.0F, -4.3F);
        this.SailSkin3.addBox(-0.5F, -14.3F, -1.5F, 1, 15, 3, 0.0F);
        this.setRotateAngle(SailSkin3, -0.045553093477052F, 0.0F, 0.0F);
        this.SailSkin7 = new AdvancedModelBox(this, 11, 23);
        this.SailSkin7.setRotationPoint(0.0F, -2.5F, 5.5F);
        this.SailSkin7.addBox(-0.5F, -16.6F, -2.2F, 1, 17, 4, 0.0F);
        this.setRotateAngle(SailSkin7, -0.6373942428283291F, 0.0F, 0.0F);
        this.SailSkin45 = new AdvancedModelBox(this, 12, 24);
        this.SailSkin45.setRotationPoint(0.0F, -3.0F, 2.3F);
        this.SailSkin45.addBox(-0.5F, -16.5F, -1.5F, 1, 17, 3, 0.0F);
        this.setRotateAngle(SailSkin45, -0.091106186954104F, 0.0F, 0.0F);
        this.LeftShin = new AdvancedModelBox(this, 53, 45);
        this.LeftShin.setRotationPoint(4.0F, -1.0F, 0.0F);
        this.LeftShin.addBox(-1.5F, 0.0F, -1.5F, 2, 5, 3, 0.0F);
        this.setRotateAngle(LeftShin, 0.091106186954104F, 0.0F, -0.31869712141416456F);
        this.SailSpine3 = new AdvancedModelBox(this, 0, 22);
        this.SailSpine3.setRotationPoint(0.0F, -2.0F, -5.3F);
        this.SailSpine3.addBox(-1.0F, -14.0F, -1.0F, 2, 15, 2, 0.0F);
        this.setRotateAngle(SailSpine3, 0.045553093477052F, 0.0F, 0.0F);
        this.Head = new AdvancedModelBox(this, 28, 23);
        this.Head.setRotationPoint(0.0F, -2.5F, -6.0F);
        this.Head.addBox(-2.0F, 0.0F, -4.0F, 4, 4, 4, 0.0F);
        this.setRotateAngle(Head, 0.6829473363053812F, 0.0F, 0.0F);
        this.TailStart = new AdvancedModelBox(this, 34, 26);
        this.TailStart.setRotationPoint(0.0F, -0.5F, 12.7F);
        this.TailStart.addBox(-2.5F, -3.0F, 0.0F, 5, 6, 10, 0.0F);
        this.setRotateAngle(TailStart, -0.27314402793711257F, 0.0F, 0.0F);
        this.SailSpine6 = new AdvancedModelBox(this, 0, 22);
        this.SailSpine6.setRotationPoint(0.0F, -2.9F, 4.2F);
        this.SailSpine6.addBox(-1.0F, -18.0F, -1.0F, 2, 18, 2, 0.0F);
        this.setRotateAngle(SailSpine6, -0.22759093446006054F, 0.0F, 0.0F);
        this.SailSkin5 = new AdvancedModelBox(this, 12, 24);
        this.SailSkin5.setRotationPoint(0.0F, -4.0F, 3.3F);
        this.SailSkin5.addBox(-0.5F, -16.7F, -1.5F, 1, 17, 3, 0.0F);
        this.setRotateAngle(SailSkin5, -0.18203784098300857F, 0.0F, 0.0F);
        this.BodyBack.addChild(this.SailSkin8);
        this.BodyFront.addChild(this.BodyBack);
        this.BodyFront.addChild(this.SailSkin2);
        this.BodyFront.addChild(this.SailSpine2);
        this.BodyFront.addChild(this.SailSkin1);
        this.BodyFront.addChild(this.SailSpine4);
        this.LeftShin.addChild(this.LeftHindFoot);
        this.LeftLowerArm_1.addChild(this.LeftFrontFoot_1);
        this.LeftUpperArm.addChild(this.LeftLowerArm);
        this.TailMiddle.addChild(this.TailEnd);
        this.Head.addChild(this.LowerJaw);
        this.BodyFront.addChild(this.Neck);
        this.LeftLowerArm.addChild(this.LeftFrontFoot);
        this.BodyBack.addChild(this.SailSkin6);
        this.BodyBack.addChild(this.SailSpine9);
        this.RightUpperArm.addChild(this.LeftLowerArm_1);
        this.BodyFront.addChild(this.SailSpine1);
        this.BodyBack.addChild(this.SailSpine8);
        this.BodyFront.addChild(this.SailSpine45);
        this.RightShin.addChild(this.RightHindFoot);
        this.TailStart.addChild(this.TailMiddle);
        this.BodyBack.addChild(this.SailSkin9);
        this.BodyBack.addChild(this.SailSpine7);
        this.BodyFront.addChild(this.SailSkin4);
        this.Head.addChild(this.UpperJaw);
        this.BodyBack.addChild(this.SailSpine5);
        this.BodyBack.addChild(this.SailSpine10);
        this.RightThigh.addChild(this.RightShin);
        this.BodyFront.addChild(this.SailSkin3);
        this.BodyBack.addChild(this.SailSkin7);
        this.BodyFront.addChild(this.SailSkin45);
        this.LeftThigh.addChild(this.LeftShin);
        this.BodyFront.addChild(this.SailSpine3);
        this.Neck.addChild(this.Head);
        this.BodyBack.addChild(this.TailStart);
        this.BodyBack.addChild(this.SailSpine6);
        this.BodyBack.addChild(this.SailSkin5);
        this.updateDefaultPose();
        this.Head.setScale(1.01F, 1.01F, 1.01F);
        this.UpperJaw.setScale(1.01F, 1.01F, 1.01F);
        animator = ModelAnimator.create();
    }

    @Override
    public Iterable<BasicModelPart> parts() {
        return List.of(BodyBack);
    }

    @Override
    public Iterable<AdvancedModelBox> getAllParts() {
        return List.of(BodyBack);
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay, int color) {
        this.BodyFront.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.LeftUpperArm.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.RightThigh.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.LeftThigh.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.RightUpperArm.render(poseStack, buffer, packedLight, packedOverlay, color);
    }

    public void animate(IAnimatedEntity entity, float f, float f1, float f2, float f3, float f4, float f5) {
        EntityPrehistoric prehistoric = (EntityPrehistoric) entity;
        animator.update(entity);
        blockMovement(f, f1, f2, f3, f4, f5, (Entity) entity);

        animator.setAnimation(prehistoric.SPEAK_ANIMATION);
        animator.startKeyframe(10);
        ModelUtils.rotate(animator, LowerJaw, 20, 0, 0);
        animator.endKeyframe();
        animator.resetKeyframe(10);
        animator.setAnimation(prehistoric.ATTACK_ANIMATION);
        animator.startKeyframe(10);
        ModelUtils.rotate(animator, Neck, -11, 0, 0);
        ModelUtils.rotate(animator, Head, 10, 0, 0);
        ModelUtils.rotate(animator, LowerJaw, 25, 0, 0);
        animator.endKeyframe();
        animator.startKeyframe(5);
        ModelUtils.rotate(animator, Neck, 6, 0, 0);
        ModelUtils.rotate(animator, Head, -20, 0, 0);
        ModelUtils.rotate(animator, LowerJaw, 25, 0, 0);
        animator.endKeyframe();
        animator.resetKeyframe(10);
    }

    @Override
    public void setupAnim(Entity entity, float f, float f1, float f2, float f3, float f4) {
        AdvancedModelBox[] tailParts = {this.TailStart, this.TailMiddle, this.TailEnd};
        AdvancedModelBox[] neckParts = {this.Neck, this.Head};

        if (((EntityPrehistoric) entity).isSkeleton() || ((EntityPrehistoric) entity).isNoAi()) {
            return;
        }
        this.resetToDefaultPose();
        EntityEdaphosaurus dino = (EntityEdaphosaurus) entity;
        ModelUtils.faceTargetMod(Head, f3, f4, 0.5F);
        ModelUtils.faceTargetMod(Neck, f3, f4, 0.5F);
        float speed1 = 0.5F;
        float speed2 = 0.1F;
        float degree1 = 0.85F;
        float degree2 = 0.4F;
        {
            float sitProgress = dino.sitProgress;
            sitAnimationRotation(UpperJaw, sitProgress, 0.136659280431156F, 0.0F, 0.0F);
            sitAnimationRotation(TailMiddle, sitProgress, 0.136659280431156F, 0.22759093446006054F, 0.0F);
            sitAnimationRotation(BodyFront, sitProgress, -0.136659280431156F, 0.0F, 0.0F);
            sitAnimationRotation(RightShin, sitProgress, -0.045553093477052F, 0.0F, -0.18203784098300857F);
            sitAnimationRotation(LeftUpperArm, sitProgress, -0.091106186954104F, -0.5462880558742251F, 0.27314402793711257F);
            sitAnimationRotation(LeftFrontFoot, sitProgress, 0.045553093477052F, 0.40980330836826856F, 0.0F);
            sitAnimationRotation(LeftHindFoot, sitProgress, 0.0F, -0.31869712141416456F, 0.045553093477052F);
            sitAnimationRotation(LowerJaw, sitProgress, 0.0F, 0.0F, 0.0F);
            sitAnimationRotation(TailEnd, sitProgress, -0.045553093477052F, 0.40980330836826856F, 0.0F);
            sitAnimationRotation(RightThigh, sitProgress, 0.0F, -0.27314402793711257F, 0.22759093446006054F);
            sitAnimationRotation(RightUpperArm, sitProgress, -0.091106186954104F, 0.5462880558742251F, -0.27314402793711257F);
            sitAnimationRotation(LeftLowerArm_1, sitProgress, -0.091106186954104F, 0.0F, 0.22759093446006054F);
            sitAnimationRotation(BodyBack, sitProgress, -0.045553093477052F, 0.0F, 0.0F);
            sitAnimationRotation(LeftShin, sitProgress, -0.045553093477052F, 0.0F, 0.18203784098300857F);
            sitAnimationRotation(Neck, sitProgress, -0.1009094953223726F, 0.017453292519943295F, 0.0F);
            sitAnimationRotation(LeftFrontFoot_1, sitProgress, 0.045553093477052F, -0.40980330836826856F, 0.0F);
            sitAnimationRotation(TailStart, sitProgress, 0.181106186954104F, 0.136659280431156F, 0.0F);
            sitAnimationRotation(LeftLowerArm, sitProgress, -0.091106186954104F, 0.0F, -0.22759093446006054F);
            sitAnimationRotation(RightHindFoot, sitProgress, 0.0F, 0.31869712141416456F, -0.045553093477052F);
            sitAnimationRotation(LeftThigh, sitProgress, 0.0F, 0.27314402793711257F, -0.22759093446006054F);
            sitAnimationRotation(Head, sitProgress, 0.4829473363053812F, 0.0F, 0.0F);
        }
        {
            float sitProgress = dino.sleepProgress;
            sitAnimationRotation(RightHindFoot, sitProgress, 0.0F, 0.31869712141416456F, -0.045553093477052F);
            sitAnimationRotation(LeftUpperArm, sitProgress, -1.2747884856566583F, -0.5462880558742251F, 0.31869712141416456F);
            sitAnimationRotation(LeftFrontFoot_1, sitProgress, 1.0016444577195458F, -0.31869712141416456F, 0.0F);
            sitAnimationRotation(LeftLowerArm, sitProgress, 0.136659280431156F, 0.0F, 0.0F);
            sitAnimationRotation(TailMiddle, sitProgress, 0.291106186954104F, 0.22759093446006054F, 0.0F);
            sitAnimationRotation(RightShin, sitProgress, -0.045553093477052F, 0.0F, -0.18203784098300857F);
            sitAnimationRotation(Neck, sitProgress, -0.22759093446006054F, -0.22759093446006054F, 0.0F);
            sitAnimationRotation(BodyFront, sitProgress, 0.0F, 0.0F, 0.0F);
            sitAnimationRotation(UpperJaw, sitProgress, 0.136659280431156F, 0.0F, 0.0F);
            sitAnimationRotation(RightThigh, sitProgress, 0.0F, -0.27314402793711257F, 0.22759093446006054F);
            sitAnimationRotation(LeftFrontFoot, sitProgress, 1.0016444577195458F, 0.31869712141416456F, 0.0F);
            sitAnimationRotation(LeftLowerArm_1, sitProgress, 0.136659280431156F, 0.0F, 0.0F);
            sitAnimationRotation(LeftShin, sitProgress, -0.045553093477052F, 0.0F, 0.18203784098300857F);
            sitAnimationRotation(LeftHindFoot, sitProgress, 0.0F, -0.31869712141416456F, 0.045553093477052F);
            sitAnimationRotation(Head, sitProgress, 0.6829473363053812F, 0.0F, 0.0F);
            sitAnimationRotation(BodyBack, sitProgress, -0.045553093477052F, 0.0F, 0.0F);
            sitAnimationRotation(LowerJaw, sitProgress, 0.0F, 0.0F, 0.0F);
            sitAnimationRotation(TailStart, sitProgress, -0.11203784098300857F, 0.36425021489121656F, 0.0F);
            sitAnimationRotation(TailEnd, sitProgress, -0.045553093477052F, 0.40980330836826856F, 0.0F);
            sitAnimationRotation(RightUpperArm, sitProgress, -1.2747884856566583F, 0.5462880558742251F, -0.31869712141416456F);
            sitAnimationRotation(LeftThigh, sitProgress, 0.0F, 0.27314402793711257F, -0.22759093446006054F);
        }
        this.walk(LeftUpperArm, speed1, degree1 * 0.6F, true, 0F, 0F, f, f1);
        this.walk(LeftLowerArm, speed1, degree1 * 0.2F, true, 0F, -0.6F, f, f1);
        this.walk(LeftFrontFoot, speed1, degree1 * -0.4F, false, -0.1F, -0.25F, f, f1);
        this.walk(RightUpperArm, speed1, degree1 * 0.6F, false, 0F, 0F, f, f1);
        this.walk(LeftLowerArm_1, speed1, degree1 * 0.2F, false, 0F, 0.6F, f, f1);
        this.walk(LeftFrontFoot_1, speed1, degree1 * -0.4F, true, -0.1F, 0.25F, f, f1);

        this.walk(LeftThigh, speed1, degree1 * 0.6F, false, 0F, 0.4F, f, f1);
        this.walk(LeftShin, speed1, degree1 * 0.2F, false, 0F, -0.6F, f, f1);
        this.walk(LeftHindFoot, speed1, degree1 * -0.3F, true, 0.9F, 0.25F, f, f1);

        this.walk(RightThigh, speed1, degree1 * 0.6F, true, 0F, -0.4F, f, f1);
        this.walk(RightShin, speed1, degree1 * 0.2F, true, 0F, 0.6F, f, f1);
        this.walk(RightHindFoot, speed1, degree1 * -0.3F, false, -0.9F, -0.25F, f, f1);

        this.flap(RightThigh, speed1, degree1 * 0.6F, true, -0.3F, 0.1F, f, f1);
        this.flap(LeftThigh, speed1, degree1 * 0.6F, true, -0.3F, -0.1F, f, f1);

        this.flap(LeftUpperArm, speed1, degree1 * 0.6F, false, -0.3F, 0.1F, f, f1);
        this.flap(RightUpperArm, speed1, degree1 * 0.6F, false, -0.3F, -0.1F, f, f1);

        this.chainSwing(tailParts, speed1, degree1 * 0.5F, -3, f, f1);
        this.chainSwing(tailParts, speed2, degree2 * 0.5F, -3, f2, 1);
        this.chainWave(neckParts, speed2, degree2 * 0.15F, 1, f2, 1);
        this.bob(BodyFront, speed2, degree2 * 0.5F, false, f2, 1);

        animate((IAnimatedEntity) entity, f, f1, f2, f3, f4, 1f);
    }
}
