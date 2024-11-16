package fossilsarcheology.server.entity;

import fossilsarcheology.Revival;
import fossilsarcheology.server.entity.monster.*;
import fossilsarcheology.server.entity.prehistoric.*;
import fossilsarcheology.server.entity.projectile.AncientJavelinEntity;
import fossilsarcheology.server.entity.projectile.EntityBirdEgg;
import fossilsarcheology.server.entity.projectile.JavelinEntity;
import fossilsarcheology.server.entity.utility.*;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.fabricmc.fabric.mixin.object.builder.DefaultAttributeRegistryAccessor;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.Vec2;

import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

public class FAEntityRegistry {
    private static final Map<String, EntityType<?>> FA_ENTITIES = new HashMap<>();
    private static final Map<Class<? extends Entity>, List<EntityType<?>>> FA_ENTITY_CLASSES = new HashMap<>();

    private static final Map<Class<? extends Entity>, Vec2> FA_SIZES = new HashMap<>();

    public static final EntityType<EntityAncientLightning> ANCIENT_LIGHTNING = Registry.register(BuiltInRegistries.ENTITY_TYPE, Revival.id("ancient_lightning"), EntityType.Builder.<EntityAncientLightning>of(EntityAncientLightning::new, MobCategory.MISC)
        .noSave()
        .sized(0.0F, 0.0F)
        .clientTrackingRange(16)
        .updateInterval(Integer.MAX_VALUE)
        .build()
    );

    public static void initSizes() {
        FA_SIZES.put(EntitySturgeon.class, new Vec2(1.9F, 0.95F));
        FA_SIZES.put(EntityNautilus.class, new Vec2(0.8F, 0.95F));
        FA_SIZES.put(EntityAlligatorGar.class, new Vec2(1.9F, 0.95F));
        FA_SIZES.put(EntityCoelacanth.class, new Vec2(1.9F, 0.95F));

        FA_SIZES.put(EntityAllosaurus.class, new Vec2(1.1F, 0.9F));
        FA_SIZES.put(EntityAnkylosaurus.class, new Vec2(1.7F, 1.0F));
        FA_SIZES.put(EntityArthropleura.class, new Vec2(3F, 1.0F));
        FA_SIZES.put(EntityBrachiosaurus.class, new Vec2(1.35F, 1.7F));
        FA_SIZES.put(EntityCeratosaurus.class, new Vec2(1.55F, 1.3F));
        FA_SIZES.put(EntityCitipati.class, new Vec2(1.5F, 1.8F));
        FA_SIZES.put(EntityCompsognathus.class, new Vec2(1.1F, 1.1F));
        FA_SIZES.put(EntityConfuciusornis.class, new Vec2(0.7F, 0.8F));
        FA_SIZES.put(EntityCrassigyrinus.class, new Vec2(1.1F, 0.5F));
        FA_SIZES.put(EntityDeinonychus.class, new Vec2(1.8F, 1.25F));
        FA_SIZES.put(EntityDilophosaurus.class, new Vec2(1.5F, 0.9F));
        FA_SIZES.put(EntityDiplocaulus.class, new Vec2(0.65F, 0.4F));
        FA_SIZES.put(EntityDiplodocus.class, new Vec2(1.85F, 1.85F));
        FA_SIZES.put(EntityDodo.class, new Vec2(0.8F, 0.7F));
        FA_SIZES.put(EntityDryosaurus.class, new Vec2(1.3F, 1.2F));
        FA_SIZES.put(EntityEdaphosaurus.class, new Vec2(1.3F, 1.7F));
        FA_SIZES.put(EntityElasmotherium.class, new Vec2(1F, 1F));
        FA_SIZES.put(EntityGallimimus.class, new Vec2(1.1F, 2F));
        FA_SIZES.put(EntityGastornis.class, new Vec2(1.4F, 2.5F));
        FA_SIZES.put(EntityHenodus.class, new Vec2(1.1F, 1F));
        FA_SIZES.put(EntityIcthyosaurus.class, new Vec2(1.2F, 1.0F));
        FA_SIZES.put(EntityKelenken.class, new Vec2(1.4F, 2.5F));
        FA_SIZES.put(EntityLiopleurodon.class, new Vec2(2.25F, 0.7F));
        FA_SIZES.put(EntityMammoth.class, new Vec2(1.2F, 0.7F));
        FA_SIZES.put(EntityMegalania.class, new Vec2(2.1F, 1.2F));
        FA_SIZES.put(EntityMegaloceros.class, new Vec2(1.9F, 1.7F));
        FA_SIZES.put(EntityMegalodon.class, new Vec2(1.5F, 1.1F));
        FA_SIZES.put(EntityMegalograptus.class, new Vec2(0.9F, 0.5F));
        FA_SIZES.put(EntityMeganeura.class, new Vec2(2.2F, 1.95F));
        FA_SIZES.put(EntityMosasaurus.class, new Vec2(1.5F, 0.6F));
        FA_SIZES.put(EntityOrnitholestes.class, new Vec2(2.0F, 1.9F));
        FA_SIZES.put(EntityPachycephalosaurus.class, new Vec2(1.0F, 1.5F));
        FA_SIZES.put(EntityParasaurolophus.class, new Vec2(2.2F, 1.9F));
        FA_SIZES.put(EntityPhorusrhacos.class, new Vec2(1.4F, 2.5F));
        FA_SIZES.put(EntityPlatybelodon.class, new Vec2(1.9F, 2.1F));
        FA_SIZES.put(EntityPlesiosaurus.class, new Vec2(1.0F, 1.0F));
        FA_SIZES.put(EntityPteranodon.class, new Vec2(1.1F, 1.1F));
        FA_SIZES.put(EntitySarcosuchus.class, new Vec2(2.0F, 1.0F));
        FA_SIZES.put(EntitySmilodon.class, new Vec2(1.1F, 1.2F));
        FA_SIZES.put(EntitySpinosaurus.class, new Vec2(1.5F, 1.0F));
        FA_SIZES.put(EntityStegosaurus.class, new Vec2(1.4F, 1.3F));
        FA_SIZES.put(EntityTherizinosaurus.class, new Vec2(1.1F, 1.6F));
        FA_SIZES.put(EntityTiktaalik.class, new Vec2(1.45F, 0.5F));
        FA_SIZES.put(EntityTitanis.class, new Vec2(1.4F, 2.5F));
        FA_SIZES.put(EntityTriceratops.class, new Vec2(1.1F, 0.6F));
        FA_SIZES.put(EntityTyrannosaurus.class, new Vec2(1.3F, 1.25F));
        FA_SIZES.put(EntityVelociraptor.class, new Vec2(1.5F, 1.5F));
    }

    public static void register() {
        initSizes();

        for (int id = 0; id < PrehistoricEntityType.values().length; id++) {
            PrehistoricEntityType type = PrehistoricEntityType.values()[id];
            if (type.mobType != MobType.CHICKEN && type.mobType != MobType.VANILLA) {
                registerSpawnable(type.getEntity(), "" + type.resourceName, id + 200, type.primaryEggColor, type.secondaryEggColor, type.maxRenderDistance, type);
            }
        }
        registerEntity(JavelinEntity.class, "javelin", 0);
        registerEntity(AncientJavelinEntity.class, "ancient_javelin", 1);
        registerEntity(StoneTabletEntity.class, "stone_tablet", 2);
        registerSpawnable(EntityFailuresaurus.class, "failuresaurus", 5, 0x61ffbd, 0xf4eee6, builder -> builder.sized(0.8F, 0.8F));
        registerEntity(EntityDinosaurEgg.class, "dino_egg", 8, builder -> builder.sized(0.5f, 0.6f));
        registerEntity(EntityBirdEgg.class, "bird_egg", 9);

        registerEntity(EntityFriendlyPigZombie.class, "friendly_pig_zombie", 12, builder -> builder.sized(0.5F, 1.9F)
            .fireImmune());
        registerEntity(EntityAnuStatue.class, "anu_effect", 13, builder -> builder.sized(0.9F, 1.8F));
        registerEntity(EntityAnuDead.class, "anu_dead", 15, builder -> builder.sized(1.8F, 0.8F)
            .fireImmune()
            .clientTrackingRange(128));
        registerSpawnable(EntityTarSlime.class, "tar_slime", 16, 0X222222, 0x0B0B0B);
        registerSpawnable(EntitySentryPigman.class, "sentry_pigman", 18, 15373203, 0XD0A750, builder -> builder.fireImmune());

        registerSpawnable(EntityAnubite.class, "anubite", 39, 0X2E1E14, 0X601200, builder -> builder.sized(0.8F, 2.3F).fireImmune());
        registerSpawnable(EntityAnu.class, "anu", 17, 0X0F0F0F, 0XF72D00, builder -> builder.sized(1f, 1.8f).fireImmune());
        registerEntity(EntityDebugTest.class, "debug_test", 40, builder ->
            builder.sized(0.8F, 2.1F)
                .fireImmune());
        registerEntity(EntityWorseDebugTest.class, "debugtest_2", 41, builder ->
            builder.sized(1.8f, 3.1f)
                .fireImmune());

        registerEntity(EntityToyBall.class, "toy_ball", 103, builder -> builder.sized(0.5F, 0.5F));
        registerEntity(EntityToyTetheredLog.class, "toy_tethered_log", 104, builder -> builder.sized(0.6F, 1.9375F));
        registerEntity(EntityToyScratchingPost.class, "toy_scratching_post", 105);

        for (EntityType<? extends Entity> type : getAllTypesFromClass(EntityPrehistoricSwimming.class)) {
            FabricDefaultAttributeRegistry.register((EntityType<? extends EntityPrehistoricSwimming>) type, EntityPrehistoricSwimming.createPrehistoricSwimmingAttribute());
            SpawnPlacements.register((EntityType<? extends Mob>) type, (levelReader, blockPos, entityType) -> {
                if (entityType != null && levelReader.getWorldBorder().isWithinBounds(blockPos)) {
                    BlockPos blockPos2 = blockPos.above();
                    return checkWaterSpawnRules(entityType, (LevelAccessor) levelReader, MobSpawnType.NATURAL, blockPos, RandomSource.create()) && !levelReader.getBlockState(blockPos2).isRedstoneConductor(levelReader, blockPos2);
                } else {
                    return false;
                }
            }, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, FAEntityRegistry::checkWaterSpawnRules);
        }

        for (EntityType<? extends Entity> type : getAllTypesFromClass(EntityFishBase.class)) {
            FabricDefaultAttributeRegistry.register((EntityType<? extends EntityFishBase>) type, EntityFishBase.createFishAttributes());
            SpawnPlacements.register((EntityType<? extends Mob>) type, (levelReader, blockPos, entityType) -> {
                if (entityType != null && levelReader.getWorldBorder().isWithinBounds(blockPos)) {
                    BlockPos blockPos2 = blockPos.above();
                    return checkWaterSpawnRules(entityType, (LevelAccessor) levelReader, MobSpawnType.NATURAL, blockPos, RandomSource.create()) && !levelReader.getBlockState(blockPos2).isRedstoneConductor(levelReader, blockPos2);
                } else {
                    return false;
                }
            }, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, FAEntityRegistry::checkWaterSpawnRules);
        }

        for (EntityType<? extends Entity> type : getAllTypesFromClass(EntityPrehistoric.class)) {
            SpawnPlacements.register((EntityType<? extends Mob>) type, SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, FAEntityRegistry::checkSurfaceSpawnRules);
        }

        for (EntityType<? extends Entity> type : getAllTypesFromClass(EntityAnu.class)) {
            FabricDefaultAttributeRegistry.register((EntityType<? extends EntityAnu>) type, EntityAnu.createAnuAttributes());
        }

        FabricDefaultAttributeRegistry.register(FAEntityRegistry.getSingleTypeFromClass(EntityFriendlyPigZombie.class), EntityFriendlyPigZombie.createFriendlyPigZombieAttributes());
        FabricDefaultAttributeRegistry.register(FAEntityRegistry.getSingleTypeFromClass(EntityWorseDebugTest.class), EntityWorseDebugTest.createWorseDebugTestAttributes());
        FabricDefaultAttributeRegistry.register(FAEntityRegistry.getSingleTypeFromClass(EntityToyBall.class), EntityToyBall.createToyBallAttributes());
        FabricDefaultAttributeRegistry.register(FAEntityRegistry.getSingleTypeFromClass(EntityToyTetheredLog.class), EntityToyTetheredLog.createToyTetheredLogAttributes());
        FabricDefaultAttributeRegistry.register(FAEntityRegistry.getSingleTypeFromClass(EntityToyScratchingPost.class), EntityToyTetheredLog.createToyTetheredLogAttributes());
        FabricDefaultAttributeRegistry.register(FAEntityRegistry.getSingleTypeFromClass(EntityQuagga.class), EntityQuagga.createQuaggaAttributes());
        FabricDefaultAttributeRegistry.register(FAEntityRegistry.getSingleTypeFromClass(EntityFailuresaurus.class), EntityFailuresaurus.createFailuresaurusAttributes());
        FabricDefaultAttributeRegistry.register(FAEntityRegistry.getSingleTypeFromClass(EntityAnubite.class), EntityAnubite.createAnubiteAttributes());
        FabricDefaultAttributeRegistry.register(FAEntityRegistry.getSingleTypeFromClass(EntityAnuStatue.class), EntityAnuStatue.createMobAttributes());
        FabricDefaultAttributeRegistry.register(FAEntityRegistry.getSingleTypeFromClass(EntitySentryPigman.class), EntitySentryPigman.createSentryPigmanAttributes());
        FabricDefaultAttributeRegistry.register(FAEntityRegistry.getSingleTypeFromClass(EntityDinosaurEgg.class), EntityDinosaurEgg.createMobAttributes());

        SpawnPlacements.register((EntityType<? extends Mob>) FAEntityRegistry.getSingleTypeFromClass(EntityFriendlyPigZombie.class), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, FAEntityRegistry::checkSurfaceSpawnRulesNoLight);
        SpawnPlacements.register((EntityType<? extends Mob>) FAEntityRegistry.getSingleTypeFromClass(EntitySentryPigman.class), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, FAEntityRegistry::checkSurfaceSpawnRulesNoLight);

        for (EntityType<? extends EntityPrehistoric> type : FAEntityRegistry.getAllTypesFromClass(EntityPrehistoric.class)) {
            if (DefaultAttributeRegistryAccessor.getRegistry().containsKey(type))
                continue;

            FabricDefaultAttributeRegistry.register(type, EntityPrehistoric.createPrehistoricEntityAttributes());
        }

        for (EntityType<?> type : FAEntityRegistry.FA_ENTITIES.values()) {
            if (DefaultAttributeRegistryAccessor.getRegistry().containsKey(type))
                continue;

            if (Mob.class.isAssignableFrom(type.getBaseClass())) {
                FabricDefaultAttributeRegistry.register((EntityType<? extends Mob>) type, Mob.createMobAttributes());
            } else {
                FabricDefaultAttributeRegistry.register((EntityType<? extends LivingEntity>) type, LivingEntity.createLivingAttributes());
            }
        }
    }

    public static boolean checkWaterSpawnRules(EntityType<?> waterAnimal, LevelAccessor level, MobSpawnType spawnType, BlockPos pos, RandomSource random) {
        return level.getFluidState(pos).is(Fluids.WATER) || (level.isEmptyBlock(pos) && level.getFluidState(pos.below()).is(Fluids.WATER));
    }

    public static boolean checkSurfaceSpawnRulesNoLight(EntityType<?> animal, LevelAccessor level, MobSpawnType spawnType, BlockPos pos, RandomSource random) {
        return !level.getBlockState(pos.below()).isAir();
    }

    public static boolean checkSurfaceSpawnRules(EntityType<?> animal, LevelAccessor level, MobSpawnType spawnType, BlockPos pos, RandomSource random) {
        boolean bl = MobSpawnType.ignoresLightRequirements(spawnType) || level.getRawBrightness(pos, 0) > 8;
        return level.getBlockState(pos.below()).is(BlockTags.ANIMALS_SPAWNABLE_ON) && bl;
    }

    public static <T extends Entity> EntityType<T> getType(String id) {
        return (EntityType<T>) FA_ENTITIES.get(id);
    }

    public static <T extends Entity> List<EntityType<? extends T>> getAllTypesFromClass(Class<? extends T> clazz) {
        var list = new LinkedList<EntityType<? extends T>>();

        if (clazz.getPackageName().contains("minecraft")) {
            for (EntityType<?> type : BuiltInRegistries.ENTITY_TYPE) {
                if (clazz.isAssignableFrom(type.getBaseClass())) {
                    list.add((EntityType<? extends T>) type);
                }
            }

            return list;
        }

        for (Class<? extends Entity> entityClass : FA_ENTITY_CLASSES.keySet()) {
            if (clazz.isAssignableFrom(entityClass)) {
                list.addAll((List<EntityType<? extends T>>) (Object) getTypeFromClass(entityClass));
            }
        }

        return list;
    }

    public static <T extends Entity> EntityType<? extends T> getSingleTypeFromClass(Class<? extends T> clazz) {
        return (EntityType<? extends T>) getTypeFromClass(clazz).getFirst();
    }

    public static List<EntityType<? extends Entity>> getTypeFromClass(Class<? extends Entity> clazz) {
        return FA_ENTITY_CLASSES.getOrDefault(clazz, new LinkedList<>());
    }

    public static <T extends Entity> void registerEntity(Class<T> entityClass, String name, int id) {
        registerEntity(entityClass, name, id, $ -> {});
    }

    public static <T extends Entity> void registerEntity(Class<T> entityClass, String name, int id, Consumer<EntityType.Builder<T>> consumer) {
        var builder = EntityType.Builder.<T>of(
                (type, level) -> {
                    try {
                        return entityClass.getDeclaredConstructor(EntityType.class, Level.class)
                            .newInstance(type, level);
                    } catch (NoSuchMethodException | InstantiationException | IllegalAccessException |
                             InvocationTargetException e) {
                        throw new RuntimeException(e);
                    }
                },
                MobCategory.CREATURE
            )
            .clientTrackingRange(64)
            .updateInterval(1)
            .alwaysUpdateVelocity(true);

        consumer.accept(builder);

        var entityType = Registry.register(BuiltInRegistries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(Revival.MODID, name.replace("", "")), builder
            .build(name)
        );

        FA_ENTITIES.put(name, entityType);
        FA_ENTITY_CLASSES.computeIfAbsent(entityClass, $ -> new LinkedList<>()).add(entityType);
    }

    public static <T extends Mob> void registerSpawnable(Class<T> entityClass, String name, int id, int mainColor, int subColor) {
        registerSpawnable(entityClass, name, id, mainColor, subColor, builder -> {});
    }

    public static <T extends Mob> void registerSpawnable(Class<T> entityClass, String name, int id, int mainColor, int subColor, Consumer<EntityType.Builder<T>> consumer) {
        var builder = EntityType.Builder.<T>of(
                (type, level) -> {
                    try {
                        return entityClass.getDeclaredConstructor(EntityType.class, Level.class)
                            .newInstance(type, level);
                    } catch (NoSuchMethodException | InstantiationException | IllegalAccessException |
                             InvocationTargetException e) {
                        try {
                            return entityClass.getDeclaredConstructor(Level.class)
                                .newInstance(level);
                        } catch (NoSuchMethodException | InstantiationException | IllegalAccessException |
                                 InvocationTargetException e2) {
                            e.printStackTrace();
                            throw new RuntimeException(e2);
                        }
                    }
                },
                MobCategory.CREATURE
            )
            .clientTrackingRange(64)
            .updateInterval(1)
            .alwaysUpdateVelocity(true);

        consumer.accept(builder);

        var entityType = Registry.register(BuiltInRegistries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(Revival.MODID, name.replace("", "")), builder.build(name)
        );

        FA_ENTITIES.put(name, entityType);
        FA_ENTITY_CLASSES.computeIfAbsent(entityClass, $ -> new LinkedList<>()).add(entityType);

        Registry.register(
            BuiltInRegistries.ITEM,
            ResourceLocation.fromNamespaceAndPath(Revival.MODID, name.replace("", "") + "_spawn_egg"),
            new SpawnEggItem(
                entityType,
                mainColor, subColor,
                new Item.Properties()
            )
        );
    }

    public static <T extends Mob> void registerSpawnable(Class<T> entityClass, String name, int id, int mainColor, int subColor, int trackingRange, PrehistoricEntityType prehistoricType) {
        var builder = EntityType.Builder.<T>of(
                (type, level) -> {
                    try {
                        return entityClass.getDeclaredConstructor(EntityType.class, Level.class)
                            .newInstance(type, level);
                    } catch (NoSuchMethodException | InstantiationException | IllegalAccessException |
                             InvocationTargetException e) {
                        try {
                            return entityClass.getDeclaredConstructor(Level.class)
                                .newInstance(level);
                        } catch (NoSuchMethodException | InstantiationException | IllegalAccessException |
                                 InvocationTargetException e2) {
                            e.printStackTrace();
                            throw new RuntimeException(e2);
                        }
                    }
                },
                MobCategory.CREATURE
            )
            .clientTrackingRange(trackingRange)
            .updateInterval(1)
            .alwaysUpdateVelocity(true);

        if (FA_SIZES.containsKey(entityClass)) {
            var size = FA_SIZES.get(entityClass);
            builder.sized(size.x, size.y);
        }

        var entityType = Registry.register(BuiltInRegistries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(Revival.MODID, name.replace("", "")), builder
                .build(name)
        );

        FA_ENTITIES.put(name, entityType);
        FA_ENTITY_CLASSES.computeIfAbsent(entityClass, $ -> new LinkedList<>()).add(entityType);

        Registry.register(
            BuiltInRegistries.ITEM,
            ResourceLocation.fromNamespaceAndPath(Revival.MODID, name.replace("", "") + "_spawn_egg"),
            new SpawnEggItem(
                entityType,
                mainColor, subColor,
                new Item.Properties()
            )
        );
    }
}
