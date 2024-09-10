package fossilsarcheology.client.render.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import fossilsarcheology.Revival;
import fossilsarcheology.client.model.ModelAnuTotem;
import fossilsarcheology.client.render.entity.layer.LayerAnuStatueGlow;
import fossilsarcheology.client.render.entity.layer.LayerAnuStatueOverlay;
import fossilsarcheology.server.entity.utility.EntityAnuStatue;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.resources.ResourceLocation;
import org.joml.AxisAngle4f;
import org.joml.Quaternionf;
import org.lwjgl.opengl.GL11;

public class RenderAnuStatue extends LivingEntityRenderer<EntityAnuStatue, ModelAnuTotem> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/model/anu_statue.png");

    public RenderAnuStatue(EntityRendererProvider.Context ctx) {
        super(ctx, new ModelAnuTotem(), 0.5F);
        this.addLayer(new LayerAnuStatueGlow(this));
        this.addLayer(new LayerAnuStatueOverlay(this));
    }

    @Override
    protected void setupRotations(EntityAnuStatue entity, PoseStack poseStack, float bob, float yBodyRot, float partialTick, float scale) {
        poseStack.mulPose(new Quaternionf(new AxisAngle4f(entity.tickCount * entity.tickCount * 0.15f, 0, 1, 0)));
    }

    @Override
    public ResourceLocation getTextureLocation(EntityAnuStatue entity) {
        return TEXTURE;
    }
}
