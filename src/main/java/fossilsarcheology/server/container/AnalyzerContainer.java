package fossilsarcheology.server.container;

import fossilsarcheology.server.ServerProxy;
import fossilsarcheology.server.block.entity.TileEntityAnalyzer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.FurnaceResultSlot;
import net.minecraft.world.inventory.Slot;

public class AnalyzerContainer extends SyncedFieldContainer {
    private final TileEntityAnalyzer analyzer;

    public AnalyzerContainer(int id, Inventory inventory) {
        super(ServerProxy.GUI_ANALYZER, id, inventory);
        this.analyzer = null;
    }

    public AnalyzerContainer(int id, Inventory playerInventory, TileEntityAnalyzer tile) {
        super(ServerProxy.GUI_ANALYZER, id, playerInventory);
        this.analyzer = tile;
        for (int column = 0; column < 3; ++column) {
            for (int row = 0; row < 3; ++row) {
                this.addSlot(new Slot(this.analyzer, row + column * 3, 20 + row * 18, 17 + column * 18));
            }
        }
        this.addSlot(new FurnaceResultSlot(playerInventory.player, this.analyzer, 9, 116, 21));
        for (int slot = 0; slot < 3; ++slot) {
            this.addSlot(new FurnaceResultSlot(playerInventory.player, this.analyzer, 10 + slot, 111 + 18 * slot, 53));
        }
        for (int column = 0; column < 3; ++column) {
            for (int row = 0; row < 9; ++row) {
                this.addSlot(new Slot(playerInventory, row + column * 9 + 9, 8 + row * 18, 84 + column * 18));
            }
        }
        for (int row = 0; row < 9; ++row) {
            this.addSlot(new Slot(playerInventory, row, 8 + row * 18, 142));
        }
    }

    @Override
    public boolean stillValid(Player player) {
        return this.analyzer.stillValid(player);
    }
}
