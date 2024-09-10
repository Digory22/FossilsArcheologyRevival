package fossilsarcheology.client.render.entity.layer;

import com.mojang.blaze3d.vertex.PoseStack;
import fossilsarcheology.Revival;
import fossilsarcheology.client.model.ModelPigBoss;
import fossilsarcheology.client.render.entity.RenderAnu;
import fossilsarcheology.server.entity.monster.EntityAnu;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;

@Environment(EnvType.CLIENT)
public class LayerAnuGlow extends RenderLayer<EntityAnu, ModelPigBoss> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/model/anu_overlay.png");

    public LayerAnuGlow(RenderAnu anu) {
        super(anu);
    }

    @Override
    public void render(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, EntityAnu livingEntity, float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
        poseStack.pushPose();
        this.getParentModel().renderToBuffer(poseStack, bufferSource.getBuffer(RenderType.entityTranslucent(TEXTURE)), 16777215, OverlayTexture.NO_OVERLAY, 16777215);
        poseStack.popPose();
    }

    @Override
    protected ResourceLocation getTextureLocation(EntityAnu entity) {
        return TEXTURE;
    }
}
