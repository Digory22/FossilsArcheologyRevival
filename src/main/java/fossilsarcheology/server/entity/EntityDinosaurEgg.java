package fossilsarcheology.server.entity;

import fossilsarcheology.Revival;
import fossilsarcheology.client.sound.FASoundRegistry;
import fossilsarcheology.server.entity.prehistoric.EntityPrehistoric;
import fossilsarcheology.server.entity.prehistoric.OrderType;
import fossilsarcheology.server.entity.prehistoric.PrehistoricEntityType;
import fossilsarcheology.server.entity.prehistoric.PrehistoricEntityTypeAI;
import fossilsarcheology.server.entity.utility.FossilsPlayerProperties;
import fossilsarcheology.server.fabric.EntityProperties;
import fossilsarcheology.server.item.FAItemRegistry;
import io.github.fabricators_of_create.porting_lib.entity.IEntityWithComplexSpawn;
import net.fabricmc.api.EnvType;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.biome.Biome;

public class EntityDinosaurEgg extends Mob implements IEntityWithComplexSpawn {
    private static final EntityDataAccessor<Integer> HATCHING_INDEX = SynchedEntityData.defineId(EntityDinosaurEgg.class, EntityDataSerializers.INT);

    public static int lastBirthTick;
    public final int totalHatchTime;
    public PrehistoricEntityType selfType;
    public String parentOwner;
    private int hatchTime;
    private boolean hasMessagedPlayer = false;

    public EntityDinosaurEgg(Level world, PrehistoricEntityType prehistoric) {
        this(FAEntityRegistry.getSingleTypeFromClass(EntityDinosaurEgg.class), world, prehistoric);
    }

    public EntityDinosaurEgg(EntityType<? extends EntityDinosaurEgg> entityType, Level world, PrehistoricEntityType prehistoric) {
        super(entityType, world);
        this.parentOwner = "";
        this.totalHatchTime = this.hatchTime;
        this.blocksBuilding = true;
        this.selfType = prehistoric;
        lastBirthTick = 0;
    }

    public EntityDinosaurEgg(EntityType<? extends EntityDinosaurEgg> entityType, Level world) {
        this(entityType, world, PrehistoricEntityType.TRICERATOPS);
    }

    public EntityDinosaurEgg(Level world, PrehistoricEntityType prehistoric, EntityPrehistoric entity) {
        this(world, prehistoric);
        this.parentOwner = entity.getDisplayName().toString();
    }

    public EntityDinosaurEgg(Level world, double x, double y, double z, PrehistoricEntityType prehistoric) {
        this(world, prehistoric);
        this.absMoveTo(x, y, z);
        this.setDeltaMovement(0.0, 0.0, 0.0);
        this.xOld = x;
        this.yOld = y;
        this.zOld = z;
    }

    @Override
    public boolean isPersistenceRequired() {
        return true;
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        if (Revival.RELEASE_TYPE.enableDebugging()) {
            this.hatchTime = 1000;
        } else {
            this.hatchTime = 3000;
        }
        builder.define(HATCHING_INDEX, 0);
    }

    @Override
    public boolean isNoAi() {
        return false;
    }

    protected boolean isAIEnabled() {
        return true;
    }

    public String getTexture() {
        return "fossil:textures/model/egg/" + selfType.resourceName + "_egg.png";
    }

    private void setPedia() {
        Revival.PEDIA_OBJECT = this;
    }

    @Override
    protected MovementEmission getMovementEmission() {
        return MovementEmission.NONE;
    }

    public int getBirthTick() {
        return this.entityData.get(HATCHING_INDEX);
    }

    public void setBirthTick(int i) {
        this.entityData.set(HATCHING_INDEX, i);
    }

    @Override
    public boolean isPushable() {
        return true;
    }

    @Override
    public boolean canBeCollidedWith() {
        return !this.isDeadOrDying();
    }

    @Override
    public void tick() {
        super.tick();
        this.tickHatching();
    }

    @Override
    protected int decreaseAirSupply(int currentAir) {
        return currentAir;
    }

    public boolean isCold() {
        Holder<Biome> biome = this.level().getBiome(this.blockPosition());
        float light = this.level().getMaxLocalRawBrightness(this.blockPosition());
        float temperature = biome.value().getBaseTemperature();
        if (temperature <= 0.15F) {
            return light < 0.75F;
        } else {
            return light < 0.5F;
        }
    }


    private void tickHatching() {
        Player player = this.level().getNearestPlayer(this, 16.0D);
        if (isCold() || this.isInWater()) {
            if (this.getBirthTick() > 0) {
                this.setBirthTick(this.getBirthTick() - 1);
            }
        } else {
            lastBirthTick = this.getBirthTick();
            this.setBirthTick(this.getBirthTick() + 1);
        }

        if (this.getBirthTick() >= this.totalHatchTime) {

            Entity entity = this.selfType.invokeClass(this.level());
            if (entity != null) {
                if (entity instanceof EntityPrehistoric) {
                    EntityPrehistoric prehistoricEntity = (EntityPrehistoric) entity;
                    if (prehistoricEntity.type.isTameable() && player != null) {
                        if (prehistoricEntity.aiTameType() == PrehistoricEntityTypeAI.Taming.IMPRINTING) {
                            prehistoricEntity.setTame(true, true);
                            prehistoricEntity.setOwnerUUID(player.getUUID());
                            FossilsPlayerProperties properties = EntityProperties.getProperties(player, FossilsPlayerProperties.class);
                            if (properties != null && !properties.hasHatchedDinosaur) {
                                properties.hasHatchedDinosaur = true;
                                Revival.PROXY.playSound(FASoundRegistry.MUSIC_FIRST_DINOSAUR);
                            }
                            prehistoricEntity.setOwnerDisplayName(player.getGameProfile().getName());
                            prehistoricEntity.currentOrder = OrderType.WANDER;
                            prehistoricEntity.setHealth((float) prehistoricEntity.baseHealth);
                        }
                    }
                    if (!this.level().isClientSide()) {
                        prehistoricEntity.finalizeSpawn((ServerLevelAccessor) this.level(), this.level().getCurrentDifficultyAt(prehistoricEntity.blockPosition()), MobSpawnType.NATURAL, null);
                        prehistoricEntity.setAgeInDays(0);
                        prehistoricEntity.grow(0);
                        prehistoricEntity.updateAbilities();
                        prehistoricEntity.setNoAi(false);
                    }
                }

                entity.absMoveTo(Math.floor(this.xo), Math.floor(this.yo) + 1, Math.floor(this.zo), this.level().random.nextFloat() * 360.0F, 0.0F);

                if (!hasMessagedPlayer) {
                    for (int i = 0; i < 4; i++) {
                        double x = this.xo + (this.random.nextFloat() - 0.5D) * this.getBbWidth();
                        double y = this.getBoundingBox().minY + 0.1D;
                        double z = this.zo + (this.random.nextFloat() - 0.5D) * this.getBbWidth();
                        double motionX = (this.random.nextFloat() - 0.5D);
                        double motionZ = (this.random.nextFloat() - 0.5D);
                        this.level().addParticle(new ItemParticleOption(ParticleTypes.ITEM, this.selfType.eggItem.getDefaultInstance()), false, x, y, z, motionX, 0.5D, motionZ);
                    }
                    if (this.level().isClientSide) {
                        if (player != null) {
                            player.displayClientMessage(Component.translatable("dinoegg.hatched"), false);
                        }
                    }
                    hasMessagedPlayer = true;
                }
                if (!this.level().isClientSide) {
                    this.level().addFreshEntity(entity);
                }
                this.discard();
            }
        }
    }

    @Override
    public void addAdditionalSaveData(CompoundTag compound) {
        compound.putInt("BirthTick", this.getBirthTick());
        compound.putInt("DinoType", this.selfType.ordinal());
        compound.putString("ParentOwner", this.parentOwner);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag compound) {
        this.setBirthTick(compound.getInt("BirthTick"));
        this.selfType = PrehistoricEntityType.values()[compound.getInt("DinoType")];
        this.parentOwner = compound.getString("ParentOwner");
    }

    @Override
    public boolean hurt(DamageSource source, float damage) {
        if (damage > 0 && !this.isDeadOrDying() && !this.level().isClientSide) {
            Item item = this.selfType.eggItem;
            ItemStack stack = new ItemStack(item);
            this.level().addFreshEntity(new ItemEntity(this.level(), this.xo, this.yo, this.zo, stack));
            this.level().playSound(null, this.blockPosition(), SoundEvents.ITEM_PICKUP, SoundSource.NEUTRAL, 0.2F, ((this.random.nextFloat() - this.random.nextFloat()) * 0.7F + 1.0F) * 2.0F);
            this.discard();
        }
        return super.hurt(source, damage);
    }

    @Override
    protected InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack itemstack = player.getMainHandItem();
        if (itemstack == null) {
            Item item = this.selfType.eggItem;
            ItemStack eggstack = new ItemStack(item);
            if (!player.isCreative()) {
                if (player.getInventory().add(eggstack)) {
                    this.level().playSound(null, this.blockPosition(), SoundEvents.ITEM_PICKUP, SoundSource.NEUTRAL, 0.2F, ((this.random.nextFloat() - this.random.nextFloat()) * 0.7F + 1.0F) * 2.0F);
                }
            }
            this.discard();
            return InteractionResult.SUCCESS;
        } else if (FabricLoader.getInstance().getEnvironmentType() == EnvType.CLIENT && itemstack.getItem() == FAItemRegistry.DINOPEDIA) {
            this.setPedia();
            Revival.PEDIA_OBJECT = this;
            Revival.PROXY.openPedia();
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.PASS;
    }

    @Override
    public void writeSpawnData(RegistryFriendlyByteBuf buffer) {
        buffer.writeInt(this.selfType.ordinal());
    }

    @Override
    public void readSpawnData(RegistryFriendlyByteBuf additionalData) {
        this.selfType = PrehistoricEntityType.values()[additionalData.readInt()];
    }
}
