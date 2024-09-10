package fossilsarcheology.server.message;

import com.github.alexthe666.citadel.server.message.CitadelPacket;
import fossilsarcheology.server.entity.utility.EntityToyBall;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.world.entity.Entity;

public class MessageRollBall implements CitadelPacket {

    public int ballID;
    public int rollTicks;

    public MessageRollBall(int ballID, int rollTicks) {
        this.ballID = ballID;
        this.rollTicks = rollTicks;
    }

    public MessageRollBall() {
    }

    public int getBallID() {
        return ballID;
    }

    public int getRollTicks() {
        return rollTicks;
    }

    @Override
    @Environment(EnvType.CLIENT)
    public void handleClient() {
        var player = Minecraft.getInstance().player;
        Entity entity = player.level().getEntity(this.ballID);
        if (entity instanceof EntityToyBall) {
            EntityToyBall ball = (EntityToyBall) entity;
            ball.rollValue = this.rollTicks;
        }
    }

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return RevivalMessages.ROLL_BALL_TYPE;
    }
}