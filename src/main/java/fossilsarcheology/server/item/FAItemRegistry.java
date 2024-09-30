package fossilsarcheology.server.item;

import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.Multimap;
import fossilsarcheology.Revival;
import fossilsarcheology.client.sound.FASoundRegistry;
import fossilsarcheology.server.block.FABlockRegistry;
import fossilsarcheology.server.block.FAFluidRegistry;
import fossilsarcheology.server.fabric.GameRegistry;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.*;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

public class FAItemRegistry {
    private static final Map<Item, String> ITEM_ID_MAP = new HashMap<>();
    private static final Multimap<CreativeModeTab, ItemLike> TAB_MAP = ArrayListMultimap.create();
    private static final Multimap<CreativeModeTab, ItemStack> TAB_STACK_MAP = ArrayListMultimap.create();
    private static final Multimap<CreativeModeTab, Supplier<ItemStack>> TAB_SUPPLIER_MAP = ArrayListMultimap.create();

    public static final List<Item> ITEMS = new ArrayList<>();

    public static final Tier TOOTH_DAGGER_MATERIAL = new CustomTier(BlockTags.INCORRECT_FOR_DIAMOND_TOOL, 3, 250, 70.0F, 1.5F, 25);
    public static final Tier ICED_MEAT_MATERIAL = new CustomTier(BlockTags.INCORRECT_FOR_STONE_TOOL, 1, 2, 1.0F, 3.5F, 10);

    public static final BioFossilItem BIOFOSSIL = new BioFossilItem(false);
    public static final BioFossilItem TAR_FOSSIL = new BioFossilItem(true);
    public static final BasicItem DINOPEDIA = new BasicItem("dinopedia");
    public static final BasicItem FAILURESAURUS_FLESH = new BasicItem("failuresaurus_flesh");
    public static final BasicItem BIO_GOO = new BasicItem("bio_goo");
    public static final BasicItem AMBER = new BasicItem("amber");
    public static final BasicItem DOMINICAN_AMBER = new BasicItem("dominican_amber");
    public static final BasicItem CHICKEN_ESSENCE = new BasicItem("chicken_essence");
    public static final BasicItem STUNTED_ESSENCE = new BasicItem("stunted_essence");
    public static final BasicItem SCARAB_GEM = new BasicItem("scarab_gem");
    public static final BasicItem AQUATIC_SCARAB_GEM = new BasicItem("aquatic_scarab_gem");
    public static final Tier SCARAB_MATERIAL = new CustomTier(BlockTags.INCORRECT_FOR_DIAMOND_TOOL,3, 1861, 8.0F, 4.0F, 25, SCARAB_GEM);
    public static final BasicAxeItem SCARAB_AXE = new BasicAxeItem(SCARAB_MATERIAL, "scarab_axe");
    public static final BasicPickaxeItem SCARAB_PICKAXE = new BasicPickaxeItem(SCARAB_MATERIAL, "scarab_pickaxe");
    public static final BasicSwordItem SCARAB_SWORD = new BasicSwordItem(SCARAB_MATERIAL, "scarab_sword");
    public static final BasicHoeItem SCARAB_HOE = new BasicHoeItem(SCARAB_MATERIAL, "scarab_hoe");
    public static final BasicShovelItem SCARAB_SHOVEL = new BasicShovelItem(SCARAB_MATERIAL, "scarab_shovel");

    public static final ArmorMaterial ANCIENT_HELMET_MATERIAL = registerArmor(new ArmorMaterial(Map.of(
        ArmorItem.Type.HELMET, 2,
        ArmorItem.Type.CHESTPLATE, 6,
        ArmorItem.Type.LEGGINGS, 5,
        ArmorItem.Type.BOOTS, 2
    ), 9,
        SoundEvents.ARMOR_EQUIP_IRON,
        () -> Ingredient.of(SCARAB_GEM),
        List.of(new ArmorMaterial.Layer(ResourceLocation.fromNamespaceAndPath("fossil", "ancient"), "", false)),
        15f, 0f
    ), "ancient");
    public static final ArmorMaterial BONE = registerArmor(new ArmorMaterial(Map.of(
        ArmorItem.Type.HELMET, 2,
        ArmorItem.Type.CHESTPLATE, 6,
        ArmorItem.Type.LEGGINGS, 7,
        ArmorItem.Type.BOOTS, 2
    ), 15,
        SoundEvents.ARMOR_EQUIP_CHAIN,
        () -> Ingredient.of(Items.BONE),
        List.of(new ArmorMaterial.Layer(ResourceLocation.fromNamespaceAndPath("fossil", "bone"), "", false)),
        25f, 0f
    ), "bone");

    public static final BasicArmorItem SKULL_HELMET = new BasicArmorItem(BONE, 0, EquipmentSlot.HEAD, "skull_helmet");
    public static final BasicArmorItem RIBCAGE_CHESTPLATE = new BasicArmorItem(BONE, 1, EquipmentSlot.CHEST, "skull_chestplate");
    public static final BasicArmorItem SHIN_LEGGINGS = new BasicArmorItem(BONE, 2, EquipmentSlot.LEGS, "shin_leggings");
    public static final BasicArmorItem FEET_BOOTS = new BasicArmorItem(BONE, 3, EquipmentSlot.FEET, "feet_boots");
    public static final BasicItem ANCIENT_KEY = new BasicItem("ancient_key");
    public static final BasicItem ANCIENT_CLOCK = new BasicItem("ancient_clock");
    public static final BasicItem SHELL = new BasicItem("shell");
    public static final BasicFoodItem SJL = new BasicFoodItem(8, 2, false, "sjl");
    public static final BasicItem MAGIC_CONCH = new BasicItem("magic_conch");
    public static final BasicFoodItem RAW_CHICKEN_SOUP = new BasicFoodItem(4, 2, false, "raw_chicken_soup");
    public static final BasicFoodItem COOKED_CHICKEN_SOUP = new BasicFoodItem(8, 2, false, "cooked_chicken_soup");
    public static final BasicFoodItem COOKED_EGG = new BasicFoodItem(4, 2, false, "cooked_egg");
    public static final BasicItem RELIC_SCRAP = new BasicItem("relic_scrap");
    public static final BasicItem POTTERY_SHARD = new BasicItem("pottery_shard");
    public static final BasicItem PLANT_FOSSIL = new BasicItem("plant_fossil");
    public static final BasicItem SKULL_STICK = new BasicItem("skull_stick");
    public static final BasicSwordItem TOOTH_DAGGER = new BasicSwordItem(TOOTH_DAGGER_MATERIAL, "tooth_dagger");
    public static final StoneTabletItem STONE_TABLET = new StoneTabletItem();
    public static final WhipItem WHIP = new WhipItem();
    public static final ToyBallItem TOY_BALL = new ToyBallItem();
    public static final ToyScratchingPost TOY_SCRATCHING_POST = new ToyScratchingPost();
    public static final ToyTetheredLog TOY_TETHERED_LOG = new ToyTetheredLog();
    public static final JavelinItem WOODEN_JAVELIN = new JavelinItem(Tiers.WOOD, "wooden_javelin", false);
    public static final JavelinItem STONE_JAVELIN = new JavelinItem(Tiers.STONE, "stone_javelin", false);
    public static final JavelinItem IRON_JAVELIN = new JavelinItem(Tiers.IRON, "iron_javelin", false);
    public static final JavelinItem GOLD_JAVELIN = new JavelinItem(Tiers.GOLD, "gold_javelin", false);
    public static final JavelinItem DIAMOND_JAVELIN = new JavelinItem(Tiers.DIAMOND, "diamond_javelin", false);
    public static final JavelinItem ANCIENT_JAVELIN = new JavelinItem(null, "ancient_javelin", true);
    public static final BasicItem BROKEN_SWORD = new BasicItem("broken_sword");
    public static final BasicItem BROKEN_HELMET = new BasicItem("broken_helmet");
    public static final AncientSwordItem ANCIENT_SWORD = new AncientSwordItem();
    public static final AncientHelmetItem ANCIENT_HELMET = new AncientHelmetItem();
    public static final BasicSwordItem ICED_MEAT = new ItemFrozenMeat();
    public static final FossilSeedsItem FOSSIL_SEED = new FossilSeedsItem(true);
    public static final BasicItem FOSSIL_SEED_FERN = new BasicItem("fossil_seed_fern");
    public static final BasicItem PALAE_SAPLING_FOSSIL = new BasicItem("fossil_sapling_palae");
    public static final BasicItem CALAMITES_SAPLING_FOSSIL = new BasicItem("fossil_sapling_calamites");
    public static final BasicItem SIGILLARIA_SAPLING_FOSSIL = new BasicItem("fossil_sapling_sigillaria");
    public static final BasicItem CORDAITES_SAPLING_FOSSIL = new BasicItem("fossil_sapling_cordaites");
    public static final FossilSeedsItem SEED = new FossilSeedsItem(false);
    public static final FernSeedItem FERN_SEED = new FernSeedItem();
    @GameRegistry.ObjectHolder("tar_bucket")
    public static final Item TAR_BUCKET = new BucketItem(FAFluidRegistry.TAR_FLUID, new Item.Properties());
    public static final BasicItem TARDROP = new BasicItem("tardrop");
    public static final FossilRecordItem FOSSIL_RECORD_BONES = new FossilRecordItem("record_bones_desc", FASoundRegistry.BONES_JUKEBOX, "record_bones");
    public static final FossilRecordItem FOSSIL_RECORD_NANO_ANU = new FossilRecordItem("music.anu", FASoundRegistry.ANU_JUKEBOX, "record_anu");
    public static final FossilRecordItem FOSSIL_RECORD_NANO_SCARAB = new FossilRecordItem("music.scarab", FASoundRegistry.SCARAB_JUKEBOX, "record_scarab");
    public static final FossilRecordItem FOSSIL_RECORD_NANO_DISCOVERING = new FossilRecordItem("music.discovery", FASoundRegistry.DISCOVER_JUKEBOX, "record_discovering");
    public static final DinosaurBoneItem LEG_BONE = new DinosaurBoneItem("leg_bone");
    public static final DinosaurBoneItem UNIQUE_ITEM = new DinosaurBoneItem("unique_item");
    public static final DinosaurBoneItem FOOT = new DinosaurBoneItem("foot");
    public static final DinosaurBoneItem SKULL = new DinosaurBoneItem("skull");
    public static final DinosaurBoneItem ARM_BONE = new DinosaurBoneItem("arm_bone");
    public static final DinosaurBoneItem RIBCAGE = new DinosaurBoneItem("ribcage");
    public static final DinosaurBoneItem VERTEBRAE = new DinosaurBoneItem("vertebrae");
    public static final ItemFossilDoor PALM_DOOR_ITEM = new ItemFossilDoor(FABlockRegistry.PALM_DOOR, "palm_door_item");
    public static final ItemFossilDoor CALAMITES_DOOR_ITEM = new ItemFossilDoor(FABlockRegistry.CALAMITES_DOOR, "calamites_door_item");
    public static final ItemFossilDoor SIGILLARIA_DOOR_ITEM = new ItemFossilDoor(FABlockRegistry.SIGILLARIA_DOOR, "sigillaria_door_item");
    public static final ItemFossilDoor CORDAITES_DOOR_ITEM = new ItemFossilDoor(FABlockRegistry.CORDAITES_DOOR, "cordaites_door_item");
    public static final HiddenItem PINKERTON = new HiddenItem();

    public static void setItemId(ItemLike item, String path) {
        if (item instanceof Block)
            return;

        ITEM_ID_MAP.put(item.asItem(), path);
    }

    public static void addItemToCreativeTab(ItemStack item, CreativeModeTab tab) {
        TAB_STACK_MAP.put(tab, item);
    }

    public static void addItemToCreativeTab(Supplier<ItemStack> item, CreativeModeTab tab) {
        TAB_SUPPLIER_MAP.put(tab, item);
    }

    public static void addItemToCreativeTab(ItemLike item, CreativeModeTab tab) {
        TAB_MAP.put(tab, item);
    }

    public static Item registerItem(Item item) {
        String name = ITEM_ID_MAP.get(item);
        if (name == null)
            throw new IllegalStateException("Failed to get ID for item " + item + "!");

        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(Revival.MODID, name), item);

        ITEMS.add(item);
        return item;
    }

    public static Item registerItem(Item item, String registryName) {
        var id = ResourceLocation.fromNamespaceAndPath(Revival.MODID, registryName);

        if (BuiltInRegistries.ITEM.containsKey(id)) {
            var original = BuiltInRegistries.ITEM.get(id);

            Revival.LOGGER.warn("Registry ID {} is already registered! Values: {}, {} (is equal: {})", id, original.getClass(), item.getClass(), original.equals(item));
            return original;
        }

        Registry.register(BuiltInRegistries.ITEM, id, item);
        ITEMS.add(item);
        return item;
    }

    public static ArmorMaterial registerArmor(ArmorMaterial material, String id) {
        return Registry.register(BuiltInRegistries.ARMOR_MATERIAL, ResourceLocation.fromNamespaceAndPath(Revival.MODID, id), material);
    }

    static {
        ItemGroupEvents.MODIFY_ENTRIES_ALL.register((group, entries) -> {
            if (TAB_MAP.containsKey(group)) {
                for (ItemLike item : TAB_MAP.get(group)) {
                    entries.accept(item);
                }

                entries.accept(TAR_BUCKET);
            }

            if (TAB_STACK_MAP.containsKey(group)) {
                for (ItemStack item : TAB_STACK_MAP.get(group)) {
                    entries.accept(item);
                }
            }

            if (TAB_SUPPLIER_MAP.containsKey(group)) {
                for (Supplier<ItemStack> supplier : TAB_SUPPLIER_MAP.get(group)) {
                    entries.accept(supplier.get());
                }
            }
        });
    }
}
