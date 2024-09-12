package fossilsarcheology.client.render.tile;

import com.mojang.blaze3d.vertex.PoseStack;
import fossilsarcheology.Revival;
import fossilsarcheology.client.model.ModelAnuTotem;
import fossilsarcheology.server.block.AnuStatueBlock;
import fossilsarcheology.server.block.entity.TileEntityAnuStatue;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.FastColor;
import net.minecraft.util.Mth;
import org.joml.Quaternionf;

public class TileEntityAnuStatueRender implements BlockEntityRenderer<TileEntityAnuStatue> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/model/anu_statue.png");
    private static final ModelAnuTotem MODEL = new ModelAnuTotem();

    @Override
    public void render(TileEntityAnuStatue entity, float partialTick, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, int packedOverlay) {
        Direction facing = Direction.SOUTH;
        if (entity != null && entity.hasLevel() && entity.getLevel().getBlockState(entity.getBlockPos()).hasProperty(AnuStatueBlock.FACING)) {
            facing = entity.getLevel().getBlockState(entity.getBlockPos()).getValue(AnuStatueBlock.FACING);
        }
        poseStack.pushPose();
        poseStack.translate(0.5f, 1.5f, 0.5f);
        poseStack.mulPose(new Quaternionf().rotateXYZ(0f, -facing.toYRot() * Mth.DEG_TO_RAD, 180 * Mth.DEG_TO_RAD));
        MODEL.renderBlock(poseStack, bufferSource.getBuffer(RenderType.entityCutout(TEXTURE)), packedLight, packedOverlay, FastColor.ARGB32.color(255, 255, 255, 255));
        poseStack.popPose();
    }
}
