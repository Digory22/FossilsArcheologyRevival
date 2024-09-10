package fossilsarcheology.client.render.entity;

import com.google.common.collect.Maps;
import com.mojang.blaze3d.vertex.PoseStack;
import fossilsarcheology.server.entity.prehistoric.EntityMeganeura;
import fossilsarcheology.server.entity.prehistoric.EntityPrehistoric;
import fossilsarcheology.server.entity.prehistoric.EntityPrehistoricSwimming;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.Model;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import org.joml.AxisAngle4f;
import org.joml.Quaternionf;

import java.util.Map;

public class RenderMeganeura extends RenderPrehistoric<EntityMeganeura> {
    public RenderMeganeura(EntityRendererProvider.Context ctx, EntityModel<EntityMeganeura> model) {
        super(ctx, model);
    }

    @Override
    protected void setupRotations(EntityMeganeura Mob, PoseStack poseStack, float bob, float yBodyRot, float partialTick, float scale) {
        super.setupRotations(Mob, poseStack, bob, yBodyRot, partialTick, scale);

        switch (Mob.getAttachmentFacing()) {
            case DOWN:
            default:
                break;
            case EAST:
                poseStack.translate(0.25F, 0.5F, 0.0F);
                poseStack.mulPose(new Quaternionf(new AxisAngle4f(90.0F, 1.0F, 0.0F, 0.0F)));
                poseStack.mulPose(new Quaternionf(new AxisAngle4f(90.0F, 0.0F, 0.0F, 1.0F)));
                break;
            case WEST:
                poseStack.translate(-0.25F, 0.5F, 0.0F);
                poseStack.mulPose(new Quaternionf(new AxisAngle4f(90.0F, 1.0F, 0.0F, 0.0F)));
                poseStack.mulPose(new Quaternionf(new AxisAngle4f(-90.0F, 0.0F, 0.0F, 1.0F)));
                break;
            case NORTH:
                poseStack.translate(0.0F, 0.5F, -0.25F);
                poseStack.mulPose(new Quaternionf(new AxisAngle4f(90.0F, 1.0F, 0.0F, 0.0F)));
                break;
            case SOUTH:
                poseStack.translate(0.0F, 0.5F, 0.25F);
                poseStack.mulPose(new Quaternionf(new AxisAngle4f(90.0F, 1.0F, 0.0F, 0.0F)));
                poseStack.mulPose(new Quaternionf(new AxisAngle4f(180.0F, 0.0F, 0.0F, 1.0F)));
                break;
            case UP:
                poseStack.translate(0.0F, 0.5F, 0.0F);
                poseStack.mulPose(new Quaternionf(new AxisAngle4f(180.0F, 1.0F, 0.0F, 0.0F)));
        }
    }

}
