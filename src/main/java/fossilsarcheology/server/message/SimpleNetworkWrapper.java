package fossilsarcheology.server.message;

import com.github.alexthe666.citadel.server.message.CitadelPacket;
import io.github.fabricators_of_create.porting_lib.core.util.ServerLifecycleHooks;
import net.fabricmc.fabric.api.networking.v1.PlayerLookup;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;

public class SimpleNetworkWrapper {
    public void sendToAll(CitadelPacket packet) {
        PlayerLookup.all(ServerLifecycleHooks.getCurrentServer())
            .forEach(player -> {
                ServerPlayNetworking.send(player, packet);
            });
    }
}
