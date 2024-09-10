package fossilsarcheology.client.gui;

import com.mojang.blaze3d.systems.RenderSystem;
import fossilsarcheology.Revival;
import fossilsarcheology.server.block.entity.TileEntityAnalyzer;
import fossilsarcheology.server.container.AnalyzerContainer;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

import java.text.NumberFormat;

public class AnalyzerGUI extends AbstractContainerScreen<AnalyzerContainer> {
    public static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/gui/analyzer.png");
    private final TileEntityAnalyzer analyzer;

    public AnalyzerGUI(AnalyzerContainer menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
        this.analyzer = (TileEntityAnalyzer) menu.getInventory();
    }

    /*public AnalyzerGUI(Inventory playerInventory, TileEntityAnalyzer analyzer) {
        super(new AnalyzerContainer(playerInventory, analyzer), playerInventory, Component.empty());
        this.analyzer = analyzer;
    }*/

    @Override
    public void renderLabels(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        String customName = this.analyzer.getCustomName();
        guiGraphics.drawString(font, customName, this.imageWidth / 2 - this.font.width(customName) / 2, 6, 0x404040);
        guiGraphics.drawString(font, Component.translatable("container.inventory"), 8, this.imageHeight - 96 + 2, 0x404040);
        int drawX = (this.width - this.imageWidth) / 2;
        int drawY = (this.height - this.imageHeight) / 2;
        if (Revival.CONFIG_OPTIONS.machinesRequireEnergy) {
            if (mouseX > drawX + 81 && mouseX < drawX + 101) {
                if (mouseY > drawY + 35 && mouseY < drawY + 70) {
                    guiGraphics.renderTooltip(font, Component.literal(NumberFormat.getNumberInstance().format(analyzer.energyStorage.getAmount()) + " RF"), mouseX - drawX, mouseY - drawY);
                }
            }
        }
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float partialTick, int mouseX, int mouseY) {
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        int drawX = (this.width - this.imageWidth) / 2;
        int drawY = (this.height - this.imageHeight) / 2;
        guiGraphics.blit(TEXTURE, drawX, drawY, 0, 0, this.imageWidth, this.imageHeight);
        int progress = this.analyzer.getAnalyzeProgressScaled(22);
        guiGraphics.blit(TEXTURE, drawX + 80, drawY + 22, 177, 18, progress, 9);
        if (Revival.CONFIG_OPTIONS.machinesRequireEnergy) {
            int energyProgress = (int) ((analyzer.energyStorage.getAmount() / (float) analyzer.energyStorage.getCapacity()) * 35);
            guiGraphics.blit(TEXTURE, drawX + 81, drawY + 35, 0, 166, 20, 35);
            guiGraphics.blit(TEXTURE, drawX + 81, drawY + 35, 20, 166, 20, 35 - energyProgress);
        }
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        this.renderTransparentBackground(guiGraphics);
        super.render(guiGraphics, mouseX, mouseY, partialTick);
        this.renderTooltip(guiGraphics, mouseX, mouseY);
    }
}
