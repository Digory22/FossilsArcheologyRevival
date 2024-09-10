package fossilsarcheology.client.event;


public class FossilTarOverlayEvent {
    public FossilTarOverlayEvent() {
    }

    /*@SubscribeEvent
    public void onBlockOverlay(RenderBlockOverlayEvent e) {
        if (e.getPlayer().world.getBlockState(e.getBlockPos()).getBlock() == FABlockRegistry.TAR) {
            e.setCanceled(true);
            Minecraft.getInstance().getTextureManager().bindTexture(ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/blocks/tar.png"));
            Tessellator tessellator = Tessellator.getInstance();
            BufferBuilder vertexbuffer = tessellator.getBuffer();
            float f = 1;
            RenderSystem.setShaderColor(f, f, f, 0.8F);
            GlStateManager.enableBlend();
            GlStateManager.tryBlendFuncSeparate(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
            GlStateManager.pushPose();
            float f1 = 4.0F;
            float f2 = -1.0F;
            float f3 = 1.0F;
            float f4 = -1.0F;
            float f5 = 1.0F;
            float f6 = -0.5F;
            float f7 = -e.getPlayer().getYRot() / 64.0F;
            float f8 = e.getPlayer().getXRot() / 64.0F;
            vertexbuffer.begin(7, DefaultVertexFormats.POSITION_TEX);
            vertexbuffer.pos(-1.0D, -1.0D, -0.5D).tex(4.0F + f7, 4.0F + f8).endVertex();
            vertexbuffer.pos(1.0D, -1.0D, -0.5D).tex(0.0F + f7, 4.0F + f8).endVertex();
            vertexbuffer.pos(1.0D, 1.0D, -0.5D).tex(0.0F + f7, 0.0F + f8).endVertex();
            vertexbuffer.pos(-1.0D, 1.0D, -0.5D).tex(4.0F + f7, 0.0F + f8).endVertex();
            tessellator.draw();
            GlStateManager.popPose();
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
            GlStateManager.disableBlend();
        }
    }*/

    /*@SubscribeEvent
    public void onJoinWorld(EntityJoinWorldEvent event) {
        if (Revival.RELEASE_TYPE == ReleaseType.DEVELOP && event.getEntity() == Minecraft.getInstance().player) {
            Minecraft.getInstance().player.displayClientMessage(new TextComponentString(ChatFormatting.BOLD.toString() + ChatFormatting.RED.toString() + "You're running a development build of F/A: Revival"), false);
        }
    }*/
}
