package fossilsarcheology.client.event;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import dev.architectury.event.events.client.ClientGuiEvent;
import fossilsarcheology.Revival;
import fossilsarcheology.server.item.FAItemRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;

public class FossilHelmetOverlayEvent {

    private static final ResourceLocation ANCIENT_HELMET = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/gui/ancienthelmetblur.png");
    private static final ResourceLocation SKULL_HELMET = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/gui/skullhelmetblur.png");
    private final Minecraft mc;

    public FossilHelmetOverlayEvent() {
        super();
        this.mc = Minecraft.getInstance();

        ClientGuiEvent.RENDER_HUD.register((graphics, deltaTracker) -> {
            onRenderOverlay(graphics);
        });
    }

    public void onRenderOverlay(GuiGraphics guiGraphics) {
        if (mc.options.getCameraType().isFirstPerson() && Revival.CONFIG_OPTIONS.helmetOverlays) {
            ItemStack helmet = mc.player.getItemBySlot(EquipmentSlot.HEAD);
            if (!helmet.isEmpty() && helmet.getItem() == FAItemRegistry.ANCIENT_HELMET) {
                var res = mc.getWindow();
                RenderSystem.disableDepthTest();
                RenderSystem.depthMask(false);
                RenderSystem.blendFuncSeparate(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
                RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
                guiGraphics.blit(ANCIENT_HELMET, 0, 0, -90, 0, 0, res.getGuiScaledWidth(), res.getGuiScaledHeight(), res.getGuiScaledWidth(), res.getGuiScaledHeight());
                RenderSystem.depthMask(true);
                RenderSystem.enableDepthTest();
                RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
            }
            if (!helmet.isEmpty() && helmet.getItem() == FAItemRegistry.SKULL_HELMET) {
                var res = mc.getWindow();
                RenderSystem.disableDepthTest();
                RenderSystem.depthMask(false);
                RenderSystem.blendFuncSeparate(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
                RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
                guiGraphics.blit(SKULL_HELMET, 0, 0, -90, 0, 0, res.getGuiScaledWidth(), res.getGuiScaledHeight(), res.getGuiScaledWidth(), res.getGuiScaledHeight());
                RenderSystem.depthMask(true);
                RenderSystem.enableDepthTest();
                RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
            }
        }
    }
}
