package fossilsarcheology.client.render.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import fossilsarcheology.Revival;
import fossilsarcheology.client.model.ModelDebugTest;
import fossilsarcheology.client.model.ModelWorseDebugTest;
import fossilsarcheology.server.entity.EntityFishBase;
import fossilsarcheology.server.entity.utility.EntityToyTetheredLog;
import fossilsarcheology.server.entity.utility.EntityWorseDebugTest;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.resources.ResourceLocation;

public class RenderWorseDebugTest extends LivingEntityRenderer<EntityWorseDebugTest, ModelWorseDebugTest> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/model/debug/debugtest_2.png");

    public RenderWorseDebugTest(EntityRendererProvider.Context manager) {
        super(manager, new ModelWorseDebugTest(), 0.7F);
    }

    @Override
    protected void setupRotations(EntityWorseDebugTest entity, PoseStack poseStack, float bob, float yBodyRot, float partialTick, float scale) {
        poseStack.scale(1.5f, 1.5f, 1.5f);
    }


    @Override
    public ResourceLocation getTextureLocation(EntityWorseDebugTest entity) {
        return TEXTURE;
    }
}
