package fossilsarcheology.server.entity.monster;

import fossilsarcheology.server.entity.FAEntityRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtTargetGoal;
import net.minecraft.world.entity.animal.Wolf;
import net.minecraft.world.entity.animal.horse.Horse;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Arrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public class EntityFriendlyPigZombie extends TamableAnimal {

    public EntityFriendlyPigZombie(Level var1) {
        super(FAEntityRegistry.getSingleTypeFromClass(EntityFriendlyPigZombie.class), var1);
        this.goalSelector.addGoal(1, new FloatGoal(this));
        this.goalSelector.addGoal(2, new SitWhenOrderedToGoal(this));
        this.goalSelector.addGoal(3, new MeleeAttackGoal(this, 1.0D, true));
        this.goalSelector.addGoal(4, new FollowOwnerGoal(this, 1.0D, 10.0F, 2.0F));
        this.goalSelector.addGoal(5, new RandomStrollGoal(this, 1.0D));
        this.goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(6, new RandomLookAroundGoal(this));
        this.targetSelector.addGoal(1, new OwnerHurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new OwnerHurtTargetGoal(this));
        this.targetSelector.addGoal(3, new HurtByTargetGoal(this));
        this.setTame(false, false);
    }

    public void tick() {
        this.updateSwingTime();
        float f = this.getLightLevelDependentMagicValue();

        if (f > 0.5F) {
            this.noActionTime += 2;
        }

        super.tick();
    }

    @Override
    public boolean killedEntity(ServerLevel level, LivingEntity entity) {
        var value = super.killedEntity(level, entity);

        if (value) {
            sendMessageToOwner("pigman.kill");
        }

        return value;
    }

    @Override
    public void kill() {
        if (!this.level().isClientSide && isTame() && getHealth() > 0) {
            return;
        }
        super.discard();
    }

    @Override
    public boolean hurt(DamageSource damage, float f) {
        if (this.isInvulnerableTo(damage)) {
            return false;
        } else {
            Entity entity = damage.getDirectEntity();
            this.setOrderedToSit(false);

            if (entity != null && !(entity instanceof Player) && !(entity instanceof Arrow)) {
                f = (f + 1.0F) / 2.0F;
            }

            return super.hurt(damage, f);
        }
    }

    @Override
    public boolean doHurtTarget(Entity entity) {
        float amount = (float) this.getAttributeValue(Attributes.ATTACK_DAMAGE);
        boolean flag = entity.hurt(this.damageSources().mobAttack(this), amount);
        this.swing(InteractionHand.MAIN_HAND);
        if (flag) {
            this.swing(InteractionHand.MAIN_HAND);
            int i = this.level().getDifficulty().getId();

            if (this.getMainHandItem().isEmpty() && this.isOnFire() && this.random.nextFloat() < (float) i * 0.3F) {
                entity.setRemainingFireTicks(2 * i);
            }
        }

        return flag;
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState blockIn) {
        this.playSound(SoundEvents.ZOMBIE_STEP, 0.15F, 1.0F);
    }

    public static AttributeSupplier.Builder createFriendlyPigZombieAttributes() {
        return TamableAnimal.createMobAttributes()
            .add(Attributes.MOVEMENT_SPEED, 0.30000001192092896D)
            .add(Attributes.ATTACK_DAMAGE, 5)
            .add(Attributes.ARMOR, 2)
            .add(Attributes.MAX_HEALTH, 20);
    }

    @Override
    protected void applyTamingSideEffects() {
        super.applyTamingSideEffects();

        if (this.isTame()) {
            this.getAttribute(Attributes.MAX_HEALTH).setBaseValue(25);
        } else {
            this.getAttribute(Attributes.MAX_HEALTH).setBaseValue(20);
        }
    }


    public void sendMessageToOwner(String words) {
        if (this.getOwner() instanceof Player) {
            ((Player) this.getOwner()).displayClientMessage(Component.translatable(words), false);
        }
    }

    @Override
    public boolean wantsToAttack(LivingEntity entity, LivingEntity thisMobsOwner) {
        if (entity instanceof Wolf) {
            Wolf entitywolf = (Wolf) entity;
            if (entitywolf.isTame() && entitywolf.getOwner() == thisMobsOwner) {
                return false;
            }
        }
        if (entity instanceof EntityFriendlyPigZombie) {
            EntityFriendlyPigZombie entitywfpz = (EntityFriendlyPigZombie) entity;

            if (entitywfpz.isTame() && entitywfpz.getOwner() == thisMobsOwner) {
                return false;
            }
        }

        return !(entity instanceof Player && thisMobsOwner instanceof Player && !((Player) thisMobsOwner).canHarmPlayer((Player) entity)) && (!(entity instanceof Horse) || !((Horse) entity).isTamed());

    }


    @Override
    public boolean isNoAi() {
        return false;
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.ZOMBIFIED_PIGLIN_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource soucre) {
        return SoundEvents.ZOMBIFIED_PIGLIN_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.ZOMBIFIED_PIGLIN_DEATH;
    }

    @Override
    public InteractionResult interactAt(Player player, Vec3 vec, InteractionHand hand) {
        ItemStack itemstack = player.getItemInHand(hand);
        boolean flag = false;
        if (this.isTame()) {
            if (!itemstack.isEmpty()) {
                if (itemstack.getItem() == Items.GOLD_NUGGET && this.getHealth() < this.getMaxHealth()) {
                    flag = true;
                    if (!player.isCreative()) {
                        itemstack.shrink(1);
                    }
                    this.heal(2);
                    level().broadcastEntityEvent(this, (byte) 7);
                    return InteractionResult.SUCCESS;
                }
            }
            if (this.isOwnedBy(player) && !this.level().isClientSide && !flag) {
                this.setOrderedToSit(!this.isInSittingPose());
                this.jumping = false;
                this.navigation.stop();
                this.setTarget(null);
            }
        }
        return super.interactAt(player, vec, hand);
    }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType spawnType, @Nullable SpawnGroupData spawnGroupData) {
        this.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(Items.GOLDEN_SWORD));
        return super.finalizeSpawn(level, difficulty, spawnType, spawnGroupData);
    }

    @Nullable
    @Override
    public AgeableMob getBreedOffspring(ServerLevel level, AgeableMob otherParent) {
        return null;
    }

    @Override
    public boolean isFood(ItemStack stack) {
        return false;
    }
}
