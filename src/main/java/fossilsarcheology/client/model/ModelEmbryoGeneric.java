package fossilsarcheology.client.model;

import com.github.alexthe666.citadel.client.model.basic.BasicEntityModel;
import com.github.alexthe666.citadel.client.model.basic.BasicModelPart;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.world.entity.Entity;

import java.util.ArrayList;
import java.util.List;

public class ModelEmbryoGeneric extends BasicEntityModel<Entity> {
    // fields
    final BasicModelPart head;
    final BasicModelPart body;
    final BasicModelPart neck2;
    final BasicModelPart neck1;
    final BasicModelPart tail1;
    final BasicModelPart tail2;
    final BasicModelPart tail3;
    final BasicModelPart leftarm;
    final BasicModelPart left_foot;
    final BasicModelPart rightfoot;
    final BasicModelPart rightarm;

    public ModelEmbryoGeneric() {
        textureWidth = 64;
        textureHeight = 32;

        head = new BasicModelPart(this, 0, 0);
        head.addBox(-1.5F, -1.5F, -3F, 3, 3, 3);
        head.setRotationPoint(0F, 13F, -0.2F);
        head.setTextureSize(64, 32);
        head.mirror = true;
        setRotation(head, 0.3141593F, 0F, 0F);
        body = new BasicModelPart(this, 0, 15);
        body.addBox(-2F, 0F, -1F, 4, 4, 2);
        body.setRotationPoint(0F, 13.9F, 1.8F);
        body.setTextureSize(64, 32);
        body.mirror = true;
        setRotation(body, -0.0349066F, 0F, 0F);
        neck2 = new BasicModelPart(this, 0, 6);
        neck2.addBox(-1F, -1F, -1F, 2, 3, 2);
        neck2.setRotationPoint(0F, 13F, -0.5F);
        neck2.setTextureSize(64, 32);
        neck2.mirror = true;
        setRotation(neck2, 1.413717F, 0F, 0F);
        neck1 = new BasicModelPart(this, 0, 11);
        neck1.addBox(-1.5F, 0F, -1F, 3, 2, 2);
        neck1.setRotationPoint(0F, 12.9F, 0.8F);
        neck1.setTextureSize(64, 32);
        neck1.mirror = true;
        setRotation(neck1, 0.5585054F, 0F, 0F);
        tail1 = new BasicModelPart(this, 0, 21);
        tail1.addBox(-1.5F, 0F, -1F, 3, 2, 2);
        tail1.setRotationPoint(0F, 17.3F, 1.7F);
        tail1.setTextureSize(64, 32);
        tail1.mirror = true;
        setRotation(tail1, -0.715585F, 0F, 0F);
        tail2 = new BasicModelPart(this, 0, 25);
        tail2.addBox(-1F, -0.5F, -2F, 2, 1, 2);
        tail2.setRotationPoint(0F, 18.8F, 1F);
        tail2.setTextureSize(64, 32);
        tail2.mirror = true;
        setRotation(tail2, -0.122173F, 0F, 0F);
        tail3 = new BasicModelPart(this, 0, 28);
        tail3.addBox(-0.5F, -0.5F, -2F, 1, 1, 2);
        tail3.setRotationPoint(0F, 18.6F, -0.8F);
        tail3.setTextureSize(64, 32);
        tail3.mirror = true;
        setRotation(tail3, -0.5235988F, 0F, 0F);
        leftarm = new BasicModelPart(this, 60, 0);
        leftarm.addBox(-0.5F, 0F, -0.5F, 1, 2, 1);
        leftarm.setRotationPoint(1.4F, 14.6F, 2F);
        leftarm.setTextureSize(64, 32);
        leftarm.mirror = true;
        setRotation(leftarm, -1.204277F, -0.2094395F, 0F);
        left_foot = new BasicModelPart(this, 60, 3);
        left_foot.addBox(-0.5F, 0F, -0.5F, 1, 2, 1);
        left_foot.setRotationPoint(1F, 17.4F, 1.4F);
        left_foot.setTextureSize(64, 32);
        left_foot.mirror = true;
        setRotation(left_foot, -1.204277F, -0.9773844F, 0F);
        rightfoot = new BasicModelPart(this, 60, 3);
        rightfoot.addBox(-0.5F, 0F, -0.5F, 1, 2, 1);
        rightfoot.setRotationPoint(-1F, 17.4F, 1.4F);
        rightfoot.setTextureSize(64, 32);
        rightfoot.mirror = true;
        setRotation(rightfoot, -1.204277F, 0.9773844F, 0F);
        rightarm = new BasicModelPart(this, 60, 0);
        rightarm.addBox(-0.5F, 0F, -0.5F, 1, 2, 1);
        rightarm.setRotationPoint(-1.4F, 14.6F, 2F);
        rightarm.setTextureSize(64, 32);
        rightarm.mirror = true;
        setRotation(rightarm, -1.204277F, 0.2094395F, 0F);
    }

    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay, int color) {
        head.render(poseStack, buffer, packedLight, packedOverlay, color);
        body.render(poseStack, buffer, packedLight, packedOverlay, color);
        neck2.render(poseStack, buffer, packedLight, packedOverlay, color);
        neck1.render(poseStack, buffer, packedLight, packedOverlay, color);
        tail1.render(poseStack, buffer, packedLight, packedOverlay, color);
        tail2.render(poseStack, buffer, packedLight, packedOverlay, color);
        tail3.render(poseStack, buffer, packedLight, packedOverlay, color);
        leftarm.render(poseStack, buffer, packedLight, packedOverlay, color);
        left_foot.render(poseStack, buffer, packedLight, packedOverlay, color);
        rightfoot.render(poseStack, buffer, packedLight, packedOverlay, color);
        rightarm.render(poseStack, buffer, packedLight, packedOverlay, color);
    }

    private List<BasicModelPart> cachedParts;

    @Override
    public Iterable<BasicModelPart> parts() {
        if (cachedParts == null) {
            cachedParts = new ArrayList<>();
            for (BasicModelPart root : List.of(head, body, neck2, neck1, tail1, tail2, tail3, leftarm, left_foot, rightfoot, rightarm)) {
                cachedParts.addAll(ModelUtils.getAllBasicChildren(root));
            }
        }

        return cachedParts;
    }

    @Override
    public void setupAnim(Entity p_102618_, float p_102619_, float p_102620_, float p_102621_, float p_102622_, float p_102623_) {

    }

    private void setRotation(BasicModelPart model, float x, float y, float z) {
        model.rotateAngleX = x;
        model.rotateAngleY = y;
        model.rotateAngleZ = z;
    }

}
