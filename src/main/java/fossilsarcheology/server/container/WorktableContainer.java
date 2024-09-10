package fossilsarcheology.server.container;

import fossilsarcheology.server.ServerProxy;
import fossilsarcheology.server.block.entity.TileEntityWorktable;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.FurnaceResultSlot;
import net.minecraft.world.inventory.Slot;

public class WorktableContainer extends SyncedFieldContainer {
    public WorktableContainer(int id, Inventory var1) {
        this(id, var1, new SimpleContainer(3));
    }

    public WorktableContainer(int id, Inventory var1, Container var2) {
        super(ServerProxy.GUI_WORKTABLE, id, var2);

        if (var2 instanceof TileEntityWorktable worktable) {
            this.addSlot(new Slot(worktable, 0, 49, 20));
            this.addSlot(new Slot(worktable, 1, 81, 54));
            this.addSlot(new FurnaceResultSlot(var1.player, worktable, 2, 116, 21));
        }
        int var3;

        for (var3 = 0; var3 < 3; ++var3) {
            for (int var4 = 0; var4 < 9; ++var4) {
                this.addSlot(new Slot(var1, var4 + var3 * 9 + 9, 8 + var4 * 18, 84 + var3 * 18));
            }
        }

        for (var3 = 0; var3 < 9; ++var3) {
            this.addSlot(new Slot(var1, var3, 8 + var3 * 18, 142));
        }
    }

    @Override
    public boolean stillValid(Player player) {
        return this.inventory.stillValid(player);
    }
}
