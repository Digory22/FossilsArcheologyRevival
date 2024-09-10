package fossilsarcheology.server.entity.prehistoric;

import fossilsarcheology.server.entity.EntityFishBase;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.loot.LootTable;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class EntityNautilus extends EntityFishBase {

    private static final EntityDataAccessor<Boolean> ISINSHELL = SynchedEntityData.defineId(EntityNautilus.class, EntityDataSerializers.BOOLEAN);
    public float shellProgress;
    public boolean isInShell;
    public int ticksToShell;

    public EntityNautilus(Level world) {
        super(world, PrehistoricEntityType.NAUTILUS);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(ISINSHELL, false);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        compound.putBoolean("InShell", this.isInShell);
        compound.putInt("ShellTick", this.ticksToShell);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        this.setInShell(compound.getBoolean("InShell"));
        this.ticksToShell = compound.getInt("ShellTick");
    }

    @Override
    public boolean isFood(ItemStack stack) {
        return false;
    }

    public boolean isInShell() {
        if (level().isClientSide) {
            boolean isSleeping = this.entityData.get(ISINSHELL);
            this.isInShell = isSleeping;
            return isSleeping;
        }
        return isInShell;
    }

    public void setInShell(boolean inShell) {
        this.entityData.set(ISINSHELL, inShell);
        if (!level().isClientSide) {
            this.isInShell = inShell;
        }
    }

    @Override
    public void tick() {
        super.tick();
        boolean inshell = isInShell();
        if (inshell && shellProgress < 20.0F) {
            shellProgress += 0.5F;
        } else if (!inshell && shellProgress > 0.0F) {
            shellProgress -= 0.5F;
        }
        if (ticksToShell > 0) {
            ticksToShell--;
        }
        if (!this.level().isClientSide) {
            if (isThereNearbyMobs() && this.ticksToShell == 0 || !this.isInWater() && this.onGround() && this.ticksToShell == 0) {
                if (!this.isInShell()) {
                    this.setInShell(true);
                    //    Revival.NETWORK_WRAPPER.sendToAll(new MessageUpdateNautilus(this.getEntityId(), true));
                }
            } else {
                if (this.isInShell()) {
                    this.setInShell(false);
                    //    Revival.NETWORK_WRAPPER.sendToAll(new MessageUpdateNautilus(this.getEntityId(), false));
                }
            }
        }
    }

    @Nullable
    protected ResourceKey<LootTable> getDefaultLootTable() {
        return ResourceKey.create(Registries.LOOT_TABLE, PrehistoricEntityType.NAUTILUS_LOOT);
    }

    public boolean isThereNearbyMobs() {
        List<LivingEntity> list = level().getEntitiesOfClass(LivingEntity.class, this.getAttackBoundingBox().inflate(2.0D, 2.0D, 2.0D), $ -> true);
        return list.stream().anyMatch(this::isAScaryAnimal);
    }

    public boolean isAScaryAnimal(Entity entity) {
        if (entity instanceof Player && !((Player) entity).isCreative()) {
            return true;
        }
        if (entity instanceof EntityPrehistoric) {
            return ((EntityPrehistoric) entity).type.diet.getFearIndex() >= 2;
        }
        return entity.getBbWidth() >= 1.2;
    }

    @Override
    public boolean hurt(DamageSource dmg, float f) {
        if (f > 0 && this.isInShell() && dmg.getDirectEntity() != null) {
            this.playSound(SoundEvents.ITEM_BREAK, 1, this.getRandom().nextFloat() + 0.8F);
            if (this.getControllingPassenger() != null) {
                return super.hurt(dmg, f);
            }
            return false;
        }
        if (!this.isInShell()) {
            this.setInShell(true);
            // Revival.NETWORK_WRAPPER.sendToAll(new MessageUpdateNautilus(this.getEntityId(), true));
        }
        return super.hurt(dmg, f);
    }

    @Override
    public String getTexture() {
        return "fossil:textures/model/fish/nautilus.png";
    }

    @Override
    protected double getSwimSpeed() {
        return 0.15;
    }
}
