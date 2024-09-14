package fossilsarcheology.client.render.entity;

import com.google.common.collect.Maps;
import com.mojang.blaze3d.vertex.PoseStack;
import fossilsarcheology.server.entity.prehistoric.EntityPrehistoric;
import fossilsarcheology.server.entity.prehistoric.EntityPrehistoricSwimming;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import org.joml.Quaternionf;

import java.util.Map;

public class RenderPrehistoric<T extends EntityPrehistoric> extends MobRenderer<T, EntityModel<T>> {

    private static final Map<String, ResourceLocation> LAYERED_LOCATION_CACHE = Maps.newHashMap();

    public RenderPrehistoric(EntityRendererProvider.Context ctx, EntityModel<T> model) {
        super(ctx, model, 0.3F);
    }

    @Override
    public ResourceLocation getTextureLocation(EntityPrehistoric entity) {
        String s = entity.getTexture();
        ResourceLocation resourcelocation = LAYERED_LOCATION_CACHE.get(s);
        if (resourcelocation == null) {
            resourcelocation = ResourceLocation.parse(s);
            LAYERED_LOCATION_CACHE.put(s, resourcelocation);
        }
        return resourcelocation;
    }

    @Override
    protected void setupRotations(T entity, PoseStack poseStack, float bob, float yBodyRot, float partialTick, float scale) {
        float xRot = 0;
        if(entity instanceof EntityPrehistoricSwimming){
            EntityPrehistoricSwimming aquatic = (EntityPrehistoricSwimming)entity;
            xRot = aquatic.prevBreachPitch + (aquatic.getBreachPitch() - aquatic.prevBreachPitch) * scale;
            poseStack.mulPose(new Quaternionf().rotateXYZ(xRot * Mth.DEG_TO_RAD, 0f, 0f));
        }

        super.setupRotations(entity, poseStack, bob, yBodyRot, partialTick, scale);
    }

    @Override
    protected void scale(T entity, PoseStack poseStack, float partialTickTime) {
        float scale2 = entity.getGender() == 1 ? entity.getMaleSize() * entity.getAgeScale() : 1 * entity.getAgeScale();
        poseStack.scale(scale2, scale2, scale2);
    }

    @Override
    protected float getShadowRadius(T entity) {
        return entity.getActualWidth() * 0.45f;
    }

    @Override
    protected float getFlipDegrees(EntityPrehistoric entity) {
        return entity.getDeathRotation();
    }


}
