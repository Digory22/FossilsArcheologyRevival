package fossilsarcheology.server.api;

import net.minecraft.resources.ResourceLocation;

public interface DefaultRenderedItem {
    default String getResource(ResourceLocation registryName) {
        return registryName.getPath();
    }
}
