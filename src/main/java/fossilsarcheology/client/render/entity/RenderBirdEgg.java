package fossilsarcheology.client.render.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import fossilsarcheology.server.entity.projectile.EntityBirdEgg;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

@Environment(EnvType.CLIENT)
public class RenderBirdEgg extends EntityRenderer<EntityBirdEgg> {
    private final ItemRenderer itemRenderer;

    public RenderBirdEgg(EntityRendererProvider.Context ctx) {
        super(ctx);
        this.itemRenderer = ctx.getItemRenderer();
    }

    @Override
    public void render(EntityBirdEgg entity, float entityYaw, float partialTick, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight) {
        if (entity.getEnumType().birdEggItem != null)
            this.itemRenderer.renderStatic(new ItemStack(entity.getEnumType().birdEggItem), ItemDisplayContext.GROUND, packedLight, OverlayTexture.NO_OVERLAY, poseStack, bufferSource, entity.level(), 0);

        super.render(entity, entityYaw, partialTick, poseStack, bufferSource, packedLight);
    }

    @Override
    public ResourceLocation getTextureLocation(EntityBirdEgg entity) {
        return TextureAtlas.LOCATION_BLOCKS;
    }
}
