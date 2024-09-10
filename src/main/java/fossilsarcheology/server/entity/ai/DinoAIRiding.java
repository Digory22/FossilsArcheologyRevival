package fossilsarcheology.server.entity.ai;

import fossilsarcheology.server.entity.prehistoric.EntityPrehistoric;
import fossilsarcheology.server.entity.prehistoric.EntityPrehistoricSwimming;
import fossilsarcheology.server.item.FAItemRegistry;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;

import java.util.EnumSet;

public class DinoAIRiding extends Goal {
    private static final float PLAYER_SPEED = 0.98f;
    public final int FollowTimeWithoutWhip = 120;
    private final EntityPrehistoric prehistoric;
    private int lastTimeSeenWhip = -1;
    private Player rider;

    public DinoAIRiding(EntityPrehistoric dinosaur, double speed) {
        super();
        this.prehistoric = dinosaur;
        this.setFlags(EnumSet.allOf(Flag.class));

    }

    public static boolean hasEquipped(Player player, Item item) {
        if (player == null) {
            return false;
        }
        ItemStack itemStack = player.getUseItem();

        return itemStack != null && itemStack.getItem() == item;

    }

    @Override
    public boolean canUse() {
        if (prehistoric.getControllingPassenger() != null && prehistoric.getControllingPassenger() instanceof Player) {

            rider = prehistoric.getRidingPlayer();
            if (rider == null) {
                return false;
            }
            if (hasEquipped(rider, FAItemRegistry.WHIP)) {
                this.lastTimeSeenWhip = 0;
            }

            return this.lastTimeSeenWhip != -1 && this.prehistoric.getControllingPassenger() != null && this.prehistoric.getRidingPlayer() != null;
        }
        return false;
    }

    @Override
    public void start() {
        if (prehistoric.getControllingPassenger() != null && prehistoric.getControllingPassenger() instanceof Player) {
            prehistoric.getNavigation().stop();
            this.lastTimeSeenWhip = -1;
        }
    }

    @Override
    public void stop() {
        if (prehistoric.getControllingPassenger() != null && prehistoric.getControllingPassenger() instanceof Player) {
            this.lastTimeSeenWhip = -1;
        }
    }

    @Override
    public void tick() {
        super.tick();
        if (prehistoric.getControllingPassenger() != null && prehistoric.getControllingPassenger() instanceof Player) {
            if (rider != null) {
                float speedX = rider.zza / PLAYER_SPEED * (prehistoric.getRidingPlayer().isSprinting() ? 4 : 1);
                float speedZ = rider.xxa / PLAYER_SPEED * (prehistoric.getRidingPlayer().isSprinting() ? 4 : 1);

                if (hasEquipped(rider, FAItemRegistry.WHIP) || (this.lastTimeSeenWhip < FollowTimeWithoutWhip && this.lastTimeSeenWhip != -1)) {
                    float speedPlayer = Math.max(Math.abs(speedX), Math.abs(speedZ));
                    Vec3 look = rider.getLookAngle();
                    float dir = Math.min(speedX, 0) * -1;
                    dir += speedZ / (speedX * 2 + (speedX < 0 ? -2 : 2));
                    if (dir != 0) {
                        look.yRot((float) Math.PI * dir);
                    }
                    double waterAddition = 0;
                    if (speedPlayer > 0) {
                        if (!rider.dismountsUnderwater() && prehistoric.isInWater()) {
                            prehistoric.setDeltaMovement(
                                -Mth.sin(rider.getYRot() / 180.0F * (float) Math.PI) * Mth.cos(rider.getXRot() / 180.0F * (float) Math.PI),
                                prehistoric.getDeltaMovement().y,
                                Mth.cos(rider.getYRot() / 180.0F * (float) Math.PI) * Mth.cos(rider.getXRot() / 180.0F * (float) Math.PI)
                            );
                        } else {
                            //prehistoric.getMoveControl().setMoveTo(prehistoric.posX + look.x, prehistoric.posY, prehistoric.posZ + look.z, speed);
                        }
                    }
                    if (!rider.dismountsUnderwater() && prehistoric.isInWater()) {
                        if (Math.abs(look.y) > 0.4 && prehistoric instanceof EntityPrehistoricSwimming) {
                            waterAddition = look.y > 0 ? Math.min(0.15, Math.abs(look.y)) : -Math.min(0.15, Math.abs(look.y));
                        }
                        //prehistoric.getDeltaMovement().y = waterAddition;
                    }
                    this.lastTimeSeenWhip++;
                }
            }
        }
    }
}
