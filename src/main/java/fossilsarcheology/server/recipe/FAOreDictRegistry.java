package fossilsarcheology.server.recipe;

import com.google.common.collect.HashMultimap;
import com.google.common.collect.Multimap;
import fossilsarcheology.server.block.EnumFossilPlant;
import fossilsarcheology.server.block.FABlockRegistry;
import fossilsarcheology.server.entity.prehistoric.MobType;
import fossilsarcheology.server.entity.prehistoric.PrehistoricEntityType;
import fossilsarcheology.server.item.FAItemRegistry;
import fossilsarcheology.server.item.FossilSeedsItem;
import fossilsarcheology.server.item.components.FAComponents;
import fossilsarcheology.server.item.variant.DinosaurBoneType;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;

public class FAOreDictRegistry {
    public static final Multimap<String, ItemStack> ORE_DICTS = HashMultimap.create();
    public static final Multimap<String, ItemLike> ORE_DICTS_ITEM = HashMultimap.create();

    public static void register() {
        //ORE_DICTS.put("blockWool", new ItemStack(Blocks.WOOL, 1));

        ORE_DICTS.put("plankWood", new ItemStack(FABlockRegistry.ANCIENT_WOOD));
        ORE_DICTS.put("stairWood", new ItemStack(FABlockRegistry.ANCIENT_WOOD_STAIRS));
        ORE_DICTS.put("plankWood", new ItemStack(FABlockRegistry.ANCIENT_WOOD));
        ORE_DICTS.put("stairWood", new ItemStack(FABlockRegistry.ANCIENT_WOOD_STAIRS));

        ORE_DICTS.put("sapling", new ItemStack(FABlockRegistry.PALM_SAPLING));
        ORE_DICTS.put("plankWood", new ItemStack(FABlockRegistry.PALM_PLANKS));
        ORE_DICTS.put("logWood", new ItemStack(FABlockRegistry.PALM_LOG));
        ORE_DICTS.put("treeLeaves", new ItemStack(FABlockRegistry.PALM_LEAVES));
        ORE_DICTS.put("slabWood", new ItemStack(FABlockRegistry.PALM_PLANKS_SINGLESLAB));
        ORE_DICTS.put("stairWood", new ItemStack(FABlockRegistry.PALM_PLANKS_STAIRS));
        ORE_DICTS.put("doorWood", new ItemStack(FAItemRegistry.PALM_DOOR_ITEM));
        ORE_DICTS.put("trapdoorWood", new ItemStack(FABlockRegistry.PALM_TRAPDOOR));
        ORE_DICTS.put("fenceWood", new ItemStack(FABlockRegistry.PALM_FENCE));
        ORE_DICTS.put("fenceGateWood", new ItemStack(FABlockRegistry.PALM_FENCE_GATE));
        ORE_DICTS.put("treeSapling", new ItemStack(FABlockRegistry.PALM_SAPLING));
        ORE_DICTS.put("saplingTree", new ItemStack(FABlockRegistry.PALM_SAPLING));

        ORE_DICTS.put("plankWood", new ItemStack(FABlockRegistry.CALAMITES_PLANKS));
        ORE_DICTS.put("logWood", new ItemStack(FABlockRegistry.CALAMITES_LOG));
        ORE_DICTS.put("treeLeaves", new ItemStack(FABlockRegistry.CALAMITES_LEAVES));
        ORE_DICTS.put("slabWood", new ItemStack(FABlockRegistry.CALAMITES_PLANKS_SINGLESLAB));
        ORE_DICTS.put("stairWood", new ItemStack(FABlockRegistry.CALAMITES_PLANKS_STAIRS));
        ORE_DICTS.put("doorWood", new ItemStack(FAItemRegistry.CALAMITES_DOOR_ITEM));
        ORE_DICTS.put("trapdoorWood", new ItemStack(FABlockRegistry.CALAMITES_TRAPDOOR));
        ORE_DICTS.put("fenceWood", new ItemStack(FABlockRegistry.CALAMITES_FENCE));
        ORE_DICTS.put("fenceGateWood", new ItemStack(FABlockRegistry.CALAMITES_FENCE_GATE));
        ORE_DICTS.put("treeSapling", new ItemStack(FABlockRegistry.CALAMITES_SAPLING));
        ORE_DICTS.put("saplingTree", new ItemStack(FABlockRegistry.CALAMITES_SAPLING));
        ORE_DICTS.put("sapling", new ItemStack(FABlockRegistry.CALAMITES_SAPLING));

        ORE_DICTS.put("plankWood", new ItemStack(FABlockRegistry.CORDAITES_PLANKS));
        ORE_DICTS.put("logWood", new ItemStack(FABlockRegistry.CORDAITES_LOG));
        ORE_DICTS.put("treeLeaves", new ItemStack(FABlockRegistry.CORDAITES_LEAVES));
        ORE_DICTS.put("slabWood", new ItemStack(FABlockRegistry.CORDAITES_PLANKS_SINGLESLAB));
        ORE_DICTS.put("stairWood", new ItemStack(FABlockRegistry.CORDAITES_PLANKS_STAIRS));
        ORE_DICTS.put("doorWood", new ItemStack(FAItemRegistry.CORDAITES_DOOR_ITEM));
        ORE_DICTS.put("trapdoorWood", new ItemStack(FABlockRegistry.CORDAITES_TRAPDOOR));
        ORE_DICTS.put("fenceWood", new ItemStack(FABlockRegistry.CORDAITES_FENCE));
        ORE_DICTS.put("fenceGateWood", new ItemStack(FABlockRegistry.CORDAITES_FENCE_GATE));
        ORE_DICTS.put("treeSapling", new ItemStack(FABlockRegistry.CORDAITES_SAPLING));
        ORE_DICTS.put("saplingTree", new ItemStack(FABlockRegistry.CORDAITES_SAPLING));
        ORE_DICTS.put("sapling", new ItemStack(FABlockRegistry.CORDAITES_SAPLING));

        ORE_DICTS.put("plankWood", new ItemStack(FABlockRegistry.SIGILLARIA_PLANKS));
        ORE_DICTS.put("logWood", new ItemStack(FABlockRegistry.SIGILLARIA_LOG));
        ORE_DICTS.put("treeLeaves", new ItemStack(FABlockRegistry.SIGILLARIA_LEAVES));
        ORE_DICTS.put("slabWood", new ItemStack(FABlockRegistry.SIGILLARIA_PLANKS_SINGLESLAB));
        ORE_DICTS.put("stairWood", new ItemStack(FABlockRegistry.SIGILLARIA_PLANKS_STAIRS));
        ORE_DICTS.put("doorWood", new ItemStack(FAItemRegistry.SIGILLARIA_DOOR_ITEM));
        ORE_DICTS.put("trapdoorWood", new ItemStack(FABlockRegistry.SIGILLARIA_TRAPDOOR));
        ORE_DICTS.put("fenceWood", new ItemStack(FABlockRegistry.SIGILLARIA_FENCE));
        ORE_DICTS.put("fenceGateWood", new ItemStack(FABlockRegistry.SIGILLARIA_FENCE_GATE));
        ORE_DICTS.put("treeSapling", new ItemStack(FABlockRegistry.SIGILLARIA_SAPLING));
        ORE_DICTS.put("saplingTree", new ItemStack(FABlockRegistry.SIGILLARIA_SAPLING));
        ORE_DICTS.put("sapling", new ItemStack(FABlockRegistry.SIGILLARIA_SAPLING));

        ORE_DICTS.put("oreFossil", new ItemStack(FABlockRegistry.FOSSIL));
        ORE_DICTS.put("oreAmber", new ItemStack(FABlockRegistry.AMBER_ORE));
        ORE_DICTS.put("stoneBasalt", new ItemStack(FABlockRegistry.VOLCANIC_ROCK));
        ORE_DICTS.put("stoneBasaltBricks", new ItemStack(FABlockRegistry.VOLCANIC_BRICK));
        ORE_DICTS.put("blockGlass", new ItemStack(FABlockRegistry.STRONG_GLASS));
        ORE_DICTS.put("glass", new ItemStack(FABlockRegistry.STRONG_GLASS));
        ORE_DICTS.put("blockGlassColorless", new ItemStack(FABlockRegistry.STRONG_GLASS));
        ORE_DICTS.put("blockGlass", new ItemStack(FABlockRegistry.ANCIENT_GLASS));
        ORE_DICTS.put("glass", new ItemStack(FABlockRegistry.ANCIENT_GLASS));
        ORE_DICTS.put("dustAsh", new ItemStack(FABlockRegistry.VOLCANIC_ASH));
        ORE_DICTS.put("blockAsh", new ItemStack(FABlockRegistry.VOLCANIC_ASH));
        ORE_DICTS.put("blockTar", new ItemStack(FABlockRegistry.TAR));
        ORE_DICTS.put("skull", new ItemStack(FABlockRegistry.SKULL_BLOCK));
        ORE_DICTS.put("denseSand", new ItemStack(FABlockRegistry.DENSE_SAND));
        ORE_DICTS.put("skullLantern", new ItemStack(FABlockRegistry.SKULL_LANTERN));
        ORE_DICTS.put("stoneAncient", new ItemStack(FABlockRegistry.ANCIENT_STONE));
        ORE_DICTS.put("stoneAncientBrick", new ItemStack(FABlockRegistry.ANCIENT_STONE_BRICK));
        ORE_DICTS.put("stone", new ItemStack(FABlockRegistry.ANCIENT_STONE));
        ORE_DICTS.put("stoneBrick", new ItemStack(FABlockRegistry.ANCIENT_STONE_BRICK));

        ORE_DICTS.put("artifact", new ItemStack(FAItemRegistry.RELIC_SCRAP));
        ORE_DICTS.put("fossil", new ItemStack(FAItemRegistry.BIOFOSSIL));
        ORE_DICTS.put("gemScarab", new ItemStack(FAItemRegistry.SCARAB_GEM));
        ORE_DICTS.put("gemScarabBlue", new ItemStack(FAItemRegistry.AQUATIC_SCARAB_GEM));
        ORE_DICTS.put("gemAmber", new ItemStack(FAItemRegistry.AMBER));
        ORE_DICTS.put("gemDominicanAmber", new ItemStack(FAItemRegistry.DOMINICAN_AMBER));
        ORE_DICTS.put("dinosaurClaw", createItemStack(FAItemRegistry.UNIQUE_ITEM, 1, DataComponentPatch.builder()
            .set(FAComponents.BONE_TYPE, DinosaurBoneType.values()[1])
            .build()));
        ORE_DICTS.put("dinosaurClaw", createItemStack(FAItemRegistry.UNIQUE_ITEM, 1, DataComponentPatch.builder()
            .set(FAComponents.BONE_TYPE, DinosaurBoneType.values()[8])
            .build()));
        ORE_DICTS.put("dinosaurClaw", createItemStack(FAItemRegistry.UNIQUE_ITEM, 1, DataComponentPatch.builder()
            .set(FAComponents.BONE_TYPE, DinosaurBoneType.values()[11])
            .build()));
        ORE_DICTS.put("dinosaurClaw", createItemStack(FAItemRegistry.UNIQUE_ITEM, 1, DataComponentPatch.builder()
            .set(FAComponents.BONE_TYPE, DinosaurBoneType.values()[14])
            .build()));
        ORE_DICTS.put("dinosaurClaw", createItemStack(FAItemRegistry.UNIQUE_ITEM, 1, DataComponentPatch.builder()
            .set(FAComponents.BONE_TYPE, DinosaurBoneType.values()[15])
            .build()));
        for (EnumFossilPlant plant : EnumFossilPlant.values()) {
            var patch = DataComponentPatch.builder()
                .set(FAComponents.FOSSIL_PLANT, plant)
                .build();
            ORE_DICTS.put("listAllseed", createItemStack(FAItemRegistry.SEED, 1, patch));
            ORE_DICTS.put("seeds", createItemStack(FAItemRegistry.SEED, 1, patch));
            ORE_DICTS.put("flowerSeed", createItemStack(FAItemRegistry.SEED, 1, patch));
        }
        ORE_DICTS.put("listAllseed", new ItemStack(FAItemRegistry.FERN_SEED));
        ORE_DICTS.put("seeds", new ItemStack(FAItemRegistry.FERN_SEED));
        ORE_DICTS.put("sporeFern", new ItemStack(FAItemRegistry.FERN_SEED));
        ORE_DICTS.put("materialRotten", new ItemStack(FAItemRegistry.FAILURESAURUS_FLESH));
        ORE_DICTS.put("slimeball", new ItemStack(FAItemRegistry.FAILURESAURUS_FLESH));
        ORE_DICTS.put("tar", new ItemStack(FAItemRegistry.TARDROP));
        ORE_DICTS.put("slimeball", new ItemStack(FAItemRegistry.TARDROP));
        //ORE_DICTS.put("tarBucket", new ItemStack(FAItemRegistry.TAR_BUCKET));
        //ORE_DICTS.put("bucketTar", new ItemStack(FAItemRegistry.TAR_BUCKET));
        ORE_DICTS.put("dinosaurSkull", new ItemStack(FAItemRegistry.SKULL, 1));
        ORE_DICTS.put("dinosaurLegBone", new ItemStack(FAItemRegistry.LEG_BONE, 1));
        ORE_DICTS.put("dinosaurFoot", new ItemStack(FAItemRegistry.FOOT, 1));
        ORE_DICTS.put("dinosaurArmBone", new ItemStack(FAItemRegistry.ARM_BONE, 1));
        ORE_DICTS.put("dinosaurVertebrae", new ItemStack(FAItemRegistry.VERTEBRAE, 1));
        ORE_DICTS.put("dinosaurRibCage", new ItemStack(FAItemRegistry.RIBCAGE, 1));

        ORE_DICTS.put("record", new ItemStack(FAItemRegistry.FOSSIL_RECORD_BONES));
        ORE_DICTS.put("record", new ItemStack(FAItemRegistry.FOSSIL_RECORD_NANO_ANU));
        ORE_DICTS.put("record", new ItemStack(FAItemRegistry.FOSSIL_RECORD_NANO_DISCOVERING));
        ORE_DICTS.put("record", new ItemStack(FAItemRegistry.FOSSIL_RECORD_NANO_SCARAB));

        for (PrehistoricEntityType prehistoric : PrehistoricEntityType.values()) {
            if (prehistoric.eggItem != null) {
                ORE_DICTS_ITEM.put("listAllegg", prehistoric.eggItem);
                ORE_DICTS_ITEM.put("objectEgg", prehistoric.eggItem);
                ORE_DICTS_ITEM.put("bakingEgg", prehistoric.eggItem);
                ORE_DICTS_ITEM.put("egg", prehistoric.eggItem);
                ORE_DICTS_ITEM.put("eggCookable", prehistoric.eggItem);
                ORE_DICTS_ITEM.put("ingredientEgg", prehistoric.eggItem);
                ORE_DICTS_ITEM.put("foodSimpleEgg", prehistoric.eggItem);
                if (prehistoric.mobType == MobType.FISH) {
                    ORE_DICTS_ITEM.put("foodRoe", prehistoric.eggItem);
                    ORE_DICTS_ITEM.put("foodCaviar", prehistoric.eggItem);
                }
            }
            if (prehistoric.birdEggItem != null ) {
                ORE_DICTS_ITEM.put("listAllegg", prehistoric.birdEggItem);
                ORE_DICTS_ITEM.put("objectEgg", prehistoric.birdEggItem);
                ORE_DICTS_ITEM.put("bakingEgg", prehistoric.birdEggItem);
                ORE_DICTS_ITEM.put("egg", prehistoric.birdEggItem);
                ORE_DICTS_ITEM.put("eggCookable", prehistoric.birdEggItem);
                ORE_DICTS_ITEM.put("ingredientEgg", prehistoric.birdEggItem);
                ORE_DICTS_ITEM.put("foodSimpleEgg", prehistoric.birdEggItem);
            }
            if (prehistoric.bestBirdEggItem != null) {
                ORE_DICTS_ITEM.put("listAllegg", prehistoric.bestBirdEggItem);
                ORE_DICTS_ITEM.put("objectEgg", prehistoric.bestBirdEggItem);
                ORE_DICTS_ITEM.put("bakingEgg", prehistoric.bestBirdEggItem);
                ORE_DICTS_ITEM.put("egg", prehistoric.bestBirdEggItem);
                ORE_DICTS_ITEM.put("eggCookable", prehistoric.bestBirdEggItem);
                ORE_DICTS_ITEM.put("ingredientEgg", prehistoric.bestBirdEggItem);
                ORE_DICTS_ITEM.put("foodSimpleEgg", prehistoric.bestBirdEggItem);
            }
            if (prehistoric.foodItem != null) {
                ORE_DICTS_ITEM.put("listAllmeatraw", prehistoric.foodItem);
                ORE_DICTS_ITEM.put("foodMeat", prehistoric.foodItem);
                ORE_DICTS_ITEM.put("meatRaw", prehistoric.foodItem);
                ORE_DICTS_ITEM.put("listAllMeat", prehistoric.foodItem);
                ORE_DICTS_ITEM.put("allFlesh", prehistoric.foodItem);
            }
            if (prehistoric.cookedFoodItem != null) {
                ORE_DICTS_ITEM.put("listAllmeatcooked", prehistoric.cookedFoodItem);
                ORE_DICTS_ITEM.put("foodMeat", prehistoric.cookedFoodItem);
                ORE_DICTS_ITEM.put("foodCooked", prehistoric.cookedFoodItem);
            }
        }
        ORE_DICTS_ITEM.put("foodCalamariraw", PrehistoricEntityType.NAUTILUS.fishItem);
        ORE_DICTS_ITEM.put("foodCalamaricooked", FAItemRegistry.SJL);
    }

    private static ItemStack createItemStack(ItemLike item, int count, DataComponentPatch patch) {
        var stack = new ItemStack(item, count);
        stack.applyComponents(patch);

        return stack;
    }
}
