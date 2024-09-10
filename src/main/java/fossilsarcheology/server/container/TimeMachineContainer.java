package fossilsarcheology.server.container;

import fossilsarcheology.server.ServerProxy;
import fossilsarcheology.server.block.entity.TileEntityTimeMachine;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public class TimeMachineContainer extends AbstractContainerMenu {
    private final Container timeMachine;

    public TimeMachineContainer(int containerId, Inventory var1) {
        this(containerId, var1, new SimpleContainer(1));
    }

    public TimeMachineContainer(int containerId, Inventory var1, Container container) {
        super(ServerProxy.GUI_TIME_MACHINE, containerId);

        this.timeMachine = container;
        int var3;
        int var4;
        this.addSlot(new Slot(container, 0, 35, 46));
        for (var3 = 0; var3 < 3; ++var3) {
            for (var4 = 0; var4 < 9; ++var4) {
                this.addSlot(new Slot(var1, var4 + var3 * 9 + 9, 7 + var4 * 18, 107 + var3 * 18));
            }
        }
        for (var3 = 0; var3 < 9; ++var3) {
            this.addSlot(new Slot(var1, var3, 7 + var3 * 18, 165));
        }
    }

    public Container getTimeMachine() {
        return timeMachine;
    }

    @Override
    public boolean stillValid(Player var1) {
        return this.timeMachine.stillValid(var1);
    }

    @Override
    public ItemStack quickMoveStack(Player player, int slotIndex) {
        ItemStack transferred = ItemStack.EMPTY;
        Slot slot = this.slots.get(slotIndex);
        int otherSlots = this.slots.size() - 36;
        if (slot != null && slot.hasItem()) {
            ItemStack current = slot.getItem();
            transferred = current.copy();
            if (slotIndex < otherSlots) {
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
