package fossilsarcheology.server;

import fossilsarcheology.Revival;
import fossilsarcheology.client.sound.FASoundRegistry;
import fossilsarcheology.server.block.FABlockRegistry;
import fossilsarcheology.server.block.FAFluidRegistry;
import fossilsarcheology.server.block.IBlockItem;
import fossilsarcheology.server.block.ISlabItem;
import fossilsarcheology.server.block.entity.*;
import fossilsarcheology.server.container.*;
import fossilsarcheology.server.entity.EntityFishBase;
import fossilsarcheology.server.entity.FAEntityRegistry;
import fossilsarcheology.server.entity.FAVillagerRegistry;
import fossilsarcheology.server.entity.prehistoric.EntityPrehistoric;
import fossilsarcheology.server.entity.prehistoric.MobType;
import fossilsarcheology.server.entity.prehistoric.PrehistoricEntityType;
import fossilsarcheology.server.entity.projectile.EntityBirdEgg;
import fossilsarcheology.server.event.FossilBonemealEvent;
import fossilsarcheology.server.event.FossilCraftingEvent;
import fossilsarcheology.server.event.FossilPickupItemEvent;
import fossilsarcheology.server.fabric.GameRegistry;
import fossilsarcheology.server.item.FAItemRegistry;
import fossilsarcheology.server.message.MessageOpenBlockPos;
import fossilsarcheology.server.message.RevivalMessages;
import fossilsarcheology.server.recipe.FAMachineRecipeRegistry;
import fossilsarcheology.server.recipe.FAOreDictRegistry;
import fossilsarcheology.server.recipe.RecipeTarDrops;
import fossilsarcheology.server.tab.FATabRegistry;
import fossilsarcheology.server.util.FossilFoodMappings;
import fossilsarcheology.server.world.FAWorldGenerator;
import fossilsarcheology.server.world.FAWorldRegistry;
import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerType;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DispenserBlock;

import java.lang.reflect.AccessFlag;
import java.lang.reflect.Field;

public class ServerProxy {
    public static final MenuType<AnalyzerContainer> GUI_ANALYZER = registerGUI("analyzer", AnalyzerContainer::new);
    public static final MenuType<CultivateContainer> GUI_CULTIVATE = registerGUI("cultivate", CultivateContainer::new);
    public static final MenuType<FeederContainer> GUI_FEEDER = registerGUI("feeder", FeederContainer::new);
    public static final MenuType<WorktableContainer> GUI_WORKTABLE = registerGUI("worktable", WorktableContainer::new);
    public static final MenuType<SifterContainer> GUI_SIFTER = registerGUI("sifter", SifterContainer::new);
    public static final MenuType<TimeMachineContainer> GUI_TIME_MACHINE = registerGUI("time_machine", TimeMachineContainer::new);

    public static final SimpleParticleType TAR_BUBBLE = Registry.register(BuiltInRegistries.PARTICLE_TYPE, Revival.id("tar_bubble"), FabricParticleTypes.simple(false));
    public static final SimpleParticleType BUBBLE = Registry.register(BuiltInRegistries.PARTICLE_TYPE, Revival.id("bubble"), FabricParticleTypes.simple(false));

    public static final RecipeType<RecipeTarDrops> TAR_DROPS = Registry.register(BuiltInRegistries.RECIPE_TYPE, Revival.id("tar_drop_from_bucket"), new RecipeType<RecipeTarDrops>() {
        @Override
        public String toString() {
            return "fossil:tar_drop_from_bucket";
        }
    });
    //public static final int GUI_DINOPEDIA = 6;

    public static <T extends AbstractContainerMenu> MenuType<T> registerGUI(String id, ExtendedScreenHandlerType.ExtendedFactory<T, MessageOpenBlockPos> constructor) {
        return Registry.register(BuiltInRegistries.MENU, Revival.id(id), new ExtendedScreenHandlerType<>(constructor, RevivalMessages.OPEN_BLOCK_POS_CODEC));
    }

    public static void registerVillagers() {
        FAVillagerRegistry.register();
    }

    /*@SubscribeEvent
    public static void registerRecipes(RegistryEvent.Register<IRecipe> event) {
        IRecipe recipeTarDrops = new RecipeTarDrops().setRegistryName(ResourceLocation.parse("fossil:tar_drop_from_bucket"));
        event.getRegistry().registerAll(recipeTarDrops);
    }*/

    @SuppressWarnings("deprecation")
    public static void registerBlocks() {
        try {
            for (Field f : FABlockRegistry.class.getDeclaredFields()) {
                var holder = f.getAnnotation(GameRegistry.ObjectHolder.class);

                if (holder == null)
                    continue;

                Object obj = f.get(null);
                var id = ResourceLocation.parse(holder.value());

                if (obj instanceof Block) {
                    FABlockRegistry.registerBlock(id, (Block) obj);
                } else if (obj instanceof Block[]) {
                    for (Block block : (Block[]) obj) {
                        FABlockRegistry.registerBlock(id, block);
                    }
                }
            }
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }

        FABlockEntityRegistry.registerTileEntity(TileEntityCultivate.class, "fossil:cultivate", FABlockRegistry.CULTIVATE_IDLE, FABlockRegistry.CULTIVATE_ACTIVEE);
        FABlockEntityRegistry.registerTileEntity(TileEntityFeeder.class, "fossil:feeder", FABlockRegistry.FEEDER);
        FABlockEntityRegistry.registerTileEntity(TileEntityBubbleBlower.class, "fossil:bubble_blower", FABlockRegistry.BUBBLE_MACHINE);
        FABlockEntityRegistry.registerTileEntity(TileEntityWorktable.class, "fossil:archeology_workbench", FABlockRegistry.WORKTABLE_IDLE, FABlockRegistry.WORKTABLE_ACTIVE);
        FABlockEntityRegistry.registerTileEntity(TileEntityAnalyzer.class, "fossil:analyzer", FABlockRegistry.ANALYZER, FABlockRegistry.ANALYZER_ACTIVE);
        FABlockEntityRegistry.registerTileEntity(TileEntityAncientChest.class, "fossil:ancient_chest", FABlockRegistry.ANCIENT_CHEST);
        FABlockEntityRegistry.registerTileEntity(TileEntityAnubiteStatue.class, "fossil:anubite", FABlockRegistry.ANUBITE_STATUE);
        FABlockEntityRegistry.registerTileEntity(TileEntityAnuStatue.class, "fossil:anu_statue", FABlockRegistry.ANU_STATUE);
        FABlockEntityRegistry.registerTileEntity(TileEntityFigurine.class, "fossil:figurine", FABlockRegistry.FIGURINE);
        FABlockEntityRegistry.registerTileEntity(TileEntityKylix.class, "fossil:kylix", FABlockRegistry.KYLIX_VASE);
        FABlockEntityRegistry.registerTileEntity(TileEntitySarcophagus.class, "fossil:sarcophagus", FABlockRegistry.SARCOPHAGUS);
        FABlockEntityRegistry.registerTileEntity(TileEntitySifter.class, "fossil:sifter", FABlockRegistry.SIFTER_IDLE, FABlockRegistry.SIFTER_ACTIVE);
        FABlockEntityRegistry.registerTileEntity(TileEntityAmphora.class, "fossil:amphora", FABlockRegistry.AMPHORA_VASE);
        FABlockEntityRegistry.registerTileEntity(TileEntityTimeMachine.class, "fossil:time_machine", FABlockRegistry.TIME_MACHINE);
        FABlockEntityRegistry.registerTileEntity(TileEntityVolute.class, "fossil:volute", FABlockRegistry.VOLUTE_VASE);

        try {
            for (Field f : FABlockRegistry.class.getDeclaredFields()) {
                Object obj = f.get(null);
                if (obj instanceof Block) {
                    registerBlockItems((Block) obj);
                } else if (obj instanceof Block[]) {
                    for (Block block : (Block[]) obj) {
                        registerBlockItems(block);
                    }
                }
            }
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    public static void registerItems() {
        //FAItemRegistry.COOKED_CHICKEN_SOUP.setContainerItem(Items.BUCKET);
        try {
            for (Field f : FAItemRegistry.class.getDeclaredFields()) {
                if (f.accessFlags().contains(AccessFlag.PRIVATE))
                    continue;

                var holder = f.getAnnotation(GameRegistry.ObjectHolder.class);
                Object obj = f.get(null);

                if (obj instanceof Item item) {
                    if (holder != null)
                        FAItemRegistry.setItemId(item, holder.value());
                    FAItemRegistry.registerItem(item);
                } else if (obj instanceof Item[]) {
                    for (Item item : (Item[]) obj) {
                        FAItemRegistry.registerItem(item);
                    }
                }
            }
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }

        PrehistoricEntityType.register();
    }

    private static void registerBlockItems(Block block) {
        var id = BuiltInRegistries.BLOCK.getKey(block);

        if (BuiltInRegistries.ITEM.containsKey(id)) {
            var item = BuiltInRegistries.ITEM.get(id);

            if (item instanceof BlockItem blockItem) {
                blockItem.registerBlocks(Item.BY_BLOCK, blockItem);
                Revival.LOGGER.warn("Block item {} already exists!", id);
            } else {
                Revival.LOGGER.warn("Item {} already exists!", id);
            }

            return;
        }

        if (block instanceof IBlockItem) {
            BlockItem BlockItem = ((IBlockItem) block).getBlockItem(block);
            BlockItem.registerBlocks(Item.BY_BLOCK, BlockItem);
            Registry.register(BuiltInRegistries.ITEM, id, BlockItem);
        } else if (block instanceof ISlabItem) {
            BlockItem BlockItem = ((ISlabItem) block).getBlockItem();
            BlockItem.registerBlocks(Item.BY_BLOCK, BlockItem);
            Registry.register(BuiltInRegistries.ITEM, id, BlockItem);
        } else {
            BlockItem BlockItem = new BlockItem(block, new Item.Properties());
            BlockItem.registerBlocks(Item.BY_BLOCK, BlockItem);
            Registry.register(BuiltInRegistries.ITEM, id, BlockItem);
        }
    }

    public static void registerSoundEvents() {
        /*try {
            for (Field f : FASoundRegistry.class.getDeclaredFields()) {
                Object obj = f.get(null);
                if (obj instanceof SoundEvent event) {
                    Registry.register(BuiltInRegistries.SOUND_EVENT, event.getLocation(), event);
                }
            }
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }*/

        FASoundRegistry.init();
    }

    public static void registerBiome() {
        /*event.getRegistry().register(FAWorldRegistry.ANU_BIOME.setRegistryName("Lair of Darkness"));
        event.getRegistry().register(FAWorldRegistry.TREASURE_BIOME.setRegistryName("Treasure"));
        BiomeDictionary.addTypes(FAWorldRegistry.ANU_BIOME, BiomeDictionary.Type.NETHER, BiomeDictionary.Type.VOID);
        BiomeDictionary.addTypes(FAWorldRegistry.TREASURE_BIOME, BiomeDictionary.Type.VOID);
        if (Revival.CONFIG_OPTIONS.spawnVolcanoes) {
            event.getRegistry().register(FAWorldRegistry.VOLCANO_BIOME.setRegistryName("Volcano"));
            BiomeDictionary.addTypes(FAWorldRegistry.VOLCANO_BIOME, BiomeDictionary.Type.DEAD, BiomeDictionary.Type.WASTELAND, BiomeDictionary.Type.HOT, BiomeDictionary.Type.DRY);
            BiomeManager.addSpawnBiome(FAWorldRegistry.VOLCANO_BIOME);
            BiomeManager.addBiome(BiomeManager.BiomeType.DESERT, new BiomeManager.BiomeEntry(FAWorldRegistry.VOLCANO_BIOME, Revival.CONFIG_OPTIONS.volcanoSpawnChance));

        }*/
    }

    protected boolean hasPreInit = false;

    public void onPreInit() {
        if (hasPreInit)
            return;

        hasPreInit = true;

        FAFluidRegistry.register();
        FAEntityRegistry.register();
        FAWorldRegistry.register();
        FATabRegistry.init();
        registerItems();
        registerBlocks();
        FAMachineRecipeRegistry.init();
        registerSoundEvents();
        registerVillagers();

        RevivalMessages.init();
    }

    public void onInit() {
        FAOreDictRegistry.register();
        new FossilCraftingEvent();
        new FossilPickupItemEvent();
        new FossilBonemealEvent();
        //GameRegistry.registerWorldGenerator(new FAWorldGenerator(), 0);
        new FAWorldGenerator();
    }

    public void calculateChainBuffer(EntityFishBase entity) {

    }

    public void calculateChainBuffer(EntityPrehistoric entity) {

    }

    public void onPostInit() {
        for (PrehistoricEntityType prehistoric : PrehistoricEntityType.values()) {
            if (prehistoric.mobType == MobType.BIRD) {
                DispenserBlock.registerBehavior(prehistoric.birdEggItem, (source, itemStack) -> {
                    var level = source.level();
                    var pos = source.pos().getBottomCenter();
                    EntityType<EntityBirdEgg> eggType = (EntityType<EntityBirdEgg>) FAEntityRegistry.getTypeFromClass(EntityBirdEgg.class)
                        .getFirst();

                    var egg = new EntityBirdEgg(eggType, false, level, pos.x, pos.y, pos.z);
                    egg.absMoveTo(pos.x, pos.y, pos.z);
                    level.addFreshEntity(egg);
                    egg.setEnumType(prehistoric);
                    itemStack.shrink(1);
                    return itemStack;
                });

                DispenserBlock.registerBehavior(prehistoric.bestBirdEggItem, (source, itemStack) -> {
                    var level = source.level();
                    var pos = source.pos().getBottomCenter();
                    EntityType<EntityBirdEgg> eggType = (EntityType<EntityBirdEgg>) FAEntityRegistry.getTypeFromClass(EntityBirdEgg.class)
                        .getFirst();

                    var egg = new EntityBirdEgg(eggType, true, level, pos.x, pos.y, pos.z);
                    egg.absMoveTo(pos.x, pos.y, pos.z);
                    level.addFreshEntity(egg);
                    egg.setEnumType(prehistoric);
                    itemStack.shrink(1);
                    return itemStack;
                });
            }
        }
        FossilFoodMappings.register();

    }

    public void spawnPacketItemParticles(Level worldObj, float f, float f1, float f2, double motionX, double motionY, double motionZ, Item item) {

    }

    public void spawnPacketBlockParticles(Level worldObj, float f, float f1, float f2, double motionX, double motionY, double motionZ, Block block) {
    }

    public void spawnPacketHeartParticles(Level worldObj, float f, float f1, float f2, double motionX, double motionY, double motionZ) {
    }

    public void spawnBubbleParticles(Level world, float f, float f1, float f2, double motionX, double motionY, double motionZ) {
    }

    public void spawnAnuParticle(Level world, double posX, double posY, double posZ) {
    }

    public void spawnFAParticle(String type, float posX, float posY, float posZ, double motionX, double motionY, double motionZ) {
    }

    public void playSound(SoundEvent sound) {
    }

    public void stopSound(SoundEvent sound) {
    }

    public HumanoidModel<LivingEntity> getArmorModel(int id) {
        return null;
    }

    public void openPedia() {
    }
}
