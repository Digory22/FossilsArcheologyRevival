package fossilsarcheology.server.message;

import com.github.alexthe666.citadel.server.message.CitadelPacket;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

public record MessageOpenBlockPos(
    BlockPos pos
) implements CitadelPacket {
    @Override
    public Type<? extends CustomPacketPayload> type() {
        return RevivalMessages.OPEN_BLOCK_POS;
    }

    @Environment(EnvType.CLIENT)
    @Override
    public void handleClient() {
    }
}
