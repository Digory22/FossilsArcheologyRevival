package fossilsarcheology.datagen;

import fossilsarcheology.server.entity.prehistoric.PrehistoricEntityType;
import fossilsarcheology.server.item.FAItemRegistry;
import io.github.fabricators_of_create.porting_lib.tags.Tags;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

import java.util.concurrent.CompletableFuture;

public class FAItemTagProvider extends FabricTagProvider.ItemTagProvider {
    public FAItemTagProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> completableFuture) {
        super(output, completableFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider wrapperLookup) {
        var rawMeat = this.tag(ConventionalItemTags.RAW_MEAT_FOODS);
        var cookedMeat = this.tag(ConventionalItemTags.COOKED_MEAT_FOODS);
        var eggs = this.tag(Tags.Items.EGGS);

        for (PrehistoricEntityType prehistoricType : PrehistoricEntityType.values()) {
            if (prehistoricType.foodItem != null) {
                rawMeat.add(BuiltInRegistries.ITEM.getResourceKey(prehistoricType.foodItem).orElseThrow());
            }

            if (prehistoricType.cookedFoodItem != null) {
                cookedMeat.add(BuiltInRegistries.ITEM.getResourceKey(prehistoricType.cookedFoodItem).orElseThrow());
            }

            if (prehistoricType.eggItem != null) {
                eggs.add(BuiltInRegistries.ITEM.getResourceKey(prehistoricType.eggItem).orElseThrow());
            }

            if (prehistoricType.birdEggItem != null) {
                eggs.add(BuiltInRegistries.ITEM.getResourceKey(prehistoricType.birdEggItem).orElseThrow());
            }

            if (prehistoricType.bestBirdEggItem != null) {
                eggs.add(BuiltInRegistries.ITEM.getResourceKey(prehistoricType.bestBirdEggItem).orElseThrow());
            }
        }

        addItemsToTag(ItemTags.HEAD_ARMOR_ENCHANTABLE,
            FAItemRegistry.ANCIENT_HELMET,
            FAItemRegistry.SKULL_HELMET
        );

        addItemsToTag(ItemTags.CHEST_ARMOR_ENCHANTABLE,
            FAItemRegistry.RIBCAGE_CHESTPLATE
        );

        addItemsToTag(ItemTags.LEG_ARMOR_ENCHANTABLE,
            FAItemRegistry.SHIN_LEGGINGS
        );

        addItemsToTag(ItemTags.FOOT_ARMOR_ENCHANTABLE,
            FAItemRegistry.FEET_BOOTS
        );
    }

    private void addItemsToTag(TagKey<Item> tagKey, Item... items) {
        var tag = this.tag(tagKey);

        for (Item item : items) {
            tag.add(BuiltInRegistries.ITEM.getResourceKey(item).orElseThrow());
        }
    }
}
