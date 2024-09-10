package fossilsarcheology.server.block.entity;

import io.github.fabricators_of_create.porting_lib.transfer.item.SlottedStackStorage;
import net.fabricmc.fabric.api.transfer.v1.item.ItemVariant;
import net.fabricmc.fabric.api.transfer.v1.storage.base.SingleSlotStorage;
import net.fabricmc.fabric.api.transfer.v1.transaction.TransactionContext;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

public class DirectionalInvWrapper implements SlottedStackStorage {
    private final SlottedStackStorage internal;
    private final Mode mode;

    public DirectionalInvWrapper(SlottedStackStorage internal, Mode mode) {
        this.internal = internal;
        this.mode = mode;
    }

    @Override
    public int getSlotCount() {
        return this.internal.getSlotCount();
    }

    @Override
    public SingleSlotStorage<ItemVariant> getSlot(int slot) {
        return this.internal.getSlot(slot);
    }

    @Override
    public ItemStack getStackInSlot(int slot) {
        return this.internal.getStackInSlot(slot);
    }

    @Override
    public long insertSlot(int slot, ItemVariant resource, long maxAmount, TransactionContext transaction) {
        return this.mode == Mode.INPUT ? this.internal.insertSlot(slot, resource ,maxAmount, transaction) : 0L;
    }

    @Override
    public long extractSlot(int slot, ItemVariant resource, long maxAmount, TransactionContext transaction) {
        return this.mode == Mode.OUTPUT ? this.internal.extractSlot(slot, resource, maxAmount, transaction) : 0L;
    }

    @Override
    public int getSlotLimit(int slot) {
        return this.internal.getSlotLimit(slot);
    }

    @Override
    public void setStackInSlot(int slot, @NotNull ItemStack stack) {
        if (this.mode == Mode.INPUT) {
            this.internal.setStackInSlot(slot, stack);
        }
    }

    @Override
    public long insert(ItemVariant resource, long maxAmount, TransactionContext transaction) {
        return this.mode == Mode.INPUT ? this.internal.insert(resource, maxAmount, transaction) : 0L;
    }

    @Override
    public long extract(ItemVariant resource, long maxAmount, TransactionContext transaction) {
        return this.mode == Mode.OUTPUT ? this.internal.extract(resource, maxAmount, transaction) : 0L;
    }

    public enum Mode {
        INPUT,
        OUTPUT
    }
}
