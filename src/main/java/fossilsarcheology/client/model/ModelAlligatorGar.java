package fossilsarcheology.client.model;

import com.github.alexthe666.citadel.client.model.AdvancedEntityModel;
import com.github.alexthe666.citadel.client.model.AdvancedModelBox;
import com.github.alexthe666.citadel.client.model.basic.BasicModelPart;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import fossilsarcheology.server.entity.prehistoric.EntityAlligatorGar;
import net.minecraft.world.entity.Mob;

import java.util.ArrayList;
import java.util.List;

public class ModelAlligatorGar extends AdvancedEntityModel<EntityAlligatorGar> {
    public final AdvancedModelBox Body;
    public final AdvancedModelBox Head;
    public final AdvancedModelBox Tail;
    public final AdvancedModelBox RightFrontFlipper;
    public final AdvancedModelBox LeftFrontFlipper;
    public final AdvancedModelBox UpperJaw;
    public final AdvancedModelBox LowerJaw;
    public final AdvancedModelBox Tail2;
    public final AdvancedModelBox DorsalFin;
    public final AdvancedModelBox RightBackFlipper;
    public final AdvancedModelBox LeftBackFlipper;
    public final AdvancedModelBox MiddleTailFin;
    public final AdvancedModelBox LowerTailFin;
    public final AdvancedModelBox UpperTailFin;

    public ModelAlligatorGar() {
        this.textureWidth = this.texWidth = 128;
        this.textureHeight = this.texHeight = 64;
        this.LeftFrontFlipper = new AdvancedModelBox(this, 20, 22);
        this.LeftFrontFlipper.setRotationPoint(3.0F, 2.1F, 3.0F);
        this.LeftFrontFlipper.addBox(-0.5F, 0.0F, -1.5F, 1, 5, 3, 0.0F);
        this.setRotateAngle(LeftFrontFlipper, 0.5235987755982988F, -0.0F, -0.5235987755982988F);
        this.DorsalFin = new AdvancedModelBox(this, 7, 11);
        this.DorsalFin.setRotationPoint(0.0F, -2.0999999999999996F, 8.0F);
        this.DorsalFin.addBox(-0.5F, -5.0F, -1.5F, 1, 5, 3, 0.0F);
        this.setRotateAngle(DorsalFin, -1.0780898789568973F, 0.0F, 0.0F);
        this.UpperTailFin = new AdvancedModelBox(this, 51, 11);
        this.UpperTailFin.setRotationPoint(0.0F, -0.40000000000000213F, 0.5F);
        this.UpperTailFin.addBox(-0.5F, 0.0F, -0.5F, 1, 5, 4, 0.0F);
        this.setRotateAngle(UpperTailFin, 0.7504915783575615F, 0.0F, 0.0F);
        this.Tail = new AdvancedModelBox(this, 62, 15);
        this.Tail.setRotationPoint(0.0F, 1.1F, 11.5F);
        this.Tail.addBox(-3.0F, -3.5F, 0.0F, 6, 6, 13, 0.0F);
        this.UpperJaw = new AdvancedModelBox(this, 20, 35);
        this.UpperJaw.setRotationPoint(0.0F, -1.3F, -6.0F);
        this.UpperJaw.addBox(-2.5F, -1.0F, -8.0F, 5, 2, 8, 0.0F);
        this.LeftBackFlipper = new AdvancedModelBox(this, 40, 4);
        this.LeftBackFlipper.setRotationPoint(2.3F, 1.4F, -5.5F);
        this.LeftBackFlipper.addBox(-0.5F, 0.0F, -1.0F, 1, 3, 2, 0.0F);
        this.setRotateAngle(LeftBackFlipper, 0.5235987755982988F, -0.0F, -0.5235987755982988F);
        this.Tail2 = new AdvancedModelBox(this, 39, 23);
        this.Tail2.setRotationPoint(0.0F, 0.0F, 12.3F);
        this.Tail2.addBox(-2.5F, -3.1F, 0.0F, 5, 5, 5, 0.0F);
        this.Body = new AdvancedModelBox(this, 66, 36);
        this.Body.setRotationPoint(0.0F, 19.0F, -6.0F);
        this.Body.addBox(-4.0F, -3.0F, 0.0F, 8, 7, 12, 0.0F);
        this.Head = new AdvancedModelBox(this, 40, 47);
        this.Head.setRotationPoint(0.0F, 0.4F, 0.0F);
        this.Head.addBox(-3.0F, -3.0F, -6.0F, 6, 6, 6, 0.0F);
        this.setRotateAngle(Head, -0.017453292519943295F, -0.0F, 0.0F);
        this.LowerJaw = new AdvancedModelBox(this, 48, 35);
        this.LowerJaw.setRotationPoint(0.0F, 0.6F, -6.0F);
        this.LowerJaw.addBox(-2.0F, -1.0F, -7.8F, 4, 2, 8, 0.0F);
        this.setRotateAngle(LowerJaw, -0.03490658503988659F, -0.0F, 0.0F);
        this.RightFrontFlipper = new AdvancedModelBox(this, 20, 22);
        this.RightFrontFlipper.mirror = true;
        this.RightFrontFlipper.setRotationPoint(-3.0F, 2.1F, 3.0F);
        this.RightFrontFlipper.addBox(-0.5F, 0.0F, -1.5F, 1, 5, 3, 0.0F);
        this.setRotateAngle(RightFrontFlipper, 0.5235987755982988F, -0.0F, 0.5235987755982988F);
        this.LowerTailFin = new AdvancedModelBox(this, 29, 21);
        this.LowerTailFin.setRotationPoint(-1.2918584287042085F, 3.4540707856478967F, 10.707497224277931F);
        this.LowerTailFin.addBox(-0.5F, 0.0F, -2.5F, 1, 4, 4, 0.0F);
        this.setRotateAngle(LowerTailFin, 0.12819354035047115F, 0.2526802551420786F, 0.46364760900080604F);
        this.RightBackFlipper = new AdvancedModelBox(this, 40, 4);
        this.RightBackFlipper.mirror = true;
        this.RightBackFlipper.setRotationPoint(-2.3F, 1.4F, -5.5F);
        this.RightBackFlipper.addBox(-0.5F, 0.0F, -1.0F, 1, 3, 2, 0.0F);
        this.setRotateAngle(RightBackFlipper, 0.5235987755982988F, -0.0F, 0.5235987755982988F);
        this.MiddleTailFin = new AdvancedModelBox(this, 36, 11);
        this.MiddleTailFin.setRotationPoint(0.0F, 0.0F, 5.4F);
        this.MiddleTailFin.addBox(-0.5F, -0.37F, -2.5F, 1, 4, 6, 0.0F);
        this.setRotateAngle(MiddleTailFin, 1.5707963267948966F, -0.0F, 0.0F);
        this.Body.addChild(this.LeftFrontFlipper);
        this.Tail.addChild(this.DorsalFin);
        this.MiddleTailFin.addChild(this.UpperTailFin);
        this.Body.addChild(this.Tail);
        this.Head.addChild(this.UpperJaw);
        this.Tail2.addChild(this.LeftBackFlipper);
        this.Tail.addChild(this.Tail2);
        this.Body.addChild(this.Head);
        this.Head.addChild(this.LowerJaw);
        this.Body.addChild(this.RightFrontFlipper);
        this.LeftBackFlipper.addChild(this.LowerTailFin);
        this.Tail2.addChild(this.RightBackFlipper);
        this.Tail2.addChild(this.MiddleTailFin);
        this.updateDefaultPose();
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay, int color) {
        this.Body.render(poseStack, buffer, packedLight, packedOverlay, color);
    }

    private List<AdvancedModelBox> cachedParts;

    @Override
    public Iterable<BasicModelPart> parts() {
        return (Iterable<BasicModelPart>) (Object) getAllParts();
    }

    @Override
    public Iterable<AdvancedModelBox> getAllParts() {
        if (cachedParts == null) {
            cachedParts = new ArrayList<>();
            cachedParts.addAll(ModelUtils.getAllAdvancedChildren(Body));
        }

        return cachedParts;
    }

    @Override
    public void setupAnim(EntityAlligatorGar entity, float f, float f1, float f2, float f3, float f4) {
        this.resetToDefaultPose();
        this.MiddleTailFin.setScale(1.1F, 1.1F, 1.1F);
        AdvancedModelBox[] tailParts = {this.Tail, this.Tail2, this.MiddleTailFin};
        float speed = 0.4F;
        if (entity instanceof Mob && !((Mob) entity).isNoAi()) {
            this.chainWave(tailParts, speed, 0.05F, -3, f2, 1);
            this.chainSwing(tailParts, speed, 0.5F, -3, f2, 1);
            this.swing(Body, speed, 0.3F, true, 0, 0, f2, 1);
            this.walk(LowerJaw, 0.1F, 0.2F, true, 0, -0.2F, f2, 1);
            if (!entity.isInWater()) {
                this.Body.rotateAngleZ = (float) Math.toRadians(90);
                this.bob(Body, -speed, 5F, false, f2, 1);
            }
        }
    }

    public void setRotateAngle(AdvancedModelBox modelRenderer, float x, float y, float z) {
        modelRenderer.rotateAngleX = x;
        modelRenderer.rotateAngleY = y;
        modelRenderer.rotateAngleZ = z;
    }

}
