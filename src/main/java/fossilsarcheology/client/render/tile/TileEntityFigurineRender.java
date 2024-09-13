package fossilsarcheology.client.render.tile;

import com.mojang.blaze3d.vertex.PoseStack;
import fossilsarcheology.Revival;
import fossilsarcheology.client.model.ModelFigurine;
import fossilsarcheology.server.block.entity.TileEntityFigurine;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.level.Level;
import org.joml.AxisAngle4f;
import org.joml.Quaternionf;

public class TileEntityFigurineRender implements BlockEntityRenderer<TileEntityFigurine> {

    public static final ModelFigurine MODEL = new ModelFigurine();
    private static final ResourceLocation pristine_steve = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/block/figurines/figurine_steve_pristine.png");
    private static final ResourceLocation pristine_skeleton = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/block/figurines/figurine_skeleton_pristine.png");
    private static final ResourceLocation pristine_zombie = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/block/figurines/figurine_zombie_pristine.png");
    private static final ResourceLocation pristine_enderman = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/block/figurines/figurine_enderman_pristine.png");
    private static final ResourceLocation pristine_zombiepig = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/block/figurines/figurine_pigzombie_pristine.png");
    private static final ResourceLocation damaged_steve = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/block/figurines/figurine_steve_damaged.png");
    private static final ResourceLocation damaged_skeleton = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/block/figurines/figurine_skeleton_damaged.png");
    private static final ResourceLocation damaged_zombie = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/block/figurines/figurine_zombie_damaged.png");
    private static final ResourceLocation damaged_enderman = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/block/figurines/figurine_enderman_damaged.png");
    private static final ResourceLocation damaged_zombiepig = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/block/figurines/figurine_pigzombie_damaged.png");
    private static final ResourceLocation broken_steve = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/block/figurines/figurine_steve_broken.png");
    private static final ResourceLocation broken_skeleton = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/block/figurines/figurine_skeleton_broken.png");
    private static final ResourceLocation broken_zombie = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/block/figurines/figurine_zombie_broken.png");
    private static final ResourceLocation broken_enderman = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/block/figurines/figurine_enderman_broken.png");
    private static final ResourceLocation broken_zombiepig = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/block/figurines/figurine_pigzombie_broken.png");
    private static final ResourceLocation mysterious = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/block/figurines/figurine_mysterious.png");

    public TileEntityFigurineRender() {
    }

    @Override
    public void render(TileEntityFigurine blockEntity, float partialTick, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, int packedOverlay) {
        poseStack.pushPose();
        poseStack.translate(0.5, 0.75f, 0.5);
        poseStack.mulPose(new Quaternionf().rotateXYZ(0f, 0f, 180f * Mth.DEG_TO_RAD));
        this.rotateBlock(blockEntity.getLevel(), blockEntity, blockEntity.getFigurineType(), poseStack, bufferSource, packedLight, packedOverlay);
        poseStack.popPose();
    }

    private void rotateBlock(Level world, TileEntityFigurine te, int figurineType, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, int packedOverlay) {
        if (world != null) {
            int dir = te.getFigurineRotation();
            poseStack.pushPose();
            poseStack.mulPose(new Quaternionf().rotateXYZ(0f, dir * 90 * Mth.DEG_TO_RAD, 0f));
            poseStack.scale(0.5F, 0.5F, 0.5F);

            switch (figurineType) {
                case 0:
                default:
                    MODEL.renderToBuffer(poseStack, bufferSource.getBuffer(RenderType.entityCutout(pristine_steve)), packedLight, packedOverlay);
                    break;

                case 1:
                    MODEL.renderToBuffer(poseStack, bufferSource.getBuffer(RenderType.entityCutout(pristine_skeleton)), packedLight, packedOverlay);
                    break;

                case 2:
                    MODEL.renderToBuffer(poseStack, bufferSource.getBuffer(RenderType.entityCutout(pristine_zombie)), packedLight, packedOverlay);
                    break;

                case 3:
                    MODEL.renderToBuffer(poseStack, bufferSource.getBuffer(RenderType.entityCutout(pristine_enderman)), packedLight, packedOverlay);
                    break;

                case 4:
                    MODEL.renderToBuffer(poseStack, bufferSource.getBuffer(RenderType.entityCutout(pristine_zombiepig)), packedLight, packedOverlay);
                    break;

                case 5:
                    MODEL.renderToBuffer(poseStack, bufferSource.getBuffer(RenderType.entityCutout(damaged_steve)), packedLight, packedOverlay);
                    break;

                case 6:
                    MODEL.renderToBuffer(poseStack, bufferSource.getBuffer(RenderType.entityCutout(damaged_skeleton)), packedLight, packedOverlay);
                    break;

                case 7:
                    MODEL.renderToBuffer(poseStack, bufferSource.getBuffer(RenderType.entityCutout(damaged_zombie)), packedLight, packedOverlay);
                    break;

                case 8:
                    MODEL.renderToBuffer(poseStack, bufferSource.getBuffer(RenderType.entityCutout(damaged_enderman)), packedLight, packedOverlay);
                    break;

                case 9:
                    MODEL.renderToBuffer(poseStack, bufferSource.getBuffer(RenderType.entityCutout(damaged_zombiepig)), packedLight, packedOverlay);
                    break;

                case 10:
                    MODEL.renderToBuffer(poseStack, bufferSource.getBuffer(RenderType.entityCutout(broken_steve)), packedLight, packedOverlay);
                    break;

                case 11:
                    MODEL.renderToBuffer(poseStack, bufferSource.getBuffer(RenderType.entityCutout(broken_skeleton)), packedLight, packedOverlay);
                    break;

                case 12:
                    MODEL.renderToBuffer(poseStack, bufferSource.getBuffer(RenderType.entityCutout(broken_zombie)), packedLight, packedOverlay);
                    break;

                case 13:
                    MODEL.renderToBuffer(poseStack, bufferSource.getBuffer(RenderType.entityCutout(broken_enderman)), packedLight, packedOverlay);
                    break;

                case 14:
                    MODEL.renderToBuffer(poseStack, bufferSource.getBuffer(RenderType.entityCutout(broken_zombiepig)), packedLight, packedOverlay);
                    break;

                case 15:
                    MODEL.renderToBuffer(poseStack, bufferSource.getBuffer(RenderType.entityCutout(mysterious)), packedLight, packedOverlay);
                    break;
            }

            // renders the model
            // this.model.render((Entity) null, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F,
            // 0.0625F);
            poseStack.popPose();
        } else {
            poseStack.pushPose();
            poseStack.mulPose(new Quaternionf(new AxisAngle4f(0F, 0F, 1F, 0F)));
            MODEL.renderToBuffer(poseStack, bufferSource.getBuffer(RenderType.entityCutout(pristine_steve)), packedLight, packedOverlay);
            poseStack.popPose();
        }
    }
}
