package fossilsarcheology.client.model;

import com.github.alexthe666.citadel.client.model.basic.BasicEntityModel;
import com.github.alexthe666.citadel.client.model.basic.BasicModelPart;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.world.entity.Entity;

import java.util.ArrayList;
import java.util.List;

public class ModelFigurine extends BasicEntityModel<Entity> {

    final BasicModelPart Body;
    final BasicModelPart Head;
    final BasicModelPart ArmLeft;
    final BasicModelPart ArmRight;

    public ModelFigurine() {
        textureWidth = 64;
        textureHeight = 32;
        Body = new BasicModelPart(this, 0, 14);
        Body.addBox(-5F, -9F, -4F, 10, 9, 8);
        Body.setRotationPoint(0F, 24F, 0F);
        Body.setTextureSize(64, 32);
        Body.mirror = true;
        Head = new BasicModelPart(this, 0, 0);
        Head.addBox(-3.5F, -5F, -3.5F, 7, 7, 7);
        Head.setRotationPoint(0F, 13F, 0F);
        Head.setTextureSize(64, 32);
        Head.mirror = true;
        ArmLeft = new BasicModelPart(this, 36, 21);
        ArmLeft.addBox(5F, -1F, -1.5F, 2, 8, 3);
        ArmLeft.setRotationPoint(0F, 17F, 0F);
        ArmLeft.setTextureSize(64, 32);
        ArmLeft.mirror = true;
        ArmRight = new BasicModelPart(this, 36, 21);
        ArmRight.addBox(-7F, -1F, -1.5F, 2, 8, 3);
        ArmRight.setRotationPoint(0F, 17F, 0F);
        ArmRight.setTextureSize(64, 32);
        ArmRight.mirror = true;
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay, int color) {
        boolean broken = false;

        Body.render(poseStack, buffer, packedLight, packedOverlay, color);
        Head.render(poseStack, buffer, packedLight, packedOverlay, color);
        if (!broken) {
            ArmLeft.render(poseStack, buffer, packedLight, packedOverlay, color);
            ArmRight.render(poseStack, buffer, packedLight, packedOverlay, color);
        }
    }

    private List<BasicModelPart> cachedParts;

    @Override
    public Iterable<BasicModelPart> parts() {
        if (cachedParts == null) {
            cachedParts = new ArrayList<>();
            for (BasicModelPart root : List.of(Body, Head, ArmLeft, ArmRight)) {
                cachedParts.addAll(ModelUtils.getAllBasicChildren(root));
            }
        }

        return cachedParts;
    }

    @Override
    public void setupAnim(Entity p_102618_, float p_102619_, float p_102620_, float p_102621_, float p_102622_, float p_102623_) {

    }

}
