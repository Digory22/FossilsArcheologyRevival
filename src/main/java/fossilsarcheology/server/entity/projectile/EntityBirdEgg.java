package fossilsarcheology.server.entity.projectile;

import fossilsarcheology.server.entity.prehistoric.EntityPrehistoric;
import fossilsarcheology.server.entity.prehistoric.MobType;
import fossilsarcheology.server.entity.prehistoric.PrehistoricEntityType;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.animal.Chicken;
import net.minecraft.world.entity.animal.Parrot;
import net.minecraft.world.entity.projectile.ThrowableProjectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;

import java.util.Random;

public class EntityBirdEgg extends ThrowableProjectile {
    private static final EntityDataAccessor<Integer> TYPE = SynchedEntityData.defineId(EntityBirdEgg.class, EntityDataSerializers.INT);
    final boolean cultivated;

    public EntityBirdEgg(EntityType<? extends EntityBirdEgg> type, Level par1World) {
        super(type, par1World);
        this.cultivated = false;
    }

    public EntityBirdEgg(EntityType<? extends EntityBirdEgg> type, boolean cultivated, Level par1World) {
        super(type, par1World);
        this.cultivated = cultivated;
    }

    public EntityBirdEgg(EntityType<? extends EntityBirdEgg> type, boolean cultivated, Level par1World, double posX, double posY, double posZ) {
        super(type, par1World);
        this.cultivated = cultivated;
        this.xo = posX;
        this.yo = posY;
        this.zo = posZ;
    }

    public EntityBirdEgg(EntityType<? extends EntityBirdEgg> type, Level par1World, LivingEntity par2LivingEntity, boolean cultivated) {
        super(type, par2LivingEntity, par1World);
        this.cultivated = cultivated;
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        builder.define(TYPE, PrehistoricEntityType.CHICKEN.ordinal());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        this.setBirdType(compound.getInt("Type"));

    }

    public int getBirdType() {
        return this.getEntityData().get(TYPE);
    }

    public void setBirdType(int ordinal) {
        this.getEntityData().set(TYPE, ordinal);
    }

    public PrehistoricEntityType getEnumType() {
        return PrehistoricEntityType.values()[Mth.clamp(getBirdType(), 0, PrehistoricEntityType.values().length - 1)];
    }

    public void setEnumType(PrehistoricEntityType type) {
        this.setBirdType(type.ordinal());
    }

    public String getTexture() {
        return cultivated ? "fossil/items/prehistoric/birdEggs/Egg_" + getEnumType().toString() + ".png" : "fossil/items/prehistoric/birdEggs/Egg_Cultivated" + getEnumType().toString() + ".png";
    }

    @Override
    protected void onHit(HitResult result) {
        if (result instanceof EntityHitResult entityHitResult && entityHitResult.getEntity() != null) {
            entityHitResult.getEntity().hurt(this.level().damageSources().thrown(this, this.getOwner()), 0);
        }
        if (this.cultivated) {
            this.spawnAnimal();

        } else {
            if (!this.level().isClientSide() && this.getRandom().nextInt(8) == 0) {
                byte b0 = 1;

                if (this.getRandom().nextInt(32) == 0) {
                    b0 = 4;
                }

                for (int i = 0; i < b0; ++i) {
                    this.spawnAnimal();

                }
                for (int j = 0; j < 8; ++j) {
                    this.level().addParticle(ParticleTypes.ITEM_SNOWBALL, this.xo, this.yo, this.zo, 0.0D, 0.0D, 0.0D);
                }
            }
        }

        if (!this.level().isClientSide()) {
            this.kill();
        }
    }

    private void spawnAnimal() {
        if (getEnumType().mobType != MobType.CHICKEN) {
            EntityPrehistoric mob = (EntityPrehistoric) getEnumType().invokeClass(level());
            if (!level().isClientSide() && mob != null) {
                mob.setAgeInDays(0);
                mob.absMoveTo(this.xo, this.yo, this.zo, this.getYRot(), 0.0F);
                this.level().addFreshEntity(mob);
                mob.setTame(true, false);
                if (level().getNearestPlayer(mob, 5) != null) {
                    mob.setOwnerUUID(level().getNearestPlayer(mob, 5).getUUID());
                }
                mob.setGender(new Random().nextBoolean() ? 0 : 1);
            }
        } else {
            AgeableMob mob = null;
            switch (getEnumType()) {
                case PARROT:
                    mob = new Parrot(EntityType.PARROT, level());
                    mob.finalizeSpawn((ServerLevel) this.level(), level().getCurrentDifficultyAt(this.blockPosition()), MobSpawnType.SPAWN_EGG, null);
                    break;
                default:
                    mob = new Chicken(EntityType.CHICKEN, level());
                    break;
            }
            if (!level().isClientSide() && mob != null) {
                mob.setAge(-24000);
                mob.absMoveTo(this.xo, this.yo, this.zo, this.getYRot(), 0.0F);
                this.level().addFreshEntity(mob);
            }
        }
    }

}
