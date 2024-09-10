package fossilsarcheology.client.render.tile;

import com.mojang.blaze3d.vertex.PoseStack;
import fossilsarcheology.Revival;
import fossilsarcheology.client.model.ModelEmbryoGeneric;
import fossilsarcheology.client.model.ModelEmbryoPlant;
import fossilsarcheology.server.block.entity.TileEntityCultivate;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.resources.ResourceLocation;
import org.joml.AxisAngle4f;
import org.joml.Quaternionf;
import org.lwjgl.opengl.GL11;

public class TileEntityCultivateRender implements BlockEntityRenderer<TileEntityCultivate> {
    private static final ResourceLocation TEXTURE_EMBRYO_BASIC = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/blocks/cultivate/embryo_generic.png");
    private static final ResourceLocation TEXTURE_EMBRYO_LIMBLESS = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/blocks/cultivate/embryo_legless.png");
    private static final ResourceLocation TEXTURE_EMBRYO_INSECT = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/blocks/cultivate/embryo_insect.png");
    private static final ResourceLocation TEXTURE_EMBRYO_PLANT = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/blocks/cultivate/embryo_plant.png");
    private static final ResourceLocation TEXTURE_EMBRYO_SPORE = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/blocks/cultivate/embryo_spore.png");

    private final ModelEmbryoGeneric model;
    private final ModelEmbryoPlant modelPlant;

    public TileEntityCultivateRender() {
        this.model = new ModelEmbryoGeneric();
        this.modelPlant = new ModelEmbryoPlant();
    }

    public void render(TileEntityCultivate entity, float partialTicks, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, int packedOverlay) {
        float rot = Minecraft.getInstance().player.tickCount + partialTicks;
        float bob = (float) (Math.sin((Minecraft.getInstance().player.tickCount + partialTicks) * 0.03F) * 1 * 0.05F - 1 * 0.05F);
        poseStack.pushPose();
        if (entity.isActive) {
            if (entity.getDNAType() == 1) {
                poseStack.pushPose();
                poseStack.translate(0, 0.5F + bob, 0);
                poseStack.scale(0.5F, 0.5F, 0.5F);
                poseStack.mulPose(new Quaternionf(new AxisAngle4f(rot, 0, 9, 0)));
                this.model.renderToBuffer(poseStack, bufferSource.getBuffer(RenderType.entityCutout(TEXTURE_EMBRYO_LIMBLESS)), packedLight, packedOverlay, 16777215);
                poseStack.popPose();
            } else if (entity.getDNAType() == 2) {
                poseStack.pushPose();
                poseStack.translate(0, 0.5F + bob, 0);
                poseStack.scale(0.5F, 0.5F, 0.5F);
                poseStack.mulPose(new Quaternionf(new AxisAngle4f(rot, 0, 9, 0)));
                this.modelPlant.renderToBuffer(poseStack, bufferSource.getBuffer(RenderType.entityCutout(TEXTURE_EMBRYO_PLANT)), packedLight, packedOverlay, 16777215);
                poseStack.popPose();
            } else if (entity.getDNAType() == 3) {
                poseStack.pushPose();
                poseStack.translate(0, 0.5F + bob, 0);
                poseStack.scale(0.5F, 0.5F, 0.5F);
                poseStack.mulPose(new Quaternionf(new AxisAngle4f(rot, 0, 9, 0)));
                this.model.renderToBuffer(poseStack, bufferSource.getBuffer(RenderType.entityCutout(TEXTURE_EMBRYO_INSECT)), packedLight, packedOverlay, 16777215);
                poseStack.popPose();
            } else {
                poseStack.pushPose();
                poseStack.translate(0, 0.5F + bob, 0);
                poseStack.scale(0.5F, 0.5F, 0.5F);
                poseStack.mulPose(new Quaternionf(new AxisAngle4f(rot, 0, 9, 0)));
                this.model.renderToBuffer(poseStack, bufferSource.getBuffer(RenderType.entityCutout(TEXTURE_EMBRYO_BASIC)), packedLight, packedOverlay, 16777215);
                poseStack.popPose();
            }
        }
        poseStack.popPose();
    }
}

