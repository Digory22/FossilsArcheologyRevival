package fossilsarcheology.client.render;

import fossilsarcheology.Revival;
import fossilsarcheology.client.model.*;
import fossilsarcheology.client.render.entity.*;
import fossilsarcheology.client.render.tile.*;
import fossilsarcheology.server.block.FABlockRegistry;
import fossilsarcheology.server.block.VaseVariant;
import fossilsarcheology.server.block.entity.*;
import fossilsarcheology.server.entity.EntityDinosaurEgg;
import fossilsarcheology.server.entity.FAEntityRegistry;
import fossilsarcheology.server.entity.StoneTabletEntity;
import fossilsarcheology.server.entity.monster.*;
import fossilsarcheology.server.entity.prehistoric.*;
import fossilsarcheology.server.entity.projectile.AncientJavelinEntity;
import fossilsarcheology.server.entity.projectile.EntityBirdEgg;
import fossilsarcheology.server.entity.projectile.JavelinEntity;
import fossilsarcheology.server.entity.utility.*;
import io.github.fabricators_of_create.porting_lib.event.client.ColorHandlersCallback;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ZombieModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.BlockItemStateProperties;
import net.minecraft.world.level.FoliageColor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import java.util.Locale;

@Environment(EnvType.CLIENT)
public class RenderingHandler {
    private static final Minecraft MINECRAFT = Minecraft.getInstance();

    @SuppressWarnings("deprecation")
    public void onPreInit() {
        registerEntityRenderingHandler(JavelinEntity.class, JavelinRenderer::new);
        registerEntityRenderingHandler(AncientJavelinEntity.class, JavelinRenderer::new);
        registerEntityRenderingHandler(StoneTabletEntity.class, StoneTabletRenderer::new);
        registerEntityRenderingHandler(EntityAnubite.class, RenderAnubite::new);
        registerEntityRenderingHandler(EntitySentryPigman.class, RenderSentryPigman::new);
        registerEntityRenderingHandler(EntityTarSlime.class, RenderTarSlime::new);
        registerEntityRenderingHandler(EntityAnu.class, RenderAnu::new);
        registerEntityRenderingHandler(EntityDinosaurEgg.class, RenderDinoEgg::new);
        registerEntityRenderingHandler(EntityToyBall.class, RenderToyBall::new);
        registerEntityRenderingHandler(EntityToyScratchingPost.class, RenderToyScratchingPost::new);
        registerEntityRenderingHandler(EntityToyTetheredLog.class, RenderToyTetheredLog::new);
        registerEntityRenderingHandler(EntityWorseDebugTest.class, RenderWorseDebugTest::new);

        EntityModelLayerRegistry.registerModelLayer(RenderSentryPigman.LAYER, () -> LayerDefinition.create(ZombieModel.createMesh(new CubeDeformation(0f), 0.5f), 64, 64));
    }

    @SuppressWarnings("deprecation")
    public void onInit() {
        registerEntityRenderingHandler(EntityQuagga.class, ctx -> new RenderQuagga(ctx));

        registerEntityRenderingHandler(EntityAnuStatue.class, ctx -> new RenderAnuStatue(ctx));
        registerEntityRenderingHandler(EntityNautilus.class, ctx -> new RenderFish(new ModelNautilus(), ctx));
        registerEntityRenderingHandler(EntityCoelacanth.class, ctx -> new RenderFish(new ModelCoelacanth(), ctx));
        registerEntityRenderingHandler(EntityAlligatorGar.class, ctx -> new RenderFish(new ModelAlligatorGar(), ctx));
        registerEntityRenderingHandler(EntitySturgeon.class, ctx -> new RenderFish(new ModelSturgeon(), ctx));
        registerEntityRenderingHandler(EntityFailuresaurus.class, ctx -> new RenderFailuresaurus(new ModelFailuresaurus(), ctx));
        registerEntityRenderingHandler(EntityFriendlyPigZombie.class, ctx -> new RenderFriendlyPigZombie(new ModelFriendlyPigZombie(ctx.bakeLayer(ModelLayers.ZOMBIFIED_PIGLIN)), ctx));
        registerEntityRenderingHandler(EntityAnuDead.class, ctx -> new RenderDeadAnu(ctx, new ModelDeadAnu(), 0.3F));
        registerEntityRenderingHandler(EntityBirdEgg.class, RenderBirdEgg::new);
        registerEntityRenderingHandler(EntityTriceratops.class, ctx -> new RenderPrehistoric(ctx, new ModelTriceratops()));
        registerEntityRenderingHandler(EntityVelociraptor.class, ctx -> new RenderPrehistoric(ctx, new ModelVelociraptor()));
        registerEntityRenderingHandler(EntityTyrannosaurus.class, ctx -> new RenderPrehistoric(ctx, new ModelTyrannosaurus()));
        registerEntityRenderingHandler(EntityPteranodon.class, ctx -> new RenderPrehistoric(ctx, new ModelPteranodon()));
        registerEntityRenderingHandler(EntityPlesiosaurus.class, ctx -> new RenderPrehistoric(ctx, new ModelPlesiosaurus()));
        registerEntityRenderingHandler(EntityMosasaurus.class, ctx -> new RenderPrehistoric(ctx, new ModelMosasaurus()));
        registerEntityRenderingHandler(EntityStegosaurus.class, ctx -> new RenderPrehistoric(ctx, new ModelStegosaurus()));
        registerEntityRenderingHandler(EntityDilophosaurus.class, ctx -> new RenderPrehistoric(ctx, new ModelDilophosaurus()));
        registerEntityRenderingHandler(EntitySmilodon.class, ctx -> new RenderPrehistoric(ctx, new ModelSmilodon()));
        registerEntityRenderingHandler(EntityBrachiosaurus.class, ctx -> new RenderPrehistoric(ctx, new ModelBrachiosaurus()));
        registerEntityRenderingHandler(EntityMammoth.class, ctx -> new RenderPrehistoric(ctx, new ModelMammoth()));
        registerEntityRenderingHandler(EntitySpinosaurus.class, ctx -> new RenderPrehistoric(ctx, new ModelSpinosaurus()));
        registerEntityRenderingHandler(EntityCompsognathus.class, ctx -> new RenderPrehistoric(ctx, new ModelCompsognathus()));
        registerEntityRenderingHandler(EntityDodo.class, ctx -> new RenderPrehistoric(ctx, new ModelDodo()));
        registerEntityRenderingHandler(EntityAnkylosaurus.class, ctx -> new RenderPrehistoric(ctx, new ModelAnkylosaurus()));
        registerEntityRenderingHandler(EntityPachycephalosaurus.class, ctx -> new RenderPrehistoric(ctx, new ModelPachycephalosaurus()));
        registerEntityRenderingHandler(EntityDeinonychus.class, ctx -> new RenderPrehistoric(ctx, new ModelDeinonychus()));
        registerEntityRenderingHandler(EntityGallimimus.class, ctx -> new RenderPrehistoric(ctx, new ModelGallimimus()));
        registerEntityRenderingHandler(EntitySarcosuchus.class, ctx -> new RenderPrehistoric(ctx, new ModelSarcosuchus()));
        registerEntityRenderingHandler(EntityAllosaurus.class, ctx -> new RenderPrehistoric(ctx, new ModelAllosaurus()));
        registerEntityRenderingHandler(EntityLiopleurodon.class, ctx -> new RenderPrehistoric(ctx, new ModelLiopleurodon()));
        registerEntityRenderingHandler(EntityElasmotherium.class, ctx -> new RenderPrehistoric(ctx, new ModelElasmotherium()));
        registerEntityRenderingHandler(EntityCeratosaurus.class, ctx -> new RenderPrehistoric(ctx, new ModelCeratosaurus()));
        registerEntityRenderingHandler(EntityConfuciusornis.class, ctx -> new RenderPrehistoric(ctx, new ModelConfuciusornis()));
        registerEntityRenderingHandler(EntityDryosaurus.class, ctx -> new RenderPrehistoric(ctx, new ModelDryosaurus()));
        registerEntityRenderingHandler(EntityTherizinosaurus.class, ctx -> new RenderPrehistoric(ctx, new ModelTherizinosaurus()));
        registerEntityRenderingHandler(EntityParasaurolophus.class, ctx -> new RenderPrehistoric(ctx, new ModelParasaurolophus()));
        registerEntityRenderingHandler(EntityGastornis.class, ctx -> new RenderPrehistoric(ctx, new ModelTerrorBird()));
        registerEntityRenderingHandler(EntityKelenken.class, ctx -> new RenderPrehistoric(ctx, new ModelTerrorBird()));
        registerEntityRenderingHandler(EntityPhorusrhacos.class, ctx -> new RenderPrehistoric(ctx, new ModelTerrorBird()));
        registerEntityRenderingHandler(EntityTitanis.class, ctx -> new RenderPrehistoric(ctx, new ModelTerrorBird()));
        registerEntityRenderingHandler(EntityHenodus.class, ctx -> new RenderPrehistoric(ctx, new ModelHenodus()));
        registerEntityRenderingHandler(EntityIcthyosaurus.class, ctx -> new RenderPrehistoric(ctx, new ModelIcthyosaurus()));
        registerEntityRenderingHandler(EntityMeganeura.class, ctx -> new RenderMeganeura(ctx, new ModelMeganeura()));
        registerEntityRenderingHandler(EntityMegaloceros.class, ctx -> new RenderPrehistoric(ctx, new ModelMegaloceros()));
        registerEntityRenderingHandler(EntityMegalania.class, ctx -> new RenderPrehistoric(ctx, new ModelMegalania()));
        registerEntityRenderingHandler(EntityMegalograptus.class, ctx -> new RenderPrehistoric(ctx, new ModelMegalograptus()));
        registerEntityRenderingHandler(EntityMegalodon.class, ctx -> new RenderPrehistoric(ctx, new ModelMegalodon()));
        registerEntityRenderingHandler(EntityPlatybelodon.class, ctx -> new RenderPrehistoric(ctx, new ModelPlatybelodon()));
        registerEntityRenderingHandler(EntityTiktaalik.class, ctx -> new RenderPrehistoric(ctx, new ModelTiktaalik()));
        registerEntityRenderingHandler(EntityCrassigyrinus.class, ctx -> new RenderPrehistoric(ctx, new ModelCrassigyrinus()));
        registerEntityRenderingHandler(EntityDiplocaulus.class, ctx -> new RenderPrehistoric(ctx, new ModelDiplocaulus()));
        registerEntityRenderingHandler(EntityEdaphosaurus.class, ctx -> new RenderPrehistoric(ctx, new ModelEdaphosaurus()));
        registerEntityRenderingHandler(EntityArthropleura.class, ctx -> new RenderPrehistoric(ctx, new ModelArthropleura()));
        registerEntityRenderingHandler(EntityCitipati.class, ctx -> new RenderPrehistoric(ctx, new ModelCitipati()));
        registerEntityRenderingHandler(EntityDiplodocus.class, ctx -> new RenderPrehistoric(ctx, new ModelDiplodocus()));
        registerEntityRenderingHandler(EntityOrnitholestes.class, ctx -> new RenderPrehistoric(ctx, new ModelOrnitholestes()));
        registerEntityRenderingHandler(EntityDebugTest.class, RenderDebugTest::new);

        this.bindTileEntitySpecialRenderer(TileEntityAnuStatue.class, new TileEntityAnuStatueRender());
        this.bindTileEntitySpecialRenderer(TileEntityAnubiteStatue.class, new TileEntityAnubiteStatueRender());
        this.bindTileEntitySpecialRenderer(TileEntityAncientChest.class, TileEntityAncientChestRender::new);
        this.bindTileEntitySpecialRenderer(TileEntitySarcophagus.class, new TileEntitySarcophagusRender());
        this.bindTileEntitySpecialRenderer(TileEntityFigurine.class, new TileEntityFigurineRender());
        this.bindTileEntitySpecialRenderer(TileEntityAmphora.class, new TileEntityVaseRenderer(new ModelVaseAmphora(), VaseVariant::getAmphoraTexture));
        this.bindTileEntitySpecialRenderer(TileEntityVolute.class, new TileEntityVaseRenderer(new ModelVaseVolute(), VaseVariant::getVoluteTexture));
        this.bindTileEntitySpecialRenderer(TileEntityKylix.class, new TileEntityVaseRenderer(new ModelVaseKylix(), VaseVariant::getKylixTexture));
        this.bindTileEntitySpecialRenderer(TileEntityTimeMachine.class, new TileEntityTimeMachineRender());
        this.bindTileEntitySpecialRenderer(TileEntityCultivate.class, new TileEntityCultivateRender());

        ColorHandlersCallback.BLOCK.register(blockColors -> {
            blockColors.register((state, worldIn, pos, tintIndex) -> worldIn != null && pos != null ? BiomeColors.getAverageFoliageColor(worldIn, pos) : FoliageColor.getDefaultColor(), FABlockRegistry.FERNS);
        });

        ColorHandlersCallback.ITEM.register((itemColors, blockColors) -> {
            itemColors.register((stack, tintIndex) -> {
                BlockItemStateProperties properties = stack.getOrDefault(DataComponents.BLOCK_STATE, BlockItemStateProperties.EMPTY);
                BlockState state = properties.apply(((BlockItem) stack.getItem()).getBlock().defaultBlockState());
                return MINECRAFT.getBlockColors().getColor(state, null, null, tintIndex);
            }, FABlockRegistry.FERNS);
        });

    }

    public void onPostInit() {
    }
    
    public <T extends Entity> void registerEntityRenderingHandler(Class<? extends T> clazz, EntityRendererProvider<T> provider) {
        for (EntityType<? extends Entity> type : FAEntityRegistry.getTypeFromClass(clazz)) {
            EntityRendererRegistry.register(type, (EntityRendererProvider) provider);
        }
    }

    public <T extends BlockEntity> void bindTileEntitySpecialRenderer(Class<? extends T> clazz, BlockEntityRenderer<T> renderer) {
        for (BlockEntityType<? extends T> type : FABlockEntityRegistry.getBlockEntitiesByClass(clazz)) {
            BlockEntityRenderers.register(type, ctx -> renderer);
        }
    }

    public <T extends BlockEntity> void bindTileEntitySpecialRenderer(Class<? extends T> clazz, BlockEntityRendererProvider<T> renderer) {
        for (BlockEntityType<? extends T> type : FABlockEntityRegistry.getBlockEntitiesByClass(clazz)) {
            BlockEntityRenderers.register(type, renderer);
        }
    }

    public void registerItemRenderer(Item item, String path, String type) {
        this.registerItemRenderer(item, 0, path, type);
    }

    public void registerItemRenderer(Item item, int meta, String path, String type) {
        ModelResourceLocation resource = new ModelResourceLocation(ResourceLocation.parse(Revival.MODID + ":" + path.toLowerCase(Locale.ROOT)), type);
        Minecraft.getInstance().getItemRenderer().getItemModelShaper().register(item, resource);
    }

    public void registerBlockRenderer(Block block, int meta, String path, String type) {
        this.registerItemRenderer(Item.byBlock(block), meta, path, type);
    }

    public void registerBlockRenderer(Block block, final String path, final String type) {
        this.registerBlockRenderer(block, 0, path, type);
    }
}
