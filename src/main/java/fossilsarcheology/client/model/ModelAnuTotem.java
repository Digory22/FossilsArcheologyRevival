package fossilsarcheology.client.model;

import com.github.alexthe666.citadel.client.model.basic.BasicEntityModel;
import com.github.alexthe666.citadel.client.model.basic.BasicModelPart;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import fossilsarcheology.server.entity.utility.EntityAnuStatue;

import java.util.ArrayList;
import java.util.List;

public class ModelAnuTotem extends BasicEntityModel<EntityAnuStatue> {
    public final BasicModelPart field_78112_f;
    public final BasicModelPart field_78124_i;
    public final BasicModelPart Head;
    public final BasicModelPart field_78115_e;
    public final BasicModelPart field_78113_g;
    public final BasicModelPart field_78123_h;
    public final BasicModelPart Mouth;
    public final BasicModelPart field_78114_d;
    public final BasicModelPart Hornleft;
    public final BasicModelPart HornLeft;
    public final BasicModelPart LeftTusk;
    public final BasicModelPart RightTusk;

    public ModelAnuTotem() {
        this.textureWidth = 64;
        this.textureHeight = 32;
        this.RightTusk = new  BasicModelPart(this, 0, 0);
        this.RightTusk.setRotationPoint(-2.5F, -3.0F, -1.5F);
        this.RightTusk.addBox(-0.5F, -1.0F, -0.5F, 1, 1, 1, 0.0F);
        this.field_78112_f = new  BasicModelPart(this, 16, 0);
        this.field_78112_f.setRotationPoint(-4.0F, 5.0F, 0.0F);
        this.field_78112_f.addBox(-4.0F, -1.0F, -2.0F, 4, 10, 4, 0.0F);
        this.setRotateAngle(field_78112_f, 0.0F, 0.0F, 0.14116187756067558F);
        this.Hornleft = new  BasicModelPart(this, 0, 17);
        this.Hornleft.setRotationPoint(3.0F, -8.0F, 3.5F);
        this.Hornleft.addBox(-1.0F, -6.0F, -0.5F, 2, 6, 1, 0.0F);
        this.field_78124_i = new  BasicModelPart(this, 47, 0);
        this.field_78124_i.setRotationPoint(-2.0F, 14.0F, 0.0F);
        this.field_78124_i.addBox(-2.0F, 0.0F, -2.0F, 4, 10, 4, 0.0F);
        this.setRotateAngle(field_78124_i, -0.0F, 0.0F, -3.1003275537854505E-17F);
        this.field_78113_g = new  BasicModelPart(this, 0, 0);
        this.field_78113_g.setRotationPoint(4.0F, 5.0F, 0.0F);
        this.field_78113_g.addBox(0.0F, -1.0F, -2.0F, 4, 10, 4, 0.0F);
        this.setRotateAngle(field_78113_g, -1.605702911834783F, -0.045553093477052F, 0.0F);
        this.field_78123_h = new  BasicModelPart(this, 47, 0);
        this.field_78123_h.setRotationPoint(2.0F, 14.0F, 0.0F);
        this.field_78123_h.addBox(-2.0F, 0.0F, -2.0F, 4, 10, 4, 0.0F);
        this.field_78115_e = new  BasicModelPart(this, 40, 18);
        this.field_78115_e.setRotationPoint(0.0F, 8.0F, 0.0F);
        this.field_78115_e.addBox(-4.0F, -4.0F, -2.0F, 8, 10, 4, 0.0F);
        this.Mouth = new  BasicModelPart(this, 26, 17);
        this.Mouth.setRotationPoint(0.0F, 0.0F, -4.0F);
        this.Mouth.addBox(-3.0F, -3.0F, -2.0F, 6, 3, 2, 0.0F);
        this.LeftTusk = new  BasicModelPart(this, 0, 0);
        this.LeftTusk.setRotationPoint(2.5F, -3.0F, -1.5F);
        this.LeftTusk.addBox(-0.5F, -1.0F, -0.5F, 1, 1, 1, 0.0F);
        this.HornLeft = new  BasicModelPart(this, 0, 17);
        this.HornLeft.setRotationPoint(-3.0F, -8.0F, 3.5F);
        this.HornLeft.addBox(-1.0F, -6.0F, -0.5F, 2, 6, 1, 0.0F);
        this.Head = new  BasicModelPart(this, 0, 16);
        this.Head.setRotationPoint(0.0F, 4.0F, 0.0F);
        this.Head.addBox(-4.0F, -8.0F, -4.0F, 8, 8, 8, 0.0F);
        this.setRotateAngle(Head, 0.07214433182969043F, 0.0F, 0.0F);
        this.field_78114_d = new  BasicModelPart(this, 24, 2);
        this.field_78114_d.setRotationPoint(0.0F, -8.0F, 0.0F);
        this.field_78114_d.addBox(-2.0F, -3.0F, -8.0F, 4, 3, 12, 0.0F);
        this.setRotateAngle(field_78114_d, 1.1626228326695439E-17F, 0.0F, 0.0F);
        this.Mouth.addChild(this.RightTusk);
        this.Head.addChild(this.Hornleft);
        this.Head.addChild(this.Mouth);
        this.Mouth.addChild(this.LeftTusk);
        this.Head.addChild(this.HornLeft);
        this.Head.addChild(this.field_78114_d);
    }

    public void renderBlock(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay, int color) {
        this.field_78112_f.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.field_78124_i.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.field_78113_g.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.field_78123_h.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.field_78115_e.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.Head.render(poseStack, buffer, packedLight, packedOverlay, color);
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay, int color) {
        this.field_78112_f.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.field_78124_i.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.field_78113_g.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.field_78123_h.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.field_78115_e.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.Head.render(poseStack, buffer, packedLight, packedOverlay, color);
    }

    private List<BasicModelPart> cachedParts;

    @Override
    public Iterable<BasicModelPart> parts() {
        if (cachedParts == null) {
            cachedParts = new ArrayList<>();
            for (BasicModelPart root : List.of(field_78112_f, field_78124_i, field_78113_g, field_78123_h, field_78115_e, Head)) {
                cachedParts.addAll(ModelUtils.getAllBasicChildren(root));
            }
        }

        return cachedParts;
    }

    @Override
    public void setupAnim(EntityAnuStatue p_102618_, float p_102619_, float p_102620_, float p_102621_, float p_102622_, float p_102623_) {
    }

    /**
     * This is a helper function from Tabula to set the rotation of model parts
     */
    public void setRotateAngle(BasicModelPart modelRenderer, float x, float y, float z) {
        modelRenderer.rotateAngleX = x;
        modelRenderer.rotateAngleY = y;
        modelRenderer.rotateAngleZ = z;
    }
}
