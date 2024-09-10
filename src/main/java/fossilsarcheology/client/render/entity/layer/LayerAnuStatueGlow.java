package fossilsarcheology.client.render.entity.layer;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import fossilsarcheology.client.model.ModelAnuTotem;
import fossilsarcheology.server.entity.utility.EntityAnuStatue;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.util.RandomSource;
import org.joml.AxisAngle4f;
import org.joml.Quaternionf;

public class LayerAnuStatueGlow extends RenderLayer<EntityAnuStatue, ModelAnuTotem> {
    public LayerAnuStatueGlow(RenderLayerParent<EntityAnuStatue, ModelAnuTotem> renderer) {
        super(renderer);
    }

    public void render(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, EntityAnuStatue anu, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
        var bufferBuilder = bufferSource.getBuffer(RenderType.dragonRays());
        
        float f = ((float) anu.tickCount + partialTicks) / 200.0F;
        float f1 = 0.0F;

        if (f > 0.8F) {
            f1 = (f - 0.8F) / 0.2F;
        }

        RandomSource random = RandomSource.create(432L);
        RenderSystem.enableBlend();
        RenderSystem.blendFunc(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE);
        RenderSystem.enableCull();
        RenderSystem.depthMask(false);
        poseStack.pushPose();
        for (int i = 0; (float) i < (f + f * f) / 2.0F * 60.0F; ++i) {
            poseStack.mulPose(new Quaternionf(new AxisAngle4f(random.nextFloat() * 360.0F, 1.0F, 0.0F, 0.0F)));
            poseStack.mulPose(new Quaternionf(new AxisAngle4f(random.nextFloat() * 360.0F, 0.0F, 1.0F, 0.0F)));
            poseStack.mulPose(new Quaternionf(new AxisAngle4f(random.nextFloat() * 360.0F, 0.0F, 0.0F, 1.0F)));
            poseStack.mulPose(new Quaternionf(new AxisAngle4f(random.nextFloat() * 360.0F, 1.0F, 0.0F, 0.0F)));
            poseStack.mulPose(new Quaternionf(new AxisAngle4f(random.nextFloat() * 360.0F, 0.0F, 1.0F, 0.0F)));
            poseStack.mulPose(new Quaternionf(new AxisAngle4f(random.nextFloat() * 360.0F + f * 90.0F, 0.0F, 0.0F, 1.0F)));
            float f2 = random.nextFloat() * 20.0F + 5.0F + f1 * 10.0F;
            float f3 = random.nextFloat() * 2.0F + 1.0F + f1 * 2.0F;
            bufferBuilder.addVertex(0.0f, 0.0f, 0.0f).setColor(66, 0, 176, (int) (255.0F * (1.0F - f1)));
            bufferBuilder.addVertex(-0.866f * f3, f2, -0.5F * f3).setColor(255, 0, 0, 0);
            bufferBuilder.addVertex(0.866f * f3, f2, -0.5F * f3).setColor(255, 0, 0, 0);
            bufferBuilder.addVertex(0.0f, f2, f3).setColor(255, 0, 0, 0);
            bufferBuilder.addVertex(-0.866f * f3, f2, -0.5F * f3).setColor(255, 0, 0, 0);

        }

        poseStack.popPose();
        RenderSystem.depthMask(true);
        RenderSystem.disableCull();
        RenderSystem.disableBlend();
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
    }

    public boolean shouldCombineTextures() {
        return false;
    }
}