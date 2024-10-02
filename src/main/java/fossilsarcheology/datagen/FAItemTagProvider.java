package fossilsarcheology.datagen;

import fossilsarcheology.server.entity.prehistoric.PrehistoricEntityType;
import io.github.fabricators_of_create.porting_lib.tags.Tags;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;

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
    }
}
