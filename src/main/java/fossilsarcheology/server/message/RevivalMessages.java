package fossilsarcheology.server.message;

import com.github.alexthe666.citadel.server.message.CitadelPacket;
import fossilsarcheology.Revival;
import net.fabricmc.api.EnvType;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.core.BlockPos;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.world.item.ItemStack;

import java.util.HashMap;
import java.util.Map;

public class RevivalMessages {
    public static final CustomPacketPayload.Type<MessageFoodParticles> FOOD_PARTICLES_TYPE = new CustomPacketPayload.Type<>(Revival.id("food_particles"));
    public static final StreamCodec<RegistryFriendlyByteBuf, MessageFoodParticles> FOOD_PARTICLES_CODEC = StreamCodec.composite(
        ByteBufCodecs.VAR_INT,
        MessageFoodParticles::getDinosaurID,
        ItemStack.STREAM_CODEC,
        MessageFoodParticles::getFoodItem,
        MessageFoodParticles::new
    );

    public static final CustomPacketPayload.Type<MessageHappyParticles> HAPPY_PARTICLES_TYPE = new CustomPacketPayload.Type<>(Revival.id("happy_particles"));
    public static final StreamCodec<RegistryFriendlyByteBuf, MessageHappyParticles> HAPPY_PARTICLES_CODEC = StreamCodec.composite(
        ByteBufCodecs.VAR_INT,
        MessageHappyParticles::getDinosaurID,
        MessageHappyParticles::new
    );

    public static final CustomPacketPayload.Type<MessageRollBall> ROLL_BALL_TYPE = new CustomPacketPayload.Type<>(Revival.id("roll_ball"));
    public static final StreamCodec<RegistryFriendlyByteBuf, MessageRollBall> ROLL_BALL_CODEC = StreamCodec.composite(
        ByteBufCodecs.VAR_INT,
        MessageRollBall::getBallID,
        ByteBufCodecs.INT,
        MessageRollBall::getRollTicks,
        MessageRollBall::new
    );

    public static final CustomPacketPayload.Type<MessageSetDay> SET_DAY_TYPE = new CustomPacketPayload.Type<>(Revival.id("set_day"));
    public static final StreamCodec<RegistryFriendlyByteBuf, MessageSetDay> SET_DAY_CODEC = StreamCodec.composite(
        ByteBufCodecs.VAR_INT,
        MessageSetDay::getDinosaurID,
        ByteBufCodecs.BOOL,
        MessageSetDay::isDay,
        MessageSetDay::new
    );

    public static final CustomPacketPayload.Type<MessageUpdateEgg> UPDATE_EGG_TYPE = new CustomPacketPayload.Type<>(Revival.id("update_egg"));
    public static final StreamCodec<RegistryFriendlyByteBuf, MessageUpdateEgg> UPDATE_EGG_CODEC = StreamCodec.composite(
        ByteBufCodecs.VAR_INT,
        MessageUpdateEgg::getDinosaurID,
        ByteBufCodecs.INT,
        MessageUpdateEgg::getOrdinal,
        MessageUpdateEgg::new
    );

    public static final CustomPacketPayload.Type<MessageUpdateFeeder> UPDATE_FEEDER_TYPE = new CustomPacketPayload.Type<>(Revival.id("update_feeder"));
    public static final StreamCodec<RegistryFriendlyByteBuf, MessageUpdateFeeder> UPDATE_FEEDER_CODEC = StreamCodec.composite(
        BlockPos.STREAM_CODEC,
        MessageUpdateFeeder::getBlockPos,
        ByteBufCodecs.INT,
        MessageUpdateFeeder::getMeat,
        ByteBufCodecs.INT,
        MessageUpdateFeeder::getPlant,
        MessageUpdateFeeder::new
    );

    public static final CustomPacketPayload.Type<MessageOpenPedia> OPEN_PEDIA_TYPE = new CustomPacketPayload.Type<>(Revival.id("open_pedia"));
    public static final StreamCodec<RegistryFriendlyByteBuf, MessageOpenPedia> OPEN_PEDIA_CODEC = StreamCodec.unit(MessageOpenPedia.MESSAGE);

    public static final CustomPacketPayload.Type<MessageOpenBlockPos> OPEN_BLOCK_POS = new CustomPacketPayload.Type<>(Revival.id("open_block_pos"));
    public static final StreamCodec<RegistryFriendlyByteBuf, MessageOpenBlockPos> OPEN_BLOCK_POS_CODEC = StreamCodec.composite(
        BlockPos.STREAM_CODEC,
        MessageOpenBlockPos::pos,
        MessageOpenBlockPos::new
    );

    public static final Map<Class<? extends CitadelPacket>, CustomPacketPayload.TypeAndCodec<? super RegistryFriendlyByteBuf, ? extends CitadelPacket>> PACKETS = new HashMap<>();

    public static <T extends CustomPacketPayload> CustomPacketPayload.TypeAndCodec<? super RegistryFriendlyByteBuf, T> register(CustomPacketPayload.Type<T> type, StreamCodec<RegistryFriendlyByteBuf, T> codec) {
        PayloadTypeRegistry.playC2S().register(type, codec);
        return PayloadTypeRegistry.playS2C().register(type, codec);
    }

    public static void init() {
    }

    static {
        PACKETS.put(MessageFoodParticles.class, register(FOOD_PARTICLES_TYPE, FOOD_PARTICLES_CODEC));
        PACKETS.put(MessageHappyParticles.class, register(HAPPY_PARTICLES_TYPE, HAPPY_PARTICLES_CODEC));
        PACKETS.put(MessageRollBall.class, register(ROLL_BALL_TYPE, ROLL_BALL_CODEC));
        PACKETS.put(MessageSetDay.class, register(SET_DAY_TYPE, SET_DAY_CODEC));
        PACKETS.put(MessageUpdateEgg.class, register(UPDATE_EGG_TYPE, UPDATE_EGG_CODEC));
        PACKETS.put(MessageUpdateFeeder.class, register(UPDATE_FEEDER_TYPE, UPDATE_FEEDER_CODEC));
        PACKETS.put(MessageOpenPedia.class, register(OPEN_PEDIA_TYPE, OPEN_PEDIA_CODEC));
        PACKETS.put(MessageOpenBlockPos.class, register(OPEN_BLOCK_POS, OPEN_BLOCK_POS_CODEC));

        PACKETS.forEach((clazz, typeAndCodec) -> {
            ServerPlayNetworking.registerGlobalReceiver(typeAndCodec.type(), (payload, context) -> payload.handleServer(context.player()));
        });

        if (FabricLoader.getInstance().getEnvironmentType() == EnvType.CLIENT) {
            registerClient();
        }
    }

    private static void registerClient() {
        PACKETS.forEach((clazz, typeAndCodec) -> {
            ClientPlayNetworking.registerGlobalReceiver(typeAndCodec.type(), (payload, context) -> payload.handleClient());
        });
    }
}
