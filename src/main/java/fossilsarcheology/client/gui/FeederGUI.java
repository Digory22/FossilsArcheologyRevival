package fossilsarcheology.client.gui;

import com.mojang.blaze3d.systems.RenderSystem;
import fossilsarcheology.Revival;
import fossilsarcheology.server.block.entity.TileEntityFeeder;
import fossilsarcheology.server.container.FeederContainer;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

public class FeederGUI extends AbstractContainerScreen<FeederContainer> {
    private static final ResourceLocation loc = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/gui/feeder.png");
    private final TileEntityFeeder feederEntity;

    public FeederGUI(FeederContainer menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
        this.feederEntity = menu.feeder;
    }

    @Override
    protected void renderLabels(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        Component customName = this.feederEntity.getDisplayName();

        guiGraphics.drawString(font, customName, this.imageWidth / 6 - this.font.width(customName) / 2, 6, 4210752, false);
        guiGraphics.drawString(font, Component.translatable("container.inventory"), 8, this.imageHeight - 96 + 2, 4210752, false);
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
        this.renderBackground(guiGraphics, mouseX, mouseY, partialTicks);
        int left = this.leftPos;
        int top = this.topPos;
        RenderSystem.disableDepthTest();
        super.render(guiGraphics, mouseX, mouseY, partialTicks);
        guiGraphics.pose().pushPose();
        guiGraphics.pose().translate((float) left, (float) top, 0.0F);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        short lightX = 240;
        short lightY = 240;
        //OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, (float) lightX / 1.0F, (float) lightY / 1.0F);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);

        guiGraphics.drawString(font, "" + this.feederEntity.meat, 23, 32, 16711680, false);
        guiGraphics.drawString(font, "" + this.feederEntity.plant, 120, 32, 0x28CC3E, false);
        RenderSystem.enableDepthTest();

        guiGraphics.pose().popPose();
        renderTooltip(guiGraphics, mouseX, mouseY);
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float var1, int var2, int var3) {
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        int var5 = (this.width - this.imageWidth) / 2;
        int var6 = (this.height - this.imageHeight) / 2;
        guiGraphics.blit(loc, var5, var6, 0, 0, this.imageWidth, this.imageHeight);
        int var7 = this.feederEntity.getMeatBarScaled(46);
        guiGraphics.blit(loc, var5 + 66, var6 + 55 - var7, 176, 46 - var7, 3, var7);
        int var8 = this.feederEntity.getVegBarScaled(46);
        guiGraphics.blit(loc, var5 + 110, var6 + 55 - var8, 176, 46 - var8, 3, var8);
    }
}
