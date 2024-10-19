package fossilsarcheology.server.container;

import fossilsarcheology.server.ServerProxy;
import fossilsarcheology.server.block.entity.TileEntityCultivate;
import fossilsarcheology.server.message.MessageOpenBlockPos;
import io.github.fabricators_of_create.porting_lib.transfer.item.ItemStackHandler;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.SimpleContainerData;
import net.minecraft.world.inventory.Slot;

public class CultivateContainer extends BlockEntityContainer {
    public static final int FUEL_TIME_ID = 0;
    public static final int TOTAL_FUEL_TIME_ID = 1;
    public static final int CULTIVATE_TIME_ID = 2;
    public static final int DNA_TYPE_ID = 3;
    public static final int ENERGY_ID = 4;

    private final ContainerData data;

    public TileEntityCultivate cultivate;

    public CultivateContainer(int id, Inventory playerInventory, MessageOpenBlockPos message) {
        this(id, playerInventory, new SimpleContainer(3), new SimpleContainerData(5));
        this.cultivate = (TileEntityCultivate) playerInventory.player.level().getBlockEntity(message.pos());
    }

    public CultivateContainer(int id, Inventory playerInventory, Container entity, ContainerData data) {
        super(ServerProxy.GUI_CULTIVATE, id, entity);
        this.data = data;

        if (entity instanceof TileEntityCultivate cultivate) {
            this.cultivate = cultivate;

            this.addSlot(new SlotItemHandlerPredicate(cultivate.inputInventory, 0, 49, 20, stack -> TileEntityCultivate.canPutStackInInput(stack)));
            this.addSlot(new SlotItemHandlerPredicate(cultivate.fuelInventory, 0, 81, 54, stack -> TileEntityCultivate.getItemFuelTime(stack) > 0));
            this.addSlot(new SlotItemHandlerPredicate(cultivate.wrappedOutputInventory, 0, 116, 21, stack -> false));
        } else {
            this.addSlot(new SlotItemHandlerPredicate(new ItemStackHandler(), 0, 49, 20, stack -> TileEntityCultivate.canPutStackInInput(stack)));
            this.addSlot(new SlotItemHandlerPredicate(new ItemStackHandler(), 0, 81, 54, stack -> TileEntityCultivate.getItemFuelTime(stack) > 0));
            this.addSlot(new SlotItemHandlerPredicate(new ItemStackHandler(), 0, 116, 21, stack -> false));
        }

        for (int column = 0; column < 3; ++column) {
            for (int row = 0; row < 9; ++row) {
                this.addSlot(new Slot(playerInventory, row + column * 9 + 9, 8 + row * 18, 84 + column * 18));
            }
        }

        for (int column = 0; column < 9; ++column) {
            this.addSlot(new Slot(playerInventory, column, 8 + column * 18, 142));
        }

        this.addDataSlots(data);
    }

    public int getFuelTime() {
        return this.data.get(FUEL_TIME_ID);
    }

    public int getTotalFuelTime() {
        return this.data.get(TOTAL_FUEL_TIME_ID);
    }

    public int getCultivationTime() {
        return this.data.get(CULTIVATE_TIME_ID);
    }

    public int getDnaType() {
        return this.data.get(DNA_TYPE_ID);
    }

    public int getEnergy() {
        return this.data.get(ENERGY_ID);
    }
}
