package fossilsarcheology.server.api;

import net.minecraft.resources.ResourceLocation;

public interface SubtypeRenderedItem {
    int[] getUsedSubtypes();

    String getResource(ResourceLocation name, int metadata);
}
