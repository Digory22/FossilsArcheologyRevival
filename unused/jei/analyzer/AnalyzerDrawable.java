package fossilsarcheology.server.compat.jei.analyzer;

import com.mojang.blaze3d.systems.RenderSystem;
import fossilsarcheology.client.gui.AnalyzerGUI;
import mezz.jei.api.gui.drawable.IDrawable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;

public class AnalyzerDrawable implements IDrawable {

    private int chance;

    public AnalyzerDrawable(int chance) {
        this.chance = chance;
    }

    @Override
    public int getWidth() {
        return 170;
    }

    @Override
    public int getHeight() {
        return 79;
    }

    @Override
    public void draw(GuiGraphics guiGraphics, int xOffset, int yOffset) {
        guiGraphics.setColor(1.0F, 1.0F, 1.0F, 1.0F);
        guiGraphics.blit(AnalyzerGUI.TEXTURE, xOffset, yOffset, 3, 4, 170, 79);

        if (Minecraft.getInstance().player == null) {
            guiGraphics.drawCenteredString(Minecraft.getInstance().font, "WHAT THE FUCK", xOffset, yOffset, 16777215);
            return;
        }

        int progress = Minecraft.getInstance().player.tickCount % 22;
        guiGraphics.blit(AnalyzerGUI.TEXTURE, xOffset + 77, yOffset + 18, 177, 18, progress, 9);
        String chance_less = chance > 1 ? "" + chance : "< 1";
        String chance_string = Component.translatable("analyzer.chance") + " " + chance_less + "%";
        guiGraphics.drawString(Minecraft.getInstance().font, chance_string, 90 - Minecraft.getInstance().font.width(chance_string) / 2, 70, 4210752);
    }
}
