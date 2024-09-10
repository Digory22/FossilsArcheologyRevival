package fossilsarcheology.server.entity.monster;

import fossilsarcheology.Revival;
import fossilsarcheology.client.sound.FASoundRegistry;
import fossilsarcheology.server.block.FABlockRegistry;
import fossilsarcheology.server.entity.FAEntityRegistry;
import fossilsarcheology.server.entity.ai.AnuAIAttackOnCollide;
import fossilsarcheology.server.entity.ai.AnuAIAvoidEntity;
import fossilsarcheology.server.entity.ai.AnuAIFireballAttack;
import fossilsarcheology.server.entity.utility.EntityAncientLightning;
import fossilsarcheology.server.entity.utility.EntityAnuDead;
import fossilsarcheology.server.entity.utility.FossilsPlayerProperties;
import fossilsarcheology.server.fabric.EntityProperties;
import fossilsarcheology.server.item.FAItemRegistry;
import fossilsarcheology.server.world.gen.SpikesBlockWorldGen;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.util.Mth;
import net.minecraft.world.BossEvent;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.entity.monster.AbstractSkeleton;
import net.minecraft.world.entity.monster.Ghast;
import net.minecraft.world.entity.monster.RangedAttackMob;
import net.minecraft.world.entity.monster.WitherSkeleton;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.LargeFireball;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Optional;

public class EntityAnu extends PathfinderMob implements RangedAttackMob {

    private static final EntityDataAccessor<Integer> ATTACK_MODE = SynchedEntityData.defineId(EntityAnu.class, EntityDataSerializers.INT);
    public final int middleHealth = 400;
    public final int finalHealth = 200;
    // length of song in ticks
    public final int songLength = 4041;
    private final ServerBossEvent bossInfo = (ServerBossEvent) (new ServerBossEvent(this.getDisplayName().copy().withStyle(ChatFormatting.DARK_RED), BossEvent.BossBarColor.RED, BossEvent.BossBarOverlay.PROGRESS))
        .setDarkenScreen(true);
    public int allHealth = 600;
    public int songCounter = 0;
    public boolean isFlying;
    private BlockPos currentTarget;

    public EntityAnu(Level world) {
        super(FAEntityRegistry.getSingleTypeFromClass(EntityAnu.class), world);
        //this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(5, new RandomStrollGoal(this, 1.0D));
        this.goalSelector.addGoal(6, new LookAtPlayerGoal(this, LivingEntity.class, 8.0F));
        this.goalSelector.addGoal(6, new RandomLookAroundGoal(this));
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        AnuAIAvoidEntity aiFear = new AnuAIAvoidEntity(this, Player.class, 5.0F, 0.8D, 1.33D);
        this.goalSelector.addGoal(4, aiFear);
        AnuAIFireballAttack aiFireballAttack = new AnuAIFireballAttack(this, 1.0D, 10, 20, 15.0F);
        this.goalSelector.addGoal(5, aiFireballAttack);
        AnuAIAttackOnCollide aiAttackOnCollide = new AnuAIAttackOnCollide(this, Player.class, 1.2D, false);
        this.goalSelector.addGoal(5, aiAttackOnCollide);
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal(this, Player.class, true));
    }

    @Override
    protected int getBaseExperienceReward() {
        return 50;
    }

    public void setFlying(boolean state) {
        isFlying = state;
    }

    @Override
    public boolean isNoAi() {
        return false;
    }

    public static AttributeSupplier.Builder createAnuAttributes() {
        return PathfinderMob.createMobAttributes()
            .add(Attributes.FOLLOW_RANGE, 40)
            .add(Attributes.MAX_HEALTH, 600)
            .add(Attributes.MOVEMENT_SPEED, 0.35);
    }

    @Override
    public boolean isPickable() {
        return false;
    }

    @Override
    public boolean addEffect(MobEffectInstance effectInstance, @Nullable Entity entity) {
        return false;
    }

    @Override
    public void forceAddEffect(MobEffectInstance instance, @Nullable Entity entity) {
    }

    @Override
    protected SoundEvent getAmbientSound() {
        if (this.getAttackMode() == 0) {
            return FASoundRegistry.ANU_LAUGH;
        } else {
            return FASoundRegistry.ANU_COUGH;
        }
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.ITEM_BREAK;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.IRON_GOLEM_DEATH;
    }

    @Override
    public boolean hurt(DamageSource damageSource, float var2) {
        Entity targetEntity = damageSource.getDirectEntity();

        AABB chatDistance = this.getAttackBoundingBox().inflate(30.0D, 30.0D, 30.0D);

        if (targetEntity instanceof Ghast) {
            return false;
        } else {
            if (targetEntity instanceof Player) {

                if (this.getRandom().nextInt(10) == 0) {
                    if (var2 != 0) {
                        ItemStack itemstack = ((Player) targetEntity).getUseItem();

                        if (itemstack != null) {
                            if (!itemstack.isEmpty()) {
                                if (itemstack.getItem() == FAItemRegistry.ANCIENT_SWORD) {

                                    if (this.level().isClientSide) {
                                        ((Player) targetEntity).displayClientMessage(Component.translatable("anu.mySword"), false);
                                    }

                                    return super.hurt(damageSource, var2);
                                }

                                if (itemstack.getItem() != FAItemRegistry.ANCIENT_SWORD && itemstack.getItem() instanceof SwordItem) {

                                    if (this.level().isClientSide) {
                                        ((Player) targetEntity).displayClientMessage(Component.translatable("anu.draw"), false);
                                    }

                                    return super.hurt(damageSource, var2);
                                }

                                if (damageSource.is(DamageTypeTags.IS_PROJECTILE)) {
                                    if (this.level().isClientSide) {
                                        ((Player) targetEntity).displayClientMessage(Component.translatable("anu.coward"), false);
                                    }

                                    return super.hurt(damageSource, var2);
                                } else {

                                }
                            }
                        }
                    }
                }
            }
        }

        return super.hurt(damageSource, var2);
    }

    @Override
    public void customServerAiStep() {
        if (this.getAttackMode() == 2 || this.getAttackMode() == 1) {
            if (this.tickCount % 20 == 0) {
                this.heal(2.0F);
            }
        }
        super.customServerAiStep();
    }

    protected Entity findPlayerToAttack() {
        Player Player = this.level().getNearestPlayer(this, 16.0D);

        if (Player != null && this.hasLineOfSight(Player) && level().isClientSide) {
            if (this.getRandom().nextInt(1) == 0) {
                Player.displayClientMessage(Component.translatable("anu.hello"), false);
            } else {
                Player.displayClientMessage(Component.translatable("anu.fewBeaten"), false);
            }

            // super.findPlayerToAttack();
            return Player;
        }

        return null;
    }

    @Override
    public void die(DamageSource dmg) {
        EntityAnuDead entity = new EntityAnuDead(this.level());
        entity.absMoveTo(this.xo, this.yo, this.zo, this.getYRot(), this.getXRot());
        if (!this.level().isClientSide) {
            this.level().addFreshEntity(entity);
        }
        unlockDimensionAbilities();
        entity.setHealth(0F);
        Player player = this.level().getNearestPlayer(this, 50);
        if (player != null && level().isClientSide) {
            player.displayClientMessage(Component.translatable("anu.no"), false);
        }
        super.die(dmg);
    }

    @Override
    protected int calculateFallDamage(float fallDistance, float damageMultiplier) {
        return 0;
    }

    @Override
    public boolean doHurtTarget(Entity entity) {
        if (this.getRandom().nextInt(4) == 0) {
            this.level().addFreshEntity(new EntityAncientLightning(this.level(), entity.xo, entity.yo, entity.zo));
        }
        return super.doHurtTarget(entity);
    }

    public void spawnMobs(Mob entity) {
        if (!this.level().isClientSide) {
            entity.absMoveTo(this.xo + this.getRandom().nextInt(4), this.yo, this.zo + this.getRandom().nextInt(4), this.getYRot(), this.getXRot());
            this.level().addFreshEntity(entity);
            if (entity instanceof AbstractSkeleton) {
                this.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(Items.BOW));
            }
            if (entity instanceof EntitySentryPigman) {
                this.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(Items.IRON_SWORD));
            }

        }
    }

    @Override
    protected void dropCustomDeathLoot(ServerLevel level, DamageSource damageSource, boolean recentlyHit) {
        this.spawnAtLocation(FAItemRegistry.ANCIENT_KEY, 1);
    }

    @Override
    public void tick() {
        this.bossInfo.setProgress(this.getHealth() / this.getMaxHealth());
        if (songCounter < songLength) {
            songCounter++;
        }
        if (songCounter == songLength - 1) {
            songCounter = 0;
        }
        if (songCounter == 1) {
            Revival.PROXY.playSound(FASoundRegistry.MUSIC_ANU);
        }
        if (this.isDeadOrDying()) {
            Revival.PROXY.stopSound(FASoundRegistry.MUSIC_ANU);
        }
        if (this.getTarget() != null) {
            if (this.getTarget().isDeadOrDying()) {
                Revival.PROXY.stopSound(FASoundRegistry.MUSIC_ANU);
            }
        }
        super.tick();
        if (this.getAttackMode() == 1 && !this.onGround() && this.getDeltaMovement().y < 0.0D) {
            this.setDeltaMovement(this.getDeltaMovement().multiply(1, 0.6, 1));
        }
        if (this.getAttackMode() == 1) {
            if (!level().isClientSide) {
                setFlying(true);
                if (!this.checkGround()) {
                    flyAround();
                }
                if (getTarget() != null && level().getHeightmapPos(Heightmap.Types.WORLD_SURFACE, this.blockPosition()).getY() > 10) {
                    currentTarget = new BlockPos((int) getTarget().xo + random.nextInt(20) - random.nextInt(10), (int) ((int) getTarget().yo + getTarget().getEyeHeight()) + random.nextInt(20) - random.nextInt(10), (int) getTarget().zo + random.nextInt(40) - random.nextInt(10));
                    setFlying(false);
                    flyTowardsTarget();
                }
                if (level().getNearestPlayer(this, 100) != null && this.tickCount % 100 == 0) {
                    Player player = level().getNearestPlayer(this, 100);
                    if (this.getSensing().hasLineOfSight(player) && !player.isCreative()) {
                        this.performRangedAttack(player, 1.0F);
                    }

                }
            }
        }
        if (this.getHealth() < middleHealth && this.getAttackMode() != 1) {
            this.setAttackMode(1);
        }
        if (this.getHealth() < finalHealth && this.getAttackMode() != 2) {
            this.setAttackMode(2);

        }
        if (this.getAttackMode() == 1) {

            for (int i = 0; i < 2; ++i) {
                this.level().addParticle(ParticleTypes.SMOKE, this.xo + (this.random.nextDouble() - 0.5D) * (double) this.getBbWidth(), this.yo + this.random.nextDouble() * (double) this.getBbHeight(), this.zo + (this.random.nextDouble() - 0.5D) * (double) this.getBbWidth(), 0.0D, 0.0D, 0.0D);
            }
        }
        if (this.getAttackMode() == 2) {
            for (int i = 0; i < 2; ++i) {
                this.level().addParticle(ParticleTypes.DRIPPING_LAVA, this.xo + (this.random.nextDouble() - 0.5D) * (double) this.getBbWidth(), this.yo + this.random.nextDouble() * (double) this.getBbHeight(), this.zo + (this.random.nextDouble() - 0.5D) * (double) this.getBbWidth(), 0.0D, 0.0D, 0.0D);
            }
        }
        if (this.getAttackMode() == 2) {
            int spikechoice = this.getRandom().nextInt(250);
            int defensechoice = this.getRandom().nextInt(500);
            int spawnPigmenChoice = this.getRandom().nextInt(250);
            int spawnWitherChoice = this.getRandom().nextInt(350);
            int spawnBlazeChoice = this.getRandom().nextInt(300);

            if (spikechoice == 0) {
                this.playSound(SoundEvents.STONE_HIT, 1, 1);
                new SpikesBlockWorldGen().place(new FeaturePlaceContext<>(
                    Optional.empty(),
                    ((ServerLevel) this.level()), ((ServerLevel) this.level()).getChunkSource().getGenerator(),
                    this.getRandom(), this.blockPosition(),
                    NoneFeatureConfiguration.NONE
                ));
            }
            if (defensechoice == 0) {
                this.playSound(SoundEvents.STONE_HIT, 1, 1);
                if (!level().isClientSide) {
                    this.generateDefenseHutP1((int) this.xo, (int) this.yo, (int) this.zo);
                    this.generateDefenseHutP2((int) this.xo, (int) this.yo, (int) this.zo);
                    this.generateDefenseHutP2((int) this.xo, (int) this.yo + 1, (int) this.zo);
                    this.generateDefenseHutP2((int) this.xo, (int) this.yo + 2, (int) this.zo);
                    this.generateDefenseHutP1((int) this.xo, (int) this.yo + 4, (int) this.zo);
                }
            }
            if (spawnPigmenChoice == 0) {
                Player player = this.level().getNearestPlayer(this, 50);
                if (player != null && level().isClientSide) {

                    player.displayClientMessage(Component.translatable("anu.trans"), false);
                }

                this.spawnMobs(new EntitySentryPigman(this.level()));
            }
            if (spawnWitherChoice == 0) {
                WitherSkeleton skeleton = EntityType.WITHER_SKELETON.create(this.level());
                skeleton.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(Items.BOW));
                this.spawnMobs(skeleton);
                Player player = this.level().getNearestPlayer(this, 50);
                if (player != null && level().isClientSide) {

                    player.displayClientMessage(Component.translatable("anu.archers"), false);
                }
            }
            if (spawnBlazeChoice == 0) {
                this.spawnMobs(EntityType.BLAZE.create(this.level()));
                Player player = this.level().getNearestPlayer(this, 50);
                if (player != null && level().isClientSide) {

                    player.displayClientMessage(Component.translatable("anu.blaze"), false);
                }
            }
        }
    }

    public void flyTowardsTarget() {
        if (currentTarget != null) {
            double targetX = currentTarget.getX() + 0.5D - xo;
            double targetY = currentTarget.getY() + 1D - yo;
            double targetZ = currentTarget.getZ() + 0.5D - zo;
            var original = this.getDeltaMovement();
            this.setDeltaMovement(original.add(
                (Math.signum(targetX) * 0.5D - original.x) * 0.10000000149011612D,
                (Math.signum(targetY) * 0.699999988079071D - original.y) * 0.10000000149011612D,
                (Math.signum(targetZ) * 0.5D - original.z) * 0.10000000149011612D
            ));

            float angle = (float) (Math.atan2(this.getDeltaMovement().z, this.getDeltaMovement().x) * 180.0D / Math.PI) - 90.0F;
            float rotation = Mth.wrapDegrees(angle - getYRot());
            setZza(0.5F);
            this.setYRot(this.getYRot() + rotation);
        }

    }

    public void flyAround() {
        if (currentTarget != null) {
            if (!level().isEmptyBlock(new BlockPos(currentTarget.getX(), currentTarget.getY(), currentTarget.getZ())) || currentTarget.getY() < 1) {
                currentTarget = null;
            }
        }


        if (currentTarget == null || random.nextInt(50) == 0 || currentTarget.distManhattan(new Vec3i((int) xo, (int) yo, (int) zo)) < 5F) {
            currentTarget = new BlockPos(random.nextInt(50) - 25, (int) yo + random.nextInt(30) - 2, random.nextInt(50) - 25);
        }

        flyTowardsTarget();
    }

    private void generateDefenseHutP2(int x, int y, int z) {
        this.level().setBlockAndUpdate(new BlockPos(x - 3, y, z), FABlockRegistry.FAKE_OBSIDIAN.defaultBlockState());
        this.level().setBlockAndUpdate(new BlockPos(x - 3, y, z + 1), FABlockRegistry.FAKE_OBSIDIAN.defaultBlockState());
        this.level().setBlockAndUpdate(new BlockPos(x - 3, y, z + 2), FABlockRegistry.FAKE_OBSIDIAN.defaultBlockState());
        this.level().setBlockAndUpdate(new BlockPos(x - 3, y, z - 1), FABlockRegistry.FAKE_OBSIDIAN.defaultBlockState());
        this.level().setBlockAndUpdate(new BlockPos(x - 3, y, z - 2), FABlockRegistry.FAKE_OBSIDIAN.defaultBlockState());
        this.level().setBlockAndUpdate(new BlockPos(x + 3, y, z), FABlockRegistry.FAKE_OBSIDIAN.defaultBlockState());
        this.level().setBlockAndUpdate(new BlockPos(x + 3, y, z + 1), FABlockRegistry.FAKE_OBSIDIAN.defaultBlockState());
        this.level().setBlockAndUpdate(new BlockPos(x + 3, y, z + 2), FABlockRegistry.FAKE_OBSIDIAN.defaultBlockState());
        this.level().setBlockAndUpdate(new BlockPos(x + 3, y, z - 1), FABlockRegistry.FAKE_OBSIDIAN.defaultBlockState());
        this.level().setBlockAndUpdate(new BlockPos(x + 3, y, z - 2), FABlockRegistry.FAKE_OBSIDIAN.defaultBlockState());
        this.level().setBlockAndUpdate(new BlockPos(x, y, z + 3), FABlockRegistry.FAKE_OBSIDIAN.defaultBlockState());
        this.level().setBlockAndUpdate(new BlockPos(x + 1, y, z + 3), FABlockRegistry.FAKE_OBSIDIAN.defaultBlockState());
        this.level().setBlockAndUpdate(new BlockPos(x + 2, y, z + 3), FABlockRegistry.FAKE_OBSIDIAN.defaultBlockState());
        this.level().setBlockAndUpdate(new BlockPos(x - 1, y, z + 3), FABlockRegistry.FAKE_OBSIDIAN.defaultBlockState());
        this.level().setBlockAndUpdate(new BlockPos(x - 2, y, z + 3), FABlockRegistry.FAKE_OBSIDIAN.defaultBlockState());
        this.level().setBlockAndUpdate(new BlockPos(x, y, z - 3), FABlockRegistry.FAKE_OBSIDIAN.defaultBlockState());
        this.level().setBlockAndUpdate(new BlockPos(x + 1, y, z - 3), FABlockRegistry.FAKE_OBSIDIAN.defaultBlockState());
        this.level().setBlockAndUpdate(new BlockPos(x + 2, y, z - 3), FABlockRegistry.FAKE_OBSIDIAN.defaultBlockState());
        this.level().setBlockAndUpdate(new BlockPos(x - 1, y, z - 3), FABlockRegistry.FAKE_OBSIDIAN.defaultBlockState());
        this.level().setBlockAndUpdate(new BlockPos(x - 2, y, z - 3), FABlockRegistry.FAKE_OBSIDIAN.defaultBlockState());
    }

    private void generateDefenseHutP1(int x, int y, int z) {
        this.level().setBlockAndUpdate(new BlockPos(x, y - 1, z), FABlockRegistry.FAKE_OBSIDIAN.defaultBlockState());
        this.level().setBlockAndUpdate(new BlockPos(x + 1, y - 1, z), FABlockRegistry.FAKE_OBSIDIAN.defaultBlockState());
        this.level().setBlockAndUpdate(new BlockPos(x + 2, y - 1, z), FABlockRegistry.FAKE_OBSIDIAN.defaultBlockState());
        this.level().setBlockAndUpdate(new BlockPos(x - 1, y - 1, z), FABlockRegistry.FAKE_OBSIDIAN.defaultBlockState());
        this.level().setBlockAndUpdate(new BlockPos(x - 2, y - 1, z), FABlockRegistry.FAKE_OBSIDIAN.defaultBlockState());
        this.level().setBlockAndUpdate(new BlockPos(x, y - 1, z + 1), FABlockRegistry.FAKE_OBSIDIAN.defaultBlockState());
        this.level().setBlockAndUpdate(new BlockPos(x + 1, y - 1, z + 1), FABlockRegistry.FAKE_OBSIDIAN.defaultBlockState());
        this.level().setBlockAndUpdate(new BlockPos(x + 2, y - 1, z + 1), FABlockRegistry.FAKE_OBSIDIAN.defaultBlockState());
        this.level().setBlockAndUpdate(new BlockPos(x - 1, y - 1, z + 1), FABlockRegistry.FAKE_OBSIDIAN.defaultBlockState());
        this.level().setBlockAndUpdate(new BlockPos(x - 2, y - 1, z + 1), FABlockRegistry.FAKE_OBSIDIAN.defaultBlockState());
        this.level().setBlockAndUpdate(new BlockPos(x, y - 1, z + 2), FABlockRegistry.FAKE_OBSIDIAN.defaultBlockState());
        this.level().setBlockAndUpdate(new BlockPos(x + 1, y - 1, z + 2), FABlockRegistry.FAKE_OBSIDIAN.defaultBlockState());
        this.level().setBlockAndUpdate(new BlockPos(x + 2, y - 1, z + 2), FABlockRegistry.FAKE_OBSIDIAN.defaultBlockState());
        this.level().setBlockAndUpdate(new BlockPos(x - 1, y - 1, z + 2), FABlockRegistry.FAKE_OBSIDIAN.defaultBlockState());
        this.level().setBlockAndUpdate(new BlockPos(x - 2, y - 1, z + 2), FABlockRegistry.FAKE_OBSIDIAN.defaultBlockState());
        this.level().setBlockAndUpdate(new BlockPos(x, y - 1, z - 1), FABlockRegistry.FAKE_OBSIDIAN.defaultBlockState());
        this.level().setBlockAndUpdate(new BlockPos(x + 1, y - 1, z - 1), FABlockRegistry.FAKE_OBSIDIAN.defaultBlockState());
        this.level().setBlockAndUpdate(new BlockPos(x + 2, y - 1, z - 1), FABlockRegistry.FAKE_OBSIDIAN.defaultBlockState());
        this.level().setBlockAndUpdate(new BlockPos(x - 1, y - 1, z - 1), FABlockRegistry.FAKE_OBSIDIAN.defaultBlockState());
        this.level().setBlockAndUpdate(new BlockPos(x - 2, y - 1, z - 1), FABlockRegistry.FAKE_OBSIDIAN.defaultBlockState());
        this.level().setBlockAndUpdate(new BlockPos(x, y - 1, z - 2), FABlockRegistry.FAKE_OBSIDIAN.defaultBlockState());
        this.level().setBlockAndUpdate(new BlockPos(x + 1, y - 1, z - 2), FABlockRegistry.FAKE_OBSIDIAN.defaultBlockState());
        this.level().setBlockAndUpdate(new BlockPos(x + 2, y - 1, z - 2), FABlockRegistry.FAKE_OBSIDIAN.defaultBlockState());
        this.level().setBlockAndUpdate(new BlockPos(x - 1, y - 1, z - 2), FABlockRegistry.FAKE_OBSIDIAN.defaultBlockState());
        this.level().setBlockAndUpdate(new BlockPos(x - 2, y - 1, z - 2), FABlockRegistry.FAKE_OBSIDIAN.defaultBlockState());

    }

    public boolean checkGround() {
        return !this.onGround() && this.level().isEmptyBlock(new BlockPos((int) this.xo, (int) this.yo - 1, (int) this.zo));
    }

    @Nullable
    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType spawnType, @Nullable SpawnGroupData spawnGroupData) {
        this.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(FAItemRegistry.ANCIENT_SWORD));
        this.initializeMob();
        return super.finalizeSpawn(level, difficulty, spawnType, spawnGroupData);
    }

    public void initializeMob() {
        this.setAttackMode(0);
        this.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(FAItemRegistry.ANCIENT_SWORD));
        Player Player = this.level().getNearestPlayer(xo, yo, zo, 100F, false);

        if (Player != null && level().isClientSide) {
            if (this.getRandom().nextInt(1) == 0) {
                Player.displayClientMessage(Component.translatable("anu.hello"), false);
            } else {
                Player.displayClientMessage(Component.translatable("anu.fewBeaten"), false);
            }
        }
    }

    // 0 == melee, 1 == flight/ranged, 2 == defense
    public int getAttackMode() {
        return this.entityData.get(ATTACK_MODE);
    }

    // 0 == melee, 1 == flight/ranged, 2 == defense
    public void setAttackMode(int i) {
        this.entityData.set(ATTACK_MODE, i);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag par1CompoundTag) {
        super.addAdditionalSaveData(par1CompoundTag);
        par1CompoundTag.putInt("AttackMode", this.getAttackMode());

    }

    @Override
    public void readAdditionalSaveData(CompoundTag par1CompoundTag) {
        super.readAdditionalSaveData(par1CompoundTag);
        this.setAttackMode(par1CompoundTag.getInt("AttackMode"));
        if (this.hasCustomName()) {
            this.bossInfo.setName(this.getDisplayName());
        }
    }

    @Override
    public void setCustomName(@Nullable Component name) {
        super.setCustomName(name);
        if (name != null)
            this.bossInfo.setName(name);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(ATTACK_MODE, 0);
    }

    @Override
    public void performRangedAttack(LivingEntity entity, float y) {
        double d5 = entity.xo - this.xo;
        double d6 = entity.getBoundingBox().minY + (double) (entity.getBbHeight() / 2.0F) - (this.yo + (double) (this.getBbHeight() / 2.0F));
        double d7 = entity.zo - this.zo;
        this.playSound(SoundEvents.GHAST_SHOOT, 1, 1);
        LargeFireball entitylargefireball = new LargeFireball(this.level(), this, new Vec3(d5, d6, d7), 2);
        double d8 = 4.0D;
        Vec3 vec3 = this.getLookAngle();
        entitylargefireball.xo = this.xo + vec3.x * d8;
        entitylargefireball.yo = this.yo + (double) (this.getBbHeight() / 2.0F) + 0.5D;
        entitylargefireball.zo = this.zo + vec3.z * d8;
        this.level().addFreshEntity(entitylargefireball);
    }

    public void unlockDimensionAbilities() {
        List<Player> players = this.level().getNearbyPlayers(TargetingConditions.forNonCombat().selector(entity -> !entity.isSpectator()), this, this.getAttackBoundingBox().inflate(5));
        for (Player player : players) {
            if (player.level() == this.level()) {
                FossilsPlayerProperties properties = EntityProperties.getProperties(player, FossilsPlayerProperties.class);
                if (properties != null) {
                    properties.killedAnu = true;
                }
            }
        }
    }

    @Override
    public void startSeenByPlayer(ServerPlayer player) {
        super.startSeenByPlayer(player);
        this.bossInfo.addPlayer(player);
    }

    @Override
    public void stopSeenByPlayer(ServerPlayer player) {
        super.stopSeenByPlayer(player);
        this.bossInfo.removePlayer(player);
    }

}
