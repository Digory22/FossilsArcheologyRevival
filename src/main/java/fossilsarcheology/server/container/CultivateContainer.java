package fossilsarcheology.server.container;

import fossilsarcheology.mixin.AbstractContainerMenuAccessor;
import fossilsarcheology.server.ServerProxy;
import fossilsarcheology.server.block.entity.TileEntityCultivate;
import io.github.fabricators_of_create.porting_lib.transfer.item.SlottedStackStorage;
import net.fabricmc.fabric.api.transfer.v1.item.ItemStorage;
import net.fabricmc.fabric.api.transfer.v1.item.ItemVariant;
import net.fabricmc.fabric.api.transfer.v1.storage.Storage;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerListener;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public class CultivateContainer extends BlockEntityContainer {
    private static final int FUEL_TIME_ID = 0;
    private static final int TOTAL_FUEL_TIME_ID = 1;
    private static final int CULTIVATE_TIME_ID = 2;
    private static final int DNA_TYPE_ID = 3;
    private static final int ENERGY_ID = 4;

    public int fuelTime;
    public int totalFuelTime;
    public int cultivationTime;
    public int dnaType;
    public int energy;

    public CultivateContainer(int id, Inventory playerInventory) {
        this(id, playerInventory, new SimpleContainer(3));
    }

    public CultivateContainer(int id, Inventory playerInventory, Container entity) {
        super(ServerProxy.GUI_CULTIVATE, id, entity);

        if (entity instanceof TileEntityCultivate cultivate) {
            Storage<ItemVariant> itemHandler = ItemStorage.SIDED.find(cultivate.getLevel(), cultivate.getBlockPos(), null);
            if (!(itemHandler instanceof SlottedStackStorage handler)) {
                return;
            }

            this.addSlot(new SlotItemHandlerPredicate(handler, 0, 49, 20, stack -> TileEntityCultivate.canPutStackInInput(stack)));
            this.addSlot(new SlotItemHandlerPredicate(handler, 1, 81, 54, stack -> TileEntityCultivate.getItemFuelTime(stack) > 0));
            this.addSlot(new SlotItemHandlerPredicate(handler, 2, 116, 21, stack -> false));
        }

        for (int column = 0; column < 3; ++column) {
            for (int row = 0; row < 9; ++row) {
                this.addSlot(new Slot(playerInventory, row + column * 9 + 9, 8 + row * 18, 84 + column * 18));
            }
        }

        for (int column = 0; column < 9; ++column) {
            this.addSlot(new Slot(playerInventory, column, 8 + column * 18, 142));
        }

        this.addSlotListener(new ContainerListener() {
            @Override
            public void slotChanged(AbstractContainerMenu containerToSend, int dataSlotIndex, ItemStack stack) {
            }

            @Override
            public void dataChanged(AbstractContainerMenu containerMenu, int dataSlotIndex, int data) {
                switch (dataSlotIndex) {
                    case FUEL_TIME_ID:
                        CultivateContainer.this.fuelTime = data;
                        break;
                    case TOTAL_FUEL_TIME_ID:
                        CultivateContainer.this.totalFuelTime = data;
                        break;
                    case CULTIVATE_TIME_ID:
                        CultivateContainer.this.cultivationTime = data;
                        break;
                    case DNA_TYPE_ID:
                        CultivateContainer.this.dnaType = data;
                        break;
                    case ENERGY_ID:
                        CultivateContainer.this.energy = data;
                        break;
                }
            }
        });
    }

    @Override
    public void broadcastChanges() {
        if (!(this.entity instanceof TileEntityCultivate cultivate))
            return;

        int newFuelTime = cultivate.fuelTime;
        int newTotalFuelTime = cultivate.totalFuelTime;
        int newCultivationTime = cultivate.cultivationTime;
        int newEnergy = cultivate.energyStorage.energy;
        int newDnaType = cultivate.getDNAType();
        if (newFuelTime != this.fuelTime) {
            ((AbstractContainerMenuAccessor) this).getContainerListeners().forEach(listener -> listener.dataChanged(this, FUEL_TIME_ID, newFuelTime));
            this.fuelTime = newFuelTime;
        }
        if (newTotalFuelTime != this.totalFuelTime) {
            ((AbstractContainerMenuAccessor) this).getContainerListeners().forEach(listener -> listener.dataChanged(this, TOTAL_FUEL_TIME_ID, newTotalFuelTime));
            this.totalFuelTime = newTotalFuelTime;
        }
        if (newCultivationTime != this.cultivationTime) {
            ((AbstractContainerMenuAccessor) this).getContainerListeners().forEach(listener -> listener.dataChanged(this, CULTIVATE_TIME_ID, newCultivationTime));
            this.cultivationTime = newCultivationTime;
        }
        if (newDnaType != this.dnaType) {
            ((AbstractContainerMenuAccessor) this).getContainerListeners().forEach(listener -> listener.dataChanged(this, DNA_TYPE_ID, newDnaType));
            this.dnaType = newDnaType;
        }
        if (newEnergy != this.energy) {
            ((AbstractContainerMenuAccessor) this).getContainerListeners().forEach(listener -> listener.dataChanged(this, ENERGY_ID, newEnergy));
            this.energy = newEnergy;
        }
        super.broadcastChanges();
    }
}
