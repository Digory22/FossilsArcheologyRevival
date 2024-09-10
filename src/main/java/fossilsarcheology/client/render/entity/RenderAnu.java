package fossilsarcheology.client.render.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import fossilsarcheology.Revival;
import fossilsarcheology.client.model.ModelPigBoss;
import fossilsarcheology.client.render.entity.layer.LayerAnuGlow;
import fossilsarcheology.server.entity.monster.EntityAnu;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.layers.ItemInHandLayer;
import net.minecraft.resources.ResourceLocation;
import org.joml.AxisAngle4f;
import org.joml.Quaternionf;

public class RenderAnu extends LivingEntityRenderer<EntityAnu, ModelPigBoss> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/model/anu.png");

    public RenderAnu(EntityRendererProvider.Context context) {
        super(context, new ModelPigBoss(), 0.5f);
        this.addLayer(new ItemInHandLayer<>(this, context.getItemInHandRenderer()));
        this.addLayer(new LayerAnuGlow(this));
    }

    @Override
    public ResourceLocation getTextureLocation(EntityAnu entity) {
        return TEXTURE;
    }

    @Override
    protected void setupRotations(EntityAnu entity, PoseStack poseStack, float bob, float yBodyRot, float partialTick, float scale) {
        if (entity.getAttackMode() == 1) {
            poseStack.mulPose(new Quaternionf(new AxisAngle4f(35, 1, 0, 0)));
        }
    }
}
