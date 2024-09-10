package fossilsarcheology.client.render.entity;

import fossilsarcheology.Revival;
import fossilsarcheology.client.model.ModelToyScratchingPost;
import fossilsarcheology.server.entity.utility.EntityToyScratchingPost;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.resources.ResourceLocation;

public class RenderToyScratchingPost extends LivingEntityRenderer<EntityToyScratchingPost, ModelToyScratchingPost> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/model/toy/scratching_post.png");

    public RenderToyScratchingPost(EntityRendererProvider.Context manager) {
        super(manager, new ModelToyScratchingPost(), 0.4F);
    }

    @Override
    public ResourceLocation getTextureLocation(EntityToyScratchingPost entity) {
        return TEXTURE;
    }
}
