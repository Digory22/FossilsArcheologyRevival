package fossilsarcheology.server.container;

import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;

public class BlockEntityContainer extends AbstractContainerMenu {
    public final Container entity;

    public BlockEntityContainer(MenuType<? extends BlockEntityContainer> type, int id, Container entity) {
        super(type, id);
        this.entity = entity;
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

    @Override
    public boolean stillValid(Player player) {
        if (this.entity instanceof BlockEntity blockEntity) {
            return player.distanceToSqr(blockEntity.getBlockPos().getCenter()) < 8.0 * 8.0;
        } else {
            return this.entity.stillValid(player);
        }
    }
}
