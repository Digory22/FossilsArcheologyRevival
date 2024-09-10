package fossilsarcheology.server.api;

import net.minecraft.world.level.block.state.properties.Property;

public interface IgnoreRenderProperty {
    Property<?>[] getIgnoredProperties();
}
