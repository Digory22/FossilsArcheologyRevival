package fossilsarcheology.client.render.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import fossilsarcheology.client.model.ModelDinoEgg;
import fossilsarcheology.server.entity.EntityDinosaurEgg;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.resources.ResourceLocation;

public class RenderDinoEgg extends LivingEntityRenderer<EntityDinosaurEgg, ModelDinoEgg> {

    public RenderDinoEgg(EntityRendererProvider.Context manager) {
        super(manager, new ModelDinoEgg(), 0.25F);
    }

    @Override
    protected void setupRotations(EntityDinosaurEgg entity, PoseStack poseStack, float bob, float yBodyRot, float partialTick, float scale) {
        poseStack.scale(entity.selfType.eggScale, entity.selfType.eggScale, entity.selfType.eggScale);
    }

    @Override
    public ResourceLocation getTextureLocation(EntityDinosaurEgg entity) {
        return ResourceLocation.parse(entity.getTexture());
    }
}
