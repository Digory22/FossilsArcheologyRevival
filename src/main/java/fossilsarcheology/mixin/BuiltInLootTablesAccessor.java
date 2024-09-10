package fossilsarcheology.mixin;

import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootTable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(BuiltInLootTables.class)
public interface BuiltInLootTablesAccessor {
    @Invoker
    static ResourceKey<LootTable> callRegister(ResourceKey<LootTable> name) {
        throw new UnsupportedOperationException();
    }
}
