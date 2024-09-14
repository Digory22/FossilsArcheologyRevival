package fossilsarcheology.server.container;

import fossilsarcheology.server.ServerProxy;
import fossilsarcheology.server.block.entity.TileEntityFeeder;
import fossilsarcheology.server.entity.prehistoric.Diet;
import fossilsarcheology.server.message.MessageOpenBlockPos;
import fossilsarcheology.server.util.FoodMappings;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.DataSlot;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public class FeederContainer extends SyncedFieldContainer {
    public TileEntityFeeder feeder;

    public int meat;
    public int plant;

    public FeederContainer(int id, Inventory playerInventory, MessageOpenBlockPos message) {
        this(id, playerInventory, (TileEntityFeeder) playerInventory.player.level().getBlockEntity(message.pos()));
        this.feeder = (TileEntityFeeder) this.inventory;
    }

    public FeederContainer(int id, Inventory playerInventory, Container container) {
        super(ServerProxy.GUI_FEEDER, id, container);

        this.addSlot(new Slot(container, 0, 60, 62) {
            public boolean mayPlace(ItemStack stack) {
                return FoodMappings.INSTANCE.getItemFoodAmount(stack, Diet.CARNIVORE_EGG) > 0 || FoodMappings.INSTANCE.getItemFoodAmount(stack, Diet.PISCCARNIVORE) > 0;
            }
        });
        this.addSlot(new Slot(container, 1, 104, 62) {
            public boolean mayPlace(ItemStack stack) {
                return FoodMappings.INSTANCE.getItemFoodAmount(stack, Diet.HERBIVORE) > 0;
            }
        });
        int var3;

        for (var3 = 0; var3 < 3; ++var3) {
            for (int var4 = 0; var4 < 9; ++var4) {
                this.addSlot(new Slot(playerInventory, var4 + var3 * 9 + 9, 8 + var4 * 18, 84 + var3 * 18));
            }
        }

        for (var3 = 0; var3 < 9; ++var3) {
            this.addSlot(new Slot(playerInventory, var3, 8 + var3 * 18, 142));
        }

        if (container instanceof TileEntityFeeder feeder) {
            this.feeder = feeder;
        }

        this.addDataSlot(new DataSlot() {
            @Override
            public int get() {
                return feeder.meat;
            }

            @Override
            public void set(int value) {
                feeder.meat = value;
            }
        });

        this.addDataSlot(new DataSlot() {
            @Override
            public int get() {
                return feeder.plant;
            }

            @Override
            public void set(int value) {
                feeder.plant = value;
            }
        });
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
        return this.inventory.stillValid(player);
    }
}
