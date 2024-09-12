package fossilsarcheology.client.model;

import com.github.alexthe666.citadel.client.model.basic.BasicEntityModel;
import com.github.alexthe666.citadel.client.model.basic.BasicModelPart;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import fossilsarcheology.server.entity.monster.EntityTarSlime;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

import java.util.ArrayList;
import java.util.List;

@Environment(EnvType.CLIENT)
public class ModelTarSlime extends BasicEntityModel<EntityTarSlime> {
    BasicModelPart slimeBodies;
    BasicModelPart slimeRightEye;
    BasicModelPart slimeLeftEye;
    BasicModelPart slimeMouth;

    public ModelTarSlime(int slimeBodyTexOffY) {
        if (slimeBodyTexOffY > 0) {
            this.slimeBodies = new BasicModelPart(this, 0, slimeBodyTexOffY);
            this.slimeBodies.addBox(-3.0F, 17.0F, -3.0F, 6, 6, 6);
            this.slimeRightEye = new BasicModelPart(this, 32, 0);
            this.slimeRightEye.addBox(-3.25F, 17.5F, -3.5F, 2, 2, 2);
            this.slimeLeftEye = new BasicModelPart(this, 32, 4);
            this.slimeLeftEye.addBox(1.25F, 19.0F, -3.5F, 2, 2, 2);
            this.slimeMouth = new BasicModelPart(this, 32, 8);
            this.slimeMouth.addBox(0.0F, 21.0F, -3.5F, 1, 1, 1);
        } else {
            this.slimeBodies = new BasicModelPart(this, 0, slimeBodyTexOffY);
            this.slimeBodies.addBox(-4.0F, 16.0F, -4.0F, 8, 8, 8);
        }
    }

    /**
     * Sets the models various rotation angles then renders the model.
     */
    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay, int color) {
        poseStack.translate(0.0F, 0.001F, 0.0F);
        this.slimeBodies.render(poseStack, buffer, packedLight, packedOverlay, color);

        if (this.slimeRightEye != null) {
            this.slimeRightEye.render(poseStack, buffer, packedLight, packedOverlay, color);
            this.slimeLeftEye.render(poseStack, buffer, packedLight, packedOverlay, color);
            this.slimeMouth.render(poseStack, buffer, packedLight, packedOverlay, color);
        }
    }

    private List<BasicModelPart> cachedParts;

    @Override
    public Iterable<BasicModelPart> parts() {
        if (cachedParts == null) {
            cachedParts = new ArrayList<>();
            if (slimeRightEye != null)
                for (BasicModelPart root : List.of(slimeBodies, slimeRightEye, slimeLeftEye, slimeMouth)) {
                    cachedParts.addAll(ModelUtils.getAllBasicChildren(root));
                }
            else
                cachedParts.addAll(ModelUtils.getAllBasicChildren(slimeBodies));
        }

        return cachedParts;
    }

    @Override
    public void setupAnim(EntityTarSlime p_102618_, float p_102619_, float p_102620_, float p_102621_, float p_102622_, float p_102623_) {

    }
}