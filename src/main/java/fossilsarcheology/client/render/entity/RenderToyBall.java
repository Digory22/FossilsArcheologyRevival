package fossilsarcheology.client.render.entity;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import fossilsarcheology.Revival;
import fossilsarcheology.client.model.ModelToyBall;
import fossilsarcheology.server.entity.utility.EntityToyBall;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.resources.ResourceLocation;

public class RenderToyBall extends LivingEntityRenderer<EntityToyBall, ModelToyBall> {

    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/model/toy/ball.png");

    private static final float[][] COLORS = new float[][]{
            {1.0F, 1.0F, 1.0F},
            {0.85F, 0.5F, 0.2F},
            {0.7F, 0.3F, 0.85F},
            {0.4F, 0.6F, 0.85F},
            {0.9F, 0.9F, 0.2F},
            {0.5F, 0.8F, 0.1F},
            {0.95F, 0.5F, 0.65F},
            {0.3F, 0.3F, 0.3F},
            {0.6F, 0.6F, 0.6F},
            {0.3F, 0.5F, 0.6F},
            {0.5F, 0.25F, 0.7F},
            {0.2F, 0.3F, 0.7F},
            {0.4F, 0.3F, 0.2F},
            {0.4F, 0.5F, 0.2F},
            {0.6F, 0.2F, 0.2F},
            {0.1F, 0.1F, 0.1F}
    };

    public RenderToyBall(EntityRendererProvider.Context manager) {
        super(manager, new ModelToyBall(), 0.3F);
    }

    @Override
    protected void setupRotations(EntityToyBall ball, PoseStack poseStack, float bob, float yBodyRot, float partialTick, float scale) {
        int color = ~ball.getColor() & 15;
        RenderSystem.setShaderColor(COLORS[color][0], COLORS[color][1], COLORS[color][2], 1f);
    }

    @Override
    public void render(EntityToyBall entity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
        RenderSystem.setShaderColor(1f, 1f, 1f, 1f);
    }

    @Override
    public ResourceLocation getTextureLocation(EntityToyBall entity) {
        return TEXTURE;
    }
}
