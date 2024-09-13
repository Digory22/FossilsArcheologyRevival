package fossilsarcheology.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import fossilsarcheology.client.render.tile.TileEntityAncientChestRender;
import fossilsarcheology.client.render.tile.TileEntityAnuStatueRender;
import fossilsarcheology.client.render.tile.TileEntityAnubiteStatueRender;
import fossilsarcheology.client.render.tile.TileEntitySarcophagusRender;
import fossilsarcheology.server.block.FABlockRegistry;
import fossilsarcheology.server.block.entity.TileEntityAncientChest;
import fossilsarcheology.server.block.entity.TileEntityAnuStatue;
import fossilsarcheology.server.block.entity.TileEntityAnubiteStatue;
import fossilsarcheology.server.block.entity.TileEntitySarcophagus;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderDispatcher;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.core.BlockPos;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

public class FATEISR extends BlockEntityWithoutLevelRenderer {

    public static final TileEntityAnubiteStatueRender RENDER_ANUBITE_STATUE = new TileEntityAnubiteStatueRender();
    public TileEntityAncientChestRender RENDER_ANCIENT_CHEST;
    public static final TileEntityAnuStatueRender RENDER_ANU_STATUE = new TileEntityAnuStatueRender();
    public static final TileEntitySarcophagusRender RENDER_SARCAPHOGUS = new TileEntitySarcophagusRender();

    private static final TileEntityAnubiteStatue ANUBITE_STATUE = new TileEntityAnubiteStatue(BlockPos.ZERO, FABlockRegistry.ANUBITE_STATUE.defaultBlockState());
    private static final TileEntityAncientChest ANCIENT_CHEST = new TileEntityAncientChest(BlockPos.ZERO, FABlockRegistry.ANCIENT_CHEST.defaultBlockState());
    private static final TileEntityAnuStatue ANU_STATUE = new TileEntityAnuStatue(BlockPos.ZERO, FABlockRegistry.ANU_STATUE.defaultBlockState());
    private static final TileEntitySarcophagus SARCOPHAGUS = new TileEntitySarcophagus(BlockPos.ZERO, FABlockRegistry.SARCOPHAGUS.defaultBlockState());

    public FATEISR(BlockEntityRenderDispatcher blockEntityRenderDispatcher, EntityModelSet entityModelSet) {
        super(blockEntityRenderDispatcher, entityModelSet);
    }

    @Override
    public void onResourceManagerReload(ResourceManager resourceManager) {
        super.onResourceManagerReload(resourceManager);
        RENDER_ANCIENT_CHEST = new TileEntityAncientChestRender(new BlockEntityRendererProvider.Context(
            Minecraft.getInstance().getBlockEntityRenderDispatcher(),
            Minecraft.getInstance().getBlockRenderer(),
            Minecraft.getInstance().getItemRenderer(),
            Minecraft.getInstance().getEntityRenderDispatcher(),
            Minecraft.getInstance().getEntityModels(),
            Minecraft.getInstance().font
        ));
    }

    @Override
    public void renderByItem(ItemStack stack, ItemDisplayContext displayContext, PoseStack poseStack, MultiBufferSource buffer, int packedLight, int packedOverlay) {
        if (stack.getItem() == BlockItem.byBlock(FABlockRegistry.ANUBITE_STATUE)) {
            poseStack.scale(1.2f, 1.2f, 1.2f);
            RENDER_ANUBITE_STATUE.render(ANUBITE_STATUE, 1f, poseStack, buffer, packedLight, packedOverlay);
        } else if (stack.getItem() == BlockItem.byBlock(FABlockRegistry.ANCIENT_CHEST)) {
            if (RENDER_ANCIENT_CHEST == null) {
                RENDER_ANCIENT_CHEST = new TileEntityAncientChestRender(new BlockEntityRendererProvider.Context(
                    Minecraft.getInstance().getBlockEntityRenderDispatcher(),
                    Minecraft.getInstance().getBlockRenderer(),
                    Minecraft.getInstance().getItemRenderer(),
                    Minecraft.getInstance().getEntityRenderDispatcher(),
                    Minecraft.getInstance().getEntityModels(),
                    Minecraft.getInstance().font
                ));
            }

            RENDER_ANCIENT_CHEST.render(ANCIENT_CHEST, 1f, poseStack, buffer, packedLight, packedOverlay);
        } else if (stack.getItem() == BlockItem.byBlock(FABlockRegistry.ANU_STATUE)) {
            RENDER_ANU_STATUE.render(ANU_STATUE, 1f, poseStack, buffer, packedLight, packedOverlay);
        } else if (stack.getItem() == BlockItem.byBlock(FABlockRegistry.SARCOPHAGUS)) {
            RENDER_SARCAPHOGUS.render(SARCOPHAGUS, 1f, poseStack, buffer, packedLight, packedOverlay);
        } else {
            super.renderByItem(stack, displayContext, poseStack, buffer, packedLight, packedOverlay);
        }
    }
}
