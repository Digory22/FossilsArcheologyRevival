package fossilsarcheology.mixin;

import net.minecraft.client.gui.components.SplashRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(SplashRenderer.class)
public interface SplashRendererAccessor {
    @Accessor
    String getSplash();

    @Accessor
    void setSplash(String splash);
}
