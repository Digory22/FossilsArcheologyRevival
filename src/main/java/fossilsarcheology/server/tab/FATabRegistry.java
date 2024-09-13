package fossilsarcheology.server.tab;

import fossilsarcheology.Revival;
import fossilsarcheology.server.block.FABlockRegistry;
import fossilsarcheology.server.item.FAItemRegistry;
import fossilsarcheology.server.localization.Localizations;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class FATabRegistry {
    public static final CreativeModeTab BLOCKS = FabricItemGroup.builder()
        .icon(() -> new ItemStack(FABlockRegistry.WORKTABLE_ACTIVE))
        .title(Component.translatable(Localizations.TAB_BLOCKS))
        .build();
    public static final CreativeModeTab ITEMS = FabricItemGroup.builder()
        .icon(() -> new ItemStack(FAItemRegistry.BIOFOSSIL))
        .title(Component.translatable(Localizations.TAB_ITEMS))
        .build();

    public static void init() {
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, Revival.id("blocks"), BLOCKS);
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, Revival.id("items"), ITEMS);
    }
}