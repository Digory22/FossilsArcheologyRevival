package fossilsarcheology.client.render.tile;

import com.mojang.blaze3d.vertex.PoseStack;
import fossilsarcheology.Revival;
import fossilsarcheology.client.model.ModelTimeMachineClock;
import fossilsarcheology.server.block.entity.TileEntityTimeMachine;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import org.joml.AxisAngle4f;
import org.joml.Quaternionf;

public class TileEntityTimeMachineRender implements BlockEntityRenderer<TileEntityTimeMachine> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/entities/time_machine_clock.png");
    private static final ModelTimeMachineClock MODEL = new ModelTimeMachineClock();

    public final float RndRound = ((float) Math.PI * 2F);
    private final int TickReset = 600;
    private int UpdateTick = 0;
    private float Hour = 0.0F;
    private float Minute = 0.0F;

    @Override
    public void render(TileEntityTimeMachine entity, float partialTicks, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, int packedOverlay) {
        poseStack.pushPose();
        float animationTime = (float) entity.clockCounter + partialTicks;
        poseStack.translate(0.0F, 0.5F + Mth.sin(animationTime * 0.1F) * 0.01F, 0.0F);
        float var10;

        for (var10 = entity.currectFacingAngle - entity.sendingCurrentFacing; var10 >= Math.PI; var10 -= Math.PI * 2F) {
        }

        while (var10 < -(float) Math.PI) {
            var10 += ((float) Math.PI * 2F);
        }

        float var11 = entity.sendingCurrentFacing + var10 * partialTicks;
        poseStack.mulPose(new Quaternionf(new AxisAngle4f(-var11 * 180.0F / (float) Math.PI, 0.0F, 1.0F, 0.0F)));
        poseStack.mulPose(new Quaternionf(new AxisAngle4f(180.0F, 0.0F, 0.0F, 1.0F)));

        float var12 = 0.0F;
        float var13 = 0.0F;
        var12 = (var12 - (float) Mth.floor(var12)) * 1.6F - 0.3F;
        var13 = (var13 - (float) Mth.floor(var13)) * 1.6F - 0.3F;

        if (var12 < 0.0F) {
            var12 = 0.0F;
        }

        if (var13 < 0.0F) {
            var13 = 0.0F;
        }

        if (var12 > 1.0F) {
            var12 = 1.0F;
        }

        if (var13 > 1.0F) {
            var13 = 1.0F;
        }

        float var14 = 0.0F;

        this.showProgress(MODEL, entity);

        if (entity.playerClosing) {
            MODEL.EdgeRotate(animationTime, 0.5F, var13, var14, 0.0F, 0.0625F);
        } else {
            MODEL.EdgePullBack();
        }
        if (entity.isClockInPlace()) {
            MODEL.renderToBuffer(poseStack, bufferSource.getBuffer(RenderType.entityCutout(TEXTURE)), packedLight, packedOverlay);
        }
        poseStack.popPose();
    }

    private void showProgress(ModelTimeMachineClock clock, TileEntityTimeMachine entity) {
        float chargeLevel = (float) entity.getChargeLevel();
        clock.UpdateTime(0.0F, chargeLevel / 1000.0F * ((float) Math.PI * 2F));
    }
}
