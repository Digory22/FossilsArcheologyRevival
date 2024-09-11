package fossilsarcheology.datagen;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import fossilsarcheology.Revival;
import fossilsarcheology.server.block.FABlockRegistry;
import fossilsarcheology.server.block.VaseBlock;
import fossilsarcheology.server.block.VaseVariant;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.models.BlockModelGenerators;
import net.minecraft.data.models.ItemModelGenerators;
import net.minecraft.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.data.models.blockstates.PropertyDispatch;
import net.minecraft.data.models.blockstates.Variant;
import net.minecraft.data.models.blockstates.VariantProperties;
import net.minecraft.data.models.model.ModelLocationUtils;
import net.minecraft.data.models.model.ModelTemplates;
import net.minecraft.data.models.model.TextureMapping;
import net.minecraft.world.item.Item;

public class FAModelProvider extends FabricModelProvider {
    public FAModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators generators) {
        createVase(generators, FABlockRegistry.AMPHORA_VASE);
        createVase(generators, FABlockRegistry.KYLIX_VASE);
        createVase(generators, FABlockRegistry.VOLUTE_VASE);
    }

    private void createVase(BlockModelGenerators generators, VaseBlock vaseBlock) {
        var id = BuiltInRegistries.BLOCK.getKey(vaseBlock);

        for (VaseVariant variant : VaseVariant.values()) {
            ModelTemplates.CUBE_ALL.create(Revival.id("block/" + id.getPath() + "_" + variant.getSerializedName()), TextureMapping.cube(Revival.id("block/vases/vase_" + variant.getSerializedName() + "_" + vaseBlock.getType())), generators.modelOutput);
        }

        generators.blockStateOutput.accept(MultiVariantGenerator.multiVariant(vaseBlock, Variant.variant().with(VariantProperties.MODEL, Revival.id("block/" + id.getPath() + "_" + VaseVariant.DAMAGED.getSerializedName())))
            .with(PropertyDispatch.property(VaseBlock.VARIANT)
                .select(VaseVariant.DAMAGED, Variant.variant().with(VariantProperties.MODEL, Revival.id("block/" + id.getPath() + "_" + VaseVariant.DAMAGED.getSerializedName())))
                .select(VaseVariant.BLACK_FIGURE, Variant.variant().with(VariantProperties.MODEL, Revival.id("block/" + id.getPath() + "_" + VaseVariant.BLACK_FIGURE.getSerializedName())))
                .select(VaseVariant.RED_FIGURE, Variant.variant().with(VariantProperties.MODEL, Revival.id("block/" + id.getPath() + "_" + VaseVariant.RED_FIGURE.getSerializedName())))
                .select(VaseVariant.RESTORED, Variant.variant().with(VariantProperties.MODEL, Revival.id("block/" + id.getPath() + "_" + VaseVariant.RESTORED.getSerializedName())))
                .select(VaseVariant.PORCELAIN, Variant.variant().with(VariantProperties.MODEL, Revival.id("block/" + id.getPath() + "_" + VaseVariant.PORCELAIN.getSerializedName())))
            )
        );
    }

    @Override
    public void generateItemModels(ItemModelGenerators generators) {
        createVaseItem(generators, FABlockRegistry.AMPHORA_VASE);
        createVaseItem(generators, FABlockRegistry.KYLIX_VASE);
        createVaseItem(generators, FABlockRegistry.VOLUTE_VASE);
    }

    private void createVaseItem(ItemModelGenerators generators, VaseBlock block) {
        var item = Item.byBlock(block);

        var overrides = new JsonArray();

        for (int i = 0; i < VaseVariant.values().length; i++) {
            var variant = VaseVariant.values()[i];
            var id = ModelTemplates.FLAT_ITEM.create(ModelLocationUtils.getModelLocation(item, "_" + variant.getSerializedName()), TextureMapping.layer0(Revival.id("item/vases/vase_icon_" + block.getType() + "_" + variant.ordinal())), generators.output);
            var override = new JsonObject();

            var predicate = new JsonObject();
            predicate.addProperty("fossil:variant", (float) i / (float) VaseVariant.values().length);

            override.add("predicate", predicate);
            override.addProperty("model", id.toString());

            overrides.add(override);
        }

        var id = ModelLocationUtils.getModelLocation(item);
        var json = new JsonObject();

        json.addProperty("parent", "minecraft:item/generated");

        var textures = new JsonObject();
        textures.addProperty("layer0", Revival.id("item/vases/vase_icon_" + block.getType() + "_0").toString());

        json.add("textures", textures);
        json.add("overrides", overrides);

        generators.output.accept(id, () -> json);
    }
}
