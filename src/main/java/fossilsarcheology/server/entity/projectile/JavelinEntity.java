package fossilsarcheology.server.entity.projectile;

import fossilsarcheology.server.entity.FAEntityRegistry;
import fossilsarcheology.server.fabric.StackUtil;
import fossilsarcheology.server.item.FAItemRegistry;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.game.ClientboundGameEventPacket;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.EnderMan;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.Arrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

public class JavelinEntity extends Arrow /*implements IEntityAdditionalSpawnData*/ {
    private static final EntityDataAccessor<Byte> MATERIAL_ORDINAL = SynchedEntityData.defineId(JavelinEntity.class, EntityDataSerializers.BYTE);

    public Tiers material;
    protected int itemDamage;
    protected int newKnockBackStrength;

    public JavelinEntity(EntityType<? extends JavelinEntity> type, Level world) {
        super(type, world);
    }

    public Tiers getMaterial() {
        return Tiers.values()[this.getEntityData().get(MATERIAL_ORDINAL)];
    }

    public void setMaterial(Tiers material) {
        this.getEntityData().set(MATERIAL_ORDINAL, (byte) material.ordinal());
    }

    private static final String id = "fossil.javelin";

    public JavelinEntity(Level world, Tiers material, int itemDamage, double x, double y, double z) {
        this(FAEntityRegistry.getType(id), world, material, itemDamage, x, y, z);
    }

    public JavelinEntity(EntityType<? extends JavelinEntity> type, Level world, Tiers material, int itemDamage, double x, double y, double z) {
        this(type, world);
        this.itemDamage = itemDamage;
        this.material = material;
        this.setBaseDamage(getDamageFromMaterial(material));
        this.absMoveTo(x, y, z);
    }

    public JavelinEntity(Level world, Tiers material, int damage, LivingEntity shooter) {
        this(world, material, damage, shooter.xo, shooter.yo + shooter.getEyeHeight() - 0.1, shooter.zo);
        this.setOwner(shooter);
        if (shooter instanceof Player) {
            this.pickup = Pickup.ALLOWED;
        }
        this.setBaseDamage(getDamageFromMaterial(material));
    }

    public void setKnockbackStrength(int knockbackStrengthIn) {
        this.newKnockBackStrength = knockbackStrengthIn;
    }

    protected void onHit(HitResult raytraceResultIn) {
        if (raytraceResultIn.getType() != HitResult.Type.ENTITY)
            return;

        Entity entity = ((EntityHitResult) raytraceResultIn).getEntity();

        if (entity != null) {
            float f = Mth.sqrt((float) (this.getDeltaMovement().x * this.getDeltaMovement().x + this.getDeltaMovement().y * this.getDeltaMovement().y + this.getDeltaMovement().z * this.getDeltaMovement().z));
            int i = Mth.ceil((double) f * this.getDamageFromMaterial(material));

            if (this.isCritArrow()) {
                i += this.random.nextInt(i / 2 + 2);
            }

            DamageSource damagesource;

            if (this.getOwner() == null) {
                damagesource = entity.level().damageSources().arrow(this, this);
            } else {
                damagesource = entity.level().damageSources().arrow(this, this.getOwner());
            }

            if (this.isOnFire() && !(entity instanceof EnderMan)) {
                entity.setRemainingFireTicks(5);
            }

            if (entity.hurt(damagesource, (float) i)) {
                if (entity instanceof LivingEntity) {
                    LivingEntity LivingEntity = (LivingEntity) entity;

                    if (!this.level().isClientSide) {
                        LivingEntity.setArrowCount(LivingEntity.getArrowCount() + 1);
                    }

                    if (this.newKnockBackStrength > 0) {
                        float f1 = Mth.sqrt((float) (this.getDeltaMovement().x * this.getDeltaMovement().x + this.getDeltaMovement().z * this.getDeltaMovement().z));

                        if (f1 > 0.0F) {
                            LivingEntity.addDeltaMovement(new Vec3(this.getDeltaMovement().x * (double) this.newKnockBackStrength * 0.6000000238418579D / (double) f1, 0.1D, this.getDeltaMovement().z * (double) this.newKnockBackStrength * 0.6000000238418579D / (double) f1));
                        }
                    }

                    if (this.getOwner() instanceof LivingEntity && !this.level().isClientSide()) {
                        EnchantmentHelper.doPostAttackEffects((ServerLevel) LivingEntity.level(), LivingEntity, damagesource);
                    }

                    this.doPostHurtEffects(LivingEntity);

                    if (this.getOwner() != null && LivingEntity != this.getOwner() && LivingEntity instanceof Player && this.getOwner() instanceof ServerPlayer) {
                        ((ServerPlayer) this.getOwner()).connection.send(new ClientboundGameEventPacket(ClientboundGameEventPacket.ARROW_HIT_PLAYER, 0.0F));
                    }
                }

                this.playSound(SoundEvents.ARROW_HIT, 1.0F, 1.2F / (this.random.nextFloat() * 0.2F + 0.9F));
            } else {
                this.setDeltaMovement(this.getDeltaMovement().multiply(
                    -0.10000000149011612D,
                    -0.10000000149011612D,
                    -0.10000000149011612D
                ));
                this.setYRot(this.getYRot() + 180f);

                if (!this.level().isClientSide && this.getDeltaMovement().x * this.getDeltaMovement().x + this.getDeltaMovement().y * this.getDeltaMovement().y + this.getDeltaMovement().z * this.getDeltaMovement().z < 0.0010000000474974513D) {
                    if (this.pickup == AbstractArrow.Pickup.ALLOWED) {
                        var itemEntity = new ItemEntity(this.level(), this.xo, this.yo + 0.1, this.zo, this.getPickupItem());
                        itemEntity.setDefaultPickUpDelay();

                        this.level().addFreshEntity(itemEntity);
                    }

                    this.kill();
                }
            }
        } else {
            super.onHit(raytraceResultIn);
        }
    }

    private double getDamageFromMaterial(Tiers material) {
        switch (material) {
            case WOOD:
                return 2D;
            case STONE:
                return 3D;
            case IRON:
                return 4D;
            case GOLD:
                return 5D;
            case DIAMOND:
                return 7D;
        }
        return 2D;
    }

    @Override
    public void tick() {
        super.tick();
        this.inGroundTime = 0;
    }

    @Override
    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        compound.putByte("Material", (byte) this.material.ordinal());
        compound.putInt("Damage", this.itemDamage);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        this.material = Tiers.values()[compound.getByte("Material")];
        this.itemDamage = compound.getInt("Damage");
    }

    @Override
    protected ItemStack getPickupItem() {
        switch (this.material) {
            case WOOD:
                return StackUtil.getStackWithDamage(FAItemRegistry.WOODEN_JAVELIN, 1, itemDamage);
            case STONE:
                return StackUtil.getStackWithDamage(FAItemRegistry.STONE_JAVELIN, 1, itemDamage);
            case IRON:
                return StackUtil.getStackWithDamage(FAItemRegistry.IRON_JAVELIN, 1, itemDamage);
            case GOLD:
                return StackUtil.getStackWithDamage(FAItemRegistry.GOLD_JAVELIN, 1, itemDamage);
            case DIAMOND:
                return StackUtil.getStackWithDamage(FAItemRegistry.DIAMOND_JAVELIN, 1, itemDamage);
        }
        return null;
    }
}
