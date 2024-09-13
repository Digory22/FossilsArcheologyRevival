package fossilsarcheology.client.render.tile;

import com.mojang.blaze3d.vertex.PoseStack;
import fossilsarcheology.client.model.ModelBlockBase;
import fossilsarcheology.server.block.VaseBlock;
import fossilsarcheology.server.block.VaseVariant;
import fossilsarcheology.server.block.entity.TileEntityVase;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.state.BlockState;
import org.joml.Quaternionf;

import java.util.function.Function;

public class TileEntityVaseRenderer implements BlockEntityRenderer<TileEntityVase> {
    private final ModelBlockBase vaseModel;
    private final Function<VaseVariant, ResourceLocation> texture;

    public TileEntityVaseRenderer(ModelBlockBase model, Function<VaseVariant, ResourceLocation> texture) {
        this.vaseModel = model;
        this.texture = texture;
    }

    @Override
    public void render(TileEntityVase te, float partialTick, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, int packedOverlay) {
        BlockState state = te.getLevel().getBlockState(te.getBlockPos());
        if (state.getBlock() instanceof VaseBlock) {
            this.renderBlock(state, te, poseStack, bufferSource, packedLight, packedOverlay);
        }
    }

    private void renderBlock(BlockState state, TileEntityVase vase, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, int packedOverlay) {
        Direction dir = vase.getVaseRotation();
        VaseVariant variant = state.getValue(VaseBlock.VARIANT);

        poseStack.pushPose();
        poseStack.translate(0.5, 1.5, 0.5);
        poseStack.mulPose(new Quaternionf().rotateXYZ(0f, dir.toYRot() * Mth.DEG_TO_RAD, 180f * Mth.DEG_TO_RAD));

        this.vaseModel.renderToBuffer(poseStack, bufferSource.getBuffer(RenderType.entityCutout(this.texture.apply(variant))), packedLight, packedOverlay);

        poseStack.popPose();
    }
}
