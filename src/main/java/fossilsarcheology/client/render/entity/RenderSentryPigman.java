package fossilsarcheology.client.render.entity;

import fossilsarcheology.Revival;
import fossilsarcheology.server.entity.monster.EntitySentryPigman;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.ZombieModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.client.renderer.entity.layers.ItemInHandLayer;
import net.minecraft.resources.ResourceLocation;

@Environment(EnvType.CLIENT)
public class RenderSentryPigman extends HumanoidMobRenderer<EntitySentryPigman, ZombieModel<EntitySentryPigman>> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/model/sentry_pigman.png");
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(TEXTURE, "main");

    public RenderSentryPigman(EntityRendererProvider.Context renderManagerIn) {
        super(renderManagerIn, new ZombieModel<>(renderManagerIn.bakeLayer(LAYER)), 0.5F);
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
