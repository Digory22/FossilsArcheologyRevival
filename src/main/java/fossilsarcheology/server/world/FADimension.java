package fossilsarcheology.server.world;

import fossilsarcheology.Revival;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;

public class FADimension {
    public static final ResourceKey<Level> DARKNESS_LAIR = ResourceKey.create(Registries.DIMENSION, Revival.id("darkness_lair"));
    public static final ResourceKey<Level> TREASURE = ResourceKey.create(Registries.DIMENSION, Revival.id("treasure"));
}
