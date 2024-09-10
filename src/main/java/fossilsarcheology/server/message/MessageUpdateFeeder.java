package fossilsarcheology.server.message;

import com.github.alexthe666.citadel.server.message.CitadelPacket;
import fossilsarcheology.server.block.entity.TileEntityFeeder;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;

public class MessageUpdateFeeder implements CitadelPacket {

    public BlockPos blockPos;
    public int meat;
    public int plant;

    public MessageUpdateFeeder(BlockPos blockPos, int meat, int plant) {
        this.blockPos = blockPos;
        this.meat = meat;
        this.plant = plant;

    }

    public MessageUpdateFeeder() {
    }

    public BlockPos getBlockPos() {
        return blockPos;
    }

    public int getMeat() {
        return meat;
    }

    public int getPlant() {
        return plant;
    }

    @Override
    @Environment(EnvType.CLIENT)
    public void handleClient() {
        var client = Minecraft.getInstance();
        BlockPos pos = this.blockPos;
        if (client.level.getBlockEntity(pos) != null && client.level.getBlockEntity(pos) instanceof TileEntityFeeder) {
            TileEntityFeeder feeder = (TileEntityFeeder) client.level.getBlockEntity(pos);
            feeder.setField(0, this.meat);
            feeder.setField(1, this.plant);
        }
    }

    @Override
    public void handleServer(ServerPlayer player) {
        BlockPos pos = this.blockPos;
        if (player.level().getBlockEntity(pos) != null && player.level().getBlockEntity(pos) instanceof TileEntityFeeder) {
            TileEntityFeeder feeder = (TileEntityFeeder) player.level().getBlockEntity(pos);
            feeder.setField(0, this.meat);
            feeder.setField(1, this.plant);
        }
    }

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return RevivalMessages.UPDATE_FEEDER_TYPE;
    }
}