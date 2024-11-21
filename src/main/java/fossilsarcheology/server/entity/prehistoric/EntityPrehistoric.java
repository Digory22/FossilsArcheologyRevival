package fossilsarcheology.server.entity.prehistoric;

import com.github.alexthe666.citadel.animation.Animation;
import com.github.alexthe666.citadel.animation.AnimationHandler;
import com.github.alexthe666.citadel.animation.IAnimatedEntity;
import com.google.common.base.Predicate;
import fossilsarcheology.Revival;
import fossilsarcheology.client.fabric.ChainBuffer;
import fossilsarcheology.client.sound.FASoundRegistry;
import fossilsarcheology.server.block.FABlockRegistry;
import fossilsarcheology.server.block.IDinoUnbreakable;
import fossilsarcheology.server.block.entity.TileEntityFeeder;
import fossilsarcheology.server.entity.EntityDinosaurEgg;
import fossilsarcheology.server.entity.FAVillagerRegistry;
import fossilsarcheology.server.entity.FoodHelper;
import fossilsarcheology.server.entity.ai.DinoMoveHelper;
import fossilsarcheology.server.entity.ai.PathNavigateDinosaur;
import fossilsarcheology.server.entity.utility.EntityToyBase;
import fossilsarcheology.server.entity.utility.FossilsPlayerProperties;
import fossilsarcheology.server.fabric.EntityProperties;
import fossilsarcheology.server.item.FAItemRegistry;
import fossilsarcheology.server.message.MessageFoodParticles;
import fossilsarcheology.server.message.MessageHappyParticles;
import fossilsarcheology.server.message.MessageUpdateEgg;
import fossilsarcheology.server.util.FoodMappings;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.ai.navigation.WallClimberNavigation;
import net.minecraft.world.entity.ai.village.poi.PoiManager;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.*;

public abstract class EntityPrehistoric extends TamableAnimal implements IPrehistoricAI, IAnimatedEntity, PlayerRideableJumping, ItemSteerable {

    private static final EntityDataAccessor<Integer> AGETICK = SynchedEntityData.defineId(EntityPrehistoric.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> HUNGER = SynchedEntityData.defineId(EntityPrehistoric.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> MODELIZED = SynchedEntityData.defineId(EntityPrehistoric.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> ANGRY = SynchedEntityData.defineId(EntityPrehistoric.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> FLEEING = SynchedEntityData.defineId(EntityPrehistoric.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Integer> SUBSPECIES = SynchedEntityData.defineId(EntityPrehistoric.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> GENDER = SynchedEntityData.defineId(EntityPrehistoric.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> SLEEPING = SynchedEntityData.defineId(EntityPrehistoric.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> SITTING = SynchedEntityData.defineId(EntityPrehistoric.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Integer> MOOD = SynchedEntityData.defineId(EntityPrehistoric.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<String> OWNERDISPLAYNAME = SynchedEntityData.defineId(EntityPrehistoric.class, EntityDataSerializers.STRING);
    private static final EntityDataAccessor<Byte> CLIMBING = SynchedEntityData.defineId(EntityPrehistoric.class, EntityDataSerializers.BYTE);
    private static final EntityDataAccessor<Boolean> AGINGDISABLED = SynchedEntityData.defineId(EntityPrehistoric.class, EntityDataSerializers.BOOLEAN);
    private static final Predicate PREHISTORIC_PREDICATE = new Predicate<Entity>() {
        public boolean apply(@Nullable Entity entity) {
            return entity != null && entity instanceof EntityPrehistoric;
        }
    };
    public final Animation SPEAK_ANIMATION;
    public final PrehistoricEntityType type;
    public final double baseDamage;
    public final double maxDamage;
    public final double baseHealth;
    public final double maxHealth;
    public final double baseSpeed;
    public final double maxSpeed;
    public final double baseArmor;
    public final double maxArmor;
    public Animation ATTACK_ANIMATION;
    public float minSize;
    public float maxSize;
    public int teenAge;
    public ItemStack ItemInMouth = ItemStack.EMPTY;
    public OrderType currentOrder;
    public boolean hasFeatherToggle = false;
    public boolean featherToggle;
    public boolean hasTeenTexture = false;
    public boolean hasBabyTexture;
    public float weakProgress;
    public float sitProgress;
    public int ticksSitted;
    public float sleepProgress;
    public float climbProgress;
    public int ticksSlept;
    @Environment(EnvType.CLIENT)
    public ChainBuffer chainBuffer;
    public float pediaScale;
    public int pediaY = 0;
    public int ticksTillPlay;
    public int ticksTillMate;
    public boolean isDaytime;
    public float ridingXZ;
    public float ridingY = 1;
    public float actualWidth;
    public boolean shouldWander = true;
    public boolean isRunningAway = false;
    protected boolean isInSittingPose;
    protected boolean isSleeping;
    protected boolean developsResistance;
    protected boolean breaksBlocks;
    protected int nearByMobsAllowed;
    protected float jumpPower;
    protected boolean horseJumping;
    private Animation currentAnimation;
    private boolean droppedBiofossil = false;
    private int animTick;
    private int fleeTicks = 0;
    private int moodCheckCooldown = 0;
    private int cathermalSleepCooldown = 0;
    private int ticksClimbing = 0;

    public EntityPrehistoric(EntityType<? extends EntityPrehistoric> entityType, Level world, PrehistoricEntityType type, double baseDamage, double maxDamage, double baseHealth, double maxHealth, double baseSpeed, double maxSpeed, double baseArmor, double maxArmor) {
        super(entityType, world);
        this.moveControl = new DinoMoveHelper(this);
        this.setHunger(this.getMaxHunger() / 2);
        this.setScaleForAge(false);
        SPEAK_ANIMATION = Animation.create(this.getSpeakLength());
        ATTACK_ANIMATION = Animation.create(this.getAttackLength());
        this.hasBabyTexture = true;
        this.type = type;
        this.pediaScale = 1.0F;
        this.nearByMobsAllowed = 15;
        this.currentOrder = OrderType.WANDER;
        if (ticksTillMate == 0) {
            ticksTillMate = this.getRandom().nextInt(6000) + 6000;
        }
        if (level().isClientSide()) {
            this.chainBuffer = new ChainBuffer();
        }
        this.baseDamage = baseDamage;
        this.maxDamage = maxDamage;
        this.baseHealth = baseHealth;
        this.maxHealth = maxHealth;
        this.baseSpeed = baseSpeed;
        this.maxSpeed = maxSpeed;
        this.baseArmor = baseArmor;
        this.maxArmor = maxArmor;
        this.updateAbilities();
        if (!(this instanceof EntityPrehistoricSwimming)) {
            this.setPathfindingMalus(PathType.WATER, -1.0F);
            this.getNavigation().getNodeEvaluator().setCanFloat(true);
            this.getNavigation().getNodeEvaluator().setCanFloat(true);
        }
    }

    public static boolean isCannibalistic() {
        return false;
    }

    @Override
    public boolean boost() {
        return false;
    }

    public static boolean isEntitySmallerThan(Entity entity, float size) {
        if (entity instanceof EntityPrehistoric) {
            return ((EntityPrehistoric) entity).getActualWidth() <= size;
        } else {
            return entity.getBbWidth() <= size;
        }
    }

    public static void knockbackMob(Entity entity, double xMotion, double yMotion, double zMotion) {
        entity.hasImpulse = true;
        float f1 = Mth.sqrt((float) (xMotion * xMotion + zMotion * zMotion));
        entity.setDeltaMovement(
            entity.getDeltaMovement()
                .multiply(0.5d, 0.5d, 0.5d)
                .add(-(xMotion / (double) f1), yMotion, -(zMotion / (double) f1))
        );
    }

    public static boolean canBreak(Block block) {
        return !(block instanceof IDinoUnbreakable) &&
                block != Blocks.BARRIER &&
                block != Blocks.OBSIDIAN &&
                block != Blocks.END_STONE &&
                block != Blocks.BEDROCK &&
                block != Blocks.END_PORTAL &&
                block != Blocks.END_PORTAL_FRAME &&
                block != Blocks.COMMAND_BLOCK &&
                block != Blocks.REPEATING_COMMAND_BLOCK &&
                block != Blocks.CHAIN_COMMAND_BLOCK &&
                block != Blocks.IRON_BARS &&
                block != Blocks.END_GATEWAY
                || block == Blocks.LILY_PAD;
    }

    public int getSpeakLength() {
        return 20;
    }

    public int getAttackLength() {
        return 10;
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(AGETICK, 0);
        builder.define(HUNGER, 0);
        builder.define(MODELIZED, false);
        builder.define(ANGRY, false);
        builder.define(FLEEING, false);
        builder.define(SUBSPECIES, 0);
        builder.define(GENDER, 0);
        builder.define(SLEEPING, false);
        builder.define(SITTING, false);
        builder.define(CLIMBING, (byte) 0);
        builder.define(MOOD, 0);
        builder.define(OWNERDISPLAYNAME, "");
        builder.define(AGINGDISABLED, false);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        compound.putInt("AgeTick", this.getAgeInTicks());
        compound.putInt("Hunger", this.getHunger());
        compound.putBoolean("isModelized", this.isSkeleton());
        compound.putBoolean("Angry", this.isAngry());
        compound.putBoolean("DinoTamed", this.isTame());
        compound.putBoolean("Fleeing", this.isFleeingFlag());
        compound.putInt("SubSpecies", this.getSubSpecies());
        compound.putInt("Gender", this.getGender());
        compound.putBoolean("Sleeping", this.isSleeping);
        compound.putInt("Mood", this.getMood());
        compound.putBoolean("Sitting", this.isInSittingPose);
        compound.putInt("TicksSincePlay", this.ticksTillPlay);
        compound.putInt("TicksSlept", this.ticksSlept);
        compound.putInt("TicksSinceMate", this.ticksTillMate);
        compound.putInt("TicksClimbing", this.ticksClimbing);
        compound.putByte("currentOrder", (byte) this.currentOrder.ordinal());
        compound.putString("OwnerDisplayName", this.getOwnerDisplayName());
        compound.putFloat("YawRotation", this.getYRot());
        compound.putFloat("HeadRotation", this.getYHeadRot());
        compound.putBoolean("AgingDisabled", this.isAgingDisabled());
        compound.putInt("CathermalTimer", this.cathermalSleepCooldown);
    }


    @Override
    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        this.setAgeinTicks(compound.getInt("AgeTick"));
        this.setHunger(compound.getInt("Hunger"));
        this.setFleeingFlag(compound.getBoolean("Fleeing"));
        this.setSkeleton(compound.getBoolean("isModelized"));
        this.setAngry(compound.getBoolean("Angry"));
        this.setTame(compound.getBoolean("DinoTamed"), false);
        this.setSubSpecies(compound.getInt("SubSpecies"));
        this.setGender(compound.getInt("Gender"));
        this.setSleeping(compound.getBoolean("Sleeping"));
        this.setInSittingPose(compound.getBoolean("Sitting"));
        this.setAgingDisabled(compound.getBoolean("AgingDisabled"));
        this.setMood(compound.getInt("Mood"));
        if (compound.contains("currentOrder")) {
            this.setOrder(OrderType.values()[compound.getByte("currentOrder")]);
        }
        this.ticksTillPlay = compound.getInt("TicksSincePlay");
        this.ticksClimbing = compound.getInt("TicksClimbing");
        this.ticksTillMate = compound.getInt("TicksSinceMate");
        this.ticksSlept = compound.getInt("TicksSlept");
        this.setYRot(compound.getInt("YawRotation"));
        this.setYHeadRot(compound.getInt("HeadRotation"));
        String s = "";
        if (compound.contains("Owner", 8)) {
            s = compound.getString("Owner");
            this.setOwnerDisplayName(s);
        } else {
            this.setOwnerDisplayName(compound.getString("OwnerDisplayName"));
        }
        this.cathermalSleepCooldown = compound.getInt("CathermalTimer");
    }

    public String getOwnerDisplayName() {
        return this.getEntityData().get(OWNERDISPLAYNAME);
    }

    public void setOwnerDisplayName(String displayName) {
        this.entityData.set(OWNERDISPLAYNAME, displayName);
    }

    public static AttributeSupplier.Builder createPrehistoricEntityAttributes() {
        return TamableAnimal.createMobAttributes()
            .add(Attributes.MAX_HEALTH, 20)
            .add(Attributes.ATTACK_DAMAGE, 1);
    }

    @Override
    public AABB getLocalBoundsForPose(Pose pose) {
        float size = this.getScale() * 0.25f;
        return super.getLocalBoundsForPose(pose).inflate(2f + size, 2f + size, 2f + size);
    }

    @Override
    public AABB getAttackBoundingBox() {
        return super.getAttackBoundingBox();
    }

    @Override
    public boolean checkSpawnObstruction(LevelReader level) {
        return level.isUnobstructed(this);
    }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType spawnType, @Nullable SpawnGroupData spawnGroupData) {
        var data = super.finalizeSpawn(level, difficulty, spawnType, spawnGroupData);
        RandomSource random = RandomSource.create();
        this.setAgeInDays(this.getAdultAge());
        this.setSpawnValues();
        this.setGender(random.nextInt(2));
        this.setHunger(this.getMaxHunger());
        this.updateAbilities();
        ticksTillPlay = 0;
        ticksTillMate = 24000;
        //this.setOnGround(true); // deadlocks
        this.heal(this.getMaxHealth());
        this.currentOrder = OrderType.WANDER;
        this.grow(0);
        this.setNoAi(false);
        return data;
    }

    public void setActualSize(float width, float height) {
        this.actualWidth = width;
        //this.setSize(width, height);
    }

    @Override
    public boolean isNoAi() {
        return this.isSkeleton() || super.isNoAi();
    }

    public void doPlayBonus(int playBonus) {
        if(ticksTillPlay == 0){
            this.setMood(this.getMood() + playBonus);
            if(!this.level().isClientSide()){
                Revival.NETWORK_WRAPPER.sendToAll(new MessageHappyParticles(this.getId()));
            }
            ticksTillPlay = this.random.nextInt(600) + 600;
        }
    }

    public abstract void setSpawnValues();

    public OrderType getOrderType() {
        return this.currentOrder;
    }

    @Override
    public boolean isImmobile() {
        return this.getHealth() <= 0.0F || isInSittingPose() || this.isSkeleton() || this.isActuallyWeak() || this.hasControllingPassenger();
    }

    public boolean isMovementBlockedSoft() {
        return isImmobile() || this.isSleeping();
    }

    public boolean isSleeping() {
        if (level().isClientSide) {
            boolean isSleeping = this.entityData.get(SLEEPING);
            this.isSleeping = isSleeping;
            return isSleeping;
        }

        return isSleeping;
    }

    public void setSleeping(boolean sleeping) {
        this.entityData.set(SLEEPING, sleeping);
        if (!level().isClientSide) {
            this.isSleeping = sleeping;
        }
        if(!sleeping){
            cathermalSleepCooldown = 10000 + random.nextInt(6000);
        }
    }

    public BlockPos getBlockToEat(int range) {
        BlockPos pos;

        for (int r = 1; r <= range; r++) {
            for (int ds = -r; ds <= r; ds++) {
                for (int dy = 4; dy > -5; dy--) {
                    int x = Mth.floor(this.xo + ds);
                    int y = Mth.floor(this.yo + dy);
                    int z = Mth.floor(this.zo - r);
                    if (this.yo + dy >= 0 && this.yo + dy <= this.level().getHeight() && FoodMappings.INSTANCE.getBlockFoodAmount(this.level().getBlockState(new BlockPos(x, y, z)).getBlock(), type.diet) != 0) {
                        pos = new BlockPos(x, y, z);
                        return pos;
                    }

                    if (this.yo + dy >= 0 && this.yo + dy <= this.level().getHeight() && FoodMappings.INSTANCE.getBlockFoodAmount(this.level().getBlockState(new BlockPos(x, y, z)).getBlock(), type.diet) != 0) {
                        pos = new BlockPos(x, y, z);
                        return pos;
                    }
                }
            }

            for (int ds = -r + 1; ds <= r - 1; ds++) {
                for (int dy = 4; dy > -5; dy--) {
                    int x = Mth.floor(this.xo + ds);
                    int y = Mth.floor(this.yo + dy);
                    int z = Mth.floor(this.zo - r);

                    if (this.yo + dy >= 0 && this.yo + dy <= this.level().getHeight() && FoodMappings.INSTANCE.getBlockFoodAmount(this.level().getBlockState(new BlockPos(x, y, z)).getBlock(), type.diet) != 0) {
                        pos = new BlockPos(x, y, z);
                        return pos;
                    }

                    if (this.yo + dy >= 0 && this.yo + dy <= this.level().getHeight() && FoodMappings.INSTANCE.getBlockFoodAmount(this.level().getBlockState(new BlockPos(x, y, z)).getBlock(), type.diet) != 0) {
                        pos = new BlockPos(x, y, z);
                        return pos;
                    }
                }
            }
        }

        return null;
    }

    public void setOrder(OrderType var1) {
        this.currentOrder = var1;
    }

    public TileEntityFeeder getNearestFeeder(int feederRange) {
        for (int dx = -2; dx != -(feederRange + 1); dx += (dx < 0) ? (dx * -2) : (-(2 * dx + 1))) {
            for (int dy = -5; dy < 4; dy++) {
                for (int dz = -2; dz != -(feederRange + 1); dz += (dz < 0) ? (dz * -2) : (-(2 * dz + 1))) {
                    if (this.yo + dy >= 0 && this.yo + dy <= this.level().getHeight()) {
                        BlockEntity feeder = this.level().getBlockEntity(new BlockPos(Mth.floor(this.xo + dx), Mth.floor(this.yo + dy), Mth.floor(this.zo + dz)));

                        if (feeder instanceof TileEntityFeeder && !((TileEntityFeeder) feeder).isEmpty(type)) {
                            return (TileEntityFeeder) feeder;
                        }
                    }
                }
            }
        }

        return null;
    }

    public float getActualWidth() {
        return this.actualWidth * this.getAgeScale();
    }

    public boolean arePlantsNearby(int range) {
        for(int i = Mth.floor(this.xo - range); i < Mth.ceil(this.xo + range); i++){
            for(int j = Mth.floor(this.yo - range / 2); j < Mth.ceil(this.yo + range / 2); j++){
                for(int k = Mth.floor(this.zo - range); k < Mth.ceil(this.zo + range); k++) {
                    if(j <= this.level().getHeight() + 1D && isPlantBlock(this.level().getBlockState(new BlockPos(i, j, k)))) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override
    public boolean isPushable() {
        return !this.isSkeleton() && super.isPushable();
    }

    public boolean isPlantBlock(BlockState block) {
        return block.is(BlockTags.FLOWERS) || block.is(BlockTags.LEAVES) || block.is(BlockTags.CROPS);
    }

    public boolean canSleep() {
        if (this.aiActivityType() == PrehistoricEntityTypeAI.Activity.DIURINAL) {
            return !this.isDaytime();
        } else if (this.aiActivityType() == PrehistoricEntityTypeAI.Activity.NOCTURNAL) {
            return this.isDaytime() && !this.level().canSeeSky(new BlockPos(Mth.floor(this.xo), Mth.floor(this.yo + 1), Mth.floor(this.zo)));
        } else return this.aiActivityType() == PrehistoricEntityTypeAI.Activity.BOTH;
    }

    public boolean canWakeUp() {
        if (this.aiActivityType() == PrehistoricEntityTypeAI.Activity.DIURINAL) {
            return this.isDaytime();
        } else if (this.aiActivityType() == PrehistoricEntityTypeAI.Activity.NOCTURNAL) {
            return !this.isDaytime() || this.level().canSeeSky(new BlockPos(Mth.floor(this.xo), Mth.floor(this.yo + 1), Mth.floor(this.zo)));
        } else {
            return this.ticksSlept > 4000;
        }
    }

    public boolean isDaytime() {
        return this.level().isDay();
    }

    @Override
    public void tick() {
        super.tick();

        if (this.getBbWidth() != this.getActualWidth()) {
            this.refreshDimensions();
        }

        if (this.isSkeleton()) {
            this.setDeltaMovement(0, 0, 0);
        }
        if ((this.getTarget() != null || this.getLastHurtByMob() != null) && this.isSleeping()) {
            this.setSleeping(false);
        }
        if (this.getOwner() != null && this.getOwnerDisplayName().isBlank()) {
            this.setOwnerDisplayName(this.getOwner().getDisplayName().toString());
        }
        if (this.getHunger() > this.getMaxHunger()) {
            this.setHunger(this.getMaxHunger());
        }
        if (this.getMood() > 100) {
            this.setMood(100);
        }
        if (this.getMood() < -100) {
            this.setMood(-100);
        }
        if (this.isDeadlyHungry() && this.getMood() > -50) {
            this.setMood(-50);
        }
        if (this.ticksTillPlay > 0) {
            this.ticksTillPlay--;
        }
        if (this.ticksTillMate > 0) {
            this.ticksTillMate--;
        }
        if (this.getRidingPlayer() != null) {
            this.getAttribute(Attributes.STEP_HEIGHT).setBaseValue(1.0);
        }
        if (Revival.CONFIG_OPTIONS.dinosaurBreeding && !level().isClientSide && ticksTillMate == 0 && this.getGender() == 1 && this.getMood() > 50) {
            float cramDist = 30;
            List<? extends EntityPrehistoric> crammedList = level().getEntitiesOfClass(this.getClass(), new AABB(this.xo - cramDist, this.yo - cramDist / 2, this.zo - cramDist, this.xo + cramDist, this.yo + cramDist, this.zo + cramDist));
            if(crammedList.size() > this.getMaxPopulation()){
                this.ticksTillMate = this.random.nextInt(6000) + 6000;
            }else{
                this.mate();
            }
        }
        if (Revival.CONFIG_OPTIONS.healingDinos && !this.level().isClientSide) {
            if (this.random.nextInt(500) == 0 && this.deathTime == 0) {
                this.heal(1.0F);
            }
        }
        if(this.moodCheckCooldown-- <= 0){
            this.doMoodCheck();
            this.moodCheckCooldown = 3000 + this.getRandom().nextInt(5000);
        }

        if (this.isSleeping() && (this.getTarget() != null && this.getTarget().isAlive() || this.getLastHurtByMob() != null && this.getLastHurtByMob().isAlive())) {
            this.setSleeping(false);
        }
        if (this.isInSittingPose()) {
            ticksSitted++;
        }
        if (!level().isClientSide()) {
            if (this.isSleeping()) {
                ticksSlept++;
            } else {
                ticksSlept = 0;
            }
        }
        if (!level().isClientSide() && !this.isInWater() && !this.hasControllingPassenger() && !this.isInSittingPose() && this.getRandom().nextInt(1000) == 1 && !this.isPassenger() && (this.getAnimation() == NO_ANIMATION || this.getAnimation() == SPEAK_ANIMATION) && !this.isSleeping()) {
            this.setInSittingPose(true);
            ticksSitted = 0;
        }

        if (!level().isClientSide() && !this.isInWater() && (this.isInSittingPose() && ticksSitted > 100 && this.getRandom().nextInt(100) == 1 || this.getTarget() != null) && !this.isSleeping()) {
            this.setInSittingPose(false);
            ticksSitted = 0;
        }
        if(cathermalSleepCooldown > 0){
            cathermalSleepCooldown--;
        }
        if(!this.level().isClientSide && this.wantsToSleep()){
            if(this.aiActivityType() == PrehistoricEntityTypeAI.Activity.BOTH){
                if(cathermalSleepCooldown == 0){
                    if(this.getRandom().nextInt(1200) == 1 && !this.isSleeping()){
                        this.setInSittingPose(false);
                        this.setSleeping(true);
                    }
                }
            }else if(this.aiActivityType() != PrehistoricEntityTypeAI.Activity.NOSLEEP){
                if(this.getRandom().nextInt(200) == 1 && !this.isSleeping()){
                    this.setInSittingPose(false);
                    this.setSleeping(true);
                }
            }
        }
        if (!this.level().isClientSide && (!this.wantsToSleep() || !this.canSleep() || canWakeUp())) {
            this.setInSittingPose(false);
            this.setSleeping(false);
        }

        if (this.currentOrder == OrderType.STAY && !this.isInSittingPose() && !this.isActuallyWeak()) {
            this.setInSittingPose(true);
            this.setSleeping(false);
        }
        if (breaksBlocks && this.getMood() < 0) {
            this.breakBlock(5);
        }
        if (this.getTarget() != null && this.getTarget() instanceof EntityToyBase && (isPreyBlocked(this.getTarget()) || this.ticksTillPlay > 0)) {
            this.setTarget(null);
        }
        if (isFleeingFlag()) {
            fleeTicks++;
            if (fleeTicks > getFleeingCooldown()) {
                this.setFleeingFlag(false);
                fleeTicks = 0;
            }
        }
    }

    protected void doMoodCheck(){
        int overallMoodAddition = 0;
        if (this.arePlantsNearby(16)) {
            overallMoodAddition += 50;
        } else {
            overallMoodAddition -= 50;
        }
        if (!this.isThereNearbyTypes()) {
            overallMoodAddition += 50;
        } else {
            overallMoodAddition -= 50;
        }
        this.setMood(this.getMood() + overallMoodAddition);
    }

    /*
        How many dinosaurs of this type can exist in the same small, enclosed space.
     */
    public int getMaxPopulation() {
        return nearByMobsAllowed;
    }

    public boolean wantsToSleep() {
        if (!level().isClientSide() && this.aiActivityType() == PrehistoricEntityTypeAI.Activity.BOTH && this.ticksSlept > 8000) {
            return false;
        }
        return !level().isClientSide() && this.getTarget() == null && this.getLastHurtByMob() == null && !this.isInWater() && !this.hasControllingPassenger() && !this.isActuallyWeak() && this.canSleep() && canSleepWhileHunting() && (this.getAnimation() == NO_ANIMATION || this.getAnimation() == SPEAK_ANIMATION) && this.getOrderType() != OrderType.FOLLOW;
    }

    @Override
    public void die(DamageSource source) {
        super.die(source);
    }

    private boolean canSleepWhileHunting() {
        return this.getTarget() == null || this.getTarget() instanceof EntityToyBase;
    }

    @Override
    public boolean isFood(ItemStack stack) {
        return false;
    }

    public Block getBlockUnder() {
        int blockX = Mth.floor(this.xo);
        int blockY = Mth.floor(this.getAttackBoundingBox().minY) - 1;
        int blockZ = Mth.floor(this.zo);
        return this.level().getBlockState(new BlockPos(blockX, blockY, blockZ)).getBlock();
    }

    public Player getRidingPlayer() {
        if (this.getControllingPassenger() instanceof Player) {
            return (Player) getControllingPassenger();
        } else {
            return null;
        }
    }

    public void setRidingPlayer(Player player) {
        player.setYRot(this.getYRot());
        player.setXRot(this.getXRot());
        player.startRiding(this);
    }

    @Override
    public void travel(Vec3 travel) {
        var strafe = travel.x;
        var vertical = travel.y;
        var forward = travel.z;

        if ((this.isInSittingPose() || this.isMovementBlockedSoft()) && !this.hasControllingPassenger()) {
            super.travel(Vec3.ZERO);
            return;
        }
        if (this.hasControllingPassenger()) {
            LivingEntity controller = (LivingEntity) this.getControllingPassenger();
            if (controller != null) {
                if (this.getTarget() != null) {
                    this.setTarget(null);
                    this.getNavigation().stop();
                }
                strafe = controller.xxa * 0.5F;
                forward = controller.zza;
                if (this.jumpPower > 0.0F && !this.isDinoJumping() && this.onGround()) {
                    this.setDeltaMovement(this.getDeltaMovement().x, this.getJumpStrength() * (double) this.jumpPower, this.getDeltaMovement().z);

                    if (this.hasEffect(MobEffects.JUMP)) {
                        this.addDeltaMovement(new Vec3(0, (float) (this.getEffect(MobEffects.JUMP).getAmplifier() + 1) * 0.1F, 0));
                    }

                    this.setDinoJumping(true);
                    this.hasImpulse = true;

                    if (forward > 0.0F) {
                        float f = Mth.sin(this.getYRot() * 0.017453292F);
                        float f1 = Mth.cos(this.getYRot() * 0.017453292F);
                        this.addDeltaMovement(new Vec3(-0.4F * f * this.jumpPower, 0f, 0.4F * f1 * this.jumpPower));
                        this.playSound(SoundEvents.HORSE_JUMP, 0.4F, 1.0F);
                    }

                    this.jumpPower = 0.0F;
                }
                //this.jumpMovementFactor = this.getAIMoveSpeed() * 0.1F;
                this.fallDistance = 0;
                this.jumping = false;
                this.setSpeed(onGround() ? (float) this.getAttribute(Attributes.MOVEMENT_SPEED).getValue() : 2);
                if (this.onGround()) {
                    this.jumpPower = 0.0F;
                    this.setDinoJumping(false);
                }
                super.travel(new Vec3(strafe, vertical, forward));
                return;
            }
        }
        //this.jumpMovementFactor = 0.02F;
        super.travel(new Vec3(strafe, vertical, forward));
    }

    @Override
    @Nullable
    public LivingEntity getControllingPassenger() {
        for (Entity passenger : this.getPassengers()) {
            if (passenger instanceof Player && this.getTarget() != passenger) {
                Player player = (Player) passenger;
                if (this.isTame() && this.isOwnedBy(player)) {
                    return player;
                }
            }
        }
        return null;
    }

    @Override
    public void baseTick() {
        super.baseTick();
        if (level().isClientSide()) {
            this.setScaleForAge(false);
        }
        //don't use the vanilla system
        if (this.getAge() < 0) {
            this.setAge(0);
        }
        if (!this.isSkeleton()) {
            if (!this.isAgingDisabled()) {
                this.setAgeinTicks(this.getAgeInTicks() + 1);
                if (this.getAgeInTicks() % 24000 == 0) {
                    this.updateAbilities();
                    this.grow(0);
                }
            }
            if (this.tickCount % 1200 == 0 && this.getHunger() > 0 && Revival.CONFIG_OPTIONS.starvingDinos) {
                this.setHunger(this.getHunger() - 1);
            }
            if (this.getHealth() > this.getMaxHealth() / 2 && this.getHunger() == 0 && this.tickCount % 40 == 0) {
                this.hurt(this.damageSources().starve(), 1);
            }
        }
        boolean sitting = isInSittingPose();
        if (sitting && sitProgress < 20.0F) {
            sitProgress += 0.5F;
            if (sleepProgress != 0) {
                sleepProgress = 0F;
            }
        } else if (!sitting && sitProgress > 0.0F) {
            sitProgress -= 0.5F;
            if (sleepProgress != 0) {
                sleepProgress = 0F;
            }
        }
        boolean sleeping = isSleeping();
        if (sleeping && sleepProgress < 20.0F) {
            sleepProgress += 0.5F;
            if (sitProgress != 0) {
                sitProgress = 0F;
            }
        } else if (!sleeping && sleepProgress > 0.0F) {
            sleepProgress -= 0.5F;
            if (sitProgress != 0) {
                sitProgress = 0F;
            }
        }
        boolean climbing = this.aiClimbType() == PrehistoricEntityTypeAI.Climbing.ARTHROPOD && (this.isBesideClimbableBlock() && !this.onGround());
        if (climbing && climbProgress < 20.0F) {
            climbProgress += 2F;
            if (sitProgress != 0) {
                sitProgress = 0F;
            }
        } else if (!climbing && climbProgress > 0.0F) {
            climbProgress -= 2F;
            if (sitProgress != 0) {
                sitProgress = 0F;
            }
        }
        boolean weak = this.isActuallyWeak();
        if (weak && weakProgress < 20.0F) {
            weakProgress += 0.5F;
            sitProgress = 0F;
            sleepProgress = 0F;
        } else if (!weak && weakProgress > 0.0F) {
            weakProgress -= 0.5F;
            sitProgress = 0F;
            sleepProgress = 0F;
        }
        if (!this.level().isClientSide) {
            if (this.aiClimbType() == PrehistoricEntityTypeAI.Climbing.ARTHROPOD && !this.wantsToSleep() && !this.isSleeping() && ticksClimbing >= 0 && ticksClimbing < 100) {
                this.setBesideClimbableBlock(this.horizontalCollision);
            } else {
                this.setBesideClimbableBlock(false);
                if(ticksClimbing >= 100){
                    ticksClimbing = -900;
                }
            }
            if(this.onClimbable() || ticksClimbing < 0){
                ticksClimbing++;
                if(level().getBlockState(this.blockPosition().above()).isSolid()){
                    ticksClimbing = 200;
                }
            }
        }
        Revival.PROXY.calculateChainBuffer(this);
        AnimationHandler.INSTANCE.updateAnimations(this);
    }

    private boolean isAboveGround() {
        BlockPos blockPos = this.blockPosition();
        while (level().isEmptyBlock(blockPos) && blockPos.getY() > 1) {
            blockPos = blockPos.below();
        }
        return this.getAttackBoundingBox().minY > blockPos.getY();
    }

    @Override
    public abstract PrehistoricEntityTypeAI.Activity aiActivityType();

    @Override
    public abstract PrehistoricEntityTypeAI.Attacking aiAttackType();

    @Override
    public abstract PrehistoricEntityTypeAI.Climbing aiClimbType();

    @Override
    public abstract PrehistoricEntityTypeAI.Following aiFollowType();

    @Override
    public abstract PrehistoricEntityTypeAI.Jumping aiJumpType();

    @Override
    public abstract PrehistoricEntityTypeAI.Response aiResponseType();

    @Override
    public abstract PrehistoricEntityTypeAI.Stalking aiStalkType();

    @Override
    public abstract PrehistoricEntityTypeAI.Taming aiTameType();

    @Override
    public abstract PrehistoricEntityTypeAI.Untaming aiUntameType();

    @Override
    public abstract PrehistoricEntityTypeAI.Moving aiMovingType();

    @Override
    public abstract PrehistoricEntityTypeAI.WaterAbility aiWaterAbilityType();

    public abstract int getAdultAge();

    public boolean doesFlock(){
        return false;
    }

    @Override
    public boolean canAttackType(EntityType<?> entityType) {
        return this.getType() != entityType && entityType.getBaseClass() != EntityDinosaurEgg.class;
    }

    public float getAgeScale() {
        float step = (this.maxSize - this.minSize) / ((this.getAdultAge() * 24000) + 1);
        if (this.getAgeInTicks() > this.getAdultAge() * 24000) {
            return this.minSize + ((step) * this.getAdultAge() * 24000);
        }
        return this.minSize + ((step * this.getAgeInTicks()));
    }

    @Override
    protected int getBaseExperienceReward() {
        float base = 6 * this.getActualWidth() * (this.type.diet == Diet.HERBIVORE ? 1.0F : 2.0F)
            * (this.aiTameType() == PrehistoricEntityTypeAI.Taming.GEM ? 1.0F : 2.0F)
            * (this.aiAttackType() == PrehistoricEntityTypeAI.Attacking.BASIC ? 1.0F : 1.25F);
        return Mth.floor((float) Math.min(this.getAdultAge(), this.getAgeInDays()) * base);
    }

    public void updateAbilities() {
        double healthStep = (maxHealth - baseHealth) / (this.getAdultAge());
        double attackStep = (maxDamage - baseDamage) / (this.getAdultAge());
        double speedStep = (maxSpeed - baseSpeed) / (this.getAdultAge());
        double armorStep = (maxArmor - baseArmor) / (this.getAdultAge());
        if (this.getAgeInDays() <= this.getAdultAge()) {
            this.getAttribute(Attributes.MAX_HEALTH).setBaseValue(Math.round(baseHealth + (healthStep * this.getAgeInDays())));
            this.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(Math.round(baseDamage + (attackStep * this.getAgeInDays())));
            this.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(baseSpeed + (speedStep * this.getAgeInDays()));
            this.getAttribute(Attributes.ARMOR).setBaseValue(baseArmor + (armorStep * this.getAgeInDays()));
            if (this.developsResistance) {
                if (this.isTeen()) {
                    this.getAttribute(Attributes.KNOCKBACK_RESISTANCE).setBaseValue(0.5D);
                } else if (this.isAdult()) {
                    this.getAttribute(Attributes.KNOCKBACK_RESISTANCE).setBaseValue(2.0D);
                } else {
                    this.getAttribute(Attributes.KNOCKBACK_RESISTANCE).setBaseValue(0.0D);
                }
            }
        }
        this.heal((float) healthStep);
    }

    public void breakBlock(float hardness) {
        if (Revival.CONFIG_OPTIONS.dinoBlockBreaking) {
            if (!isSkeleton() && this.isAdult() && this.isHungry() && this.level().getGameRules().getBoolean(GameRules.RULE_MOBGRIEFING)) {
                for (int a = (int) Math.round(this.getBoundingBox().minX) - 1; a <= (int) Math.round(this.getBoundingBox().maxX) + 1; a++) {
                    for (int b = (int) Math.round(this.getBoundingBox().minY) + 1; (b <= (int) Math.round(this.getBoundingBox().maxY) + 2) && (b <= 127); b++) {
                        for (int c = (int) Math.round(this.getBoundingBox().minZ) - 1; c <= (int) Math.round(this.getBoundingBox().maxZ) + 1; c++) {
                            BlockPos pos = new BlockPos(a, b, c);
                            if (!level().isEmptyBlock(pos)) {
                                BlockState state = level().getBlockState(pos);
                                Block block = state.getBlock();
                                if (!(block instanceof BushBlock) && !(block instanceof LiquidBlock) && state.getDestroySpeed(level(), pos) < hardness && canBreak(state.getBlock()) || block == Blocks.LILY_PAD) {
                                    this.setDeltaMovement(this.getDeltaMovement().multiply(new Vec3(0.6, 1, 0.6)));
                                    if (!level().isClientSide()) {
                                        level().destroyBlock(new BlockPos(a, b, c), true);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public void setScaleForAge(boolean child) {
        //this.getAttribute(Attributes.SCALE).setBaseValue(Math.min(this.getAgeScale() * 0.85F, 4F));
    }

    public Entity createEgg(AgeableMob entity) {
        Entity baby = null;
        if (this.type.mobType == MobType.MAMMAL) {
            baby = this.type.invokeClass(this.level());
        }
        if (this.type.mobType == MobType.BIRD) {
            baby = new ItemEntity(this.level(), this.xo, this.yo, this.zo, new ItemStack(this.type.birdEggItem));
        }
        if (this.type.mobType == MobType.DINOSAUR || this.type.mobType == MobType.DINOSAUR_AQUATIC) {
            if (Revival.CONFIG_OPTIONS.eggsLikeChickens || this.type.isVivariousAquatic()) {
                baby = new ItemEntity(this.level(), this.xo, this.yo, this.zo, new ItemStack(this.type.eggItem));
            } else {
                baby = new EntityDinosaurEgg(this.level(), this.type);
                ((EntityDinosaurEgg) baby).selfType = this.type;
            }
        }
        return baby;
    }

    public boolean isAdult() {
        return this.getAgeInDays() >= getAdultAge();
    }

    public boolean isTeen() {
        return this.getAgeInDays() >= teenAge && this.getAgeInDays() < getAdultAge();
    }

    @Override
    public boolean isBaby() {
        return this.getAgeInDays() < teenAge && !this.isSkeleton();
    }

    public abstract int getMaxHunger();

    public boolean isSkeleton() {
        return this.entityData.get(MODELIZED);
    }

    public void setSkeleton(boolean skeleton) {
        this.entityData.set(MODELIZED, skeleton);
    }

    public int getAgeInDays() {
        return this.entityData.get(AGETICK) / 24000;
    }

    public void setAgeInDays(int days) {
        this.entityData.set(AGETICK, days * 24000);
    }

    public int getAgeInTicks() {
        return this.entityData.get(AGETICK);
    }

    public void setAgeinTicks(int ticks) {
        this.entityData.set(AGETICK, ticks);
    }

    public int getHunger() {
        return this.entityData.get(HUNGER);
    }

    public void setHunger(int hunger) {
        if (this.getHunger() > this.getMaxHunger()) {
            this.entityData.set(HUNGER, this.getMaxHunger());
        } else {
            this.entityData.set(HUNGER, hunger);
        }
    }

    public boolean isAgingDisabled() {
        return this.entityData.get(AGINGDISABLED).booleanValue();
    }

    public void setAgingDisabled(boolean isAgingDisabled) {
        this.entityData.set(AGINGDISABLED, isAgingDisabled);
    }


    public boolean increaseHunger(int hunger) {
        if (this.getHunger() >= this.getMaxHunger()) {
            return false;
        }
        this.setHunger(this.getHunger() + hunger);
        if (this.getHunger() > this.getMaxHunger()) {
            this.setHunger(this.getMaxHunger());
        }
        this.level().playSound(null, this.blockPosition(), SoundEvents.GENERIC_EAT, SoundSource.NEUTRAL, this.getSoundVolume(), this.getVoicePitch());
        return true;
    }


    @Override
    public boolean killedEntity(ServerLevel level, LivingEntity var1) {
        var result = super.killedEntity(level, var1);
        if (this.type.diet != Diet.HERBIVORE) {
            this.increaseHunger(FoodHelper.getMobFoodPoints(var1, this.type.diet));
            this.heal(FoodHelper.getMobFoodPoints(var1, this.type.diet) / 3);
            this.setMood(this.getMood() + 25);
        }
        return result;
    }

    public boolean isHungry() {
        return this.getHunger() < this.getMaxHunger() * 0.75F;
    }

    public boolean isDeadlyHungry() {
        return this.getHunger() < this.getMaxHunger() * 0.25F;
    }

    public void displayClientMessage(SituationType var1) {
        if (this.getOwner() != null && this.distanceTo(this.getOwner()) < 50.0F) {
            Component itextcomponent = this.getName();
            ((Player) this.getOwner()).displayClientMessage(Component.translatable(var1 == SituationType.Betrayed ? "prehistoric.betrayed" : "prehistoric.full", itextcomponent), true);
        }
    }

    @Override
    public boolean onClimbable() {
        if (this.aiMovingType() == PrehistoricEntityTypeAI.Moving.AQUATIC || this.aiMovingType() == PrehistoricEntityTypeAI.Moving.SEMIAQUATIC) {
            return false;
        } else {
            return this.aiClimbType() == PrehistoricEntityTypeAI.Climbing.ARTHROPOD && this.isBesideClimbableBlock() && !this.isMovementBlockedSoft();
        }
    }

    public boolean isAngry() {
        return this.entityData.get(ANGRY);
    }

    public void setAngry(boolean angry) {
        this.entityData.set(ANGRY, angry);
    }

    public int getSubSpecies() {
        return this.entityData.get(SUBSPECIES);
    }

    public void setSubSpecies(int subspecies) {
        this.entityData.set(SUBSPECIES, subspecies);
    }

    public int getGender() {
        return this.entityData.get(GENDER);
    }

    public void setGender(int gender) {
        this.entityData.set(GENDER, gender);
    }

    public int getMood() {
        return Mth.clamp(this.entityData.get(MOOD), -100, 100);
    }

    public void setMood(int mood) {
        this.entityData.set(MOOD, Mth.clamp(mood, -100, 100));
    }

    public PrehistoricMoodType getMoodFace() {
        if (this.getMood() == 100) {
            return PrehistoricMoodType.HAPPY;
        } else if (this.getMood() >= 50) {
            return PrehistoricMoodType.CONTENT;
        } else if (this.getMood() == -100) {
            return PrehistoricMoodType.ANGRY;
        } else if (this.getMood() <= -50) {
            return PrehistoricMoodType.SAD;
        } else {
            return PrehistoricMoodType.CALM;
        }
    }

    public int getScaledMood() {
        return (int) (71 * -(this.getMood() * 0.01));
    }

    @Override
    public boolean isInSittingPose() {
        if (level().isClientSide()) {
            boolean isInSittingPose = this.entityData.get(SITTING);
            if ((isInSittingPose != this.isInSittingPose)) {
                ticksSitted = 0;
            }
            this.isInSittingPose = isInSittingPose;
            return isInSittingPose;
        }

        return isInSittingPose;
    }

    @Override
    public void setInSittingPose(boolean sitting) {
        this.entityData.set(SITTING, sitting);
        if (!level().isClientSide()) {
            this.isInSittingPose = sitting;
        }
    }

    @Override
    public boolean dismountsUnderwater() {
        return false;
    }

    @Override
    public boolean hurt(DamageSource dmg, float i) {
        if (dmg.is(DamageTypes.IN_WALL)) {
            return false;
        }
        if (i > 0 && this.isSkeleton()) {
            this.level().playSound(null, this.blockPosition(), SoundEvents.SKELETON_HURT, SoundSource.NEUTRAL, this.getSoundVolume(), this.getVoicePitch());
            if (!level().isClientSide() && !droppedBiofossil) {
                if (this.type.timePeriod == TimePeriod.CENOZOIC) {
                    this.spawnAtLocation(FAItemRegistry.TAR_FOSSIL, 1);
                } else {
                    this.spawnAtLocation(FAItemRegistry.BIOFOSSIL, 1);
                }
                this.spawnAtLocation(new ItemStack(Items.BONE, Math.min(this.getAgeInDays(), this.getAdultAge())), 1);
                droppedBiofossil = true;
            }
            if (dmg.getDirectEntity() != null && dmg.getDirectEntity() instanceof Player) {
                Player player = (Player) dmg.getDirectEntity();
                FossilsPlayerProperties properties = EntityProperties.getProperties(player, FossilsPlayerProperties.class);
                if (properties != null) {
                    properties.killedBiofossilCooldown = 5;
                }
            }
            this.discard();
            return true;
        }
        if (this.getLastHurtMob() instanceof Player) {
            if (this.getOwner() == this.getLastHurtMob()) {
                this.setTame(false, false);
                this.setMood(this.getMood() - 15);
                this.displayClientMessage(SituationType.Betrayed);
            }
        }

        if (i > 0) {
            this.setInSittingPose(false);
            this.setSleeping(false);
        }
        if (dmg.getDirectEntity() != null) {
            this.setMood(this.getMood() - 5);
        }
        if (this.getHurtSound(this.damageSources().generic()) != null && i >= 1 && !dmg.is(DamageTypes.IN_WALL)) {
            if (this.getAnimation() != null) {
                if (this.getAnimation() == NO_ANIMATION && level().isClientSide()) {
                    this.setAnimation(SPEAK_ANIMATION);
                }
            }
        }
        return super.hurt(dmg, i);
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

    @Override
    protected int calculateFallDamage(float distance, float damageMultiplier) {
        if (this.aiClimbType() == PrehistoricEntityTypeAI.Climbing.ARTHROPOD || this.aiMovingType() == PrehistoricEntityTypeAI.Moving.WALKANDGLIDE || this.aiMovingType() == PrehistoricEntityTypeAI.Moving.FLIGHT) {
            return 0;
        }

        return super.calculateFallDamage(fallDistance, damageMultiplier);
    }

    @Override
    public InteractionResult interactAt(Player player, Vec3 vec, InteractionHand hand) {
        ItemStack itemstack = player.getItemInHand(hand);
        if (this.isSkeleton()) {
            if (itemstack.isEmpty()) {
                if (player.isShiftKeyDown()) {
                    this.nudgeEntity(player);
                } else {
                    double d0 = player.xo - this.xo;
                    double d2 = player.zo - this.zo;
                    double d3 = Math.sqrt(d0 * d0 + d2 * d2);
                    float f = (float) (Mth.atan2(d2, d0) * (180D / Math.PI)) - 90.0F;
                    this.setYHeadRot(f);
                    this.setYRot(f);
                    this.yBodyRot = f;
                }
            } else {
                if (itemstack.getItem() == Items.BONE && this.getAgeInDays() < this.getAdultAge()) {
                    this.level().playSound(null, this.blockPosition(), SoundEvents.SKELETON_AMBIENT, SoundSource.NEUTRAL, 0.8F, 1);
                    this.setAgeInDays(this.getAgeInDays() + 1);
                    if (!player.isCreative()) {
                        itemstack.shrink(1);
                    }
                    return InteractionResult.SUCCESS;
                }
            }
        } else {

            if (!itemstack.isEmpty()) {
                if ((this.aiTameType() == PrehistoricEntityTypeAI.Taming.GEM && itemstack.getItem() == FAItemRegistry.SCARAB_GEM) || (this.aiTameType() == PrehistoricEntityTypeAI.Taming.BLUEGEM && itemstack.getItem() == FAItemRegistry.AQUATIC_SCARAB_GEM)) {
                    if (!this.isTame() && !this.isOwnedBy(player) && this.isActuallyWeak()) {
                        this.triggerTamingAcheivement(player);
                        this.heal(200);
                        this.setMood(100);
                        this.increaseHunger(500);
                        this.getNavigation().stop();
                        this.setTarget(null);
                        this.setLastHurtByMob(null);
                        this.setTame(true, true);
                        this.setOwnerUUID(player.getUUID());
                        this.level().broadcastEntityEvent(this, (byte) 35);
                        itemstack.shrink(1);
                        return InteractionResult.SUCCESS;
                    }
                }

                if (itemstack.getItem() == FAItemRegistry.CHICKEN_ESSENCE && this.aiTameType() != PrehistoricEntityTypeAI.Taming.GEM && this.aiTameType() != PrehistoricEntityTypeAI.Taming.BLUEGEM && !player.level().isClientSide()) {
                    if (this.getAgeInDays() < this.getAdultAge() && this.getHunger() > 0) {
                        if (this.getHunger() > 0) {
                            itemstack.shrink(1);
                            if (!player.isCreative()) {
                                player.getInventory().add(new ItemStack(Items.GLASS_BOTTLE, 1));
                            }
                            Revival.NETWORK_WRAPPER.sendToAll(new MessageFoodParticles(getId(), new ItemStack(FAItemRegistry.CHICKEN_ESSENCE)));
                            this.grow(1);
                            this.setHunger(1 + (new Random()).nextInt(this.getHunger()));
                            return InteractionResult.SUCCESS;
                        }
                    }
                    if (!this.level().isClientSide) {
                        player.displayClientMessage(Component.translatable("prehistoric.essencefail"), true);
                    }
                    return InteractionResult.FAIL;
                }
                if (itemstack.getItem() == FAItemRegistry.STUNTED_ESSENCE && !isAgingDisabled()) {
                    this.setHunger(this.getHunger() + 20);
                    this.heal(this.getMaxHealth());
                    this.playSound(SoundEvents.ZOMBIE_VILLAGER_CURE, this.getSoundVolume(), this.getVoicePitch());
                    spawnItemCrackParticles(itemstack.getItem());
                    spawnItemCrackParticles(itemstack.getItem());
                    spawnItemCrackParticles(Items.POISONOUS_POTATO);
                    spawnItemCrackParticles(Items.POISONOUS_POTATO);
                    spawnItemCrackParticles(Items.EGG);
                    this.setAgingDisabled(true);
                    if (!player.isCreative()) {
                        itemstack.shrink(1);
                    }
                    return InteractionResult.SUCCESS;
                }

                if (FoodMappings.INSTANCE.getItemFoodAmount(itemstack, this.type.diet) != 0) {
                    if (!player.level().isClientSide()) {
                        if (this.getHunger() < this.getMaxHunger() || this.getHealth() < this.getMaxHealth() && Revival.CONFIG_OPTIONS.healingDinos || !this.isTame() && this.aiTameType() == PrehistoricEntityTypeAI.Taming.FEEDING) {
                            this.setHunger(this.getHunger() + FoodMappings.INSTANCE.getItemFoodAmount(itemstack, this.type.diet));
                            if (!level().isClientSide()) {
                                this.eatItem(itemstack);
                            }
                            if (Revival.CONFIG_OPTIONS.healingDinos) {
                                this.heal(3);
                            }
                            if (this.getHunger() >= this.getMaxHunger()) {
                                if (this.isTame()) {
                                    this.displayClientMessage(SituationType.Full);
                                }
                            }
                            itemstack.shrink(1);
                            if (this.aiTameType() == PrehistoricEntityTypeAI.Taming.FEEDING) {
                                if (!this.isTame() && this.type.isTameable() && (new Random()).nextInt(10) == 1) {
                                    this.setTame(true, true);
                                    this.setOwnerUUID(player.getUUID());
                                    this.level().broadcastEntityEvent(this, (byte) 35);
                                }
                            }

                            return InteractionResult.SUCCESS;
                        } else {
                            return this.ItemInMouth.isEmpty() ? InteractionResult.FAIL : InteractionResult.SUCCESS;
                        }
                    }

                    return InteractionResult.FAIL;
                } else {
                    if (itemstack.getItem() == Items.LEAD && this.isTame()) {
                        if (this.isOwnedBy(player)) {
                            this.setLeashedTo(player, true);
                            itemstack.shrink(1);
                            return InteractionResult.SUCCESS;
                        }
                    }
                    if (level().isClientSide() && itemstack.getItem() == FAItemRegistry.DINOPEDIA) {
                        this.setPedia();
                        Revival.PROXY.openPedia();
                        return InteractionResult.SUCCESS;
                    }

                    if (itemstack.getItem() == FAItemRegistry.WHIP && this.aiTameType() != PrehistoricEntityTypeAI.Taming.NONE && this.isAdult()) {
                        if (this.isTame() && isOwnedBy(player) && this.canBeRidden()) {
                            if (this.getRidingPlayer() == null) {
                                if (!this.level().isClientSide) {
                                    Revival.NETWORK_WRAPPER.sendToAll(new MessageFoodParticles(getId(), new ItemStack(FABlockRegistry.VOLCANIC_ROCK)));
                                    setRidingPlayer(player);
                                }
                                this.setOrder(OrderType.WANDER);
                                this.setInSittingPose(false);
                                this.setSleeping(false);
                            } else if (this.getRidingPlayer() == player) {
                                this.setSprinting(true);
                                if (!this.level().isClientSide) {
                                    Revival.NETWORK_WRAPPER.sendToAll(new MessageFoodParticles(getId(), new ItemStack(FABlockRegistry.VOLCANIC_ROCK)));
                                }
                                this.setMood(this.getMood() - 5);
                            }
                        } else if (!this.isTame() && this.aiTameType() != PrehistoricEntityTypeAI.Taming.BLUEGEM && this.aiTameType() != PrehistoricEntityTypeAI.Taming.GEM) {
                            this.setMood(this.getMood() - 5);
                            if (!this.level().isClientSide())
                                Revival.NETWORK_WRAPPER.sendToAll(new MessageFoodParticles(getId(), new ItemStack(FABlockRegistry.VOLCANIC_ROCK)));
                            if (getRandom().nextInt(5) == 0) {
                                Component itextcomponent = this.getName();
                                player.displayClientMessage(Component.translatable("prehistoric.autotame", itextcomponent), true);
                                this.setMood(this.getMood() - 25);
                                this.setTame(true, true);
                                if (!this.level().isClientSide())
                                    Revival.NETWORK_WRAPPER.sendToAll(new MessageFoodParticles(getId(), new ItemStack(Items.GOLD_INGOT)));
                                this.setOwnerUUID(player.getUUID());
                            }
                        }
                        this.setInSittingPose(false);
                        // this.setOrder(OrderType.WANDER);

                        // this.currentOrder = OrderType.FreeMove;
                        // setRidingPlayer(player);
                    }
                    if (this.getOrderItem() != null && itemstack.getItem() == this.getOrderItem() && this.isTame() && this.isOwnedBy(player) && !player.isPassenger()) {
                        if (!this.level().isClientSide) {
                            this.jumping = false;
                            this.getNavigation().stop();
                            this.currentOrder = OrderType.values()[(this.currentOrder.ordinal() + 1) % 3];
                            this.sendOrderMessage(this.currentOrder);
                        }
                        return InteractionResult.SUCCESS;
                    }
                }
            }
        }
        return super.interactAt(player, vec, hand);
    }

    public abstract Item getOrderItem();

    private void triggerTamingAcheivement(Player player) {
        // player.triggerAchievement(FossilAchievementHandler.theKing);

    }

    public void grow(int ageInDays) {
        if (this.isAgingDisabled()) {
            return;
        }
        this.setAgeInDays(this.getAgeInDays() + ageInDays);
        this.setScaleForAge(false);
        for (int i = 0; i < this.getAgeScale() * 4; i++) {
            double motionX = getRandom().nextGaussian() * 0.07D;
            double motionY = getRandom().nextGaussian() * 0.07D;
            double motionZ = getRandom().nextGaussian() * 0.07D;
            float f = (float) (getRandom().nextFloat() * (this.getAttackBoundingBox().maxX - this.getAttackBoundingBox().minX) + this.getAttackBoundingBox().minX);
            float f1 = (float) (getRandom().nextFloat() * (this.getAttackBoundingBox().maxY - this.getAttackBoundingBox().minY) + this.getAttackBoundingBox().minY);
            float f2 = (float) (getRandom().nextFloat() * (this.getAttackBoundingBox().maxZ - this.getAttackBoundingBox().minZ) + this.getAttackBoundingBox().minZ);
            if (level().isClientSide()) {
                this.level().addParticle(ParticleTypes.HAPPY_VILLAGER, f, f1, f2, motionX, motionY, motionZ);
            }
        }
        this.updateAbilities();
    }

    public boolean isWeak() {
        return (this.getHealth() < 8) && (this.getAgeInDays() >= this.getAdultAge()) && !this.isTame();
    }

    protected void setPedia() {
        Revival.PEDIA_OBJECT = this;
    }

    private void sendOrderMessage(OrderType var1) {
        String s = "dino.order." + var1.name().toLowerCase();
        Component itextcomponent = (this.getName());
        if (this.getOwner() instanceof Player) {
            ((Player) this.getOwner()).displayClientMessage(Component.translatable(s, itextcomponent), true);
        }
    }

    public void nudgeEntity(Player player) {
        this.absMoveTo(this.xo + (player.xo - this.xo) * 0.01F, this.yo, this.zo + (player.zo - this.zo) * 0.01F);
    }

    public ArrayList<Class<? extends Entity>> preyList() {
        return new ArrayList<>();
    }

    public ArrayList<Class<? extends Entity>> preyBlacklist() {
        return new ArrayList<>();
    }

    public void playerRoar(Player player) {
    }

    public void playerAttack(Player player) {
    }

    public void playerJump(Player player) {
    }

    public void playerFlyUp(Player player) {
    }

    public void playerFlyDown(Player player) {
    }

    public String getTexture() {
        if (this.isSkeleton()) {
            return "fossil:textures/model/" + type.toString().toLowerCase() + "_0/" + type.toString().toLowerCase() + "_skeleton.png";
        }
        if (this.hasBabyTexture) {
            String toggle = this.hasFeatherToggle ? this.featherToggle ? "feathered/" : "scaled/" : "";
            boolean isBaby = this.isBaby() && this.hasBabyTexture;
            String gender = this.hasTeenTexture ? this.isTeen() ? "_teen" : isBaby ? "_baby" : this.getGender() == 0 ? "_female" : "_male" : this.isBaby() ? "_baby" : this.getGender() == 0 ? "_female" : "_male";
            String sleeping = !this.isSleeping() ? this.isActuallyWeak() ? "_sleeping" : "" : "_sleeping";
            String toggleList = this.hasFeatherToggle ? this.featherToggle ? "_feathered" : "_scaled" : "";
            return "fossil:textures/model/" + type.toString().toLowerCase() + "_0/" + toggle + type.toString().toLowerCase() + gender + toggleList + sleeping + ".png";
        } else {
            String toggle = this.hasFeatherToggle ? this.featherToggle ? "feathered/" : "scaled/" : "";
            String gender = this.getGender() == 0 ? "_female" : "_male";
            String sleeping = !this.isSleeping() ? this.isActuallyWeak() ? "_sleeping" : "" : "_sleeping";
            String toggleList = this.hasFeatherToggle ? this.featherToggle ? "_feathered" : "_scaled" : "";
            return "fossil:textures/model/" + type.toString().toLowerCase() + "_0/" + toggle + type.toString().toLowerCase() + gender + toggleList + sleeping + ".png";
        }
    }

    public boolean isActuallyWeak() {
        return (this.aiTameType() == PrehistoricEntityTypeAI.Taming.BLUEGEM || this.aiTameType() == PrehistoricEntityTypeAI.Taming.GEM) && this.isWeak();
    }

    public int getTailSegments() {
        return 3;
    }

    public float getMaleSize() {
        return 1.0F;
    }

    public String getOverlayTexture() {
        return "fossil:textures/blank.png";
    }

    @Override
    public int getAnimationTick() {
        return animTick;
    }

    @Override
    public void setAnimationTick(int tick) {
        animTick = tick;
    }

    @Override
    public Animation getAnimation() {
        return currentAnimation == null ? NO_ANIMATION : currentAnimation;
    }

    @Override
    public void setAnimation(Animation animation) {
        currentAnimation = animation;
    }

    @Override
    public Animation[] getAnimations() {
        return new Animation[]{SPEAK_ANIMATION, ATTACK_ANIMATION};
    }

    @Override
    public void playAmbientSound() {
        if (!this.isSleeping() && !this.isSkeleton()) {
            super.playAmbientSound();
            if (this.getAnimation() != null) {
                if (this.getAnimation() == NO_ANIMATION && !level().isClientSide()) {
                    this.setAnimation(SPEAK_ANIMATION);
                }
            }
        }
    }

    public void knockbackEntity(Entity knockbackMob, float knockbackStrength, float knockbackStrengthUp) {
        if (!(knockbackMob instanceof EntityToyBase) && knockbackMob instanceof LivingEntity) {
            double resistance = ((LivingEntity) knockbackMob).getAttribute(Attributes.KNOCKBACK_RESISTANCE).getValue();
            double reversed = 1 - resistance;
            knockbackMob.addDeltaMovement(new Vec3(0, 0.4000000059604645D * reversed + 0.1D, 0));
            if (resistance < 1) {
                knockbackMob(knockbackMob, 0.25D, 0.2D, 0.25D);
            }
        }
    }

    @Override
    protected float getKnockback(Entity entity, DamageSource source) {
        if (entity instanceof EntityPrehistoric) {
            if (this.getAttribute(Attributes.KNOCKBACK_RESISTANCE).getValue() <= 0 && this.onGround()) {
                this.hasImpulse = false;
            }

            return 0f;
        } else {
            return super.getKnockback(entity, source);
        }
    }

    public boolean canDinoHunt(Entity target, boolean hunger) {
        if (target instanceof EntityToyBase) {
            return true;
        }
        boolean isAnotherDino = target instanceof EntityPrehistoric;
        boolean b = true;
        if(target instanceof LivingEntity){
            b = FoodHelper.getMobFoodPoints((LivingEntity) target, this.type.diet) > 0;
        }
        if (this.type.diet != Diet.HERBIVORE && this.type.diet != Diet.NONE && b && canAttackType(target.getType())) {
            if (isAnotherDino ? this.getActualWidth() * getTargetScale() >= ((EntityPrehistoric) target).getActualWidth() : this.getActualWidth() * getTargetScale() >= target.getBbWidth()) {
                if (hunger) {
                    return isHungry();
                } else {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * How much larger prey can this mob hunt. Ex. 1.5F = 150% larger prey.
     */
    public float getTargetScale() {
        return 1.0F;
    }

    public boolean isMad() {
        return this.getMoodFace() == PrehistoricMoodType.SAD;
    }

    private static class Sorter implements Comparator<Entity> {
        private final Entity entity;

        public Sorter(Entity entity) {
            this.entity = entity;
        }

        @Override
        public int compare(Entity o1, Entity o2) {
            double a = this.entity.distanceToSqr(o1);
            double b = this.entity.distanceToSqr(o2);

            if (a < b) {
                return -1;
            } else {
                return a > b ? 1 : 0;
            }
        }
    }

    public void mate() {
        double d0 = 64;
        List<Entity> list = level().getEntities(this, this.getAttackBoundingBox().inflate(d0, 4.0D, d0), PREHISTORIC_PREDICATE);
        list.sort(new Sorter(this));
        List<EntityPrehistoric> listOfFemales = new ArrayList<>();
        if (!list.isEmpty()) {
            for (Entity e : list) {
                EntityPrehistoric mob = (EntityPrehistoric) e;
                if (!mob.is(this) && mob.type == this.type && mob.isAdult() && mob.getGender() == 0 && mob.ticksTillMate == 0) {
                    listOfFemales.add(mob);
                }
            }
        }
        if (!listOfFemales.isEmpty() && this.ticksTillMate == 0) {
            EntityPrehistoric prehistoric = listOfFemales.get(0);
            if (prehistoric.ticksTillMate == 0) {
                this.getNavigation().moveTo(prehistoric, 1);
                double distance = this.getBbWidth() * 8.0F * this.getBbWidth() * 8.0F + prehistoric.getBbWidth();
                if (this.distanceToSqr(prehistoric.xo, prehistoric.getAttackBoundingBox().minY, prehistoric.zo) <= distance && prehistoric.onGround() && this.onGround() && this.isAdult() && prehistoric.isAdult()) {
                    prehistoric.procreate(this);
                    this.ticksTillMate = this.random.nextInt(6000) + 6000;
                    prehistoric.ticksTillMate = this.random.nextInt(12000) + 24000;
                }
            }
        }
    }

    protected PathNavigation createNavigation(Level worldIn) {
        return this.aiClimbType() == PrehistoricEntityTypeAI.Climbing.ARTHROPOD ? new WallClimberNavigation(this, worldIn) : new PathNavigateDinosaur(this, worldIn);
    }


    public abstract boolean canBeRidden();

    /*@Override
    public boolean canBeSteered() {
        return canBeRidden() && this.getControllingPassenger() instanceof LivingEntity && this.isOwnedBy((LivingEntity) this.getControllingPassenger());
    }*/

    public void procreate(EntityPrehistoric mob) {
        for (int i = 0; i < 7; ++i) {
            double dd = this.random.nextGaussian() * 0.02D;
            double dd1 = this.random.nextGaussian() * 0.02D;
            double dd2 = this.random.nextGaussian() * 0.02D;
            Revival.PROXY.spawnPacketHeartParticles(this.level(), (float) (this.xo + (this.random.nextFloat() * this.getBbWidth() * 2.0F) - this.getBbWidth()), (float) (this.yo + 0.5D + (this.random.nextFloat() * this.getBbHeight())), (float) (this.zo + (this.random.nextFloat() * this.getBbWidth() * 2.0F) - this.getBbWidth()), dd, dd1, dd2);
            Revival.PROXY.spawnPacketHeartParticles(mob.level(), (float) (mob.xo + (mob.random.nextFloat() * mob.getBbWidth() * 2.0F) - mob.getBbWidth()), (float) (mob.yo + 0.5D + (mob.random.nextFloat() * mob.getBbHeight())), (float) (mob.zo + (mob.random.nextFloat() * mob.getBbWidth() * 2.0F) - mob.getBbWidth()), dd, dd1, dd2);
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());
        if (this.random.nextInt(100) == 0 || calendar.get(2) + 1 == 4 && calendar.get(5) == 1) {
            this.playSound(FASoundRegistry.MUSIC_MATING, 1, 1);
        }
        Entity hatchling = this.createEgg(mob);
        if (hatchling != null && !level().isClientSide()) {
            this.setTarget(null);
            mob.setTarget(null);
            hatchling.absMoveTo(mob.xo, mob.yo + 1, mob.zo, mob.getYRot(), 0);
            if (hatchling instanceof EntityDinosaurEgg) {
                Revival.NETWORK_WRAPPER.sendToAll(new MessageUpdateEgg(hatchling.getId(), this.type.ordinal()));
            } else {
                if (hatchling instanceof EntityPrehistoric) {
                    ((EntityPrehistoric) hatchling).finalizeSpawn((ServerLevel) this.level(), this.level().getCurrentDifficultyAt(hatchling.blockPosition()), MobSpawnType.BREEDING, null);
                    ((EntityPrehistoric) hatchling).grow(1);
                    ((EntityPrehistoric) hatchling).setHealth((float) this.baseHealth);
                }
            }
            this.level().addFreshEntity(hatchling);
        }
    }

    public boolean isThereNearbyTypes() {
        double d0 = 40;
        List<? extends EntityPrehistoric> list = level().getEntitiesOfClass(this.getClass(), this.getAttackBoundingBox().inflate(d0, 4.0D, d0), e -> true);
        if (list.isEmpty()) {
            return false;
        } else {
            List<EntityPrehistoric> listOfType = new ArrayList<>();
            for (EntityPrehistoric mob : list) {
                if (mob != this && mob.type == this.type && mob.isAdult()) {
                    listOfType.add(mob);
                }
            }
            return listOfType.size() > this.nearByMobsAllowed;
        }
    }

    public void doFoodEffect(Item item) {
        this.level().playSound(null, this.blockPosition(), SoundEvents.GENERIC_EAT, SoundSource.NEUTRAL, this.getSoundVolume(), this.getVoicePitch());
        if (item != null) {
            if (item instanceof BlockItem) {
                spawnItemParticle(item, true);
            } else {
                spawnItemParticle(item, false);
            }
        }
    }

    public void doFoodEffect() {
        this.level().playSound(null, this.blockPosition(), SoundEvents.GENERIC_EAT, SoundSource.NEUTRAL, this.getSoundVolume(), this.getVoicePitch());
        switch (this.type.diet) {
            case HERBIVORE:
                spawnItemParticle(Items.WHEAT_SEEDS, false);
                break;
            case OMNIVORE:
                spawnItemParticle(Items.BREAD, false);
                break;
            case PISCIVORE:
                spawnItemParticle(Items.SALMON, false);
                break;
            default:
                spawnItemParticle(Items.BEEF, false);
                break;
        }
    }

    public void spawnItemCrackParticles(Item item) {
        for (int i = 0; i < 15; i++) {
            double motionX = getRandom().nextGaussian() * 0.07D;
            double motionY = getRandom().nextGaussian() * 0.07D;
            double motionZ = getRandom().nextGaussian() * 0.07D;
            float f = (float) (getRandom().nextFloat() * (this.getAttackBoundingBox().maxX - this.getAttackBoundingBox().minX) + this.getAttackBoundingBox().minX);
            float f1 = (float) (getRandom().nextFloat() * (this.getAttackBoundingBox().maxY - this.getAttackBoundingBox().minY) + this.getAttackBoundingBox().minY);
            float f2 = (float) (getRandom().nextFloat() * (this.getAttackBoundingBox().maxZ - this.getAttackBoundingBox().minZ) + this.getAttackBoundingBox().minZ);
            if (level().isClientSide()) {
                this.level().addParticle(new ItemParticleOption(ParticleTypes.ITEM, new ItemStack(item)), f, f1, f2, motionX, motionY, motionZ);
            }
        }
    }


    public void spawnItemParticle(Item item, boolean BlockItem) {
        if (!level().isClientSide()) {
            double motionX = random.nextGaussian() * 0.07D;
            double motionY = random.nextGaussian() * 0.07D;
            double motionZ = random.nextGaussian() * 0.07D;
            float f = (float) (getRandom().nextFloat() * (this.getAttackBoundingBox().maxX - this.getAttackBoundingBox().minX) + this.getAttackBoundingBox().minX);
            float f1 = (float) (getRandom().nextFloat() * (this.getAttackBoundingBox().maxY - this.getAttackBoundingBox().minY) + this.getAttackBoundingBox().minY);
            float f2 = (float) (getRandom().nextFloat() * (this.getAttackBoundingBox().maxZ - this.getAttackBoundingBox().minZ) + this.getAttackBoundingBox().minZ);
            Revival.NETWORK_WRAPPER.sendToAll(new MessageFoodParticles(this.getId(), new ItemStack(item)));
        }
    }

    public boolean isInWaterMaterial() {
        double d0 = this.yo;
        int i = Mth.floor(this.xo);
        int j = Mth.floor((float) Mth.floor(d0));
        int k = Mth.floor(this.zo);
        BlockState blockState = this.level().getBlockState(new BlockPos(i, j, k));
        if (blockState.getFluidState().is(FluidTags.WATER)) {
            double filled = 1.0f;
            if (blockState.hasProperty(BlockStateProperties.LEVEL_CAULDRON)) {
                filled = (float) blockState.getValue(BlockStateProperties.LEVEL_CAULDRON).intValue() / 3f;
            } else if (blockState.hasProperty(BlockStateProperties.LEVEL_FLOWING)) {
                filled = (float) blockState.getValue(BlockStateProperties.LEVEL_FLOWING).intValue() / 8f;
            }
            if (filled < 0) {
                filled *= -1;
                return d0 > j + (1 - filled);
            } else {
                return d0 < j + filled;
            }
        } else {
            return false;
        }
    }

    public void eatItem(ItemStack stack) {
        if (stack != null && stack.getItem() != null) {
            if (FoodMappings.INSTANCE.getItemFoodAmount(stack, type.diet) != 0) {
                this.setMood(this.getMood() + 5);
                doFoodEffect(stack.getItem());
                Revival.NETWORK_WRAPPER.sendToAll(new MessageFoodParticles(getId(), new ItemStack(stack.getItem())));
                this.setHunger(this.getHunger() + FoodMappings.INSTANCE.getItemFoodAmount(stack, type.diet));
                stack.shrink(1);
                if (this.getAnimation() == NO_ANIMATION) {
                    this.setAnimation(SPEAK_ANIMATION);
                }
            }
        }
    }

    public String getTempermentString() {
        String s = null;
        if (this.aiResponseType() == PrehistoricEntityTypeAI.Response.AGRESSIVE || this.aiResponseType() == PrehistoricEntityTypeAI.Response.WATERAGRESSIVE) {
            s = "agressive";
        } else if (this.aiResponseType() == PrehistoricEntityTypeAI.Response.SCARED) {
            s = "scared";
        } else if (this.aiResponseType() == PrehistoricEntityTypeAI.Response.NONE || this.aiResponseType() == PrehistoricEntityTypeAI.Response.WATERCALM) {
            s = "none";
        } else if (this.aiResponseType() == PrehistoricEntityTypeAI.Response.TERITORIAL) {
            s = "territorial";
        }
        return "pedia.temperament." + s;
    }

    public boolean canRunFrom(Entity entity) {
        if (getBbWidth() <= entity.getBbWidth()) {
            if (entity instanceof EntityPrehistoric) {
                EntityPrehistoric mob = (EntityPrehistoric) entity;
                return mob.type.diet != Diet.HERBIVORE;
            } else {
                if (entity instanceof Player) {
                    Player player = (Player) entity;
                    return !this.isOwnedBy(player);
                }
                return true;
            }
        }
        return false;
    }

    @Nullable
    protected ResourceKey<LootTable> getDefaultLootTable() {
        return ResourceKey.create(Registries.LOOT_TABLE, PrehistoricEntityType.DINOSAUR_LOOT);
    }

    @Override
    public void onPassengerTurned(Entity entityToUpdate) {
        super.onPassengerTurned(entityToUpdate);
    }

    @Override
    protected void tickRidden(Player passenger, Vec3 travelVector) {
        super.tickRidden(passenger, travelVector);
        if (this.hasPassenger(passenger)) {
            yBodyRot = getYRot();
            this.setYRot(passenger.getYRot());
        }
        if (this.getRidingPlayer() != null && this.getRidingPlayer() instanceof Player && this.isOwnedBy(this.getRidingPlayer()) && this.getTarget() != this.getRidingPlayer()) {
            setYRot(yBodyRot);
            setYRot(this.getRidingPlayer().getYRot());
            setYHeadRot(this.getRidingPlayer().getYRot());
            float radius = ridingXZ * (0.7F * getAgeScale()) * -3;
            float angle = (0.01745329251F * this.yBodyRot);
            double extraX = radius * Mth.sin((float) (Math.PI + angle));
            double extraZ = radius * Mth.cos(angle);
            double extraY = ridingY * (getAgeScale());
            float spinosaurusAddition = 0;
            if (this instanceof EntitySpinosaurus) {
                spinosaurusAddition = -(((EntitySpinosaurus) this).swimProgress * 0.1F);
            }
            this.getRidingPlayer().moveTo(this.xo + extraX, this.yo + extraY + spinosaurusAddition - 1.75F, this.zo + extraZ);
        }
        /*if (passenger instanceof EntityVelociraptor || passenger instanceof EntityDeinonychus) {
            double extraY = Math.min(ridingY * (getAgeScale()) - 1D, 0.5D);
            passenger.moveTo(this.xo, this.yo + extraY, this.zo);
        }*/
    }

    private double getJumpStrength() {
        return 3D;
    }

    protected boolean isDinoJumping() {
        return horseJumping;
    }

    protected void setDinoJumping(boolean jump) {
        horseJumping = jump;
    }

    @Nullable
    @Override
    public AgeableMob getBreedOffspring(ServerLevel level, AgeableMob entity) {
        Entity baby = this.type.invokeClass(this.level());
        if (entity instanceof EntityPrehistoric) {
            EntityPrehistoric prehistoric = (EntityPrehistoric) baby;
            prehistoric.finalizeSpawn(level, level.getCurrentDifficultyAt(prehistoric.blockPosition()), MobSpawnType.BREEDING, null);
            prehistoric.setAgeInDays(0);
            prehistoric.grow(0);
            prehistoric.updateAbilities();
            prehistoric.setNoAi(false);
            return ((EntityPrehistoric) baby);
        }
        return null;
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return null;//"fossil:" + this.type.name().toLowerCase() + "_living";
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return null; //"fossil:" + this.type.name().toLowerCase() + "_hurt";
    }

    @Override
    protected SoundEvent getDeathSound() {
        return null; //"fossil:" + this.type.name().toLowerCase() + "_death";
    }

    public boolean isAquatic() {
        return this instanceof EntityPrehistoricSwimming;
    }

    public void onWhipRightClick() {

    }

    public boolean canReachPrey() {
        return this.getTarget() != null && getAttackBoundingBox().intersects(this.getTarget().getBoundingBox()) && !isPreyBlocked(this.getTarget());
    }

    public boolean isPreyBlocked(Entity prey) {
        BlockHitResult rayTrace = this.level().clip(new ClipContext(this.position().add(0, this.getBbHeight() / 2, 0), prey.position().add(0, prey.getBbHeight() / 2, 0), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this));
        if (rayTrace != null && rayTrace.getLocation() != null) {
            BlockPos sidePos = rayTrace.getBlockPos();
            BlockPos pos = BlockPos.containing(rayTrace.getLocation());
            if (!level().isEmptyBlock(pos) || !level().isEmptyBlock(sidePos)) {
                return true;
            } else {
                return rayTrace.getType() != HitResult.Type.MISS;
            }
        }
        return false;
    }

    public boolean rayTraceFeeder(BlockPos position, boolean leaves) {
        Optional<BlockPos> feederPos;

        if (leaves) {
            feederPos = ((ServerLevel) this.level()).getPoiManager().findClosest(poi -> poi.is(FAVillagerRegistry.FEEDER_AND_LEAVES_POI), position, 7, PoiManager.Occupancy.HAS_SPACE);feederPos = ((ServerLevel) this.level()).getPoiManager().findClosest(poi -> poi.is(FAVillagerRegistry.FEEDER_ONLY_POI), position, 12, PoiManager.Occupancy.HAS_SPACE);
        } else {
            feederPos = ((ServerLevel) this.level()).getPoiManager().findClosest(poi -> poi.is(FAVillagerRegistry.FEEDER_ONLY_POI), position, 7, PoiManager.Occupancy.HAS_SPACE);
        }

        if (feederPos.isPresent()) {
            return isFeeder(feederPos.orElseThrow(), leaves);
        }

        return true;
    }

    private boolean isFeeder(BlockPos pos, boolean leaves) {
        if (leaves) {
            BlockState state = level().getBlockState(pos);
            return FoodMappings.INSTANCE.getBlockFoodAmount(state.getBlock(), this.type.diet) > 0;
        } else {
            BlockEntity entity = this.level().getBlockEntity(pos);
            return entity instanceof TileEntityFeeder;
        }
    }

    public float getDeathRotation() {
        return 90.0F;
    }

    protected float getSoundVolume() {
        return this.isBaby() ? super.getSoundVolume() * 0.75F : 1.0F;
    }

    protected void doAttackKnockback(float strength) {
        if (this.getTarget() != null) {
            if (this.getTarget().getVehicle() != null) {
                if (this.getTarget().getVehicle() == this) {
                    this.getTarget().removeVehicle();
                }
            }
            knockbackEntity(this.getTarget(), strength, 0.1F);
            this.getTarget().hasImpulse = false;
        }
    }

    public void doAttack() {
        AttributeInstance iattributeinstance = this.getAttribute(Attributes.ATTACK_DAMAGE);
        if (getTarget() != null) {
            boolean b = this.getTarget().hurt(this.damageSources().mobAttack(this), (float) iattributeinstance.getValue());
            this.setFleeingFlag(b);
        }
    }

    @Environment(EnvType.CLIENT)
    public void handleEntityEvent(byte id) {
        if (id == 45) {
            spawnItemParticle(Items.WHEAT_SEEDS);
            spawnItemParticle(Items.WHEAT_SEEDS);
            spawnItemParticle(Items.WHEAT_SEEDS);
        } else if (id == 46) {
            spawnItemParticle(Items.BREAD);
            spawnItemParticle(Items.BREAD);
            spawnItemParticle(Items.BREAD);
        } else if (id == 47) {
            spawnItemParticle(Items.BEEF);
            spawnItemParticle(Items.BEEF);
            spawnItemParticle(Items.BEEF);
        } else {
            super.handleEntityEvent(id);
        }
    }

    public void spawnItemParticle(Item item) {
        RandomSource random = RandomSource.create();
        double motionX = random.nextGaussian() * 0.07D;
        double motionY = random.nextGaussian() * 0.07D;
        double motionZ = random.nextGaussian() * 0.07D;
        float f = (float) (random.nextFloat() * (this.getAttackBoundingBox().maxX - this.getAttackBoundingBox().minX) + this.getAttackBoundingBox().minX);
        float f1 = (float) (random.nextFloat() * (this.getAttackBoundingBox().maxY - this.getAttackBoundingBox().minY) + this.getAttackBoundingBox().minY);
        float f2 = (float) (random.nextFloat() * (this.getAttackBoundingBox().maxZ - this.getAttackBoundingBox().minZ) + this.getAttackBoundingBox().minZ);
        this.level().addParticle(new ItemParticleOption(ParticleTypes.ITEM, new ItemStack(item)), f, f1, f2, motionX, motionY, motionZ);
    }

    public float getMaxTurnDistancePerTick() {
        return Mth.clamp(90 - this.getActualWidth() * 20, 10, 90);
    }

    public void onPlayerJump(int jumpPowerIn) {
        if (this.hasControllingPassenger()) {
            if (jumpPowerIn < 0) {
                jumpPowerIn = 0;
            }

            if (jumpPowerIn >= 90) {
                this.jumpPower = 1.0F;
            } else {
                this.jumpPower = 0.4F + 0.4F * (float) jumpPowerIn / 90.0F;
            }
        }
    }

    public boolean canJump() {
        return this.hasControllingPassenger();
    }

    public void handleStartJump(int i) {
    }

    public void handleStopJump() {
    }

    public float getProximityToNextPathSkip() {
        return this.getBbWidth() > 0.75F ? this.getBbWidth() / 2.0F : 0.75F - this.getBbWidth() / 2.0F;
    }

    public Animation getExtraAnimation(int i) {
        return NO_ANIMATION;
    }

    public boolean useSpecialAttack() {
        return false;
    }

    public boolean isFleeingFlag() {
        return this.entityData.get(FLEEING);
    }

    public void setFleeingFlag(boolean fleeing) {
        this.entityData.set(FLEEING, fleeing);
    }

    public boolean isFleeing() {
        return isFleeingFlag() && this.type.diet == Diet.HERBIVORE;
    }

    protected int getFleeingCooldown() {
        if (this.getLastHurtByMob() != null) {
            int i = (int) (Math.max(this.getLastHurtByMob().getBbWidth() / 2F, 1) * 95);
            int j = (int) (Math.min(this.getBbWidth() / 2F, 0.5D) * 50);
            return i - j;
        }
        return 100;
    }
}
