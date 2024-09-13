package fossilsarcheology.client.model;

import com.github.alexthe666.citadel.client.model.AdvancedEntityModel;
import com.github.alexthe666.citadel.client.model.AdvancedModelBox;
import com.github.alexthe666.citadel.client.model.basic.BasicModelPart;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import fossilsarcheology.server.entity.monster.EntityFailuresaurus;
import net.minecraft.util.Mth;

import java.util.ArrayList;
import java.util.List;

public class ModelFailuresaurus extends AdvancedEntityModel<EntityFailuresaurus> {
    public final AdvancedModelBox neck;
    public final AdvancedModelBox floorbody;
    public final AdvancedModelBox mainbody;
    public final AdvancedModelBox head;

    public ModelFailuresaurus() {
        this.textureWidth = this.texWidth = 64;
        this.textureHeight = this.texHeight = 32;
        this.head = new AdvancedModelBox(this, 0, 16);
        this.head.setRotationPoint(0.0F, -4.0F, 0.0F);
        this.head.addBox(-4.0F, -6.0F, -8.0F, 8, 6, 10, 0.0F);
        this.mainbody = new AdvancedModelBox(this, 2, 3);
        this.mainbody.setRotationPoint(0.0F, 21.0F, 0.0F);
        this.mainbody.addBox(-7.0F, 0.0F, -5.0F, 14, 3, 10, 0.0F);
        this.neck = new AdvancedModelBox(this, 18, 6);
        this.neck.setRotationPoint(0.0F, 21.0F, 0.0F);
        this.neck.addBox(-5.0F, -4.0F, -2.0F, 10, 4, 5, 0.0F);
        this.floorbody = new AdvancedModelBox(this, 0, 1);
        this.floorbody.setRotationPoint(0, 23.0F, 0);
        this.floorbody.addBox(-5.0F, 0.0F, -7.0F, 10, 1, 14, 0.0F);
        this.neck.addChild(this.head);
        this.updateDefaultPose();
    }

    private List<AdvancedModelBox> cachedParts;

    @Override
    public Iterable<AdvancedModelBox> getAllParts() {
        if (cachedParts == null) {
            cachedParts = new ArrayList<>();
            cachedParts.addAll(ModelUtils.getAllAdvancedChildren(mainbody));
            cachedParts.addAll(ModelUtils.getAllAdvancedChildren(neck));
            cachedParts.addAll(ModelUtils.getAllAdvancedChildren(floorbody));
        }

        return cachedParts;
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay, int color) {
        this.mainbody.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.neck.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.floorbody.render(poseStack, buffer, packedLight, packedOverlay, color);
    }

    @Override
    public Iterable<BasicModelPart> parts() {
        return (Iterable<BasicModelPart>) (Object) this.getAllParts();
    }

    @Override
    public void setupAnim(EntityFailuresaurus entity, float f, float f1, float f2, float f3, float f4) {
        this.resetToDefaultPose();
        float bob = (float) (Mth.sin(f * 0.025f) * f1 * 0.025 - f1 * 1);
        float bob2 = (float) (Mth.sin(f * 0.025f) * f1 * 0.025 - f1 * 1);
        this.mainbody.setScale(1, 1, 1 - bob);
        this.floorbody.setScale(1, 1, 1 - bob2);
        head.rotateAngleY += f3 / (180F / (float) Math.PI);
        head.rotateAngleX += f4 / (180F / (float) Math.PI);
    }

}
