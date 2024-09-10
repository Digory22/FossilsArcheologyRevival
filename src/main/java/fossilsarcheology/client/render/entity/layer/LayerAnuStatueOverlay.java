package fossilsarcheology.client.render.entity.layer;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import fossilsarcheology.Revival;
import fossilsarcheology.client.model.ModelAnuTotem;
import fossilsarcheology.server.entity.utility.EntityAnuStatue;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;

@Environment(EnvType.CLIENT)
public class LayerAnuStatueOverlay extends RenderLayer<EntityAnuStatue, ModelAnuTotem> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/model/anu_statue_explosion.png");

    public LayerAnuStatueOverlay(LivingEntityRenderer<EntityAnuStatue, ModelAnuTotem> renderer) {
        super(renderer);
    }

    public void render(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, EntityAnuStatue anu, float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
        RenderSystem.enableBlend();
        RenderSystem.blendFunc(GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ONE);

        RenderSystem.depthMask(!anu.isInvisible());
        //OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, 61680.0F, 0.0F);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, anu.tickCount / 200F);
        this.getParentModel().renderToBuffer(poseStack, bufferSource.getBuffer(this.getParentModel().renderType(TEXTURE)), packedLight, OverlayTexture.NO_OVERLAY, 16777215);
        RenderSystem.depthMask(true);
        RenderSystem.disableBlend();
    }

    @Override
    protected ResourceLocation getTextureLocation(EntityAnuStatue entity) {
        return TEXTURE;
    }

    public boolean shouldCombineTextures() {
        return false;
    }
}