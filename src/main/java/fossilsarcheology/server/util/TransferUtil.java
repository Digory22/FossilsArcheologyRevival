package fossilsarcheology.server.util;

import io.github.fabricators_of_create.porting_lib.transfer.item.SlottedStackStorage;
import net.fabricmc.fabric.api.transfer.v1.item.ItemVariant;
import net.fabricmc.fabric.api.transfer.v1.storage.SlottedStorage;
import net.fabricmc.fabric.api.transfer.v1.storage.StorageUtil;
import net.fabricmc.fabric.api.transfer.v1.storage.StorageView;

public class TransferUtil {
    public static boolean isEmpty(SlottedStorage<ItemVariant> storage) {
        for (StorageView<ItemVariant> view : storage) {
            if (view.isResourceBlank() || view.getCapacity() == 0)
                return false;
        }

        return true;
    }

    public static void clear(SlottedStorage<ItemVariant> storage) {
        io.github.fabricators_of_create.porting_lib.transfer.TransferUtil.clearStorage(storage);
    }
}
