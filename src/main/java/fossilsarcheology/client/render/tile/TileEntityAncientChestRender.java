package fossilsarcheology.client.render.tile;

import com.mojang.blaze3d.vertex.PoseStack;
import fossilsarcheology.Revival;
import fossilsarcheology.mixin.ChestRendererAccessor;
import fossilsarcheology.server.block.AncientChestBlock;
import fossilsarcheology.server.block.entity.TileEntityAncientChest;
import fossilsarcheology.server.item.FAItemRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.ChestRenderer;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import org.joml.AxisAngle4f;
import org.joml.Quaternionf;

public class TileEntityAncientChestRender extends ChestRenderer<TileEntityAncientChest> {
    public TileEntityAncientChestRender(BlockEntityRendererProvider.Context ctx) {
        super(ctx);
    }

    @Override
    public void render(TileEntityAncientChest entity, float partialTick, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, int packedOverlay) {
        Direction facing = Direction.SOUTH;
        if (entity != null && entity.hasLevel()) {
            facing = entity.getLevel().getBlockState(entity.getBlockPos()).getValue(AncientChestBlock.FACING);
        }

        poseStack.pushPose();
        poseStack.translate(-0.5F, -0.5F, -0.5F);
        float f1 = 0;
        if (entity != null && entity.hasLevel()) {
            if (entity.chestLidCounter > 90) {
                f1 = entity.chestLidCounter2 + entity.chestLidCounter;
            } else {
                f1 = entity.chestLidCounter;
            }
        }
        ((ChestRendererAccessor) this).getLid().xRot = -(float) (f1 * Mth.DEG_TO_RAD);
        super.render(entity, partialTick, poseStack, bufferSource, packedLight, packedOverlay);
        poseStack.popPose();

        if (entity != null && entity.hasLevel() && entity.chestState == 1) {
            this.renderItem(poseStack, facing, packedLight, packedOverlay, bufferSource, entity.getLevel());
        }
    }

    public void renderItem(PoseStack poseStack, Direction facing, int light, int overlay, MultiBufferSource bufferSource, Level level) {
        if (facing == Direction.NORTH) {
            poseStack.pushPose();
            float scale = 1F;
            poseStack.translate((float) 0.5F, (float) 0.6F, (float) -0.1F);
            poseStack.mulPose(new Quaternionf(new AxisAngle4f(-45, 0F, 0F, -1F)));
            poseStack.scale(scale, scale, scale);
            Minecraft.getInstance().getItemRenderer().renderStatic(new ItemStack(FAItemRegistry.ANCIENT_KEY), ItemDisplayContext.FIXED, light, overlay, poseStack, bufferSource, level, 0);
            poseStack.popPose();
        }
        if (facing == Direction.EAST) {
            poseStack.pushPose();
            float scale = 1F;
            poseStack.translate((float) 1.1F, (float) 0.6F, (float) 0.5F);
            poseStack.mulPose(new Quaternionf(new AxisAngle4f(45, 0F, 0F, 1F)));
            poseStack.scale(scale, scale, scale);
            Minecraft.getInstance().getItemRenderer().renderStatic(new ItemStack(FAItemRegistry.ANCIENT_KEY), ItemDisplayContext.FIXED, light, overlay, poseStack, bufferSource, level, 0);
            poseStack.popPose();
        }
        if (facing == Direction.SOUTH) {
            poseStack.pushPose();
            float scale = 1F;
            poseStack.translate((float) 0.5F, (float) 0.6F, (float) 1.1F);
            poseStack.mulPose(new Quaternionf(new AxisAngle4f(-45, 0F, 0F, -1F)));
            poseStack.scale(scale, scale, scale);
            Minecraft.getInstance().getItemRenderer().renderStatic(new ItemStack(FAItemRegistry.ANCIENT_KEY), ItemDisplayContext.FIXED, light, overlay, poseStack, bufferSource, level, 0);
            poseStack.popPose();
        }
        if (facing == Direction.WEST) {
            poseStack.pushPose();
            float scale = 1F;
            poseStack.translate((float) -0.1F, (float) 0.6F, (float) 0.5F);
            poseStack.mulPose(new Quaternionf(new AxisAngle4f(45, 0F, 0F, 1F)));
            poseStack.scale(scale, scale, scale);
            Minecraft.getInstance().getItemRenderer().renderStatic(new ItemStack(FAItemRegistry.ANCIENT_KEY), ItemDisplayContext.FIXED, light, overlay, poseStack, bufferSource, level, 0);
            poseStack.popPose();
        }
    }
}