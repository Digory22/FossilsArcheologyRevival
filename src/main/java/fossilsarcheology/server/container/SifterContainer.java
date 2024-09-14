package fossilsarcheology.server.container;

import fossilsarcheology.server.ServerProxy;
import fossilsarcheology.server.block.entity.TileEntitySifter;
import fossilsarcheology.server.message.MessageOpenBlockPos;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.DataSlot;
import net.minecraft.world.inventory.FurnaceResultSlot;
import net.minecraft.world.inventory.Slot;

public class SifterContainer extends SyncedFieldContainer {
    public TileEntitySifter sifter;

    public SifterContainer(int id, Inventory var1, MessageOpenBlockPos message) {
        this(id, var1, (TileEntitySifter) var1.player.level().getBlockEntity(message.pos()));
        this.sifter = (TileEntitySifter) this.getInventory();
    }

    public SifterContainer(int id, Inventory var1, Container var2) {
        super(ServerProxy.GUI_SIFTER, id, var2);
        int var3;
        int var4;

        // Sifter input
        this.addSlot(new Slot(this.inventory, 0, 80, 10));

        // Sifter output
        for (var3 = 0; var3 < 5; ++var3) {
            this.addSlot(new FurnaceResultSlot(var1.player, this.inventory, 1 + var3, 44 + 18 * var3, 62));
        }

        // player inventory
        for (var3 = 0; var3 < 3; ++var3) {
            for (var4 = 0; var4 < 9; ++var4) {
                this.addSlot(new Slot(var1, var4 + var3 * 9 + 9, 8 + var4 * 18, 84 + var3 * 18));
            }
        }

        // player hotbar
        for (var3 = 0; var3 < 9; ++var3) {
            this.addSlot(new Slot(var1, var3, 8 + var3 * 18, 142));
        }

        this.sifter = (TileEntitySifter) var2;

        this.addDataSlot(new DataSlot() {
            @Override
            public int get() {
                return sifter.sifterCookTime;
            }

            @Override
            public void set(int value) {
                sifter.sifterCookTime = value;
            }
        });
    }

    @Override
    public boolean stillValid(Player player) {
        return this.inventory.stillValid(player);
    }
}
