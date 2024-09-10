package fossilsarcheology.server.fabric;

import io.github.fabricators_of_create.porting_lib.tags.Tags;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OreDictionary {
    private static final Map<String, TagKey<Item>> ITEM_MAP = new HashMap<>();

    static {
        ITEM_MAP.put("listAllfishraw", ConventionalItemTags.RAW_FISHES_FOODS);
        ITEM_MAP.put("listAllfishcooked", ConventionalItemTags.COOKED_FISHES_FOODS);
        ITEM_MAP.put("listAllfruit", ConventionalItemTags.FRUITS_FOODS);
        ITEM_MAP.put("listAllveggie", ConventionalItemTags.VEGETABLES_FOODS);
        ITEM_MAP.put("listAllrootveggie", Tags.Items.CROPS_BEETROOT);
        ITEM_MAP.put("listAllmushroom", Tags.Items.MUSHROOMS);
        ITEM_MAP.put("cropWildcarrots", Tags.Items.CROPS_CARROT);
        ITEM_MAP.put("listAllberry", Tags.Items.FOODS_BERRIES);
        ITEM_MAP.put("treeLeaves", ItemTags.LEAVES);
        ITEM_MAP.put("leaves", ItemTags.LEAVES);
        ITEM_MAP.put("treeSapling", ItemTags.SAPLINGS);
        ITEM_MAP.put("sapling", ItemTags.SAPLINGS);
        ITEM_MAP.put("listAllSeed", Tags.Items.SEEDS);
        ITEM_MAP.put("seeds", Tags.Items.CROPS);
        ITEM_MAP.put("egg", Tags.Items.EGGS);
        ITEM_MAP.put("listAllEgg", Tags.Items.EGGS);
        ITEM_MAP.put("listAllmeatraw", Tags.Items.FOODS_RAW_MEATS);
        ITEM_MAP.put("listAllmeatcooked", Tags.Items.FOODS_COOKED_MEATS);
    }

    public static List<ItemStack> getOres(String dictName) {
        var list = new ArrayList<ItemStack>();

        if (ITEM_MAP.containsKey(dictName)) {
            var tag = ITEM_MAP.get(dictName);

            for (Holder<Item> item : BuiltInRegistries.ITEM.getTagOrEmpty(tag)) {
                if (item.isBound()) {
                    list.add(new ItemStack(item));
                }
            }
        }

        return list;
    }
}
