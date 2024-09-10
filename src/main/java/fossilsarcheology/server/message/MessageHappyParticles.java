package fossilsarcheology.server.message;

import com.github.alexthe666.citadel.server.message.CitadelPacket;
import fossilsarcheology.Revival;
import fossilsarcheology.server.entity.prehistoric.EntityPrehistoric;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.Item;

public class MessageHappyParticles implements CitadelPacket {

    public int dinosaurID;

    public MessageHappyParticles(int dinosaurID) {
        this.dinosaurID = dinosaurID;
    }

    public MessageHappyParticles() {
    }

    public int getDinosaurID() {
        return dinosaurID;
    }

    public static void addParticle(Entity entity, Item item) {
        RandomSource rand = RandomSource.create();
        double motionX = rand.nextGaussian() * 0.07D;
        double motionY = rand.nextGaussian() * 0.07D;
        double motionZ = rand.nextGaussian() * 0.07D;
        float f = (float) (rand.nextFloat() * (entity.getBoundingBox().maxX - entity.getBoundingBox().minX) + entity.getBoundingBox().minX);
        float f1 = (float) (rand.nextFloat() * (entity.getBoundingBox().maxY - entity.getBoundingBox().minY) + entity.getBoundingBox().minY);
        float f2 = (float) (rand.nextFloat() * (entity.getBoundingBox().maxZ - entity.getBoundingBox().minZ) + entity.getBoundingBox().minZ);
        Revival.PROXY.spawnPacketHeartParticles(entity.level(), f, f1, f2, motionX, motionY, motionZ);

    }

    @Override
    @Environment(EnvType.CLIENT)
    public void handleClient() {
        var player = Minecraft.getInstance().player;
        Entity entity = player.level().getEntity(this.dinosaurID);

        if (entity instanceof EntityPrehistoric) {
            EntityPrehistoric prehistoric = (EntityPrehistoric) entity;

        }
    }

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return RevivalMessages.HAPPY_PARTICLES_TYPE;
    }
}
