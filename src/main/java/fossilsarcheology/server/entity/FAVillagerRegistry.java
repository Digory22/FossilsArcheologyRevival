package fossilsarcheology.server.entity;

import com.google.common.collect.ImmutableSet;
import dev.architectury.registry.level.entity.trade.TradeRegistry;
import fossilsarcheology.Revival;
import fossilsarcheology.mixin.PoiTypesAccessor;
import fossilsarcheology.server.block.FABlockRegistry;
import fossilsarcheology.server.block.FigurineBlock;
import fossilsarcheology.server.item.FAItemRegistry;
import fossilsarcheology.server.item.enchantment.FAEnchantmentRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ai.village.poi.PoiType;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.entity.npc.VillagerTrades;
import net.minecraft.world.item.EnchantedBookItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.BlockItemStateProperties;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentInstance;
import net.minecraft.world.item.trading.ItemCost;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public class FAVillagerRegistry {
    public static final ResourceKey<PoiType> ARCHEOLOGIST_POI = registerPoi("archeology_workbench", FABlockRegistry.WORKTABLE_IDLE, FABlockRegistry.WORKTABLE_ACTIVE);
    public static final ResourceKey<PoiType> PALAEONTOLOGIST_POI = registerPoi("palaeontology_sifter", FABlockRegistry.SIFTER_IDLE, FABlockRegistry.SIFTER_ACTIVE, FABlockRegistry.ANALYZER, FABlockRegistry.ANALYZER_ACTIVE);

    // not a villager POI, but it's best to put it here, so...
    public static final ResourceKey<PoiType> FEEDER_ONLY_POI = registerPoiWithTicketsAndRange("feeder_only", 5, 3, FABlockRegistry.FEEDER);
    public static final ResourceKey<PoiType> FEEDER_AND_LEAVES_POI = registerPoiWithTicketsAndRange("feeder_leaves", 5, 3, Blocks.OAK_LEAVES, Blocks.ACACIA_LEAVES, Blocks.AZALEA_LEAVES, Blocks.DARK_OAK_LEAVES, Blocks.BIRCH_LEAVES, Blocks.CHERRY_LEAVES, Blocks.FLOWERING_AZALEA_LEAVES, Blocks.JUNGLE_LEAVES, Blocks.MANGROVE_LEAVES, Blocks.SPRUCE_LEAVES, FABlockRegistry.SIGILLARIA_LEAVES, FABlockRegistry.PALM_LEAVES, FABlockRegistry.CORDAITES_LEAVES, FABlockRegistry.CALAMITES_LEAVES);

    private static ResourceKey<PoiType> registerPoi(String id, Block... blocks) {
        return registerPoiWithTicketsAndRange(id, 1, 1, blocks);
    }

    private static ResourceKey<PoiType> registerPoiWithTicketsAndRange(String id, int maxTickets, int validRange, Block... blocks) {
        var loc = Revival.id(id);
        Set<BlockState> states = new HashSet<>();

        for (Block block : blocks) {
            states.addAll(block.getStateDefinition().getPossibleStates());
        }

        var key = ResourceKey.create(Registries.POINT_OF_INTEREST_TYPE, loc);

        Registry.register(BuiltInRegistries.POINT_OF_INTEREST_TYPE, key, new PoiType(states, maxTickets, validRange));

        var holder = BuiltInRegistries.POINT_OF_INTEREST_TYPE.getHolderOrThrow(key);
        PoiTypesAccessor.callRegisterBlockStates(holder, states); // why isn't this noted anywhere?

        return key;
    }

    public static final VillagerProfession ARCHEOLOGIST_PROFESSION = register("archeologist", ARCHEOLOGIST_POI);
    public static final VillagerProfession PALAEONTOLOGIST_PROFESSION = register("palaeontologist", PALAEONTOLOGIST_POI);

    private static VillagerProfession register(String id, ResourceKey<PoiType> poi) {
        return Registry.register(BuiltInRegistries.VILLAGER_PROFESSION, Revival.id(id), new VillagerProfession(id, holder -> holder.is(poi), holder -> holder.is(poi), ImmutableSet.of(), ImmutableSet.of(), SoundEvents.VILLAGER_WORK_WEAPONSMITH));
    }
    
    private record PriceInfo(int min, int max) {}
    
    private static VillagerTrades.ItemListing forEmeralds(ItemLike item, PriceInfo info) {
        return new VillagerTrades.ItemsForEmeralds(item.asItem(), info.min, 1, 12, 2, (float) info.max / (float) info.min);
    }

    private static VillagerTrades.ItemListing forEmeralds(ItemStack item, PriceInfo info) {
        return new VillagerTrades.ItemsForEmeralds(item, info.min, 1, 12, 2, (float) info.max / (float) info.min);
    }
    
    private static VillagerTrades.ItemListing emeraldForItems(ItemLike item, PriceInfo info) {
        return new VillagerTrades.EmeraldForItems(item.asItem(), info.min, 1, 1);
    }

    private static VillagerTrades.ItemListing itemsAndEmeralds(ItemLike item, PriceInfo info, ItemLike result, PriceInfo resultItem) {
        return new VillagerTrades.ItemsAndEmeraldsToItems(item, info.min, 1, result.asItem(), resultItem.min, 16, 1, 0.0f);
    }

    public static void register() {
        TradeRegistry.registerVillagerTrade(ARCHEOLOGIST_PROFESSION, 1, forEmeralds(FAItemRegistry.RELIC_SCRAP, new PriceInfo(1, 6)));
        TradeRegistry.registerVillagerTrade(ARCHEOLOGIST_PROFESSION, 1, emeraldForItems(FAItemRegistry.POTTERY_SHARD, new PriceInfo(1, 3)));
        TradeRegistry.registerVillagerTrade(ARCHEOLOGIST_PROFESSION, 1, forEmeralds(Item.byBlock(FABlockRegistry.WORKTABLE_IDLE), new PriceInfo(1, 3)));

        TradeRegistry.registerVillagerTrade(ARCHEOLOGIST_PROFESSION, 2, forEmeralds(FAItemRegistry.STONE_TABLET, new PriceInfo(1, 8)));
        TradeRegistry.registerVillagerTrade(ARCHEOLOGIST_PROFESSION, 2, forEmeralds(Items.BOOK, new PriceInfo(2, 4)));
        TradeRegistry.registerVillagerTrade(ARCHEOLOGIST_PROFESSION, 3, forEmeralds(FAItemRegistry.WOODEN_JAVELIN, new PriceInfo(1, 1)));

        TradeRegistry.registerVillagerTrade(ARCHEOLOGIST_PROFESSION, 3, forEmeralds(FAItemRegistry.BROKEN_SWORD, new PriceInfo(1, 8)));
        TradeRegistry.registerVillagerTrade(ARCHEOLOGIST_PROFESSION, 3, forEmeralds(FAItemRegistry.BROKEN_HELMET, new PriceInfo(1, 8)));
        TradeRegistry.registerVillagerTrade(ARCHEOLOGIST_PROFESSION, 3, forEmeralds(FAItemRegistry.STONE_JAVELIN, new PriceInfo(1, 2)));
        TradeRegistry.registerVillagerTrade(ARCHEOLOGIST_PROFESSION, 3, forEmeralds(Item.byBlock(FABlockRegistry.VOLUTE_VASE), new PriceInfo(1, 2)));
        TradeRegistry.registerVillagerTrade(ARCHEOLOGIST_PROFESSION, 3, forEmeralds(Item.byBlock(FABlockRegistry.AMPHORA_VASE), new PriceInfo(1, 3)));

        TradeRegistry.registerVillagerTrade(ARCHEOLOGIST_PROFESSION, 4, forEmeralds(Item.byBlock(FABlockRegistry.KYLIX_VASE), new PriceInfo(1, 3)));
        TradeRegistry.registerVillagerTrade(ARCHEOLOGIST_PROFESSION, 4, forEmeralds(Item.byBlock(FABlockRegistry.FIGURINE), new PriceInfo(1, 6)));
        TradeRegistry.registerVillagerTrade(ARCHEOLOGIST_PROFESSION, 4, forEmeralds(Item.byBlock(FABlockRegistry.ANCIENT_GLASS), new PriceInfo(2, 6)));
        TradeRegistry.registerVillagerTrade(ARCHEOLOGIST_PROFESSION, 4, forEmeralds(Item.byBlock(FABlockRegistry.ANCIENT_WOOD), new PriceInfo(2, 20)));

        TradeRegistry.registerVillagerTrade(ARCHEOLOGIST_PROFESSION, 5, new ListEnchantedBookForEmeralds(FAEnchantmentRegistry.ENCHANTMENT_ARCHEOLOGY, new PriceInfo(1, 10)));
        TradeRegistry.registerVillagerTrade(ARCHEOLOGIST_PROFESSION, 5, itemsAndEmeralds(FAItemRegistry.BROKEN_HELMET, new PriceInfo(1, 1), FAItemRegistry.ANCIENT_HELMET, new PriceInfo(1, 1)));
        TradeRegistry.registerVillagerTrade(ARCHEOLOGIST_PROFESSION, 5, itemsAndEmeralds(FAItemRegistry.BROKEN_SWORD, new PriceInfo(1, 1), FAItemRegistry.ANCIENT_SWORD, new PriceInfo(1, 1)));
        TradeRegistry.registerVillagerTrade(ARCHEOLOGIST_PROFESSION, 5, forEmeralds(Item.byBlock(FABlockRegistry.ANCIENT_STONE), new PriceInfo(2, 20)));
        TradeRegistry.registerVillagerTrade(ARCHEOLOGIST_PROFESSION, 5, forEmeralds(new ItemStack(FABlockRegistry.FIGURINE.asItem().builtInRegistryHolder(), 1, DataComponentPatch.builder()
            .set(DataComponents.BLOCK_STATE, new BlockItemStateProperties(new HashMap<>())
                .with(FigurineBlock.VARIANT, FigurineBlock.EnumType.FIGURINE_MYSTERIOUS))
            .build()), new PriceInfo(1, 19)));
        
        TradeRegistry.registerVillagerTrade(PALAEONTOLOGIST_PROFESSION, 1, forEmeralds(FAItemRegistry.BIOFOSSIL, new PriceInfo(1, 2)));
        TradeRegistry.registerVillagerTrade(PALAEONTOLOGIST_PROFESSION, 1, emeraldForItems(Item.byBlock(FABlockRegistry.SKULL_BLOCK), new PriceInfo(1, 3)));
        TradeRegistry.registerVillagerTrade(PALAEONTOLOGIST_PROFESSION, 1, emeraldForItems(Items.BONE, new PriceInfo(1, 17)));

        TradeRegistry.registerVillagerTrade(PALAEONTOLOGIST_PROFESSION, 2, forEmeralds(FAItemRegistry.TARDROP, new PriceInfo(1, 2)));
        TradeRegistry.registerVillagerTrade(PALAEONTOLOGIST_PROFESSION, 2, forEmeralds(FAItemRegistry.PLANT_FOSSIL, new PriceInfo(1, 3)));

        TradeRegistry.registerVillagerTrade(PALAEONTOLOGIST_PROFESSION, 3, forEmeralds(FAItemRegistry.ICED_MEAT, new PriceInfo(1, 6)));
        TradeRegistry.registerVillagerTrade(PALAEONTOLOGIST_PROFESSION, 3, forEmeralds(FAItemRegistry.TAR_FOSSIL, new PriceInfo(1, 4)));

        TradeRegistry.registerVillagerTrade(PALAEONTOLOGIST_PROFESSION, 4, forEmeralds(FAItemRegistry.CHICKEN_ESSENCE, new PriceInfo(1, 2)));
        TradeRegistry.registerVillagerTrade(PALAEONTOLOGIST_PROFESSION, 4, forEmeralds(FAItemRegistry.FAILURESAURUS_FLESH, new PriceInfo(1, 10)));
        TradeRegistry.registerVillagerTrade(PALAEONTOLOGIST_PROFESSION, 4, forEmeralds(Item.byBlock(FABlockRegistry.PERMAFROST), new PriceInfo(1, 3)));

        TradeRegistry.registerVillagerTrade(PALAEONTOLOGIST_PROFESSION, 5, forEmeralds(FAItemRegistry.SKULL_HELMET, new PriceInfo(1, 5)));
        TradeRegistry.registerVillagerTrade(PALAEONTOLOGIST_PROFESSION, 5, forEmeralds(FAItemRegistry.RIBCAGE_CHESTPLATE, new PriceInfo(1, 6)));
        TradeRegistry.registerVillagerTrade(PALAEONTOLOGIST_PROFESSION, 5, forEmeralds(FAItemRegistry.SHIN_LEGGINGS, new PriceInfo(1, 4)));
        TradeRegistry.registerVillagerTrade(PALAEONTOLOGIST_PROFESSION, 5, forEmeralds(FAItemRegistry.FEET_BOOTS, new PriceInfo(1, 3)));
        TradeRegistry.registerVillagerTrade(PALAEONTOLOGIST_PROFESSION, 5, new ListEnchantedBookForEmeralds(FAEnchantmentRegistry.ENCHANTMENT_PALEONTOLOGY, new PriceInfo(1, 10)));

        //MapGenStructureIO.registerStructureComponent(VillageComponentArcheologistHouse.class, "archeologist_house");
        //VillagerRegistry.instance().registerVillageCreationHandler(new VillageArcheologistHouseCreator());

        //MapGenStructureIO.registerStructureComponent(VillageComponentPaleontologistHouse.class, "paleontologist_house");
        //VillagerRegistry.instance().registerVillageCreationHandler(new VillagePaleontologistHouseCreator());
    }

    public static class ListEnchantedBookForEmeralds implements VillagerTrades.ItemListing {
        public ItemStack enchantedItemStack;
        public PriceInfo priceInfo;
        private ResourceKey<Enchantment> enchantment;

        public ListEnchantedBookForEmeralds(ResourceKey<Enchantment> enchant, PriceInfo p_i45814_2_) {
            this.enchantedItemStack = new ItemStack(Items.ENCHANTED_BOOK);
            this.priceInfo = p_i45814_2_;
            this.enchantment = enchant;
        }

        @Nullable
        @Override
        public MerchantOffer getOffer(Entity trader, RandomSource random) {
            var price = random.nextInt(this.priceInfo.min, this.priceInfo.max);

            ItemStack soldBook = EnchantedBookItem.createForEnchantment(new EnchantmentInstance(trader.level().registryAccess().registryOrThrow(Registries.ENCHANTMENT).getHolderOrThrow(enchantment), 1 + random.nextInt(2)));
            return new MerchantOffer(new ItemCost(Items.EMERALD, price), soldBook, 12, 1, 0);
        }
    }
}
