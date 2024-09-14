package fossilsarcheology.client.gui;

import com.mojang.blaze3d.systems.RenderSystem;
import fossilsarcheology.Revival;
import fossilsarcheology.server.block.entity.TileEntityTimeMachine;
import fossilsarcheology.server.container.TimeMachineContainer;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

public class TimeMachineGUI extends AbstractContainerScreen<TimeMachineContainer> {
    private static final ResourceLocation loc = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/gui/time_machine.png");
    final int SQR_WIDTH = 34;
    final int SQR_HEIGHT = 13;
    final int SQR_POSX = 131;
    private final TileEntityTimeMachine timeMachineInstance;

    public TimeMachineGUI(TimeMachineContainer menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
        this.timeMachineInstance = (TileEntityTimeMachine) menu.getTimeMachine();
        this.imageHeight = 188;
    }

    @Override
    protected void renderLabels(GuiGraphics guiGraphics, int x, int y) {
        guiGraphics.drawString(font, Component.translatable("block.fossil.time_machine"), 70 - Component.translatable("block.fossil.time_machine").getString().length(), 6, 4210752, false);
        guiGraphics.drawString(font, Component.translatable("container.inventory"), 8, this.imageHeight - 96 + 2, 4210752, false);
        if (this.timeMachineInstance.isCharged()) {
            var comingSoon = Component.translatable("tile.time_machine.commingsoon");
            guiGraphics.pose().pushPose();
            guiGraphics.pose().scale(1.25F, 1.25F, 1.25F);
            guiGraphics.drawString(font, comingSoon, this.imageWidth / 2 - comingSoon.getString().length() * 4 + 37, this.imageHeight - 152 + 2, 0XBF0000, false);
            guiGraphics.pose().popPose();
        }
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float partialTicks, int mouseX, int mouseY) {
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        int centerX = (this.width - this.imageWidth) / 2;
        int centerY = (this.height - this.imageHeight) / 2;
        guiGraphics.blit(loc, centerX, centerY, 0, 0, this.imageWidth, this.imageHeight);
        float invertedChargeLevel = (float) (1000 - this.timeMachineInstance.getChargeLevel());
        int scaledChargeLevel = (int) ((invertedChargeLevel / 1000.0F) * 75.0F);
        guiGraphics.blit(loc, centerX + 5, centerY + 17, 176, 2, 75, scaledChargeLevel);
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
        this.renderTransparentBackground(guiGraphics);
        super.render(guiGraphics, mouseX, mouseY, partialTicks);
        this.renderTooltip(guiGraphics, mouseX, mouseY);
    }
}
