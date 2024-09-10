package fossilsarcheology.client.gui;

import com.mojang.blaze3d.systems.RenderSystem;
import fossilsarcheology.Revival;
import fossilsarcheology.server.block.entity.TileEntitySifter;
import fossilsarcheology.server.container.SifterContainer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

@Environment(EnvType.CLIENT)
public class SifterGUI extends AbstractContainerScreen<SifterContainer> {
    public static final ResourceLocation TEXTURE = ResourceLocation.parse(Revival.MODID + ":" + "textures/gui/sifter.png");
    private final TileEntitySifter sifterInventory;

    public SifterGUI(SifterContainer menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
        this.sifterInventory = (TileEntitySifter) menu.getInventory();
    }

    @Override
    protected void renderLabels(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        var inventoryName = sifterInventory.getName();
        guiGraphics.drawString(font, inventoryName, this.imageWidth / 8 - this.font.width(inventoryName) / 2, 6, 4210752);
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float partialTick, int mouseX, int mouseY) {
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        int centerX = (this.width - this.imageWidth) / 2;
        int centerY = (this.height - this.imageHeight) / 2;
        guiGraphics.blit(TEXTURE, centerX, centerY, 0, 0, this.imageWidth, this.imageHeight);
        int siftTimeRemaining = this.sifterInventory.getSiftProgressScaled(26);
        guiGraphics.blit(TEXTURE, centerX + 75, centerY + 33, 181, 2, 31, siftTimeRemaining + 1);
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
        this.renderTransparentBackground(guiGraphics);
        super.render(guiGraphics, mouseX, mouseY, partialTicks);
        this.renderTooltip(guiGraphics, mouseX, mouseY);
    }
}
