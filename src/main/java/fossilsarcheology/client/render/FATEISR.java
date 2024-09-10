package fossilsarcheology.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import fossilsarcheology.client.render.tile.TileEntityAncientChestRender;
import fossilsarcheology.client.render.tile.TileEntityAnuStatueRender;
import fossilsarcheology.client.render.tile.TileEntityAnubiteStatueRender;
import fossilsarcheology.client.render.tile.TileEntitySarcophagusRender;
import fossilsarcheology.server.block.FABlockRegistry;
import fossilsarcheology.server.block.entity.TileEntityAnuStatue;
import fossilsarcheology.server.block.entity.TileEntityAnubiteStatue;
import fossilsarcheology.server.block.entity.TileEntitySarcophagus;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderDispatcher;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.lwjgl.opengl.GL11;

public class FATEISR extends BlockEntityWithoutLevelRenderer {

    public static final TileEntityAnubiteStatueRender RENDER_ANUBITE_STATUE = new TileEntityAnubiteStatueRender();
    //public static final TileEntityAncientChestRender RENDER_ANCIENT_CHEST = new TileEntityAncientChestRender();
    public static final TileEntityAnuStatueRender RENDER_ANU_STATUE = new TileEntityAnuStatueRender();
    public static final TileEntitySarcophagusRender RENDER_SARCAPHOGUS = new TileEntitySarcophagusRender();

    public FATEISR(BlockEntityRenderDispatcher blockEntityRenderDispatcher, EntityModelSet entityModelSet) {
        super(blockEntityRenderDispatcher, entityModelSet);
    }

    @Override
    public void renderByItem(ItemStack stack, ItemDisplayContext displayContext, PoseStack poseStack, MultiBufferSource buffer, int packedLight, int packedOverlay) {
        if (stack.getItem() == BlockItem.byBlock(FABlockRegistry.ANUBITE_STATUE)) {
            poseStack.scale(1.2f, 1.2f, 1.2f);
            var blockEntity = new TileEntityAnubiteStatue(BlockPos.ZERO, FABlockRegistry.ANUBITE_STATUE.defaultBlockState());
            RENDER_ANUBITE_STATUE.render(blockEntity, 1f, poseStack, buffer, packedLight, packedOverlay);
        } else if (stack.getItem() == BlockItem.byBlock(FABlockRegistry.ANCIENT_CHEST)) {
            // TODO
            //RENDER_ANCIENT_CHEST.render(null, 0F, 0F, 0, 0, 0, 0);
        } else if (stack.getItem() == BlockItem.byBlock(FABlockRegistry.ANU_STATUE)) {
            //GL11.glRotatef(180, 0F, 1.0F, 0F);
            var blockEntity = new TileEntityAnuStatue(BlockPos.ZERO, FABlockRegistry.ANU_STATUE.defaultBlockState());
            RENDER_ANU_STATUE.render(blockEntity, 1f, poseStack, buffer, packedLight, packedOverlay);
        } else if (stack.getItem() == BlockItem.byBlock(FABlockRegistry.SARCOPHAGUS)) {
            var blockEntity = new TileEntitySarcophagus(BlockPos.ZERO, FABlockRegistry.SARCOPHAGUS.defaultBlockState());
            RENDER_SARCAPHOGUS.render(blockEntity, 1f, poseStack, buffer, packedLight, packedOverlay);
        } else {
            super.renderByItem(stack, displayContext, poseStack, buffer, packedLight, packedOverlay);
        }
    }
}
