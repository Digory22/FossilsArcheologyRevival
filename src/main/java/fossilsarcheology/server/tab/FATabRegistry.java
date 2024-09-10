package fossilsarcheology.server.tab;

import fossilsarcheology.server.block.FABlockRegistry;
import fossilsarcheology.server.item.FAItemRegistry;
import fossilsarcheology.server.localization.Localizations;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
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
}