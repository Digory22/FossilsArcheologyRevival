package fossilsarcheology.datagen;

import fossilsarcheology.Revival;
import fossilsarcheology.server.block.FABlockRegistry;
import fossilsarcheology.server.item.FAItemRegistry;
import fossilsarcheology.server.recipe.FARecipeRegistry;
import io.github.fabricators_of_create.porting_lib.tags.Tags;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.minecraft.advancements.*;
import net.minecraft.advancements.critereon.ImpossibleTrigger;
import net.minecraft.advancements.critereon.RecipeUnlockedTrigger;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.*;

import java.util.Arrays;
import java.util.concurrent.CompletableFuture;

public class FARecipeProvider extends FabricRecipeProvider {
    public FARecipeProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    private static Criterion<?> impossible() {
        return new Criterion<>(CriteriaTriggers.IMPOSSIBLE, new ImpossibleTrigger.TriggerInstance());
    }
    
    @Override
    public void buildRecipes(RecipeOutput exporter) {
        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, FABlockRegistry.ANALYZER)
            .define('X', Items.IRON_INGOT)
            .define('Y', FAItemRegistry.BIOFOSSIL)
            .define('Z', FAItemRegistry.RELIC_SCRAP)
            .pattern("XYX")
            .pattern("XZX")
            .unlockedBy("fuck", impossible()).save(exporter, Revival.id("analyzer"));

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, FABlockRegistry.ANCIENT_STONE_BRICK)
            .define('X', FABlockRegistry.ANCIENT_STONE)
            .pattern("XX")
            .pattern("XX")
            .unlockedBy("fuck", impossible()).save(exporter, Revival.id("ancient_stone_brick"));

        slabBuilder(RecipeCategory.BUILDING_BLOCKS, FABlockRegistry.ANCIENT_STONE_SINGLESLAB, Ingredient.of(FABlockRegistry.ANCIENT_STONE))
            .unlockedBy("fuck", impossible()).save(exporter);

        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FABlockRegistry.ANCIENT_STONE_SINGLESLAB, FABlockRegistry.ANCIENT_STONE);

        stairBuilder(FABlockRegistry.ANCIENT_STONE_STAIRS, Ingredient.of(FABlockRegistry.ANCIENT_STONE))
            .unlockedBy("fuck", impossible()).save(exporter);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FABlockRegistry.ANCIENT_STONE_STAIRS, FABlockRegistry.ANCIENT_STONE);

        slabBuilder(RecipeCategory.BUILDING_BLOCKS, FABlockRegistry.ANCIENT_WOOD_SINGLESLAB, Ingredient.of(FABlockRegistry.ANCIENT_WOOD))
            .unlockedBy("fuck", impossible()).save(exporter);

        stairBuilder(FABlockRegistry.ANCIENT_WOOD_STAIRS, Ingredient.of(FABlockRegistry.ANCIENT_WOOD))
            .unlockedBy("fuck", impossible()).save(exporter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, FAItemRegistry.AQUATIC_SCARAB_GEM)
            .requires(FAItemRegistry.DOMINICAN_AMBER)
            .requires(FAItemRegistry.SCARAB_GEM)
            .unlockedBy("fuck", impossible()).save(exporter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, FABlockRegistry.WORKTABLE_IDLE)
            .requires(Items.PAPER)
            .requires(Items.CRAFTING_TABLE)
            .unlockedBy("fuck", impossible()).save(exporter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, FAItemRegistry.BIO_GOO)
            .requires(Tags.Items.EGGS)
            .requires(Items.WHEAT)
            .requires(Items.ROTTEN_FLESH)
            .requires(Items.MILK_BUCKET)
            .unlockedBy("fuck", impossible()).save(exporter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, FAItemRegistry.BIO_GOO)
            .requires(Tags.Items.EGGS)
            .requires(Items.WHEAT)
            .requires(FAItemRegistry.FAILURESAURUS_FLESH)
            .requires(Items.MILK_BUCKET)
            .unlockedBy("fuck", impossible()).save(exporter, Revival.id("bio_goo_failuresaurus"));

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, FAItemRegistry.FEET_BOOTS)
            .define('S', FAItemRegistry.LEG_BONE)
            .define('G', FAItemRegistry.FOOT)
            .pattern("S S")
            .pattern("G G")
            .unlockedBy("fuck", impossible()).save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, FAItemRegistry.RIBCAGE_CHESTPLATE)
            .define('X', Items.BONE)
            .define('S', FAItemRegistry.VERTEBRAE)
            .define('G', FAItemRegistry.RIBCAGE)
            .pattern("X X")
            .pattern(" S ")
            .pattern("XGX")
            .unlockedBy("fuck", impossible()).save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, FAItemRegistry.SKULL_HELMET)
            .define('X', Items.BONE)
            .define('G', FAItemRegistry.SKULL)
            .pattern("XGX")
            .pattern("X X")
            .unlockedBy("fuck", impossible()).save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, FAItemRegistry.SHIN_LEGGINGS)
            .define('X', Items.BONE)
            .define('G', FAItemRegistry.LEG_BONE)
            .pattern("XXX")
            .pattern("G G")
            .pattern("X X")
            .unlockedBy("fuck", impossible()).save(exporter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Items.BONE_MEAL)
            .requires(FABlockRegistry.VOLCANIC_ASH, 4)
            .unlockedBy("fuck", impossible()).save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, FABlockRegistry.BUBBLE_MACHINE)
            .define('X', Items.GOLD_NUGGET)
            .define('Y', Items.GOLD_INGOT)
            .define('Z', Items.WATER_BUCKET)
            .pattern("XYX")
            .pattern("YZY")
            .pattern("XYX")
            .unlockedBy("fuck", impossible()).save(exporter);

        doorBuilder(FAItemRegistry.CALAMITES_DOOR_ITEM, Ingredient.of(FABlockRegistry.CALAMITES_PLANKS));
        fenceBuilder(FABlockRegistry.CALAMITES_FENCE, Ingredient.of(FABlockRegistry.CALAMITES_PLANKS));
        fenceGateBuilder(FABlockRegistry.CALAMITES_FENCE_GATE, Ingredient.of(FABlockRegistry.CALAMITES_PLANKS));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, FABlockRegistry.CALAMITES_PLANKS)
            .requires(FABlockRegistry.CALAMITES_LOG)
            .unlockedBy("fuck", impossible()).save(exporter);
        slabBuilder(RecipeCategory.BUILDING_BLOCKS, FABlockRegistry.CALAMITES_PLANKS_SINGLESLAB, Ingredient.of(FABlockRegistry.CALAMITES_PLANKS));
        stairBuilder(FABlockRegistry.CALAMITES_PLANKS_STAIRS, Ingredient.of(FABlockRegistry.CALAMITES_PLANKS));
        trapdoorBuilder(FABlockRegistry.CALAMITES_TRAPDOOR, Ingredient.of(FABlockRegistry.CALAMITES_PLANKS));

        doorBuilder(FAItemRegistry.CORDAITES_DOOR_ITEM, Ingredient.of(FABlockRegistry.CORDAITES_PLANKS));
        fenceBuilder(FABlockRegistry.CORDAITES_FENCE, Ingredient.of(FABlockRegistry.CORDAITES_PLANKS));
        fenceGateBuilder(FABlockRegistry.CORDAITES_FENCE_GATE, Ingredient.of(FABlockRegistry.CORDAITES_PLANKS));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, FABlockRegistry.CORDAITES_PLANKS)
            .requires(FABlockRegistry.CORDAITES_LOG)
            .unlockedBy("fuck", impossible()).save(exporter);
        slabBuilder(RecipeCategory.BUILDING_BLOCKS, FABlockRegistry.CORDAITES_PLANKS_SINGLESLAB, Ingredient.of(FABlockRegistry.CORDAITES_PLANKS));
        stairBuilder(FABlockRegistry.CORDAITES_PLANKS_STAIRS, Ingredient.of(FABlockRegistry.CORDAITES_PLANKS));
        trapdoorBuilder(FABlockRegistry.CORDAITES_TRAPDOOR, Ingredient.of(FABlockRegistry.CORDAITES_PLANKS));

        doorBuilder(FAItemRegistry.PALM_DOOR_ITEM, Ingredient.of(FABlockRegistry.PALM_PLANKS));
        fenceBuilder(FABlockRegistry.PALM_FENCE, Ingredient.of(FABlockRegistry.PALM_PLANKS));
        fenceGateBuilder(FABlockRegistry.PALM_FENCE_GATE, Ingredient.of(FABlockRegistry.PALM_PLANKS));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, FABlockRegistry.PALM_PLANKS)
            .requires(FABlockRegistry.PALM_LOG)
            .unlockedBy("fuck", impossible()).save(exporter);
        slabBuilder(RecipeCategory.BUILDING_BLOCKS, FABlockRegistry.PALM_PLANKS_SINGLESLAB, Ingredient.of(FABlockRegistry.PALM_PLANKS));
        stairBuilder(FABlockRegistry.PALM_PLANKS_STAIRS, Ingredient.of(FABlockRegistry.PALM_PLANKS));
        trapdoorBuilder(FABlockRegistry.PALM_TRAPDOOR, Ingredient.of(FABlockRegistry.PALM_PLANKS));

        doorBuilder(FAItemRegistry.SIGILLARIA_DOOR_ITEM, Ingredient.of(FABlockRegistry.SIGILLARIA_PLANKS));
        fenceBuilder(FABlockRegistry.SIGILLARIA_FENCE, Ingredient.of(FABlockRegistry.SIGILLARIA_PLANKS));
        fenceGateBuilder(FABlockRegistry.SIGILLARIA_FENCE_GATE, Ingredient.of(FABlockRegistry.SIGILLARIA_PLANKS));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, FABlockRegistry.SIGILLARIA_PLANKS)
            .requires(FABlockRegistry.SIGILLARIA_LOG)
            .unlockedBy("fuck", impossible()).save(exporter);
        slabBuilder(RecipeCategory.BUILDING_BLOCKS, FABlockRegistry.SIGILLARIA_PLANKS_SINGLESLAB, Ingredient.of(FABlockRegistry.SIGILLARIA_PLANKS));
        stairBuilder(FABlockRegistry.SIGILLARIA_PLANKS_STAIRS, Ingredient.of(FABlockRegistry.SIGILLARIA_PLANKS));
        trapdoorBuilder(FABlockRegistry.SIGILLARIA_TRAPDOOR, Ingredient.of(FABlockRegistry.SIGILLARIA_PLANKS));

        ShapelessRecipeBuilder.shapeless(RecipeCategory.TOOLS, FAItemRegistry.DINOPEDIA)
            .requires(Items.BOOK)
            .requires(FAItemRegistry.BIOFOSSIL)
            .unlockedBy("fuck", impossible()).save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.FOOD, FAItemRegistry.CHICKEN_ESSENCE)
            .define('X', Items.GLASS_BOTTLE)
            .define('G', FAItemRegistry.COOKED_CHICKEN_SOUP)
            .pattern("XXX")
            .pattern("XGX")
            .pattern("XXX")
            .unlockedBy("fuck", impossible()).save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, FABlockRegistry.CULTIVATE_IDLE)
            .define('D', Items.IRON_INGOT)
            .define('W', Items.WATER_BUCKET)
            .define('I', ConventionalItemTags.GLASS_BLOCKS)
            .define('G', ConventionalItemTags.SLIME_BALLS)
            .pattern("IGI")
            .pattern("IWI")
            .pattern("DDD")
            .unlockedBy("fuck", impossible()).save(exporter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, FABlockRegistry.DENSE_SAND)
            .requires(Items.SAND)
            .requires(ConventionalItemTags.QUARTZ_GEMS)
            .unlockedBy("fuck", impossible()).save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, FABlockRegistry.DRUM)
            .define('Z', ConventionalItemTags.LEATHERS)
            .define('Y', Items.REDSTONE)
            .define('X', ItemTags.PLANKS)
            .pattern("ZZZ")
            .pattern("XYX")
            .pattern("XXX")
            .unlockedBy("fuck", impossible()).save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, FABlockRegistry.FEEDER)
            .define('X', Items.IRON_INGOT)
            .define('Y', Items.STONE)
            .define('Z', Items.STONE_BUTTON)
            .define('W', Items.BUCKET)
            .define('S', ConventionalItemTags.GLASS_BLOCKS)
            .pattern("XSX")
            .pattern("ZWY")
            .pattern("YYY")
            .unlockedBy("fuck", impossible()).save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, FABlockRegistry.OBSIDIAN_SPIKES)
            .define('X', Items.OBSIDIAN)
            .pattern("X X")
            .pattern("X X")
            .unlockedBy("fuck", impossible()).save(exporter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, FAItemRegistry.RAW_CHICKEN_SOUP)
            .requires(Items.BUCKET)
            .requires(Items.CHICKEN)
            .unlockedBy("fuck", impossible()).save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, FAItemRegistry.TOY_SCRATCHING_POST)
            .define('W', ItemTags.WOOL)
            .define('S', ItemTags.WOODEN_SLABS)
            .define('X', Items.STICK)
            .pattern("WWW")
            .pattern("WXW")
            .pattern(" S ")
            .unlockedBy("fuck", impossible()).save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, FABlockRegistry.SIFTER_IDLE)
            .define('Z', Items.IRON_BARS)
            .define('Y', Items.STRING)
            .define('X', ItemTags.WOODEN_SLABS)
            .pattern("YXY")
            .pattern("XZX")
            .pattern("XYX")
            .unlockedBy("fuck", impossible()).save(exporter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.DECORATIONS, FABlockRegistry.SKULL_LANTERN)
            .requires(Items.TORCH)
            .requires(FABlockRegistry.SKULL_BLOCK)
            .unlockedBy("fuck", impossible()).save(exporter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, FAItemRegistry.SKULL_STICK)
            .requires(Items.STICK)
            .requires(FABlockRegistry.SKULL_BLOCK)
            .unlockedBy("fuck", impossible()).save(exporter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Items.BONE_MEAL)
            .requires(FABlockRegistry.SKULL_BLOCK)
            .unlockedBy("fuck", impossible()).save(exporter, Revival.id("skull_to_bonemeal"));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, FAItemRegistry.STUNTED_ESSENCE)
            .define('X', FAItemRegistry.CHICKEN_ESSENCE)
            .define('P', Items.POISONOUS_POTATO)
            .pattern(" P ")
            .pattern("PXP")
            .pattern(" P ")
            .unlockedBy("fuck", impossible()).save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, FAItemRegistry.TOY_TETHERED_LOG)
            .define('T', ItemTags.LOGS)
            .define('S', Items.STRING)
            .pattern("T")
            .pattern("T")
            .pattern("S")
            .unlockedBy("fuck", impossible()).save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, FABlockRegistry.TIME_MACHINE)
            .define('X', FAItemRegistry.SCARAB_GEM)
            .define('Y', Items.NETHER_STAR)
            .define('Z', Items.GOLD_INGOT)
            .define('W', Items.ENDER_PEARL)
            .define('O', ConventionalItemTags.OBSIDIANS)
            .pattern("XYX")
            .pattern("ZWZ")
            .pattern("OXO")
            .unlockedBy("fuck", impossible()).save(exporter);

        for (DyeColor dye : DyeColor.values()) {
            var stack = new ItemStack(FAItemRegistry.TOY_BALL);
            stack.set(DataComponents.BASE_COLOR, dye);

            FARecipeRegistry.addShapelessRecipe(Revival.id("toy_ball_" + dye.getSerializedName()), ResourceLocation.parse("fossil"), stack, Ingredient.of(FAItemRegistry.TOY_BALL), Ingredient.of(TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "dyes/" + dye.getSerializedName()))));
        }

        slabBuilder(RecipeCategory.BUILDING_BLOCKS, FABlockRegistry.VOLCANIC_SINGLESLAB, Ingredient.of(FABlockRegistry.VOLCANIC_BRICK));
        stairBuilder(FABlockRegistry.VOLCANIC_STAIRS, Ingredient.of(FABlockRegistry.VOLCANIC_BRICK));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, FABlockRegistry.VOLCANIC_BRICK)
            .requires(FABlockRegistry.VOLCANIC_ROCK, 4)
            .unlockedBy("fuck", impossible()).save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, FAItemRegistry.TOY_BALL)
            .define('X', Items.STRING)
            .define('Y', ItemTags.WOOL)
            .define('Z', ConventionalItemTags.SLIME_BALLS)
            .pattern("XYX")
            .pattern("YZY")
            .pattern("XYX")
            .unlockedBy("fuck", impossible()).save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, FAItemRegistry.WHIP)
            .define('S', Items.STRING)
            .define('T', Items.STICK)
            .pattern("  S")
            .pattern(" TS")
            .pattern("T S")
            .unlockedBy("fuck", impossible()).save(exporter);

        for (FARecipeRegistry.SmeltingRecipe recipe : FARecipeRegistry.SMELTING_RECIPES) {
            var id = Revival.id("smelt_" + BuiltInRegistries.ITEM.getKey(recipe.output().getItem()).getPath() + "_from_" + BuiltInRegistries.ITEM.getKey(recipe.input().asItem()).getPath());
            Advancement.Builder builder = exporter.advancement()
                .addCriterion("has_the_recipe", RecipeUnlockedTrigger.unlocked(id))
                .rewards(AdvancementRewards.Builder.recipe(id))
                .requirements(AdvancementRequirements.Strategy.OR);

            exporter.accept(id, new SmeltingRecipe("fossil", CookingBookCategory.MISC, Ingredient.of(recipe.input()), recipe.output(), recipe.xp(), 200), builder.build(id.withPrefix("recipes/")));
        }

        for (FARecipeRegistry.ShapelessRecipe recipe : FARecipeRegistry.SHAPELESS_RECIPES) {
            var id = recipe.id();
            Advancement.Builder builder = exporter.advancement()
                .addCriterion("has_the_recipe", RecipeUnlockedTrigger.unlocked(id))
                .rewards(AdvancementRewards.Builder.recipe(id))
                .requirements(AdvancementRequirements.Strategy.OR);

            var list = NonNullList.<Ingredient>createWithCapacity(recipe.ingredients().length);
            list.addAll(Arrays.asList(recipe.ingredients()));

            exporter.accept(id, new ShapelessRecipe(recipe.group(), CraftingBookCategory.MISC, recipe.output(), list), builder.build(id.withPrefix("recipes/")));
        }

        /*FARecipeRegistry.BANNER_TO_ITEM.forEach((pattern, craftStack) -> {
            var id = FARecipeRegistry.BANNER_TO_ID.get(pattern);

            exporter.accept(id, );
        });*/
    }
}
