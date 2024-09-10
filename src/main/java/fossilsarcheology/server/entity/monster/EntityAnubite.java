package fossilsarcheology.server.entity.monster;

import com.google.common.base.Predicate;
import fossilsarcheology.server.entity.FAEntityRegistry;
import fossilsarcheology.server.item.FAItemRegistry;
import io.github.fabricators_of_create.porting_lib.entity.events.EntityTeleportEvent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ThrownPotion;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.Set;

public class EntityAnubite extends Monster {

    private int targetChangeTime;

    public EntityAnubite(Level world) {
        super(FAEntityRegistry.getSingleTypeFromClass(EntityAnubite.class), world);
        this.goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.0D, true));
        this.goalSelector.addGoal(2, new MoveTowardsTargetGoal(this, 0.9D, 32.0F));
        //this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(5, new RandomStrollGoal(this, 1.0D));
        this.goalSelector.addGoal(6, new LookAtPlayerGoal(this, Mob.class, 6.0F));
        this.goalSelector.addGoal(7, new RandomLookAroundGoal(this));
        this.targetSelector.addGoal(1, new EntityAnubite.AIFindPlayer(this));
        this.targetSelector.addGoal(2, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(3, new NearestAttackableTargetGoal(this, Player.class, 1, true, false, new Predicate<Player>() {
            public boolean apply(@Nullable Player p_apply_1_) {
                return EntityAnubite.this.shouldAttackPlayer(p_apply_1_);
            }
        }));
        this.targetSelector.addGoal(4, new NearestAttackableTargetGoal(this, Animal.class, true));
        this.targetSelector.addGoal(4, new NearestAttackableTargetGoal(this, Villager.class, true));

    }

    public static AttributeSupplier.Builder createAnubiteAttributes() {
        return Monster.createMonsterAttributes()
            .add(Attributes.MAX_HEALTH, 20.0D)
            .add(Attributes.MOVEMENT_SPEED, 0.34000001192092896D)
            .add(Attributes.ATTACK_DAMAGE, 4D);
    }

    private boolean shouldAttackPlayer(Player player) {
        ItemStack stack = player.getItemBySlot(EquipmentSlot.HEAD);
        return stack.isEmpty() || stack.getItem() != FAItemRegistry.ANCIENT_HELMET;
    }

    protected void customServerAiStep() {
        if (this.tickCount >= this.targetChangeTime + 600) {
            float f = this.getLightLevelDependentMagicValue();
            if (f > 0.5F && this.random.nextFloat() * 30.0F < (f - 0.4F) * 2.0F) {
                this.teleportRandomly();
            }
        }

        super.customServerAiStep();
    }

    public void setTarget(@Nullable LivingEntity LivingEntityIn) {
        super.setTarget(LivingEntityIn);
        if (LivingEntityIn == null) {
            this.targetChangeTime = 0;
        } else {
            this.targetChangeTime = this.tickCount;
        }
    }

    /**
     * Teleport the anubite to a random nearby position
     */
    protected boolean teleportRandomly() {
        double d0 = this.xo + (this.random.nextDouble() - 0.5D) * 32.0D;
        double d1 = this.yo + (double) (this.random.nextInt(32) - 32);
        double d2 = this.zo + (this.random.nextDouble() - 0.5D) * 32.0D;
        return this.randomTeleport(d0, d1, d2, true);
    }

    /**
     * Teleport the anubite to another entity
     */
    protected boolean teleportToEntity(Entity entity) {
        Vec3 vec3 = new Vec3(this.xo - entity.xo, this.getAttackBoundingBox().minY + (double) (this.getBbHeight() / 2.0F) - entity.yo + (double) entity.getEyeHeight(), this.zo - entity.zo);
        vec3 = vec3.normalize();
        double d0 = 16.0D;
        double d1 = this.xo + (this.random.nextDouble() - 0.5D) * 8.0D - vec3.x * d0;
        double d2 = this.yo + (double) (this.random.nextInt(16) - 8) - vec3.y * d0;
        double d3 = this.zo + (this.random.nextDouble() - 0.5D) * 8.0D - vec3.z * d0;
        return this.randomTeleport(d1, d2, d3, true);
    }

    @Override
    public boolean teleportTo(ServerLevel level, double x, double y, double z, Set<RelativeMovement> relativeMovements, float yRot, float xRot) {
        var event = new EntityTeleportEvent.EnderEntity(this, x, y, z);
        if (event.post()) return false;
        boolean flag = this.randomTeleport(event.getTargetX(), event.getTargetY(), event.getTargetZ(), true);

        if (flag) {
            this.level().playSound(null, this.xOld, this.yOld, this.zOld, SoundEvents.ENDERMAN_TELEPORT, this.getSoundSource(), 1.0F, 1.0F);
            this.playSound(SoundEvents.ENDERMAN_TELEPORT, 1.0F, 1.0F);
        }

        return flag;
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.WITHER_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource damageSourceIn) {
        return SoundEvents.ITEM_BREAK;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.IRON_GOLEM_DEATH;
    }

    @Override
    public boolean doHurtTarget(Entity entity) {
        super.doHurtTarget(entity);
        if (random.nextInt(5) == 0) {
            this.teleportRandomly();
        }
        return super.doHurtTarget(entity);

    }

    public boolean hurt(DamageSource source, float amount) {
        if (this.isInvulnerableTo(source) && !source.is(DamageTypeTags.IS_EXPLOSION)) {
            return false;
        } else if (source.is(DamageTypeTags.IS_PROJECTILE) && !(source.getDirectEntity() instanceof ThrownPotion)) {
            for (int i = 0; i < 64; ++i) {
                if (this.teleportRandomly()) {
                    return true;
                }
            }
            return false;
        } else {
            boolean flag = super.hurt(source, amount);

            if (source.is(DamageTypeTags.BYPASSES_ARMOR) && this.random.nextInt(10) != 0) {
                this.teleportRandomly();
            }

            return flag;
        }
    }

    static class AIFindPlayer extends NearestAttackableTargetGoal<Player> {
        private final EntityAnubite enderman;
        /**
         * The player
         */
        private Player player;
        private int aggroTime;
        private int teleportTime;

        public AIFindPlayer(EntityAnubite p_i45842_1_) {
            super(p_i45842_1_, Player.class, false);
            this.enderman = p_i45842_1_;
        }

        public boolean canUse() {
            double d0 = this.getFollowDistance();
            this.player = this.enderman.level().getNearestPlayer(TargetingConditions.forCombat().selector(p_apply_1_ -> p_apply_1_ != null && AIFindPlayer.this.enderman.shouldAttackPlayer((Player) p_apply_1_)), enderman);
            return this.player != null;
        }

        public void start() {
            this.aggroTime = 5;
            this.teleportTime = 0;
        }

        public void stop() {
            this.player = null;
            super.stop();
        }

        public boolean canContinueToUse() {
            if (this.player != null) {
                if (!this.enderman.shouldAttackPlayer(this.player)) {
                    return false;
                } else {
                    this.enderman.lookAt(this.player, 10.0F, 10.0F);
                    return true;
                }
            } else {
                return this.target != null && this.target.isAlive() || super.canContinueToUse();
            }
        }

        public void tick() {
            if (this.player != null) {
                if (--this.aggroTime <= 0) {
                    this.target = this.player;
                    this.player = null;
                    super.start();
                }
            } else {
                if (this.target != null) {
                    if (this.enderman.shouldAttackPlayer((Player) this.target)) {
                        if (this.target.distanceToSqr(this.enderman) > 45.0D && this.enderman.getRandom().nextInt(55) == 0) {
                            this.enderman.teleportToEntity(this.target);
                        }
                        this.teleportTime = 0;
                    } else if (this.target.distanceToSqr(this.enderman) > 256.0D && this.teleportTime++ >= 30 && this.enderman.teleportToEntity(this.target)) {
                        this.teleportTime = 0;
                    }
                }

                super.tick();
            }
        }
    }

}
