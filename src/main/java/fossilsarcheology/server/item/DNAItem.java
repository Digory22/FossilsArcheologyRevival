package fossilsarcheology.server.item;

import fossilsarcheology.server.advancement.DNATrigger;
import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.entity.prehistoric.PrehistoricEntityType;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class DNAItem extends PrehistoricItemEntity implements DefaultRenderedItem {
    public static final DNATrigger DNA_TRIGGER = CriteriaTriggers.register("fossil:dna", new DNATrigger());

    public DNAItem(PrehistoricEntityType type) {
        super("dna", type, new Properties());
    }

    public boolean isBugDNA() {
        return type == PrehistoricEntityType.NAUTILUS || type == PrehistoricEntityType.MEGANEURA || type == PrehistoricEntityType.ARTHROPLEURA;
    }

    public void baseTick(ItemStack stack, Level worldIn, Entity entityIn, int itemSlot, boolean isSelected) {
        if (!worldIn.isClientSide && entityIn instanceof ServerPlayer) {
            DNA_TRIGGER.trigger((ServerPlayer) entityIn);
        }
    }
}
