package fossilsarcheology;

import fossilsarcheology.client.ClientProxy;
import fossilsarcheology.server.ServerProxy;
import fossilsarcheology.server.block.FABlockRegistry;
import fossilsarcheology.server.config.FossilConfig;
import fossilsarcheology.server.entity.StoneTabletEntity;
import fossilsarcheology.server.entity.utility.FossilsMammalProperties;
import fossilsarcheology.server.entity.utility.FossilsPlayerProperties;
import fossilsarcheology.server.event.EventSharedConfig;
import fossilsarcheology.server.event.FossilLivingEvent;
import fossilsarcheology.server.event.TerrainGenerationEvents;
import fossilsarcheology.server.fabric.EntityProperties;
import fossilsarcheology.server.fabric.EntityPropertiesManager;
import fossilsarcheology.server.fabric.config.Configuration;
import fossilsarcheology.server.loot.CustomizeToDinosaur;
import fossilsarcheology.server.message.*;
import fossilsarcheology.server.recipe.FAMachineRecipeRegistry;
import fossilsarcheology.server.util.ReleaseType;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.Util;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.resources.ResourceLocation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.File;

public class Revival implements ModInitializer {
    public static final String MODID = "fossil";
    public static final String VERSION = "8.0.5";
    public static final ReleaseType RELEASE_TYPE = ReleaseType.parseVersion(VERSION);
    public static final String LLIBRARY_VERSION = "1.7.17";

    public static final boolean isClient = FabricLoader.getInstance().getEnvironmentType() == EnvType.CLIENT;

    public static ResourceLocation id(String name) {
        return ResourceLocation.fromNamespaceAndPath(MODID, name);
    }

    public static final Logger LOGGER = LogManager.getLogger("fossils");

    public static ServerProxy PROXY = FabricLoader.getInstance().getEnvironmentType() == EnvType.CLIENT ? new ClientProxy() : new ServerProxy();
    public static SimpleNetworkWrapper NETWORK_WRAPPER = new SimpleNetworkWrapper();
    public static FossilConfig CONFIG_OPTIONS = new FossilConfig();
    public static Configuration config;

    public static Revival INSTANCE;
    public static Object PEDIA_OBJECT;

    /*static {
        FluidRegistry.enableUniversalBucket();
    }*/

    public static void debug(String message) {
        if (RELEASE_TYPE.enableDebugging()) {
            LOGGER.debug(message);
        }
    }

    public static void loadConfig() {
        File configFile = new File(FabricLoader.getInstance().getConfigDir().toFile(), "fossil.cfg");
        if (!configFile.exists()) {
            try {
                configFile.createNewFile();
            } catch (Exception e) {
                LOGGER.warn("Could not create a new FA config file.");
                LOGGER.warn(e.getLocalizedMessage());
            }
        }
        config = new Configuration(configFile);
        config.load();
    }

    public static void syncConfig() {
        CONFIG_OPTIONS.init(config);
        config.save();
    }

    @Override
    public void onInitialize() {
        INSTANCE = this;

        onPreInit();
        onInit();
        onPostInit();
    }

    public void onPreInit() {
        loadConfig();
        syncConfig();
        PROXY.onPreInit();
        LOGGER.info("Archaean horizon");
        LOGGER.info("The first sunrise");
        LOGGER.info("On a pristine Gaea");
        LOGGER.info("Opus perfectum");
        LOGGER.info("Somewhere there, us sleeping");
        new EventSharedConfig();
        new FossilLivingEvent();
        new TerrainGenerationEvents();
        EntityPropertiesManager.getPropertiesType(FossilsPlayerProperties.class);
        EntityPropertiesManager.getPropertiesType(FossilsMammalProperties.class);

        EntityDataSerializers.registerSerializer(StoneTabletEntity.VARIANT_SERIALIZER);
    }

    public void onInit() {
        PROXY.onInit();
        Registry.register(BuiltInRegistries.LOOT_FUNCTION_TYPE, id("customize_to_dinosaur"), CustomizeToDinosaur.TYPE);
        FABlockRegistry.init();
        LOGGER.info("After a billion years");
        LOGGER.info("The show is still here");
        LOGGER.info("Not a single one of your fathers died young");
        LOGGER.info("The handy travelers out of Africa");
        LOGGER.info("Little Lucy of the Afar");
    }

    public void onPostInit() {
        PROXY.onPostInit();
        FAMachineRecipeRegistry.postInit();
    }
}
