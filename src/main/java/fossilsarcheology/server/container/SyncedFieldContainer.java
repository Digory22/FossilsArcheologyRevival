package fossilsarcheology.server.container;

import fossilsarcheology.mixin.AbstractContainerMenuAccessor;
import fossilsarcheology.server.fabric.FieldedDataBlockEntity;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerListener;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.ChestBlockEntity;

public abstract class SyncedFieldContainer extends AbstractContainerMenu {
    private final int[] fields;
    protected final Container inventory;

    public SyncedFieldContainer(MenuType<?> type, int id, Container inventory) {
        super(type, id);
        this.inventory = inventory;
        if (inventory instanceof FieldedDataBlockEntity fielded) {
            this.fields = new int[fielded.getFieldCount()];
        } else {
            this.fields = new int[0];
        }

        this.addSlotListener(new ContainerListener() {
            @Override
            public void slotChanged(AbstractContainerMenu containerToSend, int dataSlotIndex, ItemStack stack) {
            }

            @Override
            public void dataChanged(AbstractContainerMenu containerMenu, int dataSlotIndex, int value) {
                updateProgressBar(dataSlotIndex, value);
            }
        });
    }

    @Override
    public void sendAllDataToRemote() {
        super.sendAllDataToRemote();

        if (!(inventory instanceof FieldedDataBlockEntity fielded))
            return;

        for (ContainerListener listener : ((AbstractContainerMenuAccessor) this).getContainerListeners()) {
            for (int fieldIndex = 0; fieldIndex < fields.length; fieldIndex++) {
                int field = fielded.getField(fieldIndex);
                if (field != this.fields[fieldIndex]) {
                    listener.dataChanged(this, fieldIndex, field);
                }
            }
        }
        for (int fieldIndex = 0; fieldIndex < this.fields.length; fieldIndex++) {
            this.fields[fieldIndex] = fielded.getField(fieldIndex);
        }
    }

    public Container getInventory() {
        return inventory;
    }

    @Environment(EnvType.CLIENT)
    public void updateProgressBar(int id, int data) {
        if (inventory instanceof FieldedDataBlockEntity fielded)
            fielded.setField(id, data);
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        ItemStack transferred = ItemStack.EMPTY;
        Slot slot = this.getSlot(index);
        int otherSlots = this.slots.size() - 36;
        if (slot != null && slot.hasItem()) {
            ItemStack current = slot.getItem();
            transferred = current.copy();
            if (index < otherSlots) {
                if (!this.moveItemStackTo(current, otherSlots, this.slots.size(), true)) {
                    return ItemStack.EMPTY;
                }
            } else if (!this.moveItemStackTo(current, 0, otherSlots, false)) {
                return ItemStack.EMPTY;
            }
            if (current.getCount() == 0) {
                slot.set(ItemStack.EMPTY);
            } else {
                slot.setChanged();
            }
        }
        return transferred;
    }
}
