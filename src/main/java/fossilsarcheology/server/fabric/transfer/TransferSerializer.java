package fossilsarcheology.server.fabric.transfer;

import net.fabricmc.fabric.api.transfer.v1.item.ItemVariant;
import net.fabricmc.fabric.api.transfer.v1.storage.SlottedStorage;
import net.fabricmc.fabric.api.transfer.v1.storage.StorageView;
import net.fabricmc.fabric.api.transfer.v1.transaction.Transaction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;
import net.minecraft.world.item.ItemStack;

public class TransferSerializer {
    public static void readNBT(SlottedStorage<ItemVariant> storage, CompoundTag tag) {
        var size = tag.getInt("Size");
        if (storage.getSlotCount() < size)
            throw new IllegalStateException("how the fuck");

        var slots = tag.getList("Slots", CompoundTag.TAG_COMPOUND);
        try (Transaction transaction = Transaction.openOuter()) {
            for (Tag slotUncast : slots) {
                var slotTag = (CompoundTag) slotUncast;

                if (!slotTag.contains("Slot", Tag.TAG_INT) || !slotTag.contains("Item", Tag.TAG_COMPOUND))
                    continue;

                int slot = slotTag.getInt("Slot");
                ItemStack stack = ItemStack.CODEC.parse(NbtOps.INSTANCE, slotTag.get("Item")).getOrThrow();

                storage.getSlot(slot).insert(ItemVariant.of(stack), stack.getCount(), transaction);
            }
            transaction.commit();
        }
    }

    public static CompoundTag writeNBT(SlottedStorage<ItemVariant> storage) {
        var tag = new CompoundTag();
        tag.putInt("Size", storage.getSlotCount());

        var slots = new ListTag();
        int slotIndex = 0;
        for (StorageView<ItemVariant> view : storage) {
            int currentSlot = slotIndex++;
            var slotTag = new CompoundTag();

            if (!view.isResourceBlank()) {
                var item = view.getResource().toStack((int) view.getAmount());
                var encoded = ItemStack.CODEC.encodeStart(NbtOps.INSTANCE, item).getOrThrow();
                slotTag.put("Item", encoded);
                slotTag.putInt("Slot", currentSlot);
            }

            slots.add(slotTag);
        }

        tag.put("Slots", slots);
        return tag;
    }
}
