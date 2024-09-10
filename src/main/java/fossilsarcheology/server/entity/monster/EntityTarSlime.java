package fossilsarcheology.server.entity.monster;

import fossilsarcheology.Revival;
import fossilsarcheology.server.block.FABlockRegistry;
import fossilsarcheology.server.entity.FAEntityRegistry;
import fossilsarcheology.server.item.FAItemRegistry;
import fossilsarcheology.server.util.LootTableList;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.monster.Slime;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootTable;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;

public class EntityTarSlime extends Slime {

    public static final ResourceLocation LOOT = LootTableList.register(ResourceLocation.fromNamespaceAndPath("fossil", "tar_slime"));


    public EntityTarSlime(Level world) {
        super(FAEntityRegistry.getSingleTypeFromClass(EntityTarSlime.class), world);
    }

    @Override
    protected ParticleOptions getParticleType() {
        return new DustParticleOptions(new Vector3f(), 0.3f);
    }

    @Override
    public boolean hurt(DamageSource damageSource, float f) {
        if (damageSource.getDirectEntity() != null && this.getControllingPassenger() != null && this.getControllingPassenger().is(damageSource.getDirectEntity())) {
            if (random.nextBoolean()) {
                this.ejectPassengers();
            }
        }
        return super.hurt(damageSource, f);
    }

    @Override
    public float getVoicePitch() {
        return 0.5F;
    }

    @Nullable
    public ResourceKey<LootTable> getDefaultLootTable() {
        return this.getSize() == 1 ? ResourceKey.create(Registries.LOOT_TABLE, LOOT) : BuiltInLootTables.EMPTY;
    }

    @Override
    public void baseTick() {
        super.baseTick();
        int j = Mth.floor(this.xo);
        int k = Mth.floor(this.yo);
        int l = Mth.floor(this.zo);
        if (this.level().getBlockState(new BlockPos(j, k, l)).getBlock() == FABlockRegistry.TAR) {
            this.setDeltaMovement(this.getDeltaMovement().multiply(1.0, 1.3, 1.0));
        }
        if (this.isOnFire()) {
            this.setRemainingFireTicks(10);
        }
        boolean flag = onGround();
        if (onGround() && !flag || this.jumping) {
            this.playSound(this.getJumpSound(), this.getSoundVolume(), getVoicePitch() * ((this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 1.0F) / 0.8F);
        }

    }

    @Override
    public void remove(Entity.RemovalReason reason) {
        int i = this.getSize();

        if (!this.level().isClientSide() && i > 1 && this.getHealth() <= 0.0F) {
            int j = 2 + this.random.nextInt(3);

            for (int k = 0; k < j; ++k) {
                float f = ((float) (k % 2) - 0.5F) * (float) i / 4.0F;
                float f1 = ((float) (k / 2) - 0.5F) * (float) i / 4.0F;
                EntityTarSlime entityslime = new EntityTarSlime(this.level());
                if (this.getSharedFlag(0)) {
                    entityslime.setRemainingFireTicks(15);
                }
                if (this.hasCustomName()) {
                    entityslime.setCustomName(this.getCustomName());
                }
                if (this.isPersistenceRequired()) {
                    entityslime.setPersistenceRequired();
                }

                entityslime.setSize(i / 2, true);
                entityslime.absMoveTo(this.xo + (double) f, this.yo + 0.5D, this.zo + (double) f1, this.random.nextFloat() * 360.0F, 0.0F);
                this.level().addFreshEntity(entityslime);
            }
        }

        if (reason == RemovalReason.KILLED || reason == RemovalReason.DISCARDED) {
            this.triggerOnDeathMobEffects(reason);
        }

        super.remove(reason);
        this.brain.clearMemories();
    }

    @Override
    protected void decreaseSquish() {
        this.squish *= 1F;
    }

    @Override
    public void rideTick() {
        super.rideTick();
        Entity riding = this.getControllingPassenger();
        if (riding != null) {
            if (riding instanceof Player) {
                this.setYRot(((Player) riding).getYHeadRot());
                this.moveTo(xo, yo, zo);
            }
            if (riding instanceof LivingEntity) {
                ((LivingEntity) riding).addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 100, 1));
                if (this.tickCount % 20 == 0) {
                    riding.hurt(damageSources().mobAttack(this), this.getSize());
                    this.playSound(this.getJumpSound(), this.getSoundVolume(), getVoicePitch() * ((this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 1.0F) / 0.8F);
                    targetSquish = 0.7F;
                } else {
                    targetSquish = 0.0F;
                }
            }
            if (!riding.isAlive()) {
                this.ejectPassengers();
            }
            // alterSquishAmount();
        }
    }

    @Override
    protected void dropCustomDeathLoot(ServerLevel level, DamageSource damageSource, boolean recentlyHit) {
        super.dropCustomDeathLoot(level, damageSource, recentlyHit);
        this.spawnAtLocation(FAItemRegistry.TARDROP);
    }

    @Override
    public void playerTouch(Player player) {
        super.playerTouch(player);
        if (this.random.nextInt(6) == 0 && player.getPassengers().isEmpty()) {
            if (!player.isCreative()) {
                this.startRiding(player);
            }
        }
    }

    public boolean spawnCustomParticles() {
        int i = this.getSize();
        for (int j = 0; j < i * 4; ++j) {
            float f = this.random.nextFloat() * ((float) Math.PI * 2F);
            float f1 = this.random.nextFloat() * 0.5F + 0.5F;
            float f2 = Mth.sin(f) * (float) i * 0.5F * f1;
            float f3 = Mth.cos(f) * (float) i * 0.5F * f1;
            double d0 = this.xo + (double) f2;
            double d1 = this.zo + (double) f3;
            Revival.PROXY.spawnFAParticle("tar_bubble", (float) d0, (float) this.getAttackBoundingBox().minY, (float) d1, 0.0D, 0.0D, 0.0D);
        }

        return true;
    }

    @Override
    protected boolean doPlayJumpSound() {
        return false;
    }

    @Override
    protected boolean wouldNotSuffocateAtTargetPose(Pose pose) {
        for (int i = 0; i < 8; ++i) {
            float f = ((float) ((i) % 2) - 0.5F) * this.getBbWidth() * 0.8F;
            float f1 = ((float) ((i >> 1) % 2) - 0.5F) * 0.1F;
            float f2 = ((float) ((i >> 2) % 2) - 0.5F) * this.getBbWidth() * 0.8F;
            int j = Mth.floor(this.xo + (double) f);
            int k = Mth.floor(this.yo + (double) this.getEyeHeight() + (double) f1);
            int l = Mth.floor(this.zo + (double) f2);

            var pos = new BlockPos(j, k, l);
            if (Block.isShapeFullBlock(this.level().getBlockState(pos).getCollisionShape(this.level(), pos)) && this.level().getBlockState(new BlockPos(j, k, l)).getBlock() != FABlockRegistry.TAR) {
                return false;
            }
        }

        return true;
    }
}
