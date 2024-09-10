package fossilsarcheology.server.entity.utility;

import fossilsarcheology.server.entity.FAEntityRegistry;
import fossilsarcheology.server.entity.monster.EntityFriendlyPigZombie;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.animal.Pig;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;

import java.util.List;

public class EntityAncientLightning extends LightningBolt {

    public long boltVertex;
    private int lightningState = 2;
    private int boltLivingTime;

    public EntityAncientLightning(EntityType<? extends EntityAncientLightning> type, Level level) {
        super(type, level);
    }

    public EntityAncientLightning(Level level, double x, double y, double z) {
        super(FAEntityRegistry.ANCIENT_LIGHTNING, level);
        this.absMoveTo(x, y, z);
        this.boltLivingTime = this.random.nextInt(3) + 1;
    }

    @Override
    public void tick() {
        super.tick();

        if (this.lightningState == 2) {
            this.level().playSound(null, this.xo, this.yo, this.zo, SoundEvents.LIGHTNING_BOLT_THUNDER, SoundSource.WEATHER, 10000.0F, 0.8F + this.random.nextFloat() * 0.2F);
            this.level().playSound(null, this.xo, this.yo, this.zo, SoundEvents.LIGHTNING_BOLT_IMPACT, SoundSource.WEATHER, 2.0F, 0.5F + this.random.nextFloat() * 0.2F);
        }

        --this.lightningState;

        if (this.lightningState < 0) {
            if (this.boltLivingTime == 0) {
                this.discard();
            } else if (this.lightningState < -this.random.nextInt(10)) {
                --this.boltLivingTime;
                this.lightningState = 1;
                this.boltVertex = this.random.nextLong();

                if (this.level().isLoaded(this.blockPosition())) {
                    BlockPos pos = this.blockPosition();
                    if (this.level().isEmptyBlock(pos) && Blocks.FIRE.defaultBlockState().canSurvive(this.level(), pos)) {
                        this.level().setBlockAndUpdate(pos, Blocks.FIRE.defaultBlockState());
                    }
                }
            }
        }

        if (this.lightningState >= 0) {
            double var6 = 3.0D;
            List var7 = this.level().getEntities(this, new AABB(this.xo - var6, this.yo - var6, this.zo - var6, this.xo + var6, this.yo + 6.0D + var6, this.zo + var6));

            for (Object aVar7 : var7) {
                Entity var5 = (Entity) aVar7;

                if (!(var5 instanceof Player) && !(var5 instanceof EntityFriendlyPigZombie) && !(var5 instanceof Pig)) {
                    var5.thunderHit((ServerLevel) this.level(), EntityType.LIGHTNING_BOLT.spawn((ServerLevel) this.level(), this.blockPosition(), MobSpawnType.EVENT));
                }
            }

            this.level().setSkyFlashTime(2);
        }
    }
}
