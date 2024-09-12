package fossilsarcheology.client.model;

import com.github.alexthe666.citadel.client.model.basic.BasicEntityModel;
import com.github.alexthe666.citadel.client.model.basic.BasicModelPart;
import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import fossilsarcheology.server.entity.utility.EntityAnuDead;
import org.joml.AxisAngle4f;
import org.joml.Quaternionf;

import java.util.ArrayList;
import java.util.List;

public class ModelDeadAnu extends BasicEntityModel<EntityAnuDead> {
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

    public ModelDeadAnu() {
        this.textureWidth = 64;
        this.textureHeight = 64;
        this.field_78115_e = new BasicModelPart(this, 40, 18);
        this.field_78115_e.setRotationPoint(0.0F, 8.0F, 0.0F);
        this.field_78115_e.addBox(-4.0F, -4.0F, -2.0F, 8, 10, 4, 0.0F);
        this.Mouth = new BasicModelPart(this, 26, 17);
        this.Mouth.setRotationPoint(0.0F, 0.0F, -4.0F);
        this.Mouth.addBox(-3.0F, -3.0F, -2.0F, 6, 3, 2, 0.0F);
        this.LeftTusk = new BasicModelPart(this, 0, 0);
        this.LeftTusk.setRotationPoint(2.5F, -3.0F, -1.5F);
        this.LeftTusk.addBox(-0.5F, -1.0F, -0.5F, 1, 1, 1, 0.0F);
        this.field_78112_f = new BasicModelPart(this, 16, 0);
        this.field_78112_f.setRotationPoint(-3.5F, 5.0F, 0.1F);
        this.field_78112_f.addBox(-4.0F, -1.0F, -2.0F, 4, 10, 4, 0.0F);
        this.setRotateAngle(field_78112_f, 0.0F, 0.0F, 0.22759093446006054F);
        this.RightTusk = new BasicModelPart(this, 0, 0);
        this.RightTusk.setRotationPoint(-2.5F, -3.0F, -1.5F);
        this.RightTusk.addBox(-0.5F, -1.0F, -0.5F, 1, 1, 1, 0.0F);
        this.field_78113_g = new BasicModelPart(this, 0, 0);
        this.field_78113_g.setRotationPoint(3.5F, 5.0F, 0.1F);
        this.field_78113_g.addBox(0.0F, -1.0F, -2.0F, 4, 10, 4, 0.0F);
        this.setRotateAngle(field_78113_g, 0.0F, 0.0F, -0.22759093446006054F);
        this.HornLeft = new BasicModelPart(this, 0, 17);
        this.HornLeft.setRotationPoint(-3.0F, -8.0F, 3.5F);
        this.HornLeft.addBox(-1.0F, -6.0F, -0.5F, 2, 6, 1, 0.0F);
        this.field_78114_d = new BasicModelPart(this, 24, 2);
        this.field_78114_d.setRotationPoint(0.0F, -8.0F, 0.0F);
        this.field_78114_d.addBox(-2.0F, -3.0F, -8.0F, 4, 3, 12, 0.0F);
        this.Hornleft = new BasicModelPart(this, 0, 17);
        this.Hornleft.setRotationPoint(3.0F, -8.0F, 3.5F);
        this.Hornleft.addBox(-1.0F, -6.0F, -0.5F, 2, 6, 1, 0.0F);
        this.field_78123_h = new BasicModelPart(this, 47, 0);
        this.field_78123_h.setRotationPoint(2.0F, 13.7F, 0.1F);
        this.field_78123_h.addBox(-2.0F, 0.0F, -2.0F, 4, 10, 4, 0.0F);
        this.setRotateAngle(field_78123_h, 0.0F, 0.0F, -0.18203784098300857F);
        this.field_78124_i = new BasicModelPart(this, 47, 0);
        this.field_78124_i.setRotationPoint(-2.0F, 13.7F, 0.1F);
        this.field_78124_i.addBox(-2.0F, 0.0F, -2.0F, 4, 10, 4, 0.0F);
        this.setRotateAngle(field_78124_i, 0.0F, 0.0F, 0.18203784098300857F);
        this.Head = new BasicModelPart(this, 0, 16);
        this.Head.setRotationPoint(0.0F, 4.0F, 0.0F);
        this.Head.addBox(-4.0F, -8.0F, -4.0F, 8, 8, 8, 0.0F);
        this.setRotateAngle(Head, -0.091106186954104F, 0.0F, 0.0F);
        this.Head.addChild(this.Mouth);
        this.Mouth.addChild(this.LeftTusk);
        this.Mouth.addChild(this.RightTusk);
        this.Head.addChild(this.HornLeft);
        this.Head.addChild(this.field_78114_d);
        this.Head.addChild(this.Hornleft);
    }

    @Override
    public void setupAnim(EntityAnuDead entity, float p_102619_, float p_102620_, float p_102621_, float p_102622_, float p_102623_) {
        if (entity instanceof EntityAnuDead) {
            if ((entity).deathTicks > 40) {
                float alpha = 1 - (((float) ((entity).deathTicks - 40) / 60) * 0.01F);
                RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, alpha);
            }
        }
        RenderSystem.enableBlend();
        RenderSystem.blendFunc(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay, int color) {
        poseStack.pushPose();
        poseStack.translate(0, 1.4F, 0.6F);
        poseStack.mulPose(new Quaternionf(new AxisAngle4f(-90, 1, 0, 0)));

        RenderSystem.enableBlend();
        RenderSystem.blendFunc(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        this.field_78115_e.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.field_78112_f.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.field_78113_g.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.field_78123_h.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.field_78124_i.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.Head.render(poseStack, buffer, packedLight, packedOverlay, color);
        RenderSystem.disableBlend();
        poseStack.popPose();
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

    public void setRotateAngle(BasicModelPart modelRenderer, float x, float y, float z) {
        modelRenderer.rotateAngleX = x;
        modelRenderer.rotateAngleY = y;
        modelRenderer.rotateAngleZ = z;
    }
}
