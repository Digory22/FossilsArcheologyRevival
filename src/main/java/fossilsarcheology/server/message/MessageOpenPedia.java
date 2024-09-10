package fossilsarcheology.server.message;

import com.github.alexthe666.citadel.server.message.CitadelPacket;
import fossilsarcheology.Revival;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

public class MessageOpenPedia implements CitadelPacket {
    @Override
    public Type<? extends CustomPacketPayload> type() {
        return RevivalMessages.OPEN_PEDIA_TYPE;
    }

    @Environment(EnvType.CLIENT)
    @Override
    public void handleClient() {
        Revival.PROXY.openPedia();
    }

    public static final MessageOpenPedia MESSAGE = new MessageOpenPedia();
}
