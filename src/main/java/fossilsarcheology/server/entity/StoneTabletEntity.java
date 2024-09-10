package fossilsarcheology.server.entity;

import com.google.common.collect.Lists;
import com.mojang.serialization.Codec;
import fossilsarcheology.Revival;
import fossilsarcheology.server.item.FAItemRegistry;
import io.github.fabricators_of_create.porting_lib.entity.IEntityWithComplexSpawn;
import io.netty.buffer.ByteBuf;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializer;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.RelativeMovement;
import net.minecraft.world.entity.decoration.HangingEntity;
import net.minecraft.world.entity.decoration.Painting;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.level.Level;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.UnknownNullability;

import java.util.List;
import java.util.Set;

public class StoneTabletEntity extends HangingEntity implements IEntityWithComplexSpawn {
    public static final EntityDataSerializer<Variant> VARIANT_SERIALIZER = EntityDataSerializer.forValueType(ByteBufCodecs.fromCodec(
        Codec.stringResolver(Enum::name, Variant::valueOf)
    ));
    private static final EntityDataAccessor<Variant> VARIANT = SynchedEntityData.defineId(StoneTabletEntity.class, VARIANT_SERIALIZER);

    public StoneTabletEntity.Variant variant;

    public StoneTabletEntity(Level world) {
        super(FAEntityRegistry.getType("fossil.stone_tablet"), world);
    }

    public StoneTabletEntity(Level world, BlockPos pos, Direction facing) {
        super(FAEntityRegistry.getType("fossil.stone_tablet"), world, pos);
        List<StoneTabletEntity.Variant> validVariants = Lists.newArrayList();
        for (StoneTabletEntity.Variant variant : StoneTabletEntity.Variant.values()) {
            this.variant = variant;
            this.setDirection(facing);
            if (this.survives()) {
                validVariants.add(variant);
            }
        }
        if (!validVariants.isEmpty()) {
            this.variant = validVariants.get(this.random.nextInt(validVariants.size()));
        }
        this.setDirection(facing);
    }

    @Environment(EnvType.CLIENT)
    public StoneTabletEntity(Level world, BlockPos pos, Direction facing, String title) {
        this(world, pos, facing);
        for (StoneTabletEntity.Variant variant : StoneTabletEntity.Variant.values()) {
            if (variant.title.equals(title)) {
                this.variant = variant;
                break;
            }
        }
        this.setDirection(facing);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag compound) {
        compound.putString("Variant", this.variant.title);
        super.addAdditionalSaveData(compound);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag compound) {
        String variantName = compound.getString("Variant");
        for (StoneTabletEntity.Variant variant : StoneTabletEntity.Variant.values()) {
            if (variant.title.equals(variantName)) {
                this.variant = variant;
            }
        }
        if (this.variant == null) {
            this.variant = Variant.FLAT_CREEP;
        }
        super.readAdditionalSaveData(compound);
    }

    @Override
    protected AABB calculateBoundingBox(BlockPos pos, Direction direction) {
        var axis = direction.getAxis();
        return AABB.ofSize(pos.getCenter(), axis == Direction.Axis.X ? 0.0 : this.variant.sizeX, this.variant.sizeY, axis == Direction.Axis.Z ? 0.0 : this.variant.sizeX);
    }

    @Override
    public void dropItem(@Nullable Entity brokenEntity) {
        if (this.level().getGameRules().getBoolean(GameRules.RULE_DOENTITYDROPS)) {
            this.playSound(SoundEvents.STONE_PLACE, 1.0F, 1.0F);
            if (brokenEntity instanceof Player) {
                Player player = (Player) brokenEntity;
                if (player.isCreative()) {
                    return;
                }
            }

            if (!this.level().isClientSide()) {
                var level = (ServerLevel) this.level();

                this.spawnAtLocation(new ItemStack(FAItemRegistry.STONE_TABLET), 0.0F);
            }
        }
    }

    @Override
    public void playPlacementSound() {
        this.playSound(SoundEvents.STONE_PLACE, 1.0F, 1.0F);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        builder.define(VARIANT, Variant.LIGHTNING);
    }

    @Override
    public void absMoveTo(double x, double y, double z, float yRot, float xRot) {
        BlockPos positionOffset = BlockPos.containing(x - this.xo, y - this.yo, z - this.zo);
        BlockPos newPosition = this.pos.offset(positionOffset);
        this.absMoveTo(newPosition.getX(), newPosition.getY(), newPosition.getZ());
    }

    @Override
    public void writeSpawnData(RegistryFriendlyByteBuf buffer) {
        buffer.writeByte(this.variant.ordinal());
        buffer.writeLong(this.pos.asLong());
        buffer.writeByte(this.direction.get2DDataValue());
    }

    @Override
    public void readSpawnData(RegistryFriendlyByteBuf buffer) {
        this.variant = Variant.values()[buffer.readByte()];
        this.pos = BlockPos.of(buffer.readLong());
        this.setDirection(Direction.from2DDataValue(buffer.readByte()));
    }

    @Nullable
    @Override
    public ItemStack getPickResult() {
        return new ItemStack(FAItemRegistry.STONE_TABLET, 1);
    }

    public enum Variant {
        LIGHTNING("Lightning", 32, 16, 0, 0),
        SOCIAL("Social", 16, 16, 32, 0),
        GREAT_WAR("Greatwar", 32, 32, 0, 16),
        CLOCK("clock", 32, 16, 0, 48),
        PORTAL("Portal", 32, 32, 0, 64),
        HEROBRINE("Herobrine", 32, 32, 32, 32),
        FLAT_CREEP("FlatCreep", 16, 16, 48, 0),
        ANGRY("annoyangry", 16, 16, 48, 16),
        REX_1("Rex1", 32, 32, 64, 0),
        REX_2("Rex2", 32, 16, 64, 32),
        REX_3("Rex3", 32, 16, 64, 48),
        REX_4("Rex4", 32, 32, 64, 64),
        PUZZLE("Puzzle", 32, 32, 32, 64),
        GUN_FIGHT("GunFight", 64, 32, 32, 96),
        PRINCESS("Princess", 32, 32, 0, 96),
        MOSAURUS("Mosa", 32, 16, 64, 128),
        HOLY_MOSAURUS("HolyMosasaurus", 64, 32, 0, 128),
        ANCI_TM("AnciTM", 32, 32, 96, 0),
        MOD_TM("ModTM", 16, 32, 128, 0),
        VIG_TM("VigTM", 32, 32, 144, 0),
        SABER_HUNT("SaberHunt", 32, 16, 96, 32),
        ANU_PORTAL("AnuPortal", 32, 32, 96, 48),
        ANUBITE_1("Anubite1", 16, 16, 128, 32),
        ANUBITE_2("Anubite2", 16, 16, 144, 32),
        ANUBITE_3("Anubite3", 16, 16, 160, 32),
        ANUBITE_4("Anubite4", 16, 16, 176, 32),
        SARCOPHAGUS_OPEN("sarcophagus_open", 32, 32, 128, 48),
        SARCOPHAGUS_KILL("sarcophagus_kill", 32, 32, 96, 80),
        DEAD_ANU("deadAnu", 32, 32, 128, 80);

        public final String title;
        public final int sizeX;
        public final int sizeY;
        public final int offsetX;
        public final int offsetY;

        Variant(String title, int xSize, int ySize, int textureX, int textureY) {
            this.title = title;
            this.sizeX = xSize;
            this.sizeY = ySize;
            this.offsetX = textureX;
            this.offsetY = textureY;
        }
    }
}