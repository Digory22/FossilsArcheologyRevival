package fossilsarcheology.client.render.tile;

import com.mojang.blaze3d.vertex.PoseStack;
import fossilsarcheology.Revival;
import fossilsarcheology.client.model.ModelAnuTotem;
import fossilsarcheology.server.block.AnuStatueBlock;
import fossilsarcheology.server.block.entity.TileEntityAnuStatue;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;

public class TileEntityAnuStatueRender implements BlockEntityRenderer<TileEntityAnuStatue> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/model/anu_statue.png");
    private static final ModelAnuTotem MODEL = new ModelAnuTotem();

    @Override
    public void render(TileEntityAnuStatue entity, float partialTick, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, int packedOverlay) {
        Direction facing = Direction.SOUTH;
        if (entity != null && entity.hasLevel()) {
            facing = entity.getLevel().getBlockState(entity.getBlockPos()).getValue(AnuStatueBlock.FACING);
        }
        poseStack.pushPose();
        poseStack.translate(0.5f, 1.5f, 0.5f);
        MODEL.renderBlock(poseStack, bufferSource.getBuffer(RenderType.entityCutout(TEXTURE)), packedLight, packedOverlay, 16777215);
        poseStack.popPose();
    }
}
