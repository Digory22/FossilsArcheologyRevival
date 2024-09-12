package fossilsarcheology.client.model;

import com.github.alexthe666.citadel.client.model.basic.BasicEntityModel;
import com.github.alexthe666.citadel.client.model.basic.BasicModelPart;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import org.joml.AxisAngle4f;
import org.joml.Quaternionf;

import java.util.ArrayList;
import java.util.List;

public class ModelTimeMachineClock extends BasicEntityModel<Entity> {
    final BasicModelPart H = (new BasicModelPart(this, 0, 5)).setTextureSize(64, 32);
    final BasicModelPart M;
    final BasicModelPart axie;
    final BasicModelPart C;
    final BasicModelPart C2;
    final BasicModelPart C3;
    final BasicModelPart C21;
    final BasicModelPart C31;

    public ModelTimeMachineClock() {
        this.H.addBox(-0.5333334F, -3.0F, -0.5F, 1, 3, 1);
        this.H.setRotationPoint(0.0F, 0.0F, 0.0F);
        this.setRotation(this.H, 0.0F, 0.0F, 0.0F);
        this.H.mirror = true;
        this.M = (new BasicModelPart(this, 0, 0)).setTextureSize(64, 32);
        this.M.addBox(-0.5F, -4.0F, -0.51F, 1, 4, 1);
        this.M.setRotationPoint(0.0F, 0.0F, 0.0F);
        this.setRotation(this.M, 0.0F, 0.0F, 0.0F);
        this.M.mirror = true;
        this.axie = (new BasicModelPart(this, 22, 0)).setTextureSize(64, 32);
        this.axie.addBox(-1.0F, -1.0F, -1.0F, 2, 2, 2);
        this.axie.setRotationPoint(0.0F, 0.0F, 0.0F);
        this.setRotation(this.axie, 0.01745329F, 0.0F, 0.0F);
        this.axie.mirror = true;
        this.C = (new BasicModelPart(this, 4, 0)).setTextureSize(64, 32);
        this.C.addBox(-4.0F, -4.0F, 0.0F, 8, 8, 1);
        this.C.setRotationPoint(0.0F, 0.0F, 0.0F);
        this.setRotation(this.C, 0.0F, 0.0F, 0.0F);
        this.C.mirror = true;
        this.C2 = (new BasicModelPart(this, 0, 10)).setTextureSize(64, 32);
        this.C2.addBox(-4.5F, -4.5F, -0.5F, 9, 9, 2);
        this.C2.setRotationPoint(0.0F, 0.0F, 0.0F);
        this.setRotation(this.C2, 0.0F, 0.0F, 0.0F);
        this.C2.mirror = true;
        this.C3 = (new BasicModelPart(this, 0, 21)).setTextureSize(64, 32);
        this.C3.addBox(-4.5F, -4.5F, -0.5F, 9, 9, 2);
        this.C3.setRotationPoint(0.0F, 0.0F, 0.0F);
        this.setRotation(this.C3, 0.0F, 0.0F, ((float) Math.PI / 4F));
        this.C3.mirror = true;
        this.C21 = (new BasicModelPart(this, 22, 19)).setTextureSize(64, 32);
        this.C21.addBox(-5.0F, -5.0F, -1.0F, 10, 10, 3);
        this.C21.setRotationPoint(0.0F, 0.0F, 0.0F);
        this.setRotation(this.C21, 0.0F, 0.0F, 0.0F);
        this.C21.mirror = true;
        this.C31 = (new BasicModelPart(this, 22, 6)).setTextureSize(64, 32);
        this.C31.addBox(-5.0F, -5.0F, -1.0F, 10, 10, 3);
        this.C31.setRotationPoint(0.0F, 0.0F, 0.0F);
        this.setRotation(this.C31, 0.0F, 0.0F, ((float) Math.PI / 4F));
        this.C31.mirror = true;
    }

    @Override
    public void setupAnim(Entity p_102618_, float p_102619_, float p_102620_, float p_102621_, float p_102622_, float p_102623_) {

    }

    public void renderItem(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay, int color, float worldTime) {
        this.axie.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.C.render(poseStack, buffer, packedLight, packedOverlay, color);
        poseStack.pushPose();
        poseStack.mulPose(new Quaternionf(new AxisAngle4f(worldTime * -1F, 0, 0, 1)));
        this.H.render(poseStack, buffer, packedLight, packedOverlay, color);
        poseStack.popPose();
        poseStack.pushPose();
        poseStack.mulPose(new Quaternionf(new AxisAngle4f(worldTime * 1F, 0, 0, 1)));
        this.M.render(poseStack, buffer, packedLight, packedOverlay, color);
        poseStack.popPose();
        poseStack.pushPose();
        poseStack.mulPose(new Quaternionf(new AxisAngle4f(worldTime, 0, 0, 1)));
        this.C21.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.C31.render(poseStack, buffer, packedLight, packedOverlay, color);
        poseStack.popPose();
        poseStack.pushPose();
        poseStack.mulPose(new Quaternionf(new AxisAngle4f(-1 * worldTime, 0, 0, 1)));
        this.C2.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.C3.render(poseStack, buffer, packedLight, packedOverlay, color);
        poseStack.popPose();
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay, int color) {
        super.renderToBuffer(poseStack, buffer, packedLight, packedOverlay, color);
        this.H.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.M.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.axie.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.C.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.C2.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.C3.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.C21.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.C31.render(poseStack, buffer, packedLight, packedOverlay, color);
    }

    private List<BasicModelPart> cachedParts;

    @Override
    public Iterable<BasicModelPart> parts() {
        if (cachedParts == null) {
            cachedParts = new ArrayList<>();
            for (BasicModelPart root : List.of(H, M, axie, C, C2, C3, C21, C31)) {
                cachedParts.addAll(ModelUtils.getAllBasicChildren(root));
            }
        }

        return cachedParts;
    }

    public void EdgeRotate(float var1, float var2, float var3, float var4, float var5, float var6) {
        this.C2.rotateAngleX = Mth.cos(var1 / 4.797769F) * 0.5235988F * var2 + 0.0F;
        this.C2.rotateAngleZ = Mth.cos(var1 / 9.595538F) * (float) Math.PI * var2 + 0.0F;
        this.C3.rotateAngleX = Mth.cos(var1 / 4.797769F) * 0.5235988F * var2 + 0.0F;
        this.C3.rotateAngleZ = Mth.cos(var1 / 9.595538F) * (float) Math.PI * var2 + ((float) Math.PI / 4F);
        this.C21.rotateAngleX = Mth.cos(var1 / 4.797769F) * -0.5235988F * var2 + 0.0F;
        this.C21.rotateAngleZ = Mth.cos(var1 / 9.595538F) * -(float) Math.PI * var2 + 0.0F;
        this.C31.rotateAngleX = Mth.cos(var1 / 4.797769F) * -0.5235988F * var2 + 0.0F;
        this.C31.rotateAngleZ = Mth.cos(var1 / 9.595538F) * -(float) Math.PI * var2 + ((float) Math.PI / 4F);
    }

    public void EdgePullBack() {
        this.C2.rotateAngleX = 0.0F;
        this.C2.rotateAngleY = 0.0F;
        this.C2.rotateAngleZ = 0.0F;
        this.C3.rotateAngleX = 0.0F;
        this.C3.rotateAngleY = 0.0F;
        this.C3.rotateAngleZ = ((float) Math.PI / 4F);
        this.C21.rotateAngleX = 0.0F;
        this.C21.rotateAngleY = 0.0F;
        this.C21.rotateAngleZ = 0.0F;
        this.C31.rotateAngleX = 0.0F;
        this.C31.rotateAngleY = 0.0F;
        this.C31.rotateAngleZ = ((float) Math.PI / 4F);
    }

    public void UpdateTime(float var1, float var2) {
        if (var1 <= Math.PI) {
            this.H.rotateAngleZ = var1;
        } else {
            this.H.rotateAngleZ = (float) (var1 - (Math.PI * 2.0D));
        }

        if (var2 <= Math.PI) {
            this.M.rotateAngleZ = var2;
        } else {
            this.M.rotateAngleZ = (float) (var2 - (Math.PI * 2.0D));
        }
    }

    private void setRotation(BasicModelPart box, float rotationX, float rotationY, float rotationZ) {
        box.rotateAngleX = rotationX;
        box.rotateAngleY = rotationY;
        box.rotateAngleZ = rotationZ;
    }
}
