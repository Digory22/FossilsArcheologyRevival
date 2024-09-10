package fossilsarcheology.client.gui.dinopedia;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;

import java.util.function.Consumer;

public class ButtonDinopedia extends Button {
    private int iconIndexHeight;
    public final int id;

    public ButtonDinopedia(int id, int xPosition, int yPosition, int width, Consumer<ButtonDinopedia> buttonConsumer) {
        super(xPosition, yPosition, 32, 32, Component.empty(), btn -> {
            buttonConsumer.accept((ButtonDinopedia) btn);
        }, $ -> Component.empty());
        this.id = id;

        for (; width > 7; ) {
            width -= 8;
            iconIndexHeight++;
        }

        int iconIndexWidth = width;
    }

    @Override
    protected void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
    }
}
