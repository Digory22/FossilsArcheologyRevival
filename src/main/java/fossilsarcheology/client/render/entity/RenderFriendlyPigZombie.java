package fossilsarcheology.client.render.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import fossilsarcheology.client.model.ModelFriendlyPigZombie;
import fossilsarcheology.server.entity.monster.EntityFriendlyPigZombie;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.ZombieModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.client.renderer.entity.layers.ItemInHandLayer;
import net.minecraft.resources.ResourceLocation;

public class RenderFriendlyPigZombie extends LivingEntityRenderer<EntityFriendlyPigZombie, ModelFriendlyPigZombie> {

    private static final ResourceLocation ZOMBIE_PIGMAN_TEXTURE = ResourceLocation.parse("textures/entity/zombie_pigman.png");

    public RenderFriendlyPigZombie(ModelFriendlyPigZombie model, EntityRendererProvider.Context renderer) {
        super(renderer, model, 0.5F);
        this.addLayer(new ItemInHandLayer<>(this, renderer.getItemInHandRenderer()));
        // TODO: armor
        /*this.addLayer(new HumanoidArmorLayer<EntityFriendlyPigZombie, ModelFriendlyPigZombie, ModelFriendlyPigZombie>(this, new ZombieModel<>()) {
            @Override
            protected void initArmor() {
                this.modelLeggings = new ModelZombie(0.5F, true);
                this.modelArmor = new ModelZombie(1.0F, true);
            }
        });*/
    }

    @Override
    protected void setupRotations(EntityFriendlyPigZombie entity, PoseStack poseStack, float bob, float yBodyRot, float partialTick, float scale) {
        if (entity.isInSittingPose()) {
            poseStack.translate(0f, entity.isBaby() ? 0.2f : 0.4f, 0f);
        }
    }

    @Override
    public ResourceLocation getTextureLocation(EntityFriendlyPigZombie entity) {
        return ZOMBIE_PIGMAN_TEXTURE;
    }


}
