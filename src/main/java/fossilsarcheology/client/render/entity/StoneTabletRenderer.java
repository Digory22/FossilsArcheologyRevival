package fossilsarcheology.client.render.entity;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import fossilsarcheology.Revival;
import fossilsarcheology.server.entity.StoneTabletEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import org.lwjgl.opengl.GL11;

public class StoneTabletRenderer extends EntityRenderer<StoneTabletEntity> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/entities/stone_tablet.png");

    public StoneTabletRenderer(EntityRendererProvider.Context renderManager) {
        super(renderManager);
    }

    private void renderTablet(StoneTabletEntity entity, int width, int height, int textureU, int textureV, PoseStack poseStack, VertexConsumer builder) {
        float xOffset = -width / 2.0F;
        float yOffset = -height / 2.0F;
        for (int blockX = 0; blockX < width / 16; ++blockX) {
            for (int blockZ = 0; blockZ < height / 16; ++blockZ) {
                float maxX = xOffset + ((blockX + 1) * 16);
                float minX = xOffset + (blockX * 16);
                float maxY = yOffset + ((blockZ + 1) * 16);
                float minY = yOffset + (blockZ * 16);
                var light = this.setLightmap(entity, (maxX + minX) / 2.0F, (maxY + minY) / 2.0F);
                float minTexX = (textureU + width - blockX * 16) / 256.0F;
                float maxTexX = (textureU + width - (blockX + 1) * 16) / 256.0F;
                float minTexY = (textureV + height - blockZ * 16) / 256.0F;
                float maxTexY = (textureV + height - (blockZ + 1) * 16) / 256.0F;
                
                builder.addVertex(maxX, minY, -0.5f).setColor(1f, 1f, 1f, 1f).setUv(maxTexX, minTexY).setLight(light).setNormal(0.0F, 0.0F, -1.0F);
                builder.addVertex(minX, minY, -0.5f).setColor(1f, 1f, 1f, 1f).setUv(minTexX, minTexY).setLight(light).setNormal(0.0F, 0.0F, -1.0F);
                builder.addVertex(minX, maxY, -0.5f).setColor(1f, 1f, 1f, 1f).setUv(minTexX, maxTexY).setLight(light).setNormal(0.0F, 0.0F, -1.0F);
                builder.addVertex(maxX, maxY, -0.5f).setColor(1f, 1f, 1f, 1f).setUv(maxTexX, maxTexY).setLight(light).setNormal(0.0F, 0.0F, -1.0F);
                builder.addVertex(maxX, maxY, 0.5f).setColor(1f, 1f, 1f, 1f).setUv(0.75f, 0.0f).setLight(light).setNormal(0.0F, 0.0F, 1.0F);
                builder.addVertex(minX, maxY, 0.5f).setColor(1f, 1f, 1f, 1f).setUv(0.8125f, 0.0f).setLight(light).setNormal(0.0F, 0.0F, 1.0F);
                builder.addVertex(minX, minY, 0.5f).setColor(1f, 1f, 1f, 1f).setUv(0.8125f, 0.0625f).setLight(light).setNormal(0.0F, 0.0F, 1.0F);
                builder.addVertex(maxX, minY, 0.5f).setColor(1f, 1f, 1f, 1f).setUv(0.75f, 0.0625f).setLight(light).setNormal(0.0F, 0.0F, 1.0F);
                builder.addVertex(maxX, maxY, -0.5f).setColor(1f, 1f, 1f, 1f).setUv(0.75f, 0.001953125f).setLight(light).setNormal(0.0F, 1.0F, 0.0F);
                builder.addVertex(minX, maxY, -0.5f).setColor(1f, 1f, 1f, 1f).setUv(0.8125f, 0.001953125f).setLight(light).setNormal(0.0F, 1.0F, 0.0F);
                builder.addVertex(minX, maxY, 0.5f).setColor(1f, 1f, 1f, 1f).setUv(0.8125f, 0.001953125f).setLight(light).setNormal(0.0F, 1.0F, 0.0F);
                builder.addVertex(maxX, maxY, 0.5f).setColor(1f, 1f, 1f, 1f).setUv(0.75f, 0.001953125f).setLight(light).setNormal(0.0F, 1.0F, 0.0F);
                builder.addVertex(maxX, minY, 0.5f).setColor(1f, 1f, 1f, 1f).setUv(0.75f, 0.001953125f).setLight(light).setNormal(0.0F, -1.0F, 0.0F);
                builder.addVertex(minX, minY, 0.5f).setColor(1f, 1f, 1f, 1f).setUv(0.8125f, 0.001953125f).setLight(light).setNormal(0.0F, -1.0F, 0.0F);
                builder.addVertex(minX, minY, -0.5f).setColor(1f, 1f, 1f, 1f).setUv(0.8125f, 0.001953125f).setLight(light).setNormal(0.0F, -1.0F, 0.0F);
                builder.addVertex(maxX, minY, -0.5f).setColor(1f, 1f, 1f, 1f).setUv(0.75f, 0.001953125f).setLight(light).setNormal(0.0F, -1.0F, 0.0F);
                builder.addVertex(maxX, maxY, 0.5f).setColor(1f, 1f, 1f, 1f).setUv(0.751953125f, 0.0f).setLight(light).setNormal(-1.0F, 0.0F, 0.0F);
                builder.addVertex(maxX, minY, 0.5f).setColor(1f, 1f, 1f, 1f).setUv(0.751953125f, 0.0625f).setLight(light).setNormal(-1.0F, 0.0F, 0.0F);
                builder.addVertex(maxX, minY, -0.5f).setColor(1f, 1f, 1f, 1f).setUv(0.751953125f, 0.0625f).setLight(light).setNormal(-1.0F, 0.0F, 0.0F);
                builder.addVertex(maxX, maxY, -0.5f).setColor(1f, 1f, 1f, 1f).setUv(0.751953125f, 0.0f).setLight(light).setNormal(-1.0F, 0.0F, 0.0F);
                builder.addVertex(minX, maxY, -0.5f).setColor(1f, 1f, 1f, 1f).setUv(0.751953125f, 0.0f).setLight(light).setNormal(1.0F, 0.0F, 0.0F);
                builder.addVertex(minX, minY, -0.5f).setColor(1f, 1f, 1f, 1f).setUv(0.751953125f, 0.0625f).setLight(light).setNormal(1.0F, 0.0F, 0.0F);
                builder.addVertex(minX, minY, 0.5f).setColor(1f, 1f, 1f, 1f).setUv(0.751953125f, 0.0625f).setLight(light).setNormal(1.0F, 0.0F, 0.0F);
                builder.addVertex(minX, maxY, 0.5f).setColor(1f, 1f, 1f, 1f).setUv(0.751953125f, 0.0f).setLight(light).setNormal(1.0F, 0.0F, 0.0F);
            }
        }
    }

    private int setLightmap(StoneTabletEntity entity, float centerX, float centerY) {
        int x = Mth.floor(entity.xo);
        int y = Mth.floor(entity.yo + (centerY / 16.0F));
        int z = Mth.floor(entity.zo);
        Direction facing = entity.getDirection();
        if (facing == Direction.NORTH) {
            x = Mth.floor(entity.xo + (centerX / 16.0F));
        } else if (facing == Direction.WEST) {
            z = Mth.floor(entity.zo - (centerX / 16.0F));
        } else if (facing == Direction.SOUTH) {
            x = Mth.floor(entity.xo - (centerX / 16.0F));
        } else if (facing == Direction.EAST) {
            z = Mth.floor(entity.zo + (centerX / 16.0F));
        }

        int combinedLight = entity.level().getLightEngine().getRawBrightness(new BlockPos(x, y, z), 0);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1f);

        return combinedLight;
    }

    @Override
    public void render(StoneTabletEntity entity, float entityYaw, float partialTick, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight) {
        poseStack.pushPose();
        var variant = entity.variant;
        poseStack.scale(0.0625f, 0.0625f, 0.0625f);

        this.renderTablet(entity, variant.sizeX, variant.sizeY, variant.offsetX, variant.offsetY, poseStack, bufferSource.getBuffer(RenderType.crumbling(TEXTURE)));

        poseStack.popPose();
        super.render(entity, entityYaw, partialTick, poseStack, bufferSource, packedLight);
    }

    @Override
    public ResourceLocation getTextureLocation(StoneTabletEntity entity) {
        return TEXTURE;
    }
}
