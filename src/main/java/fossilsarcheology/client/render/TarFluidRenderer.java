package fossilsarcheology.client.render;

import fossilsarcheology.Revival;
import net.fabricmc.fabric.api.client.render.fluid.v1.FluidRenderHandler;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.material.FluidState;
import org.jetbrains.annotations.Nullable;

public class TarFluidRenderer implements FluidRenderHandler {
    private TextureAtlasSprite fluidSprite;
    private TextureAtlasSprite fluidFlowingSprite;

    @Override
    public TextureAtlasSprite[] getFluidSprites(@Nullable BlockAndTintGetter view, @Nullable BlockPos pos, FluidState state) {
        return new TextureAtlasSprite[] {
            fluidSprite,
            fluidFlowingSprite
        };
    }

    @Override
    public void reloadTextures(TextureAtlas textureAtlas) {
        fluidSprite = textureAtlas.getSprite(Revival.id("block/tar"));
        fluidFlowingSprite = textureAtlas.getSprite(Revival.id("block/tar_flowing"));
    }
}
