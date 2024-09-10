package fossilsarcheology.server.message;

import com.github.alexthe666.citadel.server.message.CitadelPacket;
import fossilsarcheology.server.entity.EntityDinosaurEgg;
import fossilsarcheology.server.entity.prehistoric.PrehistoricEntityType;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.world.entity.Entity;

public class MessageUpdateEgg implements CitadelPacket {

    public int dinosaurID;
    public int ordinal;

    public MessageUpdateEgg(int dinosaurID, int ordinal) {
        this.dinosaurID = dinosaurID;
        this.ordinal = ordinal;
    }

    public MessageUpdateEgg() {
    }

    public int getDinosaurID() {
        return dinosaurID;
    }

    public int getOrdinal() {
        return ordinal;
    }

    @Override
    @Environment(EnvType.CLIENT)
    public void handleClient() {
        var player = Minecraft.getInstance().player;
        Entity entity = player.level().getEntity(this.dinosaurID);

        if (entity instanceof EntityDinosaurEgg) {
            EntityDinosaurEgg egg = (EntityDinosaurEgg) entity;
            egg.selfType = PrehistoricEntityType.values()[this.ordinal];
        }
    }

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return RevivalMessages.UPDATE_EGG_TYPE;
    }
}