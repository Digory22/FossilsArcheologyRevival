package fossilsarcheology.server.entity.monster;

import fossilsarcheology.Revival;
import fossilsarcheology.server.entity.FAEntityRegistry;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.Difficulty;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

public class EntitySentryPigman extends Zombie {
    private static final ResourceLocation ATTACK_SPEED_BOOST_MODIFIER_UUID = Revival.id("sentry_pigman_attack_boost");
    private static final AttributeModifier ATTACK_SPEED_BOOST_MODIFIER = (new AttributeModifier(ATTACK_SPEED_BOOST_MODIFIER_UUID, 0.05D, AttributeModifier.Operation.ADD_VALUE));
    /**
     * Above zero if this PigZombie is Angry.
     */
    private int angerLevel;
    /**
     * A random delay until this PigZombie next makes a sound.
     */
    private int randomSoundDelay;
    private UUID angerTargetUUID;

    public EntitySentryPigman(Level worldIn) {
        super(FAEntityRegistry.getSingleTypeFromClass(EntitySentryPigman.class), worldIn);
    }

    @Override
    public void setLastHurtByMob(@Nullable LivingEntity livingBase) {
        super.setLastHurtByMob(livingBase);

        if (livingBase != null) {
            this.angerTargetUUID = livingBase.getUUID();
        }
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.targetSelector.addGoal(1, new EntitySentryPigman.AIHurtByAggressor(this));
        this.targetSelector.addGoal(2, new EntitySentryPigman.AITargetAggressor(this));
    }

    public static AttributeSupplier.Builder createSentryPigmanAttributes() {
        return Zombie.createAttributes()
            .add(Attributes.SPAWN_REINFORCEMENTS_CHANCE, 0.0D)
            .add(Attributes.MOVEMENT_SPEED, 0.3D)
            .add(Attributes.ATTACK_DAMAGE, 5.0D)
            .add(Attributes.ARMOR, 8.0D);
    }

    /**
     * Called to update the entity's position/logic.
     */
    @Override
    public void tick() {
        super.tick();
    }

    @Override
    protected void customServerAiStep() {
        AttributeInstance iattributeinstance = this.getAttribute(Attributes.MOVEMENT_SPEED);

        if (this.isAngry()) {
            if (!this.isBaby() && !iattributeinstance.hasModifier(ATTACK_SPEED_BOOST_MODIFIER_UUID)) {
                iattributeinstance.addPermanentModifier(ATTACK_SPEED_BOOST_MODIFIER);
            }

            --this.angerLevel;
        } else if (iattributeinstance.hasModifier(ATTACK_SPEED_BOOST_MODIFIER_UUID)) {
            iattributeinstance.removeModifier(ATTACK_SPEED_BOOST_MODIFIER);
        }

        if (this.randomSoundDelay > 0 && --this.randomSoundDelay == 0) {
            this.playSound(SoundEvents.ZOMBIFIED_PIGLIN_ANGRY, this.getSoundVolume() * 2.0F, ((this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 1.0F) * 1.8F);
        }

        if (this.angerLevel > 0 && this.angerTargetUUID != null && this.getTarget() == null) {
            Player Player = this.level().getPlayerByUUID(this.angerTargetUUID);
            this.setTarget(Player);
            this.lastHurtByPlayer = Player;
            this.lastHurtByPlayerTime = this.getLastHurtByMobTimestamp();
        }

        super.customServerAiStep();
    }

    /**
     * Checks if the entity's current position is a valid location to spawn this entity.
     */
    @Override
    public boolean checkSpawnRules(LevelAccessor level, MobSpawnType reason) {
        return super.checkSpawnRules(level, reason) && level.getDifficulty() != Difficulty.PEACEFUL;
    }

    /**
     * Checks that the entity is not colliding with any blocks / liquids
     */
    @Override
    public boolean checkSpawnObstruction(LevelReader level) {
        return super.checkSpawnObstruction(level) && level.getEntityCollisions(this, this.getAttackBoundingBox()).isEmpty();
    }

    /**
     * (abstract) Protected helper method to write subclass entity data to NBT.
     */
    @Override
    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        compound.putShort("Anger", (short) this.angerLevel);

        if (this.angerTargetUUID != null) {
            compound.putString("HurtBy", this.angerTargetUUID.toString());
        } else {
            compound.putString("HurtBy", "");
        }
    }

    /**
     * (abstract) Protected helper method to read subclass entity data from NBT.
     */
    @Override
    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        this.angerLevel = compound.getShort("Anger");
        String s = compound.getString("HurtBy");

        if (!s.isEmpty()) {
            this.angerTargetUUID = UUID.fromString(s);
            Player Player = this.level().getPlayerByUUID(this.angerTargetUUID);
            this.setLastHurtByMob(Player);

            if (Player != null) {
                this.lastHurtByPlayer = Player;
                this.lastHurtByPlayerTime = this.getLastHurtByMobTimestamp();
            }
        }
    }

    /**
     * Called when the entity is attacked.
     */
    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (this.isInvulnerableTo(source)) {
            return false;
        } else {
            Entity entity = source.getDirectEntity();

            if (entity instanceof Player) {
                this.becomeAngryAt(entity);
            }

            return super.hurt(source, amount);
        }
    }

    /**
     * Causes this PigZombie to become angry at the supplied Entity (which will be a player).
     */
    private void becomeAngryAt(Entity p_70835_1_) {
        this.angerLevel = 400 + this.random.nextInt(400);
        this.randomSoundDelay = this.random.nextInt(40);

        if (p_70835_1_ instanceof LivingEntity) {
            this.setLastHurtByMob((LivingEntity) p_70835_1_);
        }
    }

    public boolean isAngry() {
        return this.angerLevel > 0;
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.ZOMBIFIED_PIGLIN_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.ZOMBIFIED_PIGLIN_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.ZOMBIFIED_PIGLIN_DEATH;
    }

    @Override
    @Nullable
    public ResourceKey<LootTable> getDefaultLootTable() {
        return EntityType.ZOMBIFIED_PIGLIN.getDefaultLootTable();
    }

    @Override
    public InteractionResult interactAt(Player player, Vec3 vec, InteractionHand hand) {
        return InteractionResult.FAIL;
    }

    @Nullable
    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType spawnType, @Nullable SpawnGroupData spawnGroupData) {
        this.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(Items.IRON_SWORD));
        return super.finalizeSpawn(level, difficulty, spawnType, spawnGroupData);
    }

    static class AIHurtByAggressor extends HurtByTargetGoal {
        public AIHurtByAggressor(EntitySentryPigman entity) {
            super(entity);
            this.setAlertOthers();
        }

        @Override
        protected void alertOther(Mob target, LivingEntity entity) {
            super.alertOther(target, entity);
            if (target instanceof EntitySentryPigman) {
                ((EntitySentryPigman) target).becomeAngryAt(entity);
            }
        }
    }

    static class AITargetAggressor extends NearestAttackableTargetGoal<Player> {
        public AITargetAggressor(EntitySentryPigman entity) {
            super(entity, Player.class, true);
        }
    }
}
