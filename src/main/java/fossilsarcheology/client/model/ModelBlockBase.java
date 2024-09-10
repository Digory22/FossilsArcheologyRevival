package fossilsarcheology.client.model;

import com.github.alexthe666.citadel.client.model.basic.BasicEntityModel;
import com.github.alexthe666.citadel.client.model.basic.BasicModelPart;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.entity.Entity;

public abstract class ModelBlockBase extends BasicEntityModel<Entity> {
    public ModelBlockBase() {
        super(RenderType::entityTranslucent);
    }

    @Override
    public abstract void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay, int color);

    @Override
    public Iterable<BasicModelPart> parts() {
        return null;
    }

    @Override
    public void setupAnim(Entity entity, float f, float f1, float f2, float f3, float f4) {

    }
}
