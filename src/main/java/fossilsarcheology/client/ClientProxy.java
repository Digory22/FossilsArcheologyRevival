package fossilsarcheology.client;

import com.google.common.collect.Maps;
import dev.architectury.registry.item.ItemPropertiesRegistry;
import fossilsarcheology.Revival;
import fossilsarcheology.client.event.FossilHelmetOverlayEvent;
import fossilsarcheology.client.event.FossilMainMenuEvent;
import fossilsarcheology.client.event.FossilTarOverlayEvent;
import fossilsarcheology.client.gui.*;
import fossilsarcheology.client.gui.dinopedia.GuiPedia;
import fossilsarcheology.client.model.ModelAncientHelmet;
import fossilsarcheology.client.particle.BubbleFX;
import fossilsarcheology.client.particle.ParticleTarBubble;
import fossilsarcheology.client.render.FATEISR;
import fossilsarcheology.client.render.RenderingHandler;
import fossilsarcheology.client.render.TarFluidRenderer;
import fossilsarcheology.server.ServerProxy;
import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.api.SubtypeRenderedItem;
import fossilsarcheology.server.block.*;
import fossilsarcheology.server.entity.EntityFishBase;
import fossilsarcheology.server.fabric.CustomRenderLayerBlock;
import fossilsarcheology.server.item.DinosaurBoneItem;
import fossilsarcheology.server.item.FAItemRegistry;
import fossilsarcheology.server.item.components.FAComponents;
import fossilsarcheology.server.item.variant.DinosaurBoneType;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.fabricmc.fabric.api.client.render.fluid.v1.FluidRenderHandlerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.BuiltinItemRendererRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.model.HumanoidArmorModel;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.core.component.DataComponents;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;

import java.util.Map;

public class ClientProxy extends ServerProxy implements ClientModInitializer {
    @Environment(EnvType.CLIENT)
    public static final Minecraft MINECRAFT = Minecraft.getInstance();
    @Environment(EnvType.CLIENT)
    public static final RenderingHandler RENDER_HANDLER = new RenderingHandler();
    @Environment(EnvType.CLIENT)
    private FATEISR TEISR;
    @Environment(EnvType.CLIENT)
    private static final ModelAncientHelmet<LivingEntity> helmetModel = new ModelAncientHelmet<>(ModelAncientHelmet.createMesh(new CubeDeformation(0.45f)));
    @Environment(EnvType.CLIENT)
    private static final HumanoidArmorModel<LivingEntity> armorModel = new HumanoidArmorModel<>(HumanoidArmorModel.createMesh(new CubeDeformation(0.45f), 0f).getRoot().bake(64, 64));
    private static final ModelResourceLocation BLOCK_TAR_MODEL = new ModelResourceLocation(Revival.id("tar"), "fluid");
    private static final Map<String, SoundInstance> CURRENTLY_PLAYING_SOUNDS = Maps.newHashMap();

    @Override
    public void onInitializeClient() {
        registerModels();
        BlockRenderLayerMap.INSTANCE.putBlocks(RenderType.cutoutMipped(),
            FABlockRegistry.AMPHORA_VASE, FABlockRegistry.KYLIX_VASE, FABlockRegistry.VOLUTE_VASE,
            FABlockRegistry.ANCIENT_WOOD_PLATE,
            FABlockRegistry.ANUBITE_STATUE,

            FABlockRegistry.CALAMITES_DOOR, FABlockRegistry.CORDAITES_DOOR, FABlockRegistry.PALM_DOOR,
            FABlockRegistry.SIGILLARIA_DOOR, FABlockRegistry.SIGILLARIA_TRAPDOOR, FABlockRegistry.CALAMITES_TRAPDOOR,
            FABlockRegistry.CORDAITES_TRAPDOOR, FABlockRegistry.PALM_TRAPDOOR,

            FABlockRegistry.SLIME_TRAIL,

            FABlockRegistry.CALAMITES_SAPLING, FABlockRegistry.SIGILLARIA_SAPLING, FABlockRegistry.CORDAITES_SAPLING, FABlockRegistry.PALM_SAPLING,

            FABlockRegistry.CALAMITES_FENCE_GATE, FABlockRegistry.CORDAITES_FENCE_GATE, FABlockRegistry.PALM_FENCE_GATE, FABlockRegistry.SIGILLARIA_FENCE_GATE
        );
        BlockRenderLayerMap.INSTANCE.putBlocks(RenderType.translucent(), FABlockRegistry.ANCIENT_GLASS, FABlockRegistry.ANU_PORTAL, FABlockRegistry.HOME_PORTAL);
    }

    @Environment(EnvType.CLIENT)
    public static void registerModels() {
        /*ModelLoader.setCustomStateMapper(FABlockRegistry.VOLUTE_VASE, (new StateMap.Builder()).ignore(VaseBlock.VARIANT).build());
        ModelLoader.setCustomStateMapper(FABlockRegistry.AMPHORA_VASE, (new StateMap.Builder()).ignore(VaseBlock.VARIANT).build());
        ModelLoader.setCustomStateMapper(FABlockRegistry.KYLIX_VASE, (new StateMap.Builder()).ignore(VaseBlock.VARIANT).build());
        ModelLoader.setCustomStateMapper(FABlockRegistry.FIGURINE, (new StateMap.Builder()).ignore(FigurineBlock.VARIANT).build());

        ModelLoader.setCustomStateMapper(FABlockRegistry.PALM_LEAVES, (new StateMap.Builder()).ignore(BlockLeaves.CHECK_DECAY, BlockLeaves.DECAYABLE).build());
        ModelLoader.setCustomStateMapper(FABlockRegistry.PALM_FENCE_GATE, (new StateMap.Builder()).ignore(FossilFenceGateBlock.POWERED).build());
        ModelLoader.setCustomStateMapper(FABlockRegistry.PALM_DOOR, (new StateMap.Builder()).ignore(FossilDoorBlock.POWERED).build());

        ModelLoader.setCustomStateMapper(FABlockRegistry.CALAMITES_LEAVES, (new StateMap.Builder()).ignore(BlockLeaves.CHECK_DECAY, BlockLeaves.DECAYABLE).build());
        ModelLoader.setCustomStateMapper(FABlockRegistry.CALAMITES_FENCE_GATE, (new StateMap.Builder()).ignore(FossilFenceGateBlock.POWERED).build());
        ModelLoader.setCustomStateMapper(FABlockRegistry.CALAMITES_DOOR, (new StateMap.Builder()).ignore(FossilDoorBlock.POWERED).build());

        ModelLoader.setCustomStateMapper(FABlockRegistry.SIGILLARIA_LEAVES, (new StateMap.Builder()).ignore(BlockLeaves.CHECK_DECAY, BlockLeaves.DECAYABLE).build());
        ModelLoader.setCustomStateMapper(FABlockRegistry.SIGILLARIA_FENCE_GATE, (new StateMap.Builder()).ignore(FossilFenceGateBlock.POWERED).build());
        ModelLoader.setCustomStateMapper(FABlockRegistry.SIGILLARIA_DOOR, (new StateMap.Builder()).ignore(FossilDoorBlock.POWERED).build());

        ModelLoader.setCustomStateMapper(FABlockRegistry.CORDAITES_LEAVES, (new StateMap.Builder()).ignore(BlockLeaves.CHECK_DECAY, BlockLeaves.DECAYABLE).build());
        ModelLoader.setCustomStateMapper(FABlockRegistry.CORDAITES_FENCE_GATE, (new StateMap.Builder()).ignore(FossilFenceGateBlock.POWERED).build());
        ModelLoader.setCustomStateMapper(FABlockRegistry.CORDAITES_DOOR, (new StateMap.Builder()).ignore(FossilDoorBlock.POWERED).build());

        for (Block block : FABlockRegistry.BLOCKS) {
            if (block instanceof IgnoreRenderProperty) {
                IProperty<?>[] ignoredProperties = ((IgnoreRenderProperty) block).getIgnoredProperties();
                ModelLoader.setCustomStateMapper(block, new StateMap.Builder().ignore(ignoredProperties).build());
            }
        }*/
        for (Block block : FABlockRegistry.BLOCKS) {
            if (block instanceof DefaultRenderedItem) {
                //RENDER_HANDLER.registerBlockRenderer(block, ((DefaultRenderedItem) block).getResource(block.builtInRegistryHolder().key().location()), "inventory");
            } else if (block instanceof SubtypeRenderedItem) {
                /*SubtypeRenderedItem subtypeItem = (SubtypeRenderedItem) block;
                int[] subtypes = subtypeItem.getUsedSubtypes();
                for (int metadata : subtypes) {
                    RENDER_HANDLER.registerBlockRenderer(block, metadata, subtypeItem.getResource(block.builtInRegistryHolder().key().location(), metadata), "inventory");
                }*/
            }

            if (block instanceof FossilLeavesBlock) {
                BlockRenderLayerMap.INSTANCE.putBlock(block, RenderType.cutoutMipped());
            } else if (block instanceof CustomRenderLayerBlock layerBlock) {
                BlockRenderLayerMap.INSTANCE.putBlock(block, layerBlock.getRenderLayer());
            } else if (block instanceof FourTallFlowerBlock || block instanceof ShortFlowerBlock || block instanceof TallFlowerBlock) {
                BlockRenderLayerMap.INSTANCE.putBlock(block, RenderType.cutoutMipped());
            }
        }
        Item tar = Item.byBlock(FABlockRegistry.TAR);

        for (VaseBlock vaseBlock : new VaseBlock[] { FABlockRegistry.AMPHORA_VASE, FABlockRegistry.VOLUTE_VASE, FABlockRegistry.KYLIX_VASE }) {
            ItemPropertiesRegistry.register(vaseBlock, Revival.id("variant"), ((itemStack, clientLevel, livingEntity, i) -> {
                if (itemStack.has(FAComponents.VASE_VARIANT)) {
                    return (float) itemStack.get(FAComponents.VASE_VARIANT).ordinal() / VaseVariant.values().length;
                }

                return 0;
            }));
        }

        ItemPropertiesRegistry.register(FAItemRegistry.TOY_BALL, Revival.id("color"), ((itemStack, clientLevel, livingEntity, i) -> {
            if (itemStack.has(DataComponents.BASE_COLOR)) {
                return (float) itemStack.get(DataComponents.BASE_COLOR).ordinal() / DyeColor.values().length;
            }

            return 0;
        }));

        ItemPropertiesRegistry.register(FAItemRegistry.FOSSIL_SEED, Revival.id("plant_type"), ((itemStack, clientLevel, livingEntity, i) -> {
            if (itemStack.has(FAComponents.FOSSIL_PLANT)) {
                return (float) itemStack.get(FAComponents.FOSSIL_PLANT).ordinal() / EnumFossilPlant.values().length;
            }

            return 0;
        }));

        ItemPropertiesRegistry.register(FAItemRegistry.SEED, Revival.id("plant_type"), ((itemStack, clientLevel, livingEntity, i) -> {
            if (itemStack.has(FAComponents.FOSSIL_PLANT)) {
                return (float) itemStack.get(FAComponents.FOSSIL_PLANT).ordinal() / EnumFossilPlant.values().length;
            }

            return 0;
        }));

        for (DinosaurBoneItem item : new DinosaurBoneItem[] { FAItemRegistry.UNIQUE_ITEM, FAItemRegistry.ARM_BONE, FAItemRegistry.FOOT, FAItemRegistry.LEG_BONE, FAItemRegistry.RIBCAGE, FAItemRegistry.SKULL, FAItemRegistry.VERTEBRAE }) {
            ItemPropertiesRegistry.register(item, Revival.id("bone_type"), ((itemStack, clientLevel, livingEntity, i) -> {
                if (itemStack.has(FAComponents.BONE_TYPE)) {
                    return (float) itemStack.get(FAComponents.BONE_TYPE).ordinal() / DinosaurBoneType.values().length;
                }

                return 0;
            }));
        }

        ItemPropertiesRegistry.register(FABlockRegistry.FIGURINE, Revival.id("figurine_type"), ((itemStack, clientLevel, livingEntity, i) -> {
            if (itemStack.has(FAComponents.FIGURINE_TYPE)) {
                return (float) itemStack.get(FAComponents.FIGURINE_TYPE).ordinal() / FigurineBlock.EnumType.values().length;
            }

            return 0;
        }));

        /*ModelBakery.registerItemVariants(tar);
        ModelLoader.setCustomMeshDefinition(tar, stack -> BLOCK_TAR_MODEL);
        ModelLoader.setCustomStateMapper(FABlockRegistry.TAR, new StateMapperBase() {
            @Override
            protected ModelResourceLocation getModelResourceLocation(BlockState state) {
                return BLOCK_TAR_MODEL;
            }
        });*/
        /*
        for (Item item : FAItemRegistry.ITEMS) {
            if (item instanceof DefaultRenderedItem) {
                String resource = ((DefaultRenderedItem) item).getResource(item.builtInRegistryHolder().key().location());
                RENDER_HANDLER.registerItemRenderer(item, resource, "inventory");
            } else if (item instanceof SubtypeRenderedItem) {
                SubtypeRenderedItem subtypeItem = (SubtypeRenderedItem) item;
                int[] subtypes = subtypeItem.getUsedSubtypes();
                for (int metadata : subtypes) {
                    RENDER_HANDLER.registerItemRenderer(item, metadata, subtypeItem.getResource(item.builtInRegistryHolder().key().location(), metadata), "inventory");
                }
            }
        }

        //RENDER_HANDLER.registerItemRenderer(FAItemRegistry.TAR_BUCKET, "tar_bucket", "inventory");

        for (int i = 0; i < 16; i++) {
            RENDER_HANDLER.registerItemRenderer(FAItemRegistry.TOY_BALL, i, "toyball_" + DyeColor.byId(i).getName(), "inventory");
        }

        for (int i = 0; i < 16; i++) {
            RENDER_HANDLER.registerItemRenderer(Item.byBlock(FABlockRegistry.FIGURINE), i, "figurine_" + i, "inventory");
        }

        for (int i = 0; i < EnumFossilPlant.values().length; i++) {
            RENDER_HANDLER.registerItemRenderer(FAItemRegistry.FOSSIL_SEED, i, "fossil_seed_" + EnumFossilPlant.values()[i], "inventory");
            RENDER_HANDLER.registerItemRenderer(FAItemRegistry.SEED, i, "seed_" + EnumFossilPlant.values()[i], "inventory");
        }

        for (int i = 0; i < 5; i++) {
            RENDER_HANDLER.registerItemRenderer(Item.byBlock(FABlockRegistry.AMPHORA_VASE), i, "vase_amphora_" + i, "inventory");
            RENDER_HANDLER.registerItemRenderer(Item.byBlock(FABlockRegistry.KYLIX_VASE), i, "vase_kylix_" + i, "inventory");
            RENDER_HANDLER.registerItemRenderer(Item.byBlock(FABlockRegistry.VOLUTE_VASE), i, "vase_volute_" + i, "inventory");
        }*/
    }

    @Environment(EnvType.CLIENT)
    @Override
    public void onPreInit() {
        if (hasPreInit)
            return;

        super.onPreInit();

        // TODO: what does this do in modern-era MC?
        //OBJLoader.INSTANCE.addDomain(Revival.MODID);
        RENDER_HANDLER.onPreInit();
    }

    @Environment(EnvType.CLIENT)
    @Override
    public void onInit() {
        super.onInit();
        new FossilMainMenuEvent();
        new FossilTarOverlayEvent();
        new FossilHelmetOverlayEvent();
        RENDER_HANDLER.onInit();

        MenuScreens.register(ServerProxy.GUI_SIFTER, SifterGUI::new);
        MenuScreens.register(ServerProxy.GUI_FEEDER, FeederGUI::new);
        MenuScreens.register(ServerProxy.GUI_WORKTABLE, WorktableGUI::new);
        MenuScreens.register(ServerProxy.GUI_CULTIVATE, CultivateGUI::new);
        MenuScreens.register(ServerProxy.GUI_ANALYZER, AnalyzerGUI::new);
        MenuScreens.register(ServerProxy.GUI_TIME_MACHINE, TimeMachineGUI::new);

        FluidRenderHandlerRegistry.INSTANCE.register(FAFluidRegistry.TAR_FLUID, FAFluidRegistry.TAR_FLUID_FLOWING, new TarFluidRenderer());

        ParticleFactoryRegistry.getInstance().register(ServerProxy.TAR_BUBBLE, ParticleTarBubble.Provider::new);
        ParticleFactoryRegistry.getInstance().register(ServerProxy.BUBBLE, BubbleFX.Provider::new);
    }

    @Environment(EnvType.CLIENT)
    @Override
    public void onPostInit() {
        super.onPostInit();
        RENDER_HANDLER.onPostInit();

        TEISR = new FATEISR(Minecraft.getInstance().getBlockEntityRenderDispatcher(), Minecraft.getInstance().getEntityModels());

        BuiltinItemRendererRegistry.INSTANCE.register(FABlockRegistry.ANUBITE_STATUE, TEISR::renderByItem);
        BuiltinItemRendererRegistry.INSTANCE.register(FABlockRegistry.ANU_STATUE, TEISR::renderByItem);
        BuiltinItemRendererRegistry.INSTANCE.register(FABlockRegistry.SARCOPHAGUS, TEISR::renderByItem);
        BuiltinItemRendererRegistry.INSTANCE.register(FABlockRegistry.ANCIENT_CHEST, TEISR::renderByItem);
    }

    @Override
    @Environment(EnvType.CLIENT)
    public void calculateChainBuffer(EntityFishBase entity) {
        entity.chainBuffer.calculateChainSwingBuffer(70, 10, 4, entity);
    }

    @Override
    @Environment(EnvType.CLIENT)
    public void spawnBubbleParticles(Level world, float f, float f1, float f2, double motionX, double motionY, double motionZ) {
        world.addParticle(ServerProxy.BUBBLE, f, f1, f2, motionX, motionY, motionZ);
    }

    @Override
    @Environment(EnvType.CLIENT)
    public void spawnFAParticle(String type, float posX, float posY, float posZ, double motionX, double motionY, double motionZ) {
        ClientLevel world = Minecraft.getInstance().level;
        if (world == null) {
            return;
        }
        if (type.equals("tar_bubble")) {
            world.addParticle(ServerProxy.TAR_BUBBLE, posX, posY, posZ, motionX, motionY, motionZ);
        }
    }

    @Override
    @Environment(EnvType.CLIENT)
    public HumanoidModel<LivingEntity> getArmorModel(int id) {
        return id == 0 ? helmetModel : armorModel;
    }

    @Override
    @Environment(EnvType.CLIENT)
    public void playSound(SoundEvent sound) {
        var sounds = CURRENTLY_PLAYING_SOUNDS.get(sound.getLocation().toString());
        if (sounds == null) {
            sounds = SimpleSoundInstance.forMusic(sound);
            CURRENTLY_PLAYING_SOUNDS.put(sound.getLocation().toString(), sounds);
        }
        if (!Minecraft.getInstance().getSoundManager().isActive(sounds)) {
            Minecraft.getInstance().getSoundManager().play(sounds);
        }
    }

    @Override
    @Environment(EnvType.CLIENT)
    public void stopSound(SoundEvent sound) {
        SoundInstance sounds = CURRENTLY_PLAYING_SOUNDS.get(sound.getLocation().toString());
        if (sounds == null) {
            sounds = SimpleSoundInstance.forMusic(sound);
            CURRENTLY_PLAYING_SOUNDS.put(sound.getLocation().toString(), sounds);
        }
        if (Minecraft.getInstance().getSoundManager().isActive(sounds)) {
            Minecraft.getInstance().getSoundManager().stop(sounds);
        }
    }

    @Environment(EnvType.CLIENT)
    @Override
    public void openPedia() {
        Minecraft.getInstance().execute(() -> {
            Minecraft.getInstance().setScreen(new GuiPedia());
        });
    }
}
