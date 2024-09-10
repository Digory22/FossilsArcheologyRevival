package fossilsarcheology.server.fabric;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.RenderType;

public interface CustomRenderLayerBlock {
    @Environment(EnvType.CLIENT)
    default RenderType getRenderLayer() {
        return RenderType.cutoutMipped();
    }
}
