package fossilsarcheology.server.entity.monster;

import fossilsarcheology.server.block.FABlockRegistry;
import fossilsarcheology.server.entity.FAEntityRegistry;
import fossilsarcheology.server.item.FAItemRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.ai.navigation.WallClimberNavigation;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class EntityFailuresaurus extends Monster {

    private static final EntityDataAccessor<Integer> VARIANT = SynchedEntityData.defineId(EntityFailuresaurus.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Byte> CLIMBING = SynchedEntityData.defineId(EntityFailuresaurus.class, EntityDataSerializers.BYTE);

    public EntityFailuresaurus(Level var1) {
        super(FAEntityRegistry.getSingleTypeFromClass(EntityFailuresaurus.class), var1);
        this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.0D, false));
        this.goalSelector.addGoal(3, new RandomStrollGoal(this, 1.0D));
        this.goalSelector.addGoal(4, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(4, new RandomLookAroundGoal(this));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal(this, Player.class, true));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal(this, Villager.class, true));

    }

    @Override
    protected int getBaseExperienceReward() {
        return 4;
    }

    @Override
    protected PathNavigation createNavigation(Level worldIn) {
        return new WallClimberNavigation(this, worldIn);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(CLIMBING, (byte) 0);
        builder.define(VARIANT, 0);
        this.setSkin(this.level().random.nextInt(3));
    }

    public static AttributeSupplier.Builder createFailuresaurusAttributes() {
        return Monster.createMonsterAttributes()
            .add(Attributes.MOVEMENT_SPEED, 0.20000000149011612D);
    }

    @Override
    public boolean requiresCustomPersistence() {
        return true;
    }

    @Override
    public boolean onClimbable() {
        return this.isBesideClimbableBlock();
    }

    @Override
    public void baseTick() {
        super.baseTick();

        if (!this.level().isClientSide) {
            this.setBesideClimbableBlock(this.horizontalCollision);
        }
    }

    public int getSkin() {
        return this.entityData.get(VARIANT);
    }

    public void setSkin(int variant) {
        this.entityData.set(VARIANT, variant);
    }

    public boolean isBesideClimbableBlock() {
        return (this.entityData.get(CLIMBING) & 1) != 0;
    }

    public void setBesideClimbableBlock(boolean climbing) {
        byte b0 = this.entityData.get(CLIMBING);

        if (climbing) {
            b0 = (byte) (b0 | 1);
        } else {
            b0 = (byte) (b0 & -2);
        }

        this.entityData.set(CLIMBING, b0);
    }

    /**
     * (abstract) Protected helper method to write subclass entity data to NBT.
     */
    @Override
    public void addAdditionalSaveData(CompoundTag par1CompoundTag) {
        super.addAdditionalSaveData(par1CompoundTag);
        par1CompoundTag.putInt("FailuresaurusSkin", this.getSkin());
    }

    /**
     * (abstract) Protected helper method to read subclass entity data from NBT.
     */
    @Override
    public void readAdditionalSaveData(CompoundTag par1CompoundTag) {
        super.readAdditionalSaveData(par1CompoundTag);
        this.setSkin(par1CompoundTag.getInt("FailuresaurusSkin"));
    }

    @Override
    protected void dropCustomDeathLoot(ServerLevel level, DamageSource damageSource, boolean recentlyHit) {
        this.spawnAtLocation(FAItemRegistry.FAILURESAURUS_FLESH, 1);
    }

    @Override
    public void tick() {
        super.tick();
        for (int l = 0; l < 4; ++l) {
            int i = Mth.floor(this.xo + (double) ((float) (l % 2 * 2 - 1) * 0.25F));
            int j = Mth.floor(this.yo);
            int k = Mth.floor(this.zo + (double) ((float) (l / 2 % 2 * 2 - 1) * 0.25F));
            if (this.level().getBlockState(new BlockPos(i, j, k)).isAir() && FABlockRegistry.SLIME_TRAIL.defaultBlockState().canSurvive(this.level(), new BlockPos(i, j, k))) {
                this.level().setBlockAndUpdate(new BlockPos(i, j, k), FABlockRegistry.SLIME_TRAIL.defaultBlockState());
            }
        }
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.ZOMBIE_AMBIENT;

    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.ZOMBIE_HURT;

    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.ZOMBIE_DEATH;
    }

    /**
     * Causes this entity to do an upwards motion (jumping).
     */
    @Override
    public void jumpFromGround() {
    }

    /**
     * Returns the texture's file path as a String.
     */
    public String getTexture() {
        return "fossil:textures/mob/failuresaurus.png";
    }
}
