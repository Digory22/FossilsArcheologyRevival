package fossilsarcheology.client.render.entity;

import fossilsarcheology.Revival;
import fossilsarcheology.server.entity.monster.EntitySentryPigman;
import net.minecraft.client.model.ZombieModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.ZombieRenderer;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.client.renderer.entity.layers.ItemInHandLayer;
import net.minecraft.resources.ResourceLocation;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class RenderSentryPigman extends HumanoidMobRenderer<EntitySentryPigman, ZombieModel<EntitySentryPigman>> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/model/sentry_pigman.png");

    public RenderSentryPigman(EntityRendererProvider.Context renderManagerIn) {
        super(renderManagerIn, new ZombieModel<>(renderManagerIn.bakeLayer(new ModelLayerLocation(TEXTURE, "main"))), 0.5F);
        this.addLayer(new ItemInHandLayer<>(this, renderManagerIn.getItemInHandRenderer()));
        this.addLayer(new HumanoidArmorLayer<>(this,
            new ZombieModel<>(ZombieModel.createMesh(new CubeDeformation(0.5f), 0.0f).getRoot().bake(64, 64)),
            new ZombieModel<>(ZombieModel.createMesh(new CubeDeformation(1f), 0.0f).getRoot().bake(64, 64)),
            renderManagerIn.getModelManager()
        ));
    }

    @Override
    public ResourceLocation getTextureLocation(EntitySentryPigman mob) {
        return TEXTURE;
    }
}
