package fossilsarcheology.client.render.entity;

import fossilsarcheology.Revival;
import fossilsarcheology.client.model.ModelDeadAnu;
import fossilsarcheology.server.entity.utility.EntityAnuDead;
import net.minecraft.client.model.Model;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.resources.ResourceLocation;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class RenderDeadAnu extends LivingEntityRenderer<EntityAnuDead, ModelDeadAnu> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/model/anu.png");

    public RenderDeadAnu(EntityRendererProvider.Context render, ModelDeadAnu model, float shadowSize) {
        super(render, model, shadowSize);
    }

    @Override
    public ResourceLocation getTextureLocation(EntityAnuDead entity) {
        return TEXTURE;
    }
}
