package fossilsarcheology.client.render.tile;

import com.mojang.blaze3d.vertex.PoseStack;
import fossilsarcheology.Revival;
import fossilsarcheology.client.model.ModelAnubite;
import fossilsarcheology.server.block.entity.TileEntityAnubiteStatue;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import org.joml.Quaternionf;

public class TileEntityAnubiteStatueRender implements BlockEntityRenderer<TileEntityAnubiteStatue> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/model/anubite_statue.png");
    private static final ModelAnubite MODEL = new ModelAnubite(ModelAnubite.createMesh(CubeDeformation.NONE));

    @Override
    public void render(TileEntityAnubiteStatue blockEntity, float partialTick, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, int packedOverlay) {
        poseStack.pushPose();

        var pos = blockEntity.getBlockPos();
        var x = pos.getX();
        var y = pos.getY();
        var z = pos.getZ();

        poseStack.translate(0.5F, 1.5F, 0.5F);
        poseStack.mulPose(new Quaternionf().rotateXYZ(0, getRotation(blockEntity) * Mth.DEG_TO_RAD, 180 * Mth.DEG_TO_RAD));
        MODEL.renderBlock(poseStack, bufferSource.getBuffer(RenderType.entityTranslucent(TEXTURE)), packedLight, packedOverlay);
        poseStack.popPose();
    }

    private float getRotation(TileEntityAnubiteStatue statue) {
        if (statue != null && statue.hasLevel()) {
            return statue.getBlockState().getValue(HorizontalDirectionalBlock.FACING).toYRot();
        }
        return 0;
    }
}
