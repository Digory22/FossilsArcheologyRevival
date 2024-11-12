package fossilsarcheology.server.entity.utility;

import fossilsarcheology.Revival;
import fossilsarcheology.server.entity.prehistoric.EntityPrehistoric;
import fossilsarcheology.server.entity.projectile.JavelinEntity;
import fossilsarcheology.server.item.FAItemRegistry;
import fossilsarcheology.server.message.MessageRollBall;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class EntityToyBall extends EntityToyBase {

    private static final EntityDataAccessor<Integer> COLOR = SynchedEntityData.defineId(EntityToyBall.class, EntityDataSerializers.INT);
    public int rollValue;

    public EntityToyBall(EntityType<? extends EntityToyBase> entityType, Level world) {
        super(entityType, world, 15);
    }

    public static AttributeSupplier.Builder createToyBallAttributes() {
        return EntityToyBase.createMobAttributes()
            .add(Attributes.MOVEMENT_SPEED, 0)
            .add(Attributes.MAX_HEALTH, 1);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(COLOR, 0);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        compound.putInt("Color", this.getColor());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        this.setColor(compound.getInt("Color"));
    }

    public int getColor() {
        return this.entityData.get(COLOR);
    }

    public void setColor(int color) {
        this.entityData.set(COLOR, color);
    }

    @Override
    public void push(Entity entity) {
        if (entity != null && !(entity instanceof EntityToyBase)) {
            this.setYRot(entity.getYRot());
            this.addDeltaMovement(new Vec3(-Mth.sin(this.getYRot() * (float) Math.PI / 180.0F) * 0.5F, 0.1D, Mth.cos(this.getYRot() * (float) Math.PI / 180.0F) * 0.5F));
        }
    }

    public void tick() {
        super.tick();
        if (this.isInWaterRainOrBubble()) {
            this.addDeltaMovement(new Vec3(0, 0.1D, 0));
        }
        if (this.horizontalCollision) {
            this.setYRot(this.getYRot() + 180);
            this.addDeltaMovement(new Vec3(-Mth.sin(this.getYRot() * (float) Math.PI / 180.0F) * 0.5F, 0.1D, Mth.cos(this.getYRot() * (float) Math.PI / 180.0F) * 0.5F));
        }
    }

    @Override
    public void baseTick() {
        super.baseTick();

        if (Math.abs(this.getDeltaMovement().x) > 0.01 || Math.abs(this.getDeltaMovement().z) > 0.01) {
            rollValue++;
            Revival.NETWORK_WRAPPER.sendToAll(new MessageRollBall(this.getId(), this.rollValue));
        }

    }

    @Override
    protected ItemStack getItem() {
        var stack = new ItemStack(FAItemRegistry.TOY_BALL, 1);
        stack.set(DataComponents.BASE_COLOR, DyeColor.byId(15 - this.getColor()));
        return stack;
    }

    @Override
    public boolean hurt(DamageSource dmg, float f) {
        if (dmg.getDirectEntity() != null) {
            if (dmg.getDirectEntity() instanceof Player) {
                this.playSound(getAttackNoise(), 1, this.getVoicePitch());
                if (!this.level().isClientSide && !spawnedItem && !this.isDeadOrDying()) {
                    this.level().addFreshEntity(new ItemEntity(this.level(), this.xo, this.yo, this.zo, this.getItem()));
                    spawnedItem = true;
                }
                this.discard();
                return true;
            }
            if (dmg.getDirectEntity() instanceof JavelinEntity) {
                this.playSound(getAttackNoise(), 1, this.getVoicePitch());
                this.setYRot(dmg.getDirectEntity().getYRot());
                this.addDeltaMovement(new Vec3(-Mth.sin(this.getYRot() * (float) Math.PI / 180.0F) * 0.5F, 0.1D, Mth.cos(this.getYRot() * (float) Math.PI / 180.0F) * 0.5F));
                return true;
            }
            if (dmg.getDirectEntity() instanceof EntityPrehistoric) {
                ((EntityPrehistoric) dmg.getDirectEntity()).doPlayBonus(toyBonus);
                if (getAttackNoise() != null) {
                    this.playSound(getAttackNoise(), 1, this.getVoicePitch());
                    this.setYRot(dmg.getDirectEntity().getYRot());
                    this.addDeltaMovement(new Vec3(-Mth.sin(this.getYRot() * (float) Math.PI / 180.0F) * 0.5F, 0.1D, Mth.cos(this.getYRot() * (float) Math.PI / 180.0F) * 0.5F));
                }
                this.ejectPassengers();
            }
        }
        if (dmg.is(DamageTypes.GENERIC_KILL) || dmg.is(DamageTypes.FELL_OUT_OF_WORLD)) {
            this.discard();
        }
        return dmg.is(DamageTypes.FELL_OUT_OF_WORLD) || dmg.is(DamageTypes.GENERIC_KILL);
    }

    @Override
    protected SoundEvent getAttackNoise() {
        return SoundEvents.SLIME_ATTACK;
    }
}
