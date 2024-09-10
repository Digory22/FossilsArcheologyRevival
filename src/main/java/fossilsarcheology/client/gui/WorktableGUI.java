package fossilsarcheology.client.gui;

import com.mojang.blaze3d.systems.RenderSystem;
import fossilsarcheology.Revival;
import fossilsarcheology.server.block.entity.TileEntityWorktable;
import fossilsarcheology.server.container.WorktableContainer;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

public class WorktableGUI extends AbstractContainerScreen<WorktableContainer> {
    public static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/gui/workbench.png");
    private final TileEntityWorktable tile;

    public WorktableGUI(WorktableContainer menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
        this.tile = (TileEntityWorktable) menu.getInventory();
    }

    /*public WorktableGUI(Inventory playerInventory, TileEntityWorktable tile) {
        super(new WorktableContainer(playerInventory, tile), playerInventory, Component.empty());
        this.tile = tile;
    }*/

    @Override
    protected void renderLabels(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        Component customName = this.tile.getName();
        guiGraphics.drawString(font, customName, 30, 6, 0x404040);
        guiGraphics.drawString(font, Component.translatable("container.inventory"), 8, this.imageHeight - 96 + 2, 0x404040);
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float partialTicks, int mouseX, int mouseY) {
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        int centerX = (this.width - this.imageWidth) / 2;
        int centerY = (this.height - this.imageHeight) / 2;
        guiGraphics.blit(TEXTURE, centerX, centerY, 0, 0, this.imageWidth, this.imageHeight);
        int progress;

        if (this.tile.isBurning()) {
            progress = this.tile.getBurnTimeRemainingScaled(12);
            guiGraphics.blit(TEXTURE, centerX + 82, centerY + 36 + 12 - progress, 176, 12 - progress, 14, progress + 2);
        }

        progress = this.tile.getCookProgressScaled(24);
        guiGraphics.blit(TEXTURE, centerX + 79, centerY + 18, 176, 14, progress + 1, 16);
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
        this.renderTransparentBackground(guiGraphics);
        super.render(guiGraphics, mouseX, mouseY, partialTicks);
        this.renderTooltip(guiGraphics, mouseX, mouseY);
    }
}
