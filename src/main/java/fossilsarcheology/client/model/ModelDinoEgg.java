package fossilsarcheology.client.model;

import com.github.alexthe666.citadel.client.model.AdvancedEntityModel;
import com.github.alexthe666.citadel.client.model.AdvancedModelBox;
import com.github.alexthe666.citadel.client.model.basic.BasicModelPart;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import fossilsarcheology.server.entity.EntityDinosaurEgg;

import java.util.ArrayList;
import java.util.List;

public class ModelDinoEgg extends AdvancedEntityModel<EntityDinosaurEgg> {
    public final AdvancedModelBox Egg1;
    public final AdvancedModelBox Egg2;
    public final AdvancedModelBox Egg3;
    public final AdvancedModelBox Egg4;

    public ModelDinoEgg() {
        this.textureWidth = this.texWidth = 64;
        this.textureHeight = this.texHeight = 32;
        this.Egg1 = new AdvancedModelBox(this, 0, 12);
        this.Egg1.setRotationPoint(0.0F, 19.6F, 0.0F);
        this.Egg1.addBox(-3.0F, -2.8F, -3.0F, 6, 6, 6, 0.0F);
        this.Egg4 = new AdvancedModelBox(this, 28, 16);
        this.Egg4.setRotationPoint(0.0F, -0.9F, 0.0F);
        this.Egg4.addBox(-2.0F, -4.8F, -2.0F, 4, 4, 4, 0.0F);
        this.Egg2 = new AdvancedModelBox(this, 22, 2);
        this.Egg2.setRotationPoint(0.0F, 0.0F, 0.0F);
        this.Egg2.addBox(-2.5F, -0.6F, -2.5F, 5, 5, 5, 0.0F);
        this.Egg3 = new AdvancedModelBox(this, 0, 0);
        this.Egg3.setRotationPoint(0.0F, 0.0F, 0.0F);
        this.Egg3.addBox(-2.5F, -4.6F, -2.5F, 5, 5, 5, 0.0F);
        this.Egg3.addChild(this.Egg4);
        this.Egg1.addChild(this.Egg2);
        this.Egg1.addChild(this.Egg3);
        this.updateDefaultPose();
    }

    private List<AdvancedModelBox> cachedParts;

    @Override
    public Iterable<AdvancedModelBox> getAllParts() {
        if (cachedParts == null) {
            cachedParts = new ArrayList<>();
            cachedParts.addAll(ModelUtils.getAllAdvancedChildren(Egg1));
        }

        return cachedParts;
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay, int color) {
        this.Egg1.render(poseStack, buffer, packedLight, packedOverlay, color);
    }

    @Override
    public Iterable<BasicModelPart> parts() {
        return (Iterable<BasicModelPart>) (Object) this.getAllParts();
    }

    @Override
    public void setupAnim(EntityDinosaurEgg entity, float f, float f1, float f2, float f3, float f4) {
        this.resetToDefaultPose();
        if (((EntityDinosaurEgg) entity).getBirthTick() > ((EntityDinosaurEgg) entity).totalHatchTime * 0.9F) {
            this.swing(Egg1, 0.3F, 0.5F, false, 0.25F, 0, f2, 1);
            this.flap(Egg1, 0.3F, 0.5F, true, 0.25F, 0, f2, 1);
            this.bob(Egg1, 0.3F, 0.9F, true, f2, 1);
        }
    }

}
