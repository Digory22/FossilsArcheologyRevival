package fossilsarcheology.server.entity.utility;

import fossilsarcheology.Revival;
import fossilsarcheology.client.sound.FASoundRegistry;
import fossilsarcheology.server.entity.FAEntityRegistry;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class EntityAnuDead extends Mob {

    public final int maxLifespan = 5960;
    public boolean slowed;
    public int deathTicks = 0;
    public int deathTicks_animation = 0;
    private Entity target;

    public EntityAnuDead(Level world) {
        super(FAEntityRegistry.getSingleTypeFromClass(EntityAnuDead.class), world);
    }

    @Override
    public void travel(Vec3 vec) {
        this.setDeltaMovement(0, 0, 0);
    }


    public void playSummonSong() {
        this.playSound(FASoundRegistry.ANU_DEATH_EFFECT, 1F, 1F);
    }

    public static AttributeSupplier.Builder createAnuDeadAttributes() {
        return Mob.createMobAttributes()
            .add(Attributes.MAX_HEALTH, 300);
    }

    @Override
    protected InteractionResult mobInteract(Player player, InteractionHand hand) {
        if (player instanceof ServerPlayer) {
            ServerPlayer thePlayer = (ServerPlayer) player;

            if (thePlayer.getPortalCooldown() > 0) {
                thePlayer.setPortalCooldown(10);
            } else if (thePlayer.level().dimension() != Revival.CONFIG_OPTIONS.dimensionIDTreasure) {
                thePlayer.setPortalCooldown(10);
                thePlayer.teleportTo(thePlayer.server.getLevel(Revival.CONFIG_OPTIONS.dimensionIDTreasure), 0, 60, 0, 0, 0);
            } else {
                thePlayer.setPortalCooldown(10);
                thePlayer.absMoveTo(0, 60, 0, 0, 0);
                var pos = thePlayer.getRespawnPosition();
                thePlayer.teleportTo(thePlayer.server.overworld(), pos.getX(), pos.getY(), pos.getZ(), thePlayer.getRespawnAngle(), 0);
            }
        }
        return InteractionResult.SUCCESS;
    }

    /**
     * handles entity death timer, experience orb and particle creation
     */

    @Override
    protected void tickDeath() {
        if (deathTicks < this.maxLifespan) {
            deathTicks++;
        }
        if (deathTicks == this.maxLifespan) {
            this.discard();
        }
        if (deathTicks == 40) {
            this.playSummonSong();
        }
        for (int i = 0; i < 2; ++i) {
            if (level().isClientSide) {
                //Revival.PROXY.spawnAnuParticle(world, posX, posY, posZ);
                level().addParticle(ParticleTypes.LARGE_SMOKE, xo, yo, zo, 0, 0.1D, 0);
            }
        }
    }

    @Override
    public void remove(RemovalReason reason) {
    }

    @Override
    public boolean canBeCollidedWith() {
        return true;
    }

    @Override
    protected float getSoundVolume() {
        return 5.0F;
    }
}
