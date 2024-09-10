package fossilsarcheology.client.render.entity;

import fossilsarcheology.Revival;
import fossilsarcheology.client.model.ModelToyTetheredLog;
import fossilsarcheology.server.entity.utility.EntityToyTetheredLog;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.resources.ResourceLocation;

public class RenderToyTetheredLog extends LivingEntityRenderer<EntityToyTetheredLog, ModelToyTetheredLog> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/model/toy/log_swing.png");

    public RenderToyTetheredLog(EntityRendererProvider.Context manager) {
        super(manager, new ModelToyTetheredLog(), 0.4F);
    }

    @Override
    public ResourceLocation getTextureLocation(EntityToyTetheredLog entity) {
        return TEXTURE;
    }
}
