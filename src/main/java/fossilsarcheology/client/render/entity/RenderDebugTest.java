package fossilsarcheology.client.render.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import fossilsarcheology.Revival;
import fossilsarcheology.client.model.ModelDebugTest;
import fossilsarcheology.client.render.obj.AdvancedModelLoader;
import fossilsarcheology.client.render.obj.IModelCustom;
import fossilsarcheology.server.entity.utility.EntityDebugTest;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import org.lwjgl.opengl.GL11;

public class RenderDebugTest extends LivingEntityRenderer<EntityDebugTest, ModelDebugTest> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/model/debug/debugtest.png");
    private static final IModelCustom MODEL = AdvancedModelLoader.loadModel(ResourceLocation.fromNamespaceAndPath(Revival.MODID, "models/debug/debugtest.obj"));

    public RenderDebugTest(EntityRendererProvider.Context ctx) {
        super(ctx, new ModelDebugTest(), 0.9F);
    }

    @Override
    public ResourceLocation getTextureLocation(EntityDebugTest entity) {
        return TEXTURE;
    }

    @Override
    public void render(EntityDebugTest entity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        float bob = (Mth.sin(Minecraft.getInstance().player.tickCount * 0.1F) * 1 * 0.05F - 1 * 0.05F);
        GL11.glRotatef(180, 1, 0, 0);
        GL11.glTranslatef(0, -1F, 0);
        GL11.glTranslatef(0, bob, 0);
        GL11.glDisable(GL11.GL_LIGHTING);
        MODEL.renderAll();
        GL11.glEnable(GL11.GL_LIGHTING);

    }
}
