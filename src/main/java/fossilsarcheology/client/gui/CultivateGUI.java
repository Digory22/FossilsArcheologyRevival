package fossilsarcheology.client.gui;

import com.mojang.blaze3d.systems.RenderSystem;
import fossilsarcheology.Revival;
import fossilsarcheology.server.block.entity.TileEntityCultivate;
import fossilsarcheology.server.container.CultivateContainer;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

import java.text.NumberFormat;

public class CultivateGUI extends AbstractContainerScreen<CultivateContainer> {
    public static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/gui/cultivate.png");
    private final TileEntityCultivate entity;
    private final CultivateContainer container;

    public CultivateGUI(CultivateContainer menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
        this.container = menu;
        this.entity = (TileEntityCultivate) menu.entity;
    }


    @Override
    protected void renderLabels(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        Component customName = this.entity.getName();
        guiGraphics.drawString(font, (customName), this.imageWidth / 2 - this.font.width((customName)) / 2, 6, 4210752);

        guiGraphics.drawString(font, Component.translatable("container.inventory"), 8, this.imageHeight - 96 + 2, 4210752);
        int drawX = (this.width - this.imageWidth) / 2;
        int drawY = (this.height - this.imageHeight) / 2;
        if (Revival.CONFIG_OPTIONS.machinesRequireEnergy) {
            if (mouseX > drawX + 114 && mouseX < drawX + 134) {
                if (mouseY > drawY + 44 && mouseY < drawY + 79) {
                    guiGraphics.renderTooltip(font, Component.literal(NumberFormat.getNumberInstance().format(container.energy) + " RF"), mouseX - drawX, mouseY - drawY);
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

        if (this.container.fuelTime > 0) {
            int fuelHeight = 12;
            int scaledProgress = this.container.fuelTime * fuelHeight / (this.container.totalFuelTime + 1);
            guiGraphics.blit(TEXTURE, drawX + 82, drawY + 36 + fuelHeight - scaledProgress, 176, fuelHeight - scaledProgress, 14, scaledProgress + 2);
        }

        int progressWidth = 24;
        int scaledProgress = this.container.cultivationTime * progressWidth / 6000;
        guiGraphics.blit(TEXTURE, drawX + 79, drawY + 18, 176, 14, scaledProgress + 1, 16);
        if (Revival.CONFIG_OPTIONS.machinesRequireEnergy) {
            int energyProgress = (int) ((container.energy / (float) entity.energyStorage.getCapacity()) * 35);
            guiGraphics.blit(TEXTURE, drawX + 114, drawY + 44, 0, 166, 20, 35);
            guiGraphics.blit(TEXTURE, drawX + 114, drawY + 44, 20, 166, 20, 35 - energyProgress);
        }
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        this.renderTransparentBackground(guiGraphics);
        super.render(guiGraphics, mouseX, mouseY, partialTick);
        this.renderTooltip(guiGraphics, mouseX, mouseY);
    }
}
