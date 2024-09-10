package fossilsarcheology.client.render.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import fossilsarcheology.Revival;
import fossilsarcheology.client.model.ModelTarSlime;
import fossilsarcheology.server.entity.monster.EntityTarSlime;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.SlimeRenderer;
import net.minecraft.client.renderer.entity.layers.SlimeOuterLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.monster.Slime;

public class RenderTarSlime extends MobRenderer<EntityTarSlime, ModelTarSlime> {

    public RenderTarSlime(EntityRendererProvider.Context rendermanager) {
        super(rendermanager, new ModelTarSlime(16), 0.25f);
        this.addLayer(new SlimeOuterLayer(this, rendermanager.getModelSet()));
    }

    public void render(EntityTarSlime entity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        this.shadowRadius = 0.25F * (float)entity.getSize();
        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
    }

    protected void scale(EntityTarSlime livingEntity, PoseStack poseStack, float partialTickTime) {
        float f = 0.999F;
        poseStack.scale(0.999F, 0.999F, 0.999F);
        poseStack.translate(0.0F, 0.001F, 0.0F);
        float g = (float)livingEntity.getSize();
        float h = Mth.lerp(partialTickTime, livingEntity.oSquish, livingEntity.squish) / (g * 0.5F + 1.0F);
        float i = 1.0F / (h + 1.0F);
        poseStack.scale(i * g, 1.0F / i * g, i * g);
    }

    @Override
    public ResourceLocation getTextureLocation(EntityTarSlime entity) {
        return ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/model/tar_slime.png");
    }
}
