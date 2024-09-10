package fossilsarcheology.server.util;

import fossilsarcheology.mixin.BuiltInLootTablesAccessor;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;

public class LootTableList {
    public static ResourceLocation register(ResourceLocation location) {
        BuiltInLootTablesAccessor.callRegister(ResourceKey.create(Registries.LOOT_TABLE, location));
        return location;
    }
}
