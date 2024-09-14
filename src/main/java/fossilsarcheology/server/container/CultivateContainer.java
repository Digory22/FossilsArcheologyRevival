package fossilsarcheology.server.container;

import fossilsarcheology.server.ServerProxy;
import fossilsarcheology.server.block.entity.TileEntityCultivate;
import fossilsarcheology.server.message.MessageOpenBlockPos;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.DataSlot;
import net.minecraft.world.inventory.Slot;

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

    public TileEntityCultivate cultivate;

    public CultivateContainer(int id, Inventory playerInventory, MessageOpenBlockPos message) {
        this(id, playerInventory, (TileEntityCultivate) playerInventory.player.level().getBlockEntity(message.pos()));
    }

    public CultivateContainer(int id, Inventory playerInventory, Container entity) {
        super(ServerProxy.GUI_CULTIVATE, id, entity);

        if (entity instanceof TileEntityCultivate cultivate) {
            this.cultivate = cultivate;

            this.addSlot(new SlotItemHandlerPredicate(cultivate.inputInventory, 0, 49, 20, stack -> TileEntityCultivate.canPutStackInInput(stack)));
            this.addSlot(new SlotItemHandlerPredicate(cultivate.fuelInventory, 0, 81, 54, stack -> TileEntityCultivate.getItemFuelTime(stack) > 0));
            this.addSlot(new SlotItemHandlerPredicate(cultivate.wrappedOutputInventory, 0, 116, 21, stack -> false));
        }

        for (int column = 0; column < 3; ++column) {
            for (int row = 0; row < 9; ++row) {
                this.addSlot(new Slot(playerInventory, row + column * 9 + 9, 8 + row * 18, 84 + column * 18));
            }
        }

        for (int column = 0; column < 9; ++column) {
            this.addSlot(new Slot(playerInventory, column, 8 + column * 18, 142));
        }

        this.addDataSlot(new DataSlot() {
            @Override
            public int get() {
                return fuelTime;
            }

            @Override
            public void set(int value) {
                fuelTime = value;
            }
        });

        this.addDataSlot(new DataSlot() {
            @Override
            public int get() {
                return totalFuelTime;
            }

            @Override
            public void set(int value) {
                totalFuelTime = value;
            }
        });

        this.addDataSlot(new DataSlot() {
            @Override
            public int get() {
                return cultivationTime;
            }

            @Override
            public void set(int value) {
                cultivationTime = value;
            }
        });

        this.addDataSlot(new DataSlot() {
            @Override
            public int get() {
                return dnaType;
            }

            @Override
            public void set(int value) {
                dnaType = value;
            }
        });

        this.addDataSlot(new DataSlot() {
            @Override
            public int get() {
                return energy;
            }

            @Override
            public void set(int value) {
                energy = value;
            }
        });
    }
}
