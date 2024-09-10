package fossilsarcheology.client.render.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import fossilsarcheology.server.entity.EntityFishBase;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.Model;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.resources.ResourceLocation;

public class RenderFish<T extends EntityFishBase, M extends EntityModel<T>> extends LivingEntityRenderer<T, M> {

    public RenderFish(M model, EntityRendererProvider.Context renderer) {
        super(renderer, model, 0.3F);
    }

    @Override
    public ResourceLocation getTextureLocation(EntityFishBase entity) {
        return ResourceLocation.parse(entity.getTexture());
    }

    @Override
    protected void setupRotations(T entity, PoseStack poseStack, float bob, float yBodyRot, float partialTick, float scale) {
        if (entity.isBaby()) {
            poseStack.scale(0.5f, 0.5f, 0.5f);
        }
    }

}
