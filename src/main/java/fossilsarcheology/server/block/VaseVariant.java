package fossilsarcheology.server.block;

import fossilsarcheology.Revival;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.StringRepresentable;

public enum VaseVariant implements StringRepresentable {
    DAMAGED("damaged"),
    RESTORED("restored"),
    RED_FIGURE("red_figure"),
    BLACK_FIGURE("black_figure"),
    PORCELAIN("porcelain");

    private final String name;
    private final ResourceLocation voluteTexture;
    private final ResourceLocation amphoraTexture;
    private final ResourceLocation kylixTexture;

    VaseVariant(String name) {
        this.name = name;
        this.voluteTexture = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/blocks/vases/vase_" + name + "_volute.png");
        this.amphoraTexture = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/blocks/vases/vase_" + name + "_amphora.png");
        this.kylixTexture = ResourceLocation.fromNamespaceAndPath(Revival.MODID, "textures/blocks/vases/vase_" + name + "_kylix.png");
    }

    public static VaseVariant get(int meta) {
        return values()[meta % values().length];
    }

    @Override
    public String getSerializedName() {
        return this.name;
    }

    public ResourceLocation getVoluteTexture() {
        return this.voluteTexture;
    }

    public ResourceLocation getAmphoraTexture() {
        return this.amphoraTexture;
    }

    public ResourceLocation getKylixTexture() {
        return this.kylixTexture;
    }
}
