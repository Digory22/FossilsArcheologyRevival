package fossilsarcheology.client.gui.dinopedia;

import com.mojang.blaze3d.systems.RenderSystem;
import fossilsarcheology.Revival;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

@Environment(EnvType.CLIENT)
public class ButtonDinopediaPage extends Button {
    private static final ResourceLocation BOOK_TEXTURE = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/gui/dinopedia.png");
    private final boolean nextPage;
    private final int page;

    public ButtonDinopediaPage(int id, int xPos, int yPos, boolean nextPage, int bookpage) {
        super(xPos, yPos, 34, 24, Component.empty(), $ -> {}, $ -> Component.empty());
        this.nextPage = nextPage;
        page = bookpage;
    }

    @Override
    protected void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        if (this.active) {
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
            int width = 0;
            int height = 223;

            // if ((hovering) || (this.nextPage && page == lastpage) ||
            // (!this.nextPage && page == 0))
            int lastpage = 1;
            if ((this.nextPage && page == lastpage) || (!this.nextPage && page == 0)) {
                height -= 23;
            }

            if (!this.nextPage) {
                width += 34;
            }

            guiGraphics.blit(BOOK_TEXTURE, this.getX(), this.getY(), 0, 0, width, height, 34, 30);
        }
    }
}
