package fossilsarcheology.datagen;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import fossilsarcheology.Revival;
import fossilsarcheology.server.block.*;
import fossilsarcheology.server.item.DinosaurBoneItem;
import fossilsarcheology.server.item.FAItemRegistry;
import fossilsarcheology.server.item.variant.DinosaurBoneType;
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
import net.minecraft.world.item.DyeColor;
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

        createFossilPlantItem(generators, FAItemRegistry.FOSSIL_SEED);
        createFossilPlantItem(generators, FAItemRegistry.SEED);

        for (DinosaurBoneItem item : new DinosaurBoneItem[] { FAItemRegistry.UNIQUE_ITEM, FAItemRegistry.ARM_BONE, FAItemRegistry.FOOT, FAItemRegistry.LEG_BONE, FAItemRegistry.RIBCAGE, FAItemRegistry.SKULL, FAItemRegistry.VERTEBRAE }) {
            createBoneItem(generators, item);
        }

        {
            var item = FAItemRegistry.TOY_BALL;
            var overrides = new JsonArray();

            for (int i = 0; i < DyeColor.values().length; i++) {
                var color = DyeColor.values()[i];
                var id = ModelLocationUtils.getModelLocation(item, "_" + color.getSerializedName());

                var override = new JsonObject();

                var predicate = new JsonObject();
                predicate.addProperty("fossil:color", (float) i / (float) DyeColor.values().length);

                override.add("predicate", predicate);
                override.addProperty("model", id.toString());

                overrides.add(override);
            }

            var id = ModelLocationUtils.getModelLocation(item);
            var json = new JsonObject();

            json.addProperty("parent", "minecraft:item/generated");

            var textures = new JsonObject();
            textures.addProperty("layer0", ModelLocationUtils.getModelLocation(item, "_" + DyeColor.RED.getSerializedName()).toString());

            json.add("textures", textures);
            json.add("overrides", overrides);

            generators.output.accept(id, () -> json);
        }

        {
            var item = FABlockRegistry.FIGURINE.asItem();
            var overrides = new JsonArray();

            for (int i = 0; i < FigurineBlock.EnumType.values().length; i++) {
                var id = ModelLocationUtils.getModelLocation(item, "_" + i);

                var override = new JsonObject();

                var predicate = new JsonObject();
                predicate.addProperty("fossil:figurine_type", (float) i / (float) FigurineBlock.EnumType.values().length);

                override.add("predicate", predicate);
                override.addProperty("model", id.toString());

                overrides.add(override);
            }

            var id = ModelLocationUtils.getModelLocation(item);
            var json = new JsonObject();

            json.addProperty("parent", "minecraft:item/generated");

            var textures = new JsonObject();
            textures.addProperty("layer0", ModelLocationUtils.getModelLocation(item, "_15").toString());

            json.add("textures", textures);
            json.add("overrides", overrides);

            generators.output.accept(id, () -> json);
        }
    }

    private void createBoneItem(ItemModelGenerators generators, DinosaurBoneItem item) {
        var overrides = new JsonArray();
        var baseId = BuiltInRegistries.ITEM.getKey(item);

        for (int i = 0; i < DinosaurBoneType.values().length; i++) {
            var boneType = DinosaurBoneType.values()[i];
            var id = Revival.id("item/bones/" + boneType.getResourceName() + "/" + baseId.getPath().replaceFirst("bone_", ""));

            var override = new JsonObject();

            var predicate = new JsonObject();
            predicate.addProperty("fossil:bone_type", (float) i / (float) DinosaurBoneType.values().length);

            override.add("predicate", predicate);
            override.addProperty("model", id.toString());

            overrides.add(override);
        }

        var id = ModelLocationUtils.getModelLocation(item);
        var json = new JsonObject();

        json.addProperty("parent", "minecraft:item/generated");

        var textures = new JsonObject();
        textures.addProperty("layer0", Revival.id("item/bones/" + DinosaurBoneType.ALLOSAURUS.getResourceName() + "/" + baseId.getPath()).toString());

        json.add("textures", textures);
        json.add("overrides", overrides);

        generators.output.accept(id, () -> json);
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

    private void createFossilPlantItem(ItemModelGenerators generators, Item item) {
        var overrides = new JsonArray();

        for (int i = 0; i < EnumFossilPlant.values().length; i++) {
            var plantType = EnumFossilPlant.values()[i];
            var id = item == FAItemRegistry.FOSSIL_SEED ? Revival.id("item/fossil_seed_" + plantType.getSerializedName()) : Revival.id("item/seed_" + plantType.getSerializedName());

            var override = new JsonObject();

            var predicate = new JsonObject();
            predicate.addProperty("fossil:plant_type", (float) i / (float) EnumFossilPlant.values().length);

            override.add("predicate", predicate);
            override.addProperty("model", id.toString());

            overrides.add(override);
        }

        var id = ModelLocationUtils.getModelLocation(item);
        var json = new JsonObject();

        json.addProperty("parent", "minecraft:item/generated");

        var textures = new JsonObject();
        textures.addProperty("layer0", ModelLocationUtils.getModelLocation(item, "_" + EnumFossilPlant.BENNETTITALES.getSerializedName()).toString());

        json.add("textures", textures);
        json.add("overrides", overrides);

        generators.output.accept(id, () -> json);
    }
}
