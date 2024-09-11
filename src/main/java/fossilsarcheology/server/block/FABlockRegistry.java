package fossilsarcheology.server.block;

import fossilsarcheology.Revival;
import fossilsarcheology.server.fabric.GameRegistry;
import fossilsarcheology.server.recipe.FARecipeRegistry;
import net.fabricmc.fabric.api.event.registry.DynamicRegistrySetupCallback;
import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.properties.BlockSetType;

import java.util.ArrayList;
import java.util.List;

public class FABlockRegistry {
    public static final List<Block> BLOCKS = new ArrayList<>();

    public static final BlockSetType PALM_SET = new BlockSetType("palm");
    public static final BlockSetType SIGILLARIA_SET = new BlockSetType("sigillaria");
    public static final BlockSetType CALAMITES_SET = new BlockSetType("calamites");
    public static final BlockSetType CORDAITES_SET = new BlockSetType("cordaites");

    @GameRegistry.ObjectHolder(Revival.MODID + ":fossil")
    public static final FossilBlock FOSSIL = new FossilBlock();
    @GameRegistry.ObjectHolder(Revival.MODID + ":amber_ore")
    public static final AmberOreBlock AMBER_ORE = new AmberOreBlock();
    @GameRegistry.ObjectHolder(Revival.MODID + ":skull")
    public static final SkullBlock SKULL_BLOCK = new SkullBlock(false);
    @GameRegistry.ObjectHolder(Revival.MODID + ":skull_lantern")
    public static final SkullBlock SKULL_LANTERN = new SkullBlock(true);
    @GameRegistry.ObjectHolder(Revival.MODID + ":culture_vat_idle")
    public static final CultivateBlock CULTIVATE_IDLE = new CultivateBlock(false);
    @GameRegistry.ObjectHolder(Revival.MODID + ":culture_vat_active")
    public static final CultivateBlock CULTIVATE_ACTIVEE = new CultivateBlock(true);
    @GameRegistry.ObjectHolder(Revival.MODID + ":worktable_idle")
    public static final WorktableBlock WORKTABLE_IDLE = new WorktableBlock(false);
    @GameRegistry.ObjectHolder(Revival.MODID + ":worktable_active")
    public static final WorktableBlock WORKTABLE_ACTIVE = new WorktableBlock(true);
    @GameRegistry.ObjectHolder(Revival.MODID + ":sifter_idle")
    public static final SifterBlock SIFTER_IDLE = new SifterBlock(false);
    @GameRegistry.ObjectHolder(Revival.MODID + ":sifter_active")
    public static final SifterBlock SIFTER_ACTIVE = new SifterBlock(true);
    @GameRegistry.ObjectHolder(Revival.MODID + ":analyzer_idle")
    public static final AnalyzerBlock ANALYZER = new AnalyzerBlock(false);
    @GameRegistry.ObjectHolder(Revival.MODID + ":analyzer_active")
    public static final AnalyzerBlock ANALYZER_ACTIVE = new AnalyzerBlock(true);
    @GameRegistry.ObjectHolder(Revival.MODID + ":bubble_machine")
    public static final BubbleBlowerBlock BUBBLE_MACHINE = new BubbleBlowerBlock();
    @GameRegistry.ObjectHolder(Revival.MODID + ":feeder")
    public static final FeederBlock FEEDER = new FeederBlock();
    @GameRegistry.ObjectHolder(Revival.MODID + ":permafrost")
    public static final PermafrostBlock PERMAFROST = new PermafrostBlock();
    @GameRegistry.ObjectHolder(Revival.MODID + ":iced_stone")
    public static final IcedStoneBlock ICED_STONE = new IcedStoneBlock();
    @GameRegistry.ObjectHolder(Revival.MODID + ":dense_sand")
    public static final DenseSandBlock DENSE_SAND = new DenseSandBlock();
    @GameRegistry.ObjectHolder(Revival.MODID + ":strong_glass")
    public static final StrongGlassBlock STRONG_GLASS = new StrongGlassBlock();
    @GameRegistry.ObjectHolder(Revival.MODID + ":ancient_glass")
    public static final AncientGlassBlock ANCIENT_GLASS = new AncientGlassBlock();
    @GameRegistry.ObjectHolder(Revival.MODID + ":slime_trail")
    public static final SlimeTrailBlock SLIME_TRAIL = new SlimeTrailBlock();
    @GameRegistry.ObjectHolder(Revival.MODID + ":ancient_stone")
    public static final AncientStoneBlock ANCIENT_STONE = new AncientStoneBlock();
    @GameRegistry.ObjectHolder(Revival.MODID + ":ancient_stone_bricks")
    public static final AncientStonebrickBlock ANCIENT_STONE_BRICK = new AncientStonebrickBlock();
    @GameRegistry.ObjectHolder(Revival.MODID + ":ancient_stone_stairs")
    public static final FossilStairsBlock ANCIENT_STONE_STAIRS = new FossilStairsBlock(ANCIENT_STONE.defaultBlockState(), "ancient_stone_stairs");
    @GameRegistry.ObjectHolder(Revival.MODID + ":ancient_stone_slab")
    public static final FossilSlabBlock ANCIENT_STONE_SINGLESLAB = new AncientStoneSlabBlock.Half("ancient_stone_slab", 1.7F, 7.5F, SoundType.STONE);
    //@GameRegistry.ObjectHolder(Revival.MODID + ":ancient_stone_double_slab")
    //public static final FossilSlabBlock ANCIENT_STONE_DOUBLESLAB = new AncientStoneSlabBlock.Double("ancient_stone_slab", 1.7F, 7.5F, SoundType.STONE);
    @GameRegistry.ObjectHolder(Revival.MODID + ":volcanic_ash")
    public static final VolcanicAshBlock VOLCANIC_ASH = new VolcanicAshBlock("ash");
    @GameRegistry.ObjectHolder(Revival.MODID + ":volcanic_brick")
    public static final VolcanicAshBlock VOLCANIC_BRICK = new VolcanicAshBlock("brick");
    @GameRegistry.ObjectHolder(Revival.MODID + ":volcanic_rock")
    public static final VolcanicAshBlock VOLCANIC_ROCK = new VolcanicAshBlock("rock");
    @GameRegistry.ObjectHolder(Revival.MODID + ":volcanic_stairs")
    public static final FossilStairsBlock VOLCANIC_STAIRS = new FossilStairsBlock(VOLCANIC_BRICK.defaultBlockState(), "volcanic_stairs");
    //@GameRegistry.ObjectHolder(Revival.MODID + ":volcanic_double_slab")
    //public static final FossilSlabBlock VOLCANIC_DOUBLESLAB = new VolcanicSlabBlock.Double("volcanic_slab", 1.4F, 7.5F, SoundType.STONE);
    @GameRegistry.ObjectHolder(Revival.MODID + ":volcanic_slab")
    public static final FossilSlabBlock VOLCANIC_SINGLESLAB = new VolcanicSlabBlock.Half("volcanic_slab", 1.4F, 7.5F, SoundType.STONE);
    @GameRegistry.ObjectHolder(Revival.MODID + ":anu_portal")
    public static final AnuPortalBlock ANU_PORTAL = new AnuPortalBlock();
    @GameRegistry.ObjectHolder(Revival.MODID + ":anu_statue")
    public static final AnuStatueBlock ANU_STATUE = new AnuStatueBlock();
    @GameRegistry.ObjectHolder(Revival.MODID + ":home_portal")
    public static final HomePortalBlock HOME_PORTAL = new HomePortalBlock();
    @GameRegistry.ObjectHolder(Revival.MODID + ":anubite_statue")
    public static final AnubiteStatueBlock ANUBITE_STATUE = new AnubiteStatueBlock();
    @GameRegistry.ObjectHolder(Revival.MODID + ":ancient_chest")
    public static final AncientChestBlock ANCIENT_CHEST = new AncientChestBlock();
    @GameRegistry.ObjectHolder(Revival.MODID + ":sarcophagus")
    public static final SarcophagusBlock SARCOPHAGUS = new SarcophagusBlock();
    @GameRegistry.ObjectHolder(Revival.MODID + ":figurine")
    public static final FigurineBlock FIGURINE = new FigurineBlock();
    @GameRegistry.ObjectHolder(Revival.MODID + ":amphora_vase")
    public static final AmphoraVaseBlock AMPHORA_VASE = new AmphoraVaseBlock();
    @GameRegistry.ObjectHolder(Revival.MODID + ":kylix_vase")
    public static final KylixVaseBlock KYLIX_VASE = new KylixVaseBlock();
    @GameRegistry.ObjectHolder(Revival.MODID + ":volute_vase")
    public static final VoluteVaseBlock VOLUTE_VASE = new VoluteVaseBlock();
    @GameRegistry.ObjectHolder(Revival.MODID + ":time_machine")
    public static final TimeMachineBlock TIME_MACHINE = new TimeMachineBlock();
    @GameRegistry.ObjectHolder(Revival.MODID + ":drum")
    public static final DrumBlock DRUM = new DrumBlock();
    @GameRegistry.ObjectHolder(Revival.MODID + ":tar")
    public static final TarBlock TAR = new TarBlock();
    @GameRegistry.ObjectHolder(Revival.MODID + ":obsidian_spikes")
    public static final ObsidianSpikesBlock OBSIDIAN_SPIKES = new ObsidianSpikesBlock();

    @GameRegistry.ObjectHolder(Revival.MODID + ":palm_sapling")
    public static final FossilSaplingBlock PALM_SAPLING = new FossilSaplingBlock("palm_sapling");
    @GameRegistry.ObjectHolder(Revival.MODID + ":palm_log")
    public static final FossilLogBlock PALM_LOG = new FossilLogBlock("palm_log");
    @GameRegistry.ObjectHolder(Revival.MODID + ":palm_wood")
    public static final FossilLogBlock PALM_WOOD = new FossilLogBlock("palm_wood");
    @GameRegistry.ObjectHolder(Revival.MODID + ":palm_leaves")
    public static final FossilLeavesBlock PALM_LEAVES = new FossilLeavesBlock("palm_leaves", PALM_SAPLING);
    @GameRegistry.ObjectHolder(Revival.MODID + ":palm_planks")
    public static final FossilPlanksBlock PALM_PLANKS = new FossilPlanksBlock("palm_planks");
//    @GameRegistry.ObjectHolder(Revival.MODID + ":palm_planks_double_slab")
    //public static final FossilSlabBlock PALM_PLANKS_DOUBLESLAB = new FossilPlanksSlabBlock.Double(PALM_PLANKS, "palm_planks_double_slab", 1.4F, 7.5F, SoundType.WOOD);
    @GameRegistry.ObjectHolder(Revival.MODID + ":palm_planks_slab")
    public static final FossilSlabBlock PALM_PLANKS_SINGLESLAB = new FossilPlanksSlabBlock.Half(PALM_PLANKS, "palm_planks_slab", 1.4F, 7.5F, SoundType.WOOD);
    @GameRegistry.ObjectHolder(Revival.MODID + ":palm_planks_stairs")
    public static final FossilStairsBlock PALM_PLANKS_STAIRS = new FossilStairsBlock(PALM_PLANKS.defaultBlockState(), "palm_planks_stairs");
    @GameRegistry.ObjectHolder(Revival.MODID + ":palm_fence")
    public static final FossilFenceBlock PALM_FENCE = new FossilFenceBlock(PALM_PLANKS.defaultBlockState(), "palm_fence");
    @GameRegistry.ObjectHolder(Revival.MODID + ":palm_fence_gate")
    public static final FossilFenceGateBlock PALM_FENCE_GATE = new FossilFenceGateBlock("palm_fence_gate");
    @GameRegistry.ObjectHolder(Revival.MODID + ":palm_door")
    public static final FossilDoorBlock PALM_DOOR = new FossilDoorBlock(PALM_SET, PALM_PLANKS.defaultBlockState(), "palm_door");
    @GameRegistry.ObjectHolder(Revival.MODID + ":palm_trapdoor")
    public static final FossilTrapdoorBlock PALM_TRAPDOOR = new FossilTrapdoorBlock(PALM_SET, PALM_PLANKS.defaultBlockState(), "palm_trapdoor");

    @GameRegistry.ObjectHolder(Revival.MODID + ":calamites_sapling")
    public static final FossilSaplingBlock CALAMITES_SAPLING = new FossilSaplingBlock("calamites_sapling");
    @GameRegistry.ObjectHolder(Revival.MODID + ":calamites_log")
    public static final FossilLogBlock CALAMITES_LOG = new FossilLogBlock("calamites_log");
    @GameRegistry.ObjectHolder(Revival.MODID + ":calamites_leaves")
    public static final FossilLeavesBlock CALAMITES_LEAVES = new FossilLeavesBlock("calamites_leaves", CALAMITES_SAPLING);
    @GameRegistry.ObjectHolder(Revival.MODID + ":calamites_planks")
    public static final FossilPlanksBlock CALAMITES_PLANKS = new FossilPlanksBlock("calamites_planks");
    //@GameRegistry.ObjectHolder(Revival.MODID + ":calamites_planks_double_slab")
    //public static final FossilSlabBlock CALAMITES_PLANKS_DOUBLESLAB = new FossilPlanksSlabBlock.Double(CALAMITES_PLANKS, "calamites_planks_double_slab", 1.4F, 7.5F, SoundType.WOOD);
    @GameRegistry.ObjectHolder(Revival.MODID + ":calamites_planks_slab")
    public static final FossilSlabBlock CALAMITES_PLANKS_SINGLESLAB = new FossilPlanksSlabBlock.Half(CALAMITES_PLANKS, "calamites_planks_slab", 1.4F, 7.5F, SoundType.WOOD);
    @GameRegistry.ObjectHolder(Revival.MODID + ":calamites_planks_stairs")
    public static final FossilStairsBlock CALAMITES_PLANKS_STAIRS = new FossilStairsBlock(CALAMITES_PLANKS.defaultBlockState(), "calamites_planks_stairs");
    @GameRegistry.ObjectHolder(Revival.MODID + ":calamites_fence")
    public static final FossilFenceBlock CALAMITES_FENCE = new FossilFenceBlock(CALAMITES_PLANKS.defaultBlockState(), "calamites_fence");
    @GameRegistry.ObjectHolder(Revival.MODID + ":calamites_fence_gate")
    public static final FossilFenceGateBlock CALAMITES_FENCE_GATE = new FossilFenceGateBlock("calamites_fence_gate");
    @GameRegistry.ObjectHolder(Revival.MODID + ":calamites_door")
    public static final FossilDoorBlock CALAMITES_DOOR = new FossilDoorBlock(CALAMITES_SET, CALAMITES_PLANKS.defaultBlockState(), "calamites_door");
    @GameRegistry.ObjectHolder(Revival.MODID + ":calamites_trapdoor")
    public static final FossilTrapdoorBlock CALAMITES_TRAPDOOR = new FossilTrapdoorBlock(CALAMITES_SET, CALAMITES_PLANKS.defaultBlockState(), "calamites_trapdoor");

    @GameRegistry.ObjectHolder(Revival.MODID + ":sigillaria_sapling")
    public static final FossilSaplingBlock SIGILLARIA_SAPLING = new FossilSaplingBlock("sigillaria_sapling");
    @GameRegistry.ObjectHolder(Revival.MODID + ":sigillaria_log")
    public static final FossilLogBlock SIGILLARIA_LOG = new FossilLogBlock("sigillaria_log");
    @GameRegistry.ObjectHolder(Revival.MODID + ":sigillaria_leaves")
    public static final FossilLeavesBlock SIGILLARIA_LEAVES = new FossilLeavesBlock("sigillaria_leaves", SIGILLARIA_SAPLING);
    @GameRegistry.ObjectHolder(Revival.MODID + ":sigillaria_planks")
    public static final FossilPlanksBlock SIGILLARIA_PLANKS = new FossilPlanksBlock("sigillaria_planks");
    //@GameRegistry.ObjectHolder(Revival.MODID + ":sigillaria_planks_double_slab")
    //public static final FossilSlabBlock SIGILLARIA_PLANKS_DOUBLESLAB = new FossilPlanksSlabBlock.Double(SIGILLARIA_PLANKS, "sigillaria_planks_double_slab", 1.4F, 7.5F, SoundType.WOOD);
    @GameRegistry.ObjectHolder(Revival.MODID + ":sigillaria_planks_slab")
    public static final FossilSlabBlock SIGILLARIA_PLANKS_SINGLESLAB = new FossilPlanksSlabBlock.Half(SIGILLARIA_PLANKS, "sigillaria_planks_slab", 1.4F, 7.5F, SoundType.WOOD);
    @GameRegistry.ObjectHolder(Revival.MODID + ":sigillaria_stairs")
    public static final FossilStairsBlock SIGILLARIA_PLANKS_STAIRS = new FossilStairsBlock(SIGILLARIA_PLANKS.defaultBlockState(), "sigillaria_stairs");
    @GameRegistry.ObjectHolder(Revival.MODID + ":sigillaria_fence")
    public static final FossilFenceBlock SIGILLARIA_FENCE = new FossilFenceBlock(SIGILLARIA_PLANKS.defaultBlockState(), "sigillaria_fence");
    @GameRegistry.ObjectHolder(Revival.MODID + ":sigillaria_fence_gate")
    public static final FossilFenceGateBlock SIGILLARIA_FENCE_GATE = new FossilFenceGateBlock("sigillaria_fence_gate");
    @GameRegistry.ObjectHolder(Revival.MODID + ":sigillaria_door")
    public static final FossilDoorBlock SIGILLARIA_DOOR = new FossilDoorBlock(SIGILLARIA_SET, SIGILLARIA_PLANKS.defaultBlockState(), "sigillaria_door");
    @GameRegistry.ObjectHolder(Revival.MODID + ":sigillaria_trapdoor")
    public static final FossilTrapdoorBlock SIGILLARIA_TRAPDOOR = new FossilTrapdoorBlock(SIGILLARIA_SET, SIGILLARIA_PLANKS.defaultBlockState(), "sigillaria_trapdoor");

    @GameRegistry.ObjectHolder(Revival.MODID + ":cordaites_sapling")
    public static final FossilSaplingBlock CORDAITES_SAPLING = new FossilSaplingBlock("cordaites_sapling");
    @GameRegistry.ObjectHolder(Revival.MODID + ":cordaites_log")
    public static final FossilLogBlock CORDAITES_LOG = new FossilLogBlock("cordaites_log");
    @GameRegistry.ObjectHolder(Revival.MODID + ":cordaites_leaves")
    public static final FossilLeavesBlock CORDAITES_LEAVES = new FossilLeavesBlock("cordaites_leaves", CORDAITES_SAPLING);
    @GameRegistry.ObjectHolder(Revival.MODID + ":cordaites_planks")
    public static final FossilPlanksBlock CORDAITES_PLANKS = new FossilPlanksBlock("cordaites_planks");
    //@GameRegistry.ObjectHolder(Revival.MODID + ":cordaites_planks_double_slab")
    //public static final FossilSlabBlock CORDAITES_PLANKS_DOUBLESLAB = new FossilPlanksSlabBlock.Double(CORDAITES_PLANKS, "cordaites_planks_slab", 1.4F, 7.5F, SoundType.WOOD);
    @GameRegistry.ObjectHolder(Revival.MODID + ":cordaites_planks_slab")
    public static final FossilSlabBlock CORDAITES_PLANKS_SINGLESLAB = new FossilPlanksSlabBlock.Half(CORDAITES_PLANKS, "cordaites_planks_slab", 1.4F, 7.5F, SoundType.WOOD);
    @GameRegistry.ObjectHolder(Revival.MODID + ":cordaites_planks_stairs")
    public static final FossilStairsBlock CORDAITES_PLANKS_STAIRS = new FossilStairsBlock(CORDAITES_PLANKS.defaultBlockState(), "cordaites_planks_stairs");
    @GameRegistry.ObjectHolder(Revival.MODID + ":cordaites_fence")
    public static final FossilFenceBlock CORDAITES_FENCE = new FossilFenceBlock(CORDAITES_PLANKS.defaultBlockState(), "cordaites_fence");
    @GameRegistry.ObjectHolder(Revival.MODID + ":cordaites_fence_gate")
    public static final FossilFenceGateBlock CORDAITES_FENCE_GATE = new FossilFenceGateBlock("cordaites_fence_gate");
    @GameRegistry.ObjectHolder(Revival.MODID + ":cordaites_door")
    public static final FossilDoorBlock CORDAITES_DOOR = new FossilDoorBlock(CORDAITES_SET, CORDAITES_PLANKS.defaultBlockState(), "cordaites_door");
    @GameRegistry.ObjectHolder(Revival.MODID + ":cordaites_trapdoor")
    public static final FossilTrapdoorBlock CORDAITES_TRAPDOOR = new FossilTrapdoorBlock(CORDAITES_SET, CORDAITES_PLANKS.defaultBlockState(), "cordaites_trapdoor");

    @GameRegistry.ObjectHolder(Revival.MODID + ":ancient_wood")
    public static final AncientWoodBlock ANCIENT_WOOD = new AncientWoodBlock();
    @GameRegistry.ObjectHolder(Revival.MODID + ":ancient_wood_pillar")
    public static final AncientWoodPillarBlock ANCIENT_WOOD_PILLAR = new AncientWoodPillarBlock();
    @GameRegistry.ObjectHolder(Revival.MODID + ":ancient_wood_plate")
    public static final AncientWoodPlateBlock ANCIENT_WOOD_PLATE = new AncientWoodPlateBlock();
    @GameRegistry.ObjectHolder(Revival.MODID + ":ancient_wood_stairs")
    public static final FossilStairsBlock ANCIENT_WOOD_STAIRS = new FossilStairsBlock(ANCIENT_WOOD.defaultBlockState(), "ancient_wood_stairs");
    @GameRegistry.ObjectHolder(Revival.MODID + ":ancient_wood_slab")
    public static final FossilSlabBlock ANCIENT_WOOD_SINGLESLAB = new AncientWoodSlabBlock.Half("ancient_wood_slab", 1.4F, 7.5F, SoundType.WOOD);
    @GameRegistry.ObjectHolder(Revival.MODID + ":ferns")
    public static final FernsBlock FERNS = new FernsBlock();
    @GameRegistry.ObjectHolder(Revival.MODID + ":dillhoffia")
    public static final ShortFlowerBlock DILLHOFFIA_FLOWER = new ShortFlowerBlock("dillhoffia_flower");
    @GameRegistry.ObjectHolder(Revival.MODID + ":sarracenia")
    public static final TallFlowerBlock SARRACENIA_FLOWER = new TallFlowerBlock("sarracenia");
    @GameRegistry.ObjectHolder(Revival.MODID + ":cephalotaxus")
    public static final ShortFlowerBlock CEPHALOTAXUS_FLOWER = new ShortFlowerBlock("cephalotaxus");
    @GameRegistry.ObjectHolder(Revival.MODID + ":licopodiophyta")
    public static final ShortFlowerBlock LICOPODIOPHYTA_FLOWER = new ShortFlowerBlock("licopodiophyta");
    @GameRegistry.ObjectHolder(Revival.MODID + ":foozia")
    public static final TallFlowerBlock FOOZIA_FLOWER = new TallFlowerBlock("foozia");
    @GameRegistry.ObjectHolder(Revival.MODID + ":zamites")
    public static final ShortFlowerBlock ZAMITES_FLOWER = new ShortFlowerBlock("zamites");
    @GameRegistry.ObjectHolder(Revival.MODID + ":bennettitales_small")
    public static final ShortFlowerBlock BENNETTITALES_SMALL_FLOWER = new ShortFlowerBlock("bennettitales_small");
    @GameRegistry.ObjectHolder(Revival.MODID + ":bennettitales_large")
    public static final TallFlowerBlock BENNETTITALES_LARGE_FLOWER = new TallFlowerBlock("bennettitales_large");
    @GameRegistry.ObjectHolder(Revival.MODID + ":welwitschia")
    public static final ShortFlowerBlock WELWITSCHIA_FLOWER = new ShortFlowerBlock("welwitschia");
    @GameRegistry.ObjectHolder(Revival.MODID + ":horsetail_small")
    public static final ShortFlowerBlock HORSETAIL_SMALL_FLOWER = new ShortFlowerBlock("horsetail_small");
    @GameRegistry.ObjectHolder(Revival.MODID + ":horsetail_large")
    public static final TallFlowerBlock HORSETAIL_LARGE_FLOWER = new TallFlowerBlock("horsetail_large");
    @GameRegistry.ObjectHolder(Revival.MODID + ":mutant_plant")
    public static final TallFlowerBlock MUTANT_FLOWER = new TallFlowerBlock("mutant_plant");
    @GameRegistry.ObjectHolder(Revival.MODID + ":tempskya")
    public static final FourTallFlowerBlock TEMPSKYA_FLOWER = new FourTallFlowerBlock("tempskya");
    @GameRegistry.ObjectHolder(Revival.MODID + ":vaccinium")
    public static final ShortFlowerBlock VACCINIUM_FLOWER = new ShortFlowerBlock("vaccinium");
    @GameRegistry.ObjectHolder(Revival.MODID + ":osmunda")
    public static final ShortFlowerBlock OSMUNDA_FLOWER = new ShortFlowerBlock("osmunda");
    @GameRegistry.ObjectHolder(Revival.MODID + ":crataegus")
    public static final TallFlowerBlock CRATAEGUS_FLOWER = new TallFlowerBlock("crataegus");
    @GameRegistry.ObjectHolder(Revival.MODID + ":florissantia")
    public static final ShortFlowerBlock FLORISSANTIA_FLOWER = new ShortFlowerBlock("florissantia");
    @GameRegistry.ObjectHolder(Revival.MODID + ":ependra")
    public static final ShortFlowerBlock EPENDRA_FLOWER = new ShortFlowerBlock("ependra");
    @GameRegistry.ObjectHolder(Revival.MODID + ":duisbergia")
    public static final TallFlowerBlock DUISBERGIA_FLOWER = new TallFlowerBlock("duisbergia");
    @GameRegistry.ObjectHolder(Revival.MODID + ":dipteris")
    public static final TallFlowerBlock DIPTERIS_FLOWER = new TallFlowerBlock("dipteris");
    @GameRegistry.ObjectHolder(Revival.MODID + ":dictyophyllum")
    public static final ShortFlowerBlock DICTYOPHYLLUM_FLOWER = new ShortFlowerBlock("dictyophyllum");
    @GameRegistry.ObjectHolder(Revival.MODID + ":sagenopteris")
    public static final ShortFlowerBlock SAGENOPTERIS_FLOWER = new ShortFlowerBlock("sagenopteris");
    @GameRegistry.ObjectHolder(Revival.MODID + ":cyathea")
    public static final FourTallFlowerBlock CYATHEA_FLOWER = new FourTallFlowerBlock("cyathea");
    @GameRegistry.ObjectHolder(Revival.MODID + ":fake_obsidian")
    public static final FakeObsidianBlock FAKE_OBSIDIAN = new FakeObsidianBlock();


    public static void init() {
        registerAll();

        DynamicRegistrySetupCallback.EVENT.register(view -> {
            FARecipeRegistry.banners(view.asDynamicRegistryManager());
        });
        FARecipeRegistry.blocks();
        FlammableBlockRegistry.getDefaultInstance().add(PALM_LOG, 5, 5);
        FlammableBlockRegistry.getDefaultInstance().add(PALM_SAPLING, 15, 15);
        FlammableBlockRegistry.getDefaultInstance().add(PALM_LEAVES, 30, 60);
        FlammableBlockRegistry.getDefaultInstance().add(TAR, 300, 5);
        FlammableBlockRegistry.getDefaultInstance().add(PALM_PLANKS, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(PALM_PLANKS_SINGLESLAB, 5, 20);
        //FlammableBlockRegistry.getDefaultInstance().add(PALM_PLANKS_DOUBLESLAB, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(PALM_PLANKS_STAIRS, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(PALM_FENCE, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(PALM_FENCE_GATE, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(CALAMITES_LOG, 5, 5);
        FlammableBlockRegistry.getDefaultInstance().add(CALAMITES_SAPLING, 15, 15);
        FlammableBlockRegistry.getDefaultInstance().add(CALAMITES_LEAVES, 30, 60);
        FlammableBlockRegistry.getDefaultInstance().add(CALAMITES_PLANKS, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(CALAMITES_PLANKS_SINGLESLAB, 5, 20);
        //FlammableBlockRegistry.getDefaultInstance().add(CALAMITES_PLANKS_DOUBLESLAB, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(CALAMITES_PLANKS_STAIRS, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(CALAMITES_FENCE, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(CALAMITES_FENCE_GATE, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(SIGILLARIA_LOG, 5, 5);
        FlammableBlockRegistry.getDefaultInstance().add(SIGILLARIA_SAPLING, 15, 15);
        FlammableBlockRegistry.getDefaultInstance().add(SIGILLARIA_LEAVES, 30, 60);
        FlammableBlockRegistry.getDefaultInstance().add(SIGILLARIA_PLANKS, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(SIGILLARIA_PLANKS_SINGLESLAB, 5, 20);
        //FlammableBlockRegistry.getDefaultInstance().add(SIGILLARIA_PLANKS_DOUBLESLAB, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(SIGILLARIA_PLANKS_STAIRS, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(SIGILLARIA_FENCE, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(SIGILLARIA_FENCE_GATE, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(CORDAITES_LOG, 5, 5);
        FlammableBlockRegistry.getDefaultInstance().add(CORDAITES_SAPLING, 15, 15);
        FlammableBlockRegistry.getDefaultInstance().add(CORDAITES_LEAVES, 30, 60);
        FlammableBlockRegistry.getDefaultInstance().add(CORDAITES_PLANKS, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(CORDAITES_PLANKS_SINGLESLAB, 5, 20);
        //FlammableBlockRegistry.getDefaultInstance().add(CORDAITES_PLANKS_DOUBLESLAB, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(CORDAITES_PLANKS_STAIRS, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(CORDAITES_FENCE, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(CORDAITES_FENCE_GATE, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(ANCIENT_WOOD, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(ANCIENT_WOOD_PILLAR, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(ANCIENT_WOOD_SINGLESLAB, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(ANCIENT_STONE_STAIRS, 5, 20);

    }

    public static void registerAll() {
        /*for (Field field : FABlockRegistry.class.getDeclaredFields()) {
            var annotation = field.getAnnotationsByType(GameRegistry.ObjectHolder.class);
            for (GameRegistry.ObjectHolder holder : annotation) {
                var location = ResourceLocation.parse(holder.value());

                try {
                    registerBlock(location, (Block) field.get(null));
                } catch (IllegalAccessException e) {
                    throw new RuntimeException(e);
                }
            }
        }*/
    }


    public static void registerBlock(ResourceLocation location, Block block) {
        BLOCKS.add(Registry.register(BuiltInRegistries.BLOCK, location, block));
    }
}
