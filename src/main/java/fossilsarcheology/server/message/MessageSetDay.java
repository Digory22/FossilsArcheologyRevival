package fossilsarcheology.server.message;

import com.github.alexthe666.citadel.server.message.CitadelPacket;
import fossilsarcheology.server.entity.prehistoric.EntityPrehistoric;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.world.entity.Entity;

public class MessageSetDay implements CitadelPacket {

    public int dinosaurID;
    public boolean isDay;

    public MessageSetDay(int dinosaurID, boolean isDay) {
        this.dinosaurID = dinosaurID;
        this.isDay = isDay;
    }

    public MessageSetDay() {
    }

    public int getDinosaurID() {
        return dinosaurID;
    }

    public boolean isDay() {
        return isDay;
    }

    @Override
    @Environment(EnvType.CLIENT)
    public void handleClient() {
        var player = Minecraft.getInstance().player;
        Entity entity = player.level().getEntity(this.dinosaurID);

        if (entity instanceof EntityPrehistoric) {
            EntityPrehistoric prehistoric = (EntityPrehistoric) entity;
            prehistoric.isDaytime = this.isDay;
        }
    }

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return RevivalMessages.SET_DAY_TYPE;
    }
}