package fossilsarcheology.client.model;

import com.github.alexthe666.citadel.client.model.basic.BasicModelPart;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.ModelPart;

public class ModelVaseVolute extends ModelBlockBase {
    final BasicModelPart Base;
    final BasicModelPart Body;
    final BasicModelPart Neck;
    final BasicModelPart LipF;
    final BasicModelPart LipB;
    final BasicModelPart LipR;
    final BasicModelPart LipL;
    final BasicModelPart HandleL2;
    final BasicModelPart HandleL1;
    final BasicModelPart HandleR1;
    final BasicModelPart HandleR2;

    public ModelVaseVolute() {
        this.textureWidth = 64;
        this.textureHeight = 64;

        this.Base = new BasicModelPart(this, 0, 53);
        this.Base.addBox(-5F, 0F, -5F, 10, 1, 10);
        this.Base.setRotationPoint(0F, 23F, 0F);
        this.Base.setTextureSize(64, 64);
        this.Base.mirror = true;
        this.setRotation(this.Base, 0F, 0F, 0F);
        this.Body = new BasicModelPart(this, 0, 33);
        this.Body.addBox(-6F, 0F, -6F, 12, 7, 12);
        this.Body.setRotationPoint(0F, 16F, 0F);
        this.Body.setTextureSize(64, 64);
        this.Body.mirror = true;
        this.setRotation(this.Body, 0F, 0F, 0F);
        this.Neck = new BasicModelPart(this, 0, 17);
        this.Neck.addBox(-5F, 0F, -5F, 10, 5, 10);
        this.Neck.setRotationPoint(0F, 11F, 0F);
        this.Neck.setTextureSize(64, 64);
        this.Neck.mirror = true;
        this.setRotation(this.Neck, 0F, 0F, 0F);
        this.LipF = new BasicModelPart(this, 0, 12);
        this.LipF.addBox(-6F, 0F, -2F, 12, 1, 3);
        this.LipF.setRotationPoint(0F, 10F, -4F);
        this.LipF.setTextureSize(64, 64);
        this.LipF.mirror = true;
        this.setRotation(this.LipF, 0F, 0F, 0F);
        this.LipB = new BasicModelPart(this, 0, 12);
        this.LipB.addBox(-6F, 0F, -1F, 12, 1, 3);
        this.LipB.setRotationPoint(0F, 10F, 4F);
        this.LipB.setTextureSize(64, 64);
        this.LipB.mirror = true;
        this.setRotation(this.LipB, 0F, 0F, 0F);
        this.LipR = new BasicModelPart(this, 0, 4);
        this.LipR.addBox(-2F, 0F, -3F, 3, 1, 6);
        this.LipR.setRotationPoint(-4F, 10F, 0F);
        this.LipR.setTextureSize(64, 64);
        this.LipR.mirror = true;
        this.setRotation(this.LipR, 0F, 0F, 0F);
        this.LipL = new BasicModelPart(this, 0, 4);
        this.LipL.addBox(-1F, 0F, -3F, 3, 1, 6);
        this.LipL.setRotationPoint(4F, 10F, 0F);
        this.LipL.setTextureSize(64, 64);
        this.LipL.mirror = true;
        this.setRotation(this.LipL, 0F, 0F, 0F);
        this.HandleL2 = new BasicModelPart(this, 41, 16);
        this.HandleL2.addBox(-2F, -2F, -1F, 2, 2, 2);
        this.HandleL2.setRotationPoint(7F, 10F, 0F);
        this.HandleL2.setTextureSize(64, 64);
        this.HandleL2.mirror = true;
        this.setRotation(this.HandleL2, 0F, 0F, 0F);
        this.HandleL1 = new BasicModelPart(this, 41, 21);
        this.HandleL1.addBox(0F, -5F, -1F, 1, 7, 2);
        this.HandleL1.setRotationPoint(6F, 15F, 0F);
        this.HandleL1.setTextureSize(64, 64);
        this.HandleL1.mirror = true;
        this.setRotation(this.HandleL1, 0F, 0F, 0F);
        this.HandleR1 = new BasicModelPart(this, 41, 21);
        this.HandleR1.addBox(-1F, -5F, -1F, 1, 7, 2);
        this.HandleR1.setRotationPoint(-6F, 15F, 0F);
        this.HandleR1.setTextureSize(64, 64);
        this.HandleR1.mirror = true;
        this.setRotation(this.HandleR1, 0F, 0F, 0F);
        this.HandleR1.mirror = false;
        this.HandleR2 = new BasicModelPart(this, 41, 16);
        this.HandleR2.addBox(0F, -2F, -1F, 2, 2, 2);
        this.HandleR2.setRotationPoint(-7F, 10F, 0F);
        this.HandleR2.setTextureSize(64, 64);
        this.HandleR2.mirror = true;
        this.setRotation(this.HandleR2, 0F, 0F, 0F);
        this.HandleR2.mirror = false;
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay, int color) {
        this.Base.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.Body.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.Neck.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.LipF.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.LipB.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.LipR.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.LipL.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.HandleL2.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.HandleL1.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.HandleR1.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.HandleR2.render(poseStack, buffer, packedLight, packedOverlay, color);
    }

    private void setRotation(BasicModelPart model, float x, float y, float z) {
        model.rotateAngleX = x;
        model.rotateAngleY = y;
        model.rotateAngleZ = z;
    }
}
