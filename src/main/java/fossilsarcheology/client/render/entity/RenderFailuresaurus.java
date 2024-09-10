package fossilsarcheology.client.render.entity;

import fossilsarcheology.Revival;
import fossilsarcheology.client.model.ModelFailuresaurus;
import fossilsarcheology.server.entity.monster.EntityFailuresaurus;
import net.minecraft.client.model.Model;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.resources.ResourceLocation;

public class RenderFailuresaurus extends LivingEntityRenderer<EntityFailuresaurus, ModelFailuresaurus> {
    private static final ResourceLocation failuresaurus_default = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/model/failuresaurus_0/failuresaurus_0.png");
    private static final ResourceLocation failuresaurus_creepy = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/model/failuresaurus_0/failuresaurus_1.png");
    private static final ResourceLocation failuresaurus_cute = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/model/failuresaurus_0/failuresaurus_2.png");

    public RenderFailuresaurus(ModelFailuresaurus model, EntityRendererProvider.Context renderer) {
        super(renderer, model, 0.3F);
    }

    @Override
    public ResourceLocation getTextureLocation(EntityFailuresaurus entity) {
        switch (entity.getSkin()) {
            case 0:
            default:
                return failuresaurus_default;
            case 1:
                return failuresaurus_creepy;
            case 2:
                return failuresaurus_cute;
        }
    }
}
