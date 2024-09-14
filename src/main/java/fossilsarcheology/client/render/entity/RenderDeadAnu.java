package fossilsarcheology.client.render.entity;

import fossilsarcheology.Revival;
import fossilsarcheology.client.model.ModelDeadAnu;
import fossilsarcheology.server.entity.utility.EntityAnuDead;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

@Environment(EnvType.CLIENT)
public class RenderDeadAnu extends MobRenderer<EntityAnuDead, ModelDeadAnu> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/model/anu.png");

    public RenderDeadAnu(EntityRendererProvider.Context render, ModelDeadAnu model, float shadowSize) {
        super(render, model, shadowSize);
    }

    @Override
    public ResourceLocation getTextureLocation(EntityAnuDead entity) {
        return TEXTURE;
    }
}
