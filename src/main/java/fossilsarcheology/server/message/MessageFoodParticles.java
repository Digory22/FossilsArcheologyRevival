package fossilsarcheology.server.message;


import com.github.alexthe666.citadel.server.message.CitadelPacket;
import fossilsarcheology.Revival;
import fossilsarcheology.server.entity.prehistoric.EntityPrehistoric;
import net.minecraft.client.Minecraft;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class MessageFoodParticles implements CitadelPacket {

    public int dinosaurID;
    public ItemStack foodItem;

    public MessageFoodParticles(int dinosaurID) {
        this.dinosaurID = dinosaurID;
    }

    public MessageFoodParticles(int dinosaurID, ItemStack foodItem) {
        this.dinosaurID = dinosaurID;
        this.foodItem = foodItem;
    }

    public MessageFoodParticles() {
    }

    public int getDinosaurID() {
        return dinosaurID;
    }

    public ItemStack getFoodItem() {
        return foodItem;
    }

    public static void spawnItemParticle(Entity entity, Item item) {
        RandomSource rand = RandomSource.create();
        double motionX = rand.nextGaussian() * 0.07D;
        double motionY = rand.nextGaussian() * 0.07D;
        double motionZ = rand.nextGaussian() * 0.07D;
        float f = (float) (rand.nextFloat() * (entity.getBoundingBox().maxX - entity.getBoundingBox().minX) + entity.getBoundingBox().minX);
        float f1 = (float) (rand.nextFloat() * (entity.getBoundingBox().maxY - entity.getBoundingBox().minY) + entity.getBoundingBox().minY);
        float f2 = (float) (rand.nextFloat() * (entity.getBoundingBox().maxZ - entity.getBoundingBox().minZ) + entity.getBoundingBox().minZ);
        Revival.PROXY.spawnPacketItemParticles(entity.level(), f, f1, f2, motionX, motionY, motionZ, item);
    }

    @Override
    public void handleClient() {
        var player = Minecraft.getInstance().player;
        Entity entity = player.level().getEntity(this.dinosaurID);

        if (entity instanceof EntityPrehistoric) {
            EntityPrehistoric prehistoric = (EntityPrehistoric) entity;
            if (this.foodItem == null || this.foodItem.isEmpty()) {
                switch (prehistoric.type.diet) {
                    case HERBIVORE:
                        spawnItemParticle(prehistoric, Items.SUGAR_CANE);
                        spawnItemParticle(prehistoric, Items.SUGAR_CANE);
                        spawnItemParticle(prehistoric, Items.SUGAR_CANE);
                        spawnItemParticle(prehistoric, Items.SUGAR_CANE);
                        break;
                    case OMNIVORE:
                        spawnItemParticle(prehistoric, Items.BREAD);
                        spawnItemParticle(prehistoric, Items.BREAD);
                        spawnItemParticle(prehistoric, Items.BREAD);
                        spawnItemParticle(prehistoric, Items.BREAD);
                        break;
                    default:
                        spawnItemParticle(prehistoric, Items.BEEF);
                        spawnItemParticle(prehistoric, Items.BEEF);
                        spawnItemParticle(prehistoric, Items.BEEF);
                        spawnItemParticle(prehistoric, Items.BEEF);
                        break;

                }
            } else {
                if (this.foodItem != null && !this.foodItem.isEmpty()) {
                    spawnItemParticle(prehistoric, this.foodItem.getItem());
                    spawnItemParticle(prehistoric, this.foodItem.getItem());
                    spawnItemParticle(prehistoric, this.foodItem.getItem());
                    spawnItemParticle(prehistoric, this.foodItem.getItem());
                }
            }

        }
    }

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return RevivalMessages.FOOD_PARTICLES_TYPE;
    }
}
