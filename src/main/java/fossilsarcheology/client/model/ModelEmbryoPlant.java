package fossilsarcheology.client.model;

import com.github.alexthe666.citadel.client.model.basic.BasicEntityModel;
import com.github.alexthe666.citadel.client.model.basic.BasicModelPart;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.world.entity.Entity;

import java.util.ArrayList;
import java.util.List;

public class ModelEmbryoPlant extends BasicEntityModel<Entity> {
    // fields
    final BasicModelPart Shape1;
    final BasicModelPart Shape2;
    final BasicModelPart Shape3;
    final BasicModelPart Shape4;
    final BasicModelPart Shape5;

    public ModelEmbryoPlant() {
        textureWidth = 64;
        textureHeight = 32;

        Shape1 = new BasicModelPart(this, 0, 0);
        Shape1.addBox(-1.5F, -1F, -1F, 3, 3, 3);
        Shape1.setRotationPoint(0F, 13F, 0F);
        Shape1.setTextureSize(64, 32);
        Shape1.mirror = true;
        setRotation(Shape1, -0.418879F, 0F, 0F);
        Shape2 = new BasicModelPart(this, 0, 6);
        Shape2.addBox(-0.5F, -3F, -1F, 1, 3, 2);
        Shape2.setRotationPoint(0F, 13F, 0F);
        Shape2.setTextureSize(64, 32);
        Shape2.mirror = true;
        setRotation(Shape2, 0F, 0F, 0F);
        Shape3 = new BasicModelPart(this, 0, 11);
        Shape3.addBox(-1F, -6F, -2F, 2, 5, 4);
        Shape3.setRotationPoint(0F, 11.2F, 0F);
        Shape3.setTextureSize(64, 32);
        Shape3.mirror = true;
        setRotation(Shape3, -0.1745329F, 0F, 0F);
        Shape4 = new BasicModelPart(this, 0, 20);
        Shape4.addBox(-0.5F, -2F, -1F, 1, 2, 2);
        Shape4.setRotationPoint(0F, 5.6F, 0F);
        Shape4.setTextureSize(64, 32);
        Shape4.mirror = true;
        setRotation(Shape4, 0.3141593F, 0F, 0F);
        Shape5 = new BasicModelPart(this, 0, 24);
        Shape5.addBox(-0.5F, -2F, -1F, 1, 2, 2);
        Shape5.setRotationPoint(0F, 6F, 2F);
        Shape5.setTextureSize(64, 32);
        Shape5.mirror = true;
        setRotation(Shape5, -0.4886922F, 0F, 0F);
    }

    @Override
    public void setupAnim(Entity p_102618_, float p_102619_, float p_102620_, float p_102621_, float p_102622_, float p_102623_) {

    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay, int color) {
        Shape1.render(poseStack, buffer, packedLight, packedOverlay, color);
        Shape2.render(poseStack, buffer, packedLight, packedOverlay, color);
        Shape3.render(poseStack, buffer, packedLight, packedOverlay, color);
        Shape5.render(poseStack, buffer, packedLight, packedOverlay, color);
        Shape4.render(poseStack, buffer, packedLight, packedOverlay, color);
    }

    private List<BasicModelPart> cachedParts;

    @Override
    public Iterable<BasicModelPart> parts() {
        if (cachedParts == null) {
            cachedParts = new ArrayList<>();
            for (BasicModelPart root : List.of(Shape1, Shape2, Shape3, Shape5, Shape4)) {
                cachedParts.addAll(ModelUtils.getAllBasicChildren(root));
            }
        }

        return cachedParts;
    }

    private void setRotation(BasicModelPart model, float x, float y, float z) {
        model.rotateAngleX = x;
        model.rotateAngleY = y;
        model.rotateAngleZ = z;
    }

}
