package fossilsarcheology.server.fabric;

import net.minecraft.core.HolderLookup;
import net.minecraft.network.Connection;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;

public interface CustomDataPacketHandlingBlockEntity extends io.github.fabricators_of_create.porting_lib.block.CustomDataPacketHandlingBlockEntity {
    @Override
    default void onDataPacket(Connection net, ClientboundBlockEntityDataPacket pkt, HolderLookup.Provider lookupProvider) {
        onDataPacket(net, pkt);
    }

    void onDataPacket(Connection connection, ClientboundBlockEntityDataPacket packet);
}
