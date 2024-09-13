package fossilsarcheology.client.render.tile;

import com.mojang.blaze3d.vertex.PoseStack;
import fossilsarcheology.Revival;
import fossilsarcheology.client.model.ModelPigBoss;
import fossilsarcheology.client.model.ModelSarcophagus;
import fossilsarcheology.server.block.SarcophagusBlock;
import fossilsarcheology.server.block.entity.TileEntitySarcophagus;
import fossilsarcheology.server.item.FAItemRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.joml.Quaternionf;

public class TileEntitySarcophagusRender implements BlockEntityRenderer<TileEntitySarcophagus> {

    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/model/sarcophagus.png");
    private static final ResourceLocation TEXTURE_ANU = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/model/anu.png");
    private static final ModelSarcophagus MODEL = new ModelSarcophagus();
    private static final ModelPigBoss MODEL_ANU = new ModelPigBoss();

    @Override
    public void render(TileEntitySarcophagus chest, float partialTick, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, int packedOverlay) {
        Direction facing = Direction.SOUTH;
        var sarcBuffer = bufferSource.getBuffer(RenderType.entityCutout(TEXTURE));
        if (chest != null && chest.hasLevel() && chest.getLevel().getBlockState(chest.getBlockPos()).getBlock() instanceof SarcophagusBlock) {
            facing = chest.getLevel().getBlockState(chest.getBlockPos()).getValue(SarcophagusBlock.FACING);
        }

        float f1 = 0;
        if (chest != null && chest.hasLevel()) {
            f1 = chest.chestLidCounter;
        }

        poseStack.pushPose();
        poseStack.translate(0.5f, 1.5f, 0.5f);
        poseStack.mulPose(new Quaternionf().rotateXYZ(0f, facing.toYRot() * Mth.DEG_TO_RAD, 180f * Mth.DEG_TO_RAD));

        MODEL.hinge.rotateAngleY = -(float) Math.toRadians(f1);
        MODEL.renderBlock(poseStack, sarcBuffer, packedLight, packedOverlay, 16777215);

        if (chest != null && chest.hasLevel() && chest.chestState == 1) {
            this.renderItem(facing, poseStack, bufferSource, packedLight, packedOverlay);
        }
        if (chest != null && chest.hasLevel() && chest.chestState != 3) {
            var anuBuffer = bufferSource.getBuffer(RenderType.entityCutout(TEXTURE_ANU));
            
            poseStack.pushPose();
            poseStack.translate(0F, -0.0625F, 0.2F);

            MODEL_ANU.renderBlock(poseStack, anuBuffer, packedLight, packedOverlay, 16777215);
            poseStack.popPose();
        }

        poseStack.popPose();
    }

    public void renderItem(Direction facing, PoseStack poseStack, MultiBufferSource bufferSource, int light, int overlay) {
        if (facing == Direction.NORTH) {
            poseStack.pushPose();
            float scale = 1F;
            poseStack.translate(0.5F, 1.2F, 0F);
            poseStack.scale(scale, scale, scale * 2F);
            Minecraft.getInstance().getItemRenderer().renderStatic(new ItemStack(FAItemRegistry.SCARAB_GEM), ItemDisplayContext.FIXED, light, overlay, poseStack, bufferSource, null, 0);
            poseStack.popPose();
        }
        if (facing == Direction.WEST) {
            poseStack.pushPose();
            float scale = 1F;
            poseStack.translate(0.0F, 1.2F, 0.5F);

            poseStack.scale(scale, scale, scale * 2F);
            Minecraft.getInstance().getItemRenderer().renderStatic(new ItemStack(FAItemRegistry.SCARAB_GEM), ItemDisplayContext.FIXED, light, overlay, poseStack, bufferSource, null, 0);
            poseStack.popPose();
        }
        if (facing == Direction.SOUTH) {
            poseStack.pushPose();
            float scale = 1F;
            poseStack.translate(0.5F, 1.2F, 1F);
            poseStack.scale(scale, scale, scale * 2F);
            Minecraft.getInstance().getItemRenderer().renderStatic(new ItemStack(FAItemRegistry.SCARAB_GEM), ItemDisplayContext.FIXED, light, overlay, poseStack, bufferSource, null, 0);
            poseStack.popPose();
        }
        if (facing == Direction.EAST) {
            poseStack.pushPose();
            float scale = 1F;
            poseStack.translate(1F, 1.2F, 0.5F);
            poseStack.scale(scale, scale, scale * 2F);
            Minecraft.getInstance().getItemRenderer().renderStatic(new ItemStack(FAItemRegistry.SCARAB_GEM), ItemDisplayContext.FIXED, light, overlay, poseStack, bufferSource, null, 0);
            poseStack.popPose();
        }
    }
}
