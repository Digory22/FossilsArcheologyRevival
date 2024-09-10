package fossilsarcheology.client.render.entity;

import fossilsarcheology.client.model.ModelQuagga;
import fossilsarcheology.server.entity.prehistoric.EntityQuagga;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.resources.ResourceLocation;

public class RenderQuagga extends LivingEntityRenderer<EntityQuagga, ModelQuagga> {
    private static final ResourceLocation TEXTURE = ResourceLocation.parse("fossil:textures/model/quagga_0/quagga.png");

    public RenderQuagga(EntityRendererProvider.Context renderManager) {
        super(renderManager, new ModelQuagga(), 0.75F);
    }

    public ResourceLocation getTextureLocation(EntityQuagga entity) {
        return TEXTURE;
    }

}
