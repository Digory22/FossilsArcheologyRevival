package fossilsarcheology.client.model;

import com.github.alexthe666.citadel.client.model.basic.BasicEntityModel;
import com.github.alexthe666.citadel.client.model.basic.BasicModelPart;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.world.entity.Entity;

import java.util.ArrayList;
import java.util.List;

public class ModelSarcophagus extends BasicEntityModel<Entity> {
    public final BasicModelPart BottomBack;
    public final BasicModelPart Shape10;
    public final BasicModelPart Shape9;
    public final BasicModelPart Shape11;
    public final BasicModelPart Shape13;
    public final BasicModelPart Shape14;
    public final BasicModelPart Shape3;
    public final BasicModelPart Shape2;
    public final BasicModelPart Shape6;
    public final BasicModelPart Shape8;
    public final BasicModelPart Shape8_1;
    public final BasicModelPart Shape7;
    public final BasicModelPart Shape6_1;
    public final BasicModelPart Shape2_1;
    public final BasicModelPart Shape3_1;
    public final BasicModelPart Shape12;
    public final BasicModelPart Shape7_1;
    public final BasicModelPart hinge;
    public final BasicModelPart doorMain;
    public final BasicModelPart Shape4;
    public final BasicModelPart Shape3_2;
    public final BasicModelPart Shape2_2;
    public final BasicModelPart Shape6_2;
    public final BasicModelPart Shape7_2;
    public final BasicModelPart Shape8_2;
    public final BasicModelPart Shape8_3;
    public final BasicModelPart Shape7_3;
    public final BasicModelPart Shape6_3;
    public final BasicModelPart Shape2_3;
    public final BasicModelPart Shape3_3;
    public final BasicModelPart BottomFront;
    public final BasicModelPart Shape9_1;
    public final BasicModelPart Shape11_1;
    public final BasicModelPart Shape12_1;
    public final BasicModelPart Shape13_1;
    public final BasicModelPart Shape14_1;
    public final BasicModelPart Shape5;
    public final BasicModelPart Ear1;
    public final BasicModelPart Ear1_1;
    public final BasicModelPart Snout;
    public final BasicModelPart Tooth2;
    public final BasicModelPart Tooth2_1;
    public final BasicModelPart scarab;
    public final BasicModelPart Nose;
    public final BasicModelPart leftTusk;
    public final BasicModelPart RightTusk;

    public ModelSarcophagus() {
        this.textureWidth = 128;
        this.textureHeight = 128;
        this.Shape3 = new BasicModelPart(this, 57, 55);
        this.Shape3.setRotationPoint(7.0F, 13.0F, 0.0F);
        this.Shape3.addBox(0.24F, -12.0F, 0.0F, 1, 23, 8, 0.0F);
        this.setRotateAngle(Shape3, 0.0F, -0.0F, 0.017453292519943295F);
        this.Shape8 = new BasicModelPart(this, 40, 0);
        this.Shape8.setRotationPoint(4.4F, -16.3F, 0.0F);
        this.Shape8.addBox(0.0F, -5.0F, 0.0F, 1, 5, 8, 0.0F);
        this.setRotateAngle(Shape8, 0.0F, -0.0F, -1.2224286080968285F);
        this.hinge = new BasicModelPart(this, 0, 0);
        this.hinge.setRotationPoint(8.0F, 0.0F, 0.0F);
        this.hinge.addBox(0.0F, 0.0F, 0.0F, 0, 0, 0, 0.0F);
        this.Shape5 = new BasicModelPart(this, 24, 38);
        this.Shape5.setRotationPoint(0.0F, -5.0F, -3.0F);
        this.Shape5.addBox(-4.0F, -8.0F, -7.6F, 8, 8, 3, 0.0F);
        this.Shape3_1 = new BasicModelPart(this, 57, 55);
        this.Shape3_1.mirror = true;
        this.Shape3_1.setRotationPoint(-7.0F, 24.0F, 0.0F);
        this.Shape3_1.addBox(-1.0F, -23.0F, 0.0F, 1, 23, 8, 0.0F);
        this.setRotateAngle(Shape3_1, 0.0F, -0.0F, -0.017453292519943295F);
        this.Shape9 = new BasicModelPart(this, 81, 44);
        this.Shape9.mirror = true;
        this.Shape9.setRotationPoint(0.0F, -8.0F, 6.9F);
        this.Shape9.addBox(-7.5F, -4.0F, 0.0F, 15, 4, 1, 0.0F);
        this.Tooth2 = new BasicModelPart(this, 24, 32);
        this.Tooth2.mirror = true;
        this.Tooth2.setRotationPoint(1.5F, -13.0F, -12.5F);
        this.Tooth2.addBox(-0.5F, 0.0F, -0.5F, 1, 2, 1, 0.0F);
        this.BottomFront = new BasicModelPart(this, 0, 94);
        this.BottomFront.setRotationPoint(0.0F, 23.0F, 0.0F);
        this.BottomFront.addBox(-7.0F, 0.0F, -7.0F, 14, 1, 7, 0.0F);
        this.Nose = new BasicModelPart(this, 65, 0);
        this.Nose.setRotationPoint(0.0F, -1.0F, -7.5F);
        this.Nose.addBox(-3.0F, -2.0F, -2.0F, 6, 3, 2, 0.0F);
        this.Shape2_2 = new BasicModelPart(this, 0, 37);
        this.Shape2_2.mirror = true;
        this.Shape2_2.setRotationPoint(7.4F, 1.0F, 0.0F);
        this.Shape2_2.addBox(0.0F, -9.0F, -8.0F, 1, 9, 8, 0.0F);
        this.setRotateAngle(Shape2_2, 0.0F, -0.0F, -0.017453292519943295F);
        this.Shape8_2 = new BasicModelPart(this, 20, 0);
        this.Shape8_2.setRotationPoint(4.4F, -16.3F, 0.0F);
        this.Shape8_2.addBox(0.0F, -5.0F, -8.0F, 1, 5, 8, 0.0F);
        this.setRotateAngle(Shape8_2, 0.0F, 0.0F, -1.2224286080968285F);
        this.Shape9_1 = new BasicModelPart(this, 81, 44);
        this.Shape9_1.setRotationPoint(0.0F, -8.0F, -6.9F);
        this.Shape9_1.addBox(-7.5F, -4.0F, -1.0F, 15, 4, 1, 0.0F);
        this.Ear1_1 = new BasicModelPart(this, 24, 17);
        this.Ear1_1.setRotationPoint(3.0F, -13.0F, -8.6F);
        this.Ear1_1.addBox(-1.0F, -6.0F, -0.5F, 2, 6, 1, 0.0F);
        this.Shape10 = new BasicModelPart(this, 80, 53);
        this.Shape10.setRotationPoint(0.0F, 24.0F, 5.9F);
        this.Shape10.addBox(-8.0F, -32.0F, 1.0F, 16, 32, 1, 0.0F);
        this.Shape11 = new BasicModelPart(this, 83, 40);
        this.Shape11.mirror = true;
        this.Shape11.setRotationPoint(0.0F, -12.0F, 6.9F);
        this.Shape11.addBox(-6.5F, -2.0F, 0.0F, 13, 2, 1, 0.0F);
        this.Shape6_3 = new BasicModelPart(this, 0, 23);
        this.Shape6_3.mirror = true;
        this.Shape6_3.setRotationPoint(-7.2F, -7.9F, 0.0F);
        this.Shape6_3.addBox(-1.0F, -5.0F, -8.0F, 1, 5, 8, 0.0F);
        this.setRotateAngle(Shape6_3, 0.0F, 0.0F, 0.15707963267948966F);
        this.Shape7_1 = new BasicModelPart(this, 57, 10);
        this.Shape7_1.setRotationPoint(6.6F, -12.5F, 0.0F);
        this.Shape7_1.addBox(0.0F, -5.0F, 0.0F, 1, 5, 8, 0.0F);
        this.setRotateAngle(Shape7_1, 0.0F, -0.0F, -0.5759586531581287F);
        this.BottomBack = new BasicModelPart(this, 0, 105);
        this.BottomBack.setRotationPoint(0.0F, 23.0F, 0.0F);
        this.BottomBack.addBox(-7.0F, 0.0F, 0.0F, 14, 1, 7, 0.0F);
        this.Shape3_3 = new BasicModelPart(this, 0, 55);
        this.Shape3_3.setRotationPoint(-7.0F, 24.0F, 0.0F);
        this.Shape3_3.addBox(-1.0F, -23.0F, -8.0F, 1, 23, 8, 0.0F);
        this.setRotateAngle(Shape3_3, 0.0F, -0.0F, -0.017453292519943295F);
        this.Shape2_3 = new BasicModelPart(this, 0, 37);
        this.Shape2_3.setRotationPoint(-7.4F, 3.0F, 0.0F);
        this.Shape2_3.addBox(-1.0F, -11.0F, -8.0F, 1, 9, 8, 0.0F);
        this.setRotateAngle(Shape2_3, 0.0F, -0.0F, 0.017453292519943295F);
        this.Shape13_1 = new BasicModelPart(this, 87, 33);
        this.Shape13_1.setRotationPoint(0.0F, -15.0F, -6.9F);
        this.Shape13_1.addBox(-4.5F, -2.0F, -1.0F, 9, 1, 1, 0.0F);
        this.Shape14_1 = new BasicModelPart(this, 91, 30);
        this.Shape14_1.setRotationPoint(0.0F, -17.0F, -6.9F);
        this.Shape14_1.addBox(-2.5F, -1.0F, -1.0F, 5, 1, 1, 0.0F);
        this.Tooth2_1 = new BasicModelPart(this, 24, 32);
        this.Tooth2_1.setRotationPoint(-1.5F, -13.0F, -12.5F);
        this.Tooth2_1.addBox(-0.5F, 0.0F, -0.5F, 1, 2, 1, 0.0F);
        this.Shape2 = new BasicModelPart(this, 57, 37);
        this.Shape2.setRotationPoint(7.4F, 1.0F, 0.0F);
        this.Shape2.addBox(0.0F, -9.0F, 0.0F, 1, 9, 8, 0.0F);
        this.setRotateAngle(Shape2, 0.0F, -0.0F, -0.017453292519943295F);
        this.RightTusk = new BasicModelPart(this, 0, 0);
        this.RightTusk.setRotationPoint(-2.5F, -2.0F, -1.5F);
        this.RightTusk.addBox(-0.5F, -1.0F, -0.5F, 1, 1, 1, 0.0F);
        this.scarab = new BasicModelPart(this, 116, 0);
        this.scarab.setRotationPoint(0.0F, 0.0F, -8.0F);
        this.scarab.addBox(-2.0F, -2.8F, -2.0F, 4, 6, 2, 0.0F);
        this.Snout = new BasicModelPart(this, 24, 24);
        this.Snout.setRotationPoint(0.0F, -13.0F, -4.0F);
        this.Snout.addBox(-2.0F, -3.0F, -9.0F, 4, 3, 5, 0.0F);
        this.Shape2_1 = new BasicModelPart(this, 57, 37);
        this.Shape2_1.mirror = true;
        this.Shape2_1.setRotationPoint(-7.4F, 3.0F, 0.0F);
        this.Shape2_1.addBox(-1.0F, -11.0F, 0.0F, 1, 9, 8, 0.0F);
        this.setRotateAngle(Shape2_1, 0.0F, -0.0F, 0.017453292519943295F);
        this.Shape7_3 = new BasicModelPart(this, 0, 10);
        this.Shape7_3.mirror = true;
        this.Shape7_3.setRotationPoint(-6.6F, -12.5F, 0.0F);
        this.Shape7_3.addBox(-1.0F, -5.0F, -8.0F, 1, 5, 8, 0.0F);
        this.setRotateAngle(Shape7_3, 0.0F, -0.0F, 0.5759586531581287F);
        this.Shape11_1 = new BasicModelPart(this, 83, 40);
        this.Shape11_1.setRotationPoint(0.0F, -12.0F, -6.9F);
        this.Shape11_1.addBox(-6.5F, -2.0F, -1.0F, 13, 2, 1, 0.0F);
        this.Shape7_2 = new BasicModelPart(this, 0, 10);
        this.Shape7_2.setRotationPoint(6.6F, -12.5F, 0.0F);
        this.Shape7_2.addBox(0.0F, -5.0F, -8.0F, 1, 5, 8, 0.0F);
        this.setRotateAngle(Shape7_2, 0.0F, -0.0F, -0.5759586531581287F);
        this.Shape6 = new BasicModelPart(this, 57, 23);
        this.Shape6.setRotationPoint(7.2F, -7.9F, 0.0F);
        this.Shape6.addBox(0.0F, -5.0F, 0.0F, 1, 5, 8, 0.0F);
        this.setRotateAngle(Shape6, 0.0F, -0.0F, -0.15707963267948966F);
        this.Shape8_1 = new BasicModelPart(this, 40, 0);
        this.Shape8_1.mirror = true;
        this.Shape8_1.setRotationPoint(-4.4F, -16.3F, 0.0F);
        this.Shape8_1.addBox(-1.0F, -5.0F, 0.0F, 1, 5, 8, 0.0F);
        this.setRotateAngle(Shape8_1, 0.0F, -0.0F, 1.2224286080968285F);
        this.Shape14 = new BasicModelPart(this, 91, 30);
        this.Shape14.mirror = true;
        this.Shape14.setRotationPoint(0.0F, -17.0F, 6.9F);
        this.Shape14.addBox(-2.5F, -1.0F, 0.0F, 5, 1, 1, 0.0F);
        this.Shape12 = new BasicModelPart(this, 85, 36);
        this.Shape12.setRotationPoint(0.0F, -14.0F, 6.9F);
        this.Shape12.addBox(-5.5F, -2.0F, 0.0F, 11, 2, 1, 0.0F);
        this.Shape3_2 = new BasicModelPart(this, 0, 55);
        this.Shape3_2.mirror = true;
        this.Shape3_2.setRotationPoint(7.0F, 13.0F, 0.0F);
        this.Shape3_2.addBox(0.24F, -12.0F, -8.0F, 1, 23, 8, 0.0F);
        this.setRotateAngle(Shape3_2, 0.0F, -0.0F, 0.017453292519943295F);
        this.doorMain = new BasicModelPart(this, 0, 0);
        this.doorMain.setRotationPoint(-8.0F, 0.0F, 0.0F);
        this.doorMain.addBox(0.0F, 0.0F, 0.0F, 0, 0, 0, 0.0F);
        this.Shape7 = new BasicModelPart(this, 57, 10);
        this.Shape7.mirror = true;
        this.Shape7.setRotationPoint(-6.6F, -12.5F, 0.0F);
        this.Shape7.addBox(-1.0F, -5.0F, 0.0F, 1, 5, 8, 0.0F);
        this.setRotateAngle(Shape7, 0.0F, -0.0F, 0.5759586531581287F);
        this.Shape6_1 = new BasicModelPart(this, 57, 23);
        this.Shape6_1.mirror = true;
        this.Shape6_1.setRotationPoint(-7.2F, -7.9F, 0.0F);
        this.Shape6_1.addBox(-1.0F, -5.0F, 0.0F, 1, 5, 8, 0.0F);
        this.setRotateAngle(Shape6_1, 0.0F, -0.0F, 0.15707963267948966F);
        this.Shape4 = new BasicModelPart(this, 20, 55);
        this.Shape4.setRotationPoint(0.0F, 24.0F, -6.9F);
        this.Shape4.addBox(-8.0F, -32.0F, -1.0F, 16, 32, 1, 0.0F);
        this.leftTusk = new BasicModelPart(this, 0, 0);
        this.leftTusk.setRotationPoint(2.5F, -2.0F, -1.5F);
        this.leftTusk.addBox(-0.5F, -1.0F, -0.5F, 1, 1, 1, 0.0F);
        this.Shape6_2 = new BasicModelPart(this, 0, 23);
        this.Shape6_2.setRotationPoint(7.2F, -7.9F, 0.0F);
        this.Shape6_2.addBox(0.0F, -5.0F, -8.0F, 1, 5, 8, 0.0F);
        this.setRotateAngle(Shape6_2, 0.0F, -0.0F, -0.15707963267948966F);
        this.Shape8_3 = new BasicModelPart(this, 20, 0);
        this.Shape8_3.mirror = true;
        this.Shape8_3.setRotationPoint(-4.4F, -16.3F, 0.0F);
        this.Shape8_3.addBox(-1.0F, -5.0F, -8.0F, 1, 5, 8, 0.0F);
        this.setRotateAngle(Shape8_3, 0.0F, -0.0F, 1.2224286080968285F);
        this.Shape12_1 = new BasicModelPart(this, 85, 36);
        this.Shape12_1.setRotationPoint(0.0F, -14.0F, -6.9F);
        this.Shape12_1.addBox(-5.5F, -2.0F, -1.0F, 11, 2, 1, 0.0F);
        this.Ear1 = new BasicModelPart(this, 24, 17);
        this.Ear1.mirror = true;
        this.Ear1.setRotationPoint(-3.0F, -13.0F, -8.6F);
        this.Ear1.addBox(-1.0F, -6.0F, -0.5F, 2, 6, 1, 0.0F);
        this.Shape13 = new BasicModelPart(this, 87, 33);
        this.Shape13.mirror = true;
        this.Shape13.setRotationPoint(0.0F, -15.0F, 6.9F);
        this.Shape13.addBox(-4.5F, -2.0F, 0.0F, 9, 1, 1, 0.0F);
        this.doorMain.addChild(this.Shape5);
        this.doorMain.addChild(this.Tooth2);
        this.doorMain.addChild(this.BottomFront);
        this.Shape5.addChild(this.Nose);
        this.doorMain.addChild(this.Shape2_2);
        this.doorMain.addChild(this.Shape8_2);
        this.doorMain.addChild(this.Shape9_1);
        this.doorMain.addChild(this.Ear1_1);
        this.doorMain.addChild(this.Shape6_3);
        this.doorMain.addChild(this.Shape3_3);
        this.doorMain.addChild(this.Shape2_3);
        this.doorMain.addChild(this.Shape13_1);
        this.doorMain.addChild(this.Shape14_1);
        this.doorMain.addChild(this.Tooth2_1);
        this.Nose.addChild(this.RightTusk);
        this.doorMain.addChild(this.scarab);
        this.doorMain.addChild(this.Snout);
        this.doorMain.addChild(this.Shape7_3);
        this.doorMain.addChild(this.Shape11_1);
        this.doorMain.addChild(this.Shape7_2);
        this.doorMain.addChild(this.Shape3_2);
        this.hinge.addChild(this.doorMain);
        this.doorMain.addChild(this.Shape4);
        this.Nose.addChild(this.leftTusk);
        this.doorMain.addChild(this.Shape6_2);
        this.doorMain.addChild(this.Shape8_3);
        this.doorMain.addChild(this.Shape12_1);
        this.doorMain.addChild(this.Ear1);
    }

    @Override
    public void setupAnim(Entity p_102618_, float p_102619_, float p_102620_, float p_102621_, float p_102622_, float p_102623_) {

    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay, int color) {
        renderBlock(poseStack, buffer, packedLight, packedOverlay, color);
    }


    private List<BasicModelPart> cachedParts;

    @Override
    public Iterable<BasicModelPart> parts() {
        if (cachedParts == null) {
            cachedParts = new ArrayList<>();

            for (BasicModelPart root : List.of(Shape3, Shape8, hinge, Shape3_1, Shape9, Shape10, Shape11, Shape7_1, BottomBack, Shape2, Shape2_1, Shape6, Shape8_1, Shape14, Shape12, Shape7, Shape6_1, Shape13, doorMain)) {
                cachedParts.addAll(ModelUtils.getAllBasicChildren(root));
            }
        }

        return cachedParts;
    }

    public void renderBlock(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay, int color) {
        this.Shape3.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.Shape8.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.hinge.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.Shape3_1.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.Shape9.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.Shape10.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.Shape11.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.Shape7_1.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.BottomBack.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.Shape2.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.Shape2_1.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.Shape6.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.Shape8_1.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.Shape14.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.Shape12.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.Shape7.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.Shape6_1.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.Shape13.render(poseStack, buffer, packedLight, packedOverlay, color);
    }

    public void setRotateAngle(BasicModelPart modelRenderer, float x, float y, float z) {
        modelRenderer.rotateAngleX = x;
        modelRenderer.rotateAngleY = y;
        modelRenderer.rotateAngleZ = z;
    }
}
