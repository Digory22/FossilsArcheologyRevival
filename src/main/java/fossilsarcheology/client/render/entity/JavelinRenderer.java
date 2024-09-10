package fossilsarcheology.client.render.entity;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import fossilsarcheology.Revival;
import fossilsarcheology.server.entity.projectile.AncientJavelinEntity;
import fossilsarcheology.server.entity.projectile.JavelinEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import org.joml.AxisAngle4f;
import org.joml.Quaternionf;

public class JavelinRenderer extends EntityRenderer<JavelinEntity> {
    public static final ResourceLocation ANCIENT_JAVELIN = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/entities/ancient_javelin.png");
    public static final ResourceLocation DIAMOND_JAVELIN = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/entities/diamond_javelin.png");
    public static final ResourceLocation GOLD_JAVELIN = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/entities/gold_javelin.png");
    public static final ResourceLocation IRON_JAVELIN = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/entities/iron_javelin.png");
    public static final ResourceLocation STONE_JAVELIN = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/entities/stone_javelin.png");
    public static final ResourceLocation WOODEN_JAVELIN = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/entities/wooden_javelin.png");

    public JavelinRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public void render(JavelinEntity entity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight) {
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);

        var buffer = bufferSource.getBuffer(RenderType.crumbling(getTextureLocation(entity)));

        float shake = (float) entity.shakeTime - partialTicks;
        if (shake > 0.0F) {
            poseStack.mulPose(new Quaternionf(new AxisAngle4f(-Mth.sin(shake * 3.0F) * shake, 0.0F, 0.0F, 1.0F)));
        }
        poseStack.mulPose(new Quaternionf(new AxisAngle4f(45.0F, 1.0F, 0.0F, 0.0F)));
        poseStack.scale(0.1F, 0.1F, 0.1F);
        poseStack.translate(-4.0F, 0.0F, 0.0F);

        // pos color uv0 uv2 normal
        buffer.addVertex(-7.0f, -2.0f, -2.0f).setColor(16777215).setUv(0.0f, 0.15625f).setUv2(0, 0).setNormal(0.05625F, 0.0F, 0.0F);
        buffer.addVertex(-7.0f, -2.0f, 2.0f).setColor(16777215).setUv(0.15625f, 0.15625f).setUv2(0, 0).setNormal(0.05625F, 0.0F, 0.0F);
        buffer.addVertex(-7.0f, 2.0f, 2.0f).setColor(16777215).setUv(0.15625f, 0.3125f).setUv2(0, 0).setNormal(0.05625F, 0.0F, 0.0F);
        buffer.addVertex(-7.0f, 2.0f, -2.0f).setColor(16777215).setUv(0.0f, 0.3125f).setUv2(0, 0).setNormal(0.05625F, 0.0F, 0.0F);

        buffer.addVertex(-7.0f, 2.0f, -2.0f).setColor(16777215).setUv(0.0f, 0.15625f).setUv2(0, 0).setNormal(-0.05625F, 0.0F, 0.0F);
        buffer.addVertex(-7.0f, 2.0f, 2.0f).setColor(16777215).setUv(0.15625f, 0.15625f).setUv2(0, 0).setNormal(-0.05625F, 0.0F, 0.0F);
        buffer.addVertex(-7.0f, -2.0f, 2.0f).setColor(16777215).setUv(0.15625f, 0.3125f).setUv2(0, 0).setNormal(-0.05625F, 0.0F, 0.0F);
        buffer.addVertex(-7.0f, -2.0f, -2.0f).setColor(16777215).setUv(0.0f, 0.3125f).setUv2(0, 0).setNormal(-0.05625F, 0.0F, 0.0F);

        for (int i = 0; i < 4; ++i) {
            poseStack.mulPose(new Quaternionf(new AxisAngle4f(90.0F, 1.0F, 0.0F, 0.0F)));

            buffer.addVertex(-8.0f, -2.0f, 0.0f).setColor(16777215).setUv(0.0f, 0.0f).setUv2(0, 0).setNormal(0.0F, 0.0F, 0.05625F);
            buffer.addVertex(8.0f, -2.0f, 0.0f).setColor(16777215).setUv(0.5f, 0.0f).setUv2(0, 0).setNormal(0.0F, 0.0F, 0.05625F);
            buffer.addVertex(8.0f, 2.0f, 0.0f).setColor(16777215).setUv(0.5f, 0.15625f).setUv2(0, 0).setNormal(0.0F, 0.0F, 0.05625F);
            buffer.addVertex(-8.0f, 2.0f, 0.0f).setColor(16777215).setUv(0.0f, 0.15625f).setUv2(0, 0).setNormal(0.0F, 0.0F, 0.05625F);
        }

        poseStack.popPose();
        super.render(entity, entityYaw, partialTicks, poseStack, bufferSource, packedLight);
    }

    @Override
    public ResourceLocation getTextureLocation(JavelinEntity entity) {
        if (entity instanceof AncientJavelinEntity) {
            return ANCIENT_JAVELIN;
        } else {
            switch (entity.material) {
                case WOOD:
                    return WOODEN_JAVELIN;
                case STONE:
                    return STONE_JAVELIN;
                case IRON:
                    return IRON_JAVELIN;
                case GOLD:
                    return GOLD_JAVELIN;
                case DIAMOND:
                    return DIAMOND_JAVELIN;
            }
        }
        return null;
    }
}