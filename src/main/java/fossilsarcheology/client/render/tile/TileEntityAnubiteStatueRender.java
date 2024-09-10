package fossilsarcheology.client.render.tile;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import fossilsarcheology.Revival;
import fossilsarcheology.client.model.ModelAnubite;
import fossilsarcheology.server.block.entity.TileEntityAnubiteStatue;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import org.joml.AxisAngle4f;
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

        //poseStack.translate(x + 0.5F, y + 1.5F, z + 0.5F);
        poseStack.mulPose(new Quaternionf(new AxisAngle4f(180, 0f, 0f, 1f)));
        poseStack.mulPose(new Quaternionf(new AxisAngle4f(getRotation(blockEntity), 0f, 0f, 1f)));
        RenderSystem.setShaderTexture(0, TEXTURE);
        MODEL.renderBlock(poseStack, bufferSource, packedLight, packedOverlay);
        poseStack.popPose();
    }

    private float getRotation(TileEntityAnubiteStatue statue) {
        if (statue != null && statue.hasLevel()) {
            return statue.getBlockState().getValue(HorizontalDirectionalBlock.FACING).toYRot();
        }
        return 0;
    }
}
