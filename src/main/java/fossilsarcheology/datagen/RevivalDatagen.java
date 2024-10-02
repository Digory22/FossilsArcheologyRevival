package fossilsarcheology.datagen;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;

public class RevivalDatagen implements DataGeneratorEntrypoint {
    @Override
    public void onInitializeDataGenerator(FabricDataGenerator generator) {
        var pack = generator.createPack();
        pack.addProvider(FABlockLootTableProvider::new);
        pack.addProvider(FABlockTagProvider::new);
        pack.addProvider(FAEntityTypeTagProvider::new);
        pack.addProvider(FARecipeProvider::new);

        pack.addProvider(FAModelProvider::new);
        pack.addProvider(FAItemTagProvider::new);
    }
}
