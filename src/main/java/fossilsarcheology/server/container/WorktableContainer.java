package fossilsarcheology.server.container;

import fossilsarcheology.server.ServerProxy;
import fossilsarcheology.server.block.entity.TileEntityWorktable;
import fossilsarcheology.server.message.MessageOpenBlockPos;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.DataSlot;
import net.minecraft.world.inventory.FurnaceResultSlot;
import net.minecraft.world.inventory.Slot;

public class WorktableContainer extends SyncedFieldContainer {
    public TileEntityWorktable worktable;

    public WorktableContainer(int id, Inventory var1, MessageOpenBlockPos message) {
        this(id, var1, (TileEntityWorktable) var1.player.level().getBlockEntity(message.pos()));
        this.worktable = (TileEntityWorktable) this.inventory;
    }

    public WorktableContainer(int id, Inventory var1, Container var2) {
        super(ServerProxy.GUI_WORKTABLE, id, var2);

        if (var2 instanceof TileEntityWorktable worktable) {
            this.worktable = worktable;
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

        this.addDataSlot(new DataSlot() {
            @Override
            public int get() {
                return worktable.currentItemBurnTime;
            }

            @Override
            public void set(int value) {
                worktable.currentItemBurnTime = value;
            }
        });

        this.addDataSlot(new DataSlot() {
            @Override
            public int get() {
                return worktable.furnaceBurnTime;
            }

            @Override
            public void set(int value) {
                worktable.furnaceBurnTime = value;
            }
        });

        this.addDataSlot(new DataSlot() {
            @Override
            public int get() {
                return worktable.furnaceCookTime;
            }

            @Override
            public void set(int value) {
                worktable.furnaceCookTime = value;
            }
        });
    }

    @Override
    public boolean stillValid(Player player) {
        return this.inventory.stillValid(player);
    }
}
