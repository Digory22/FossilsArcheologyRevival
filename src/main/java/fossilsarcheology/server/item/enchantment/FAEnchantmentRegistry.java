package fossilsarcheology.server.item.enchantment;

import fossilsarcheology.Revival;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;

public class FAEnchantmentRegistry {

    public static final ResourceKey<Enchantment> ENCHANTMENT_ARCHEOLOGY = ResourceKey.create(Registries.ENCHANTMENT, Revival.id("archeology"));
    public static final ResourceKey<Enchantment> ENCHANTMENT_PALEONTOLOGY = ResourceKey.create(Registries.ENCHANTMENT, Revival.id("paleontology"));

}
