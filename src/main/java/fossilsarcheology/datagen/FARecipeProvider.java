package fossilsarcheology.datagen;

import fossilsarcheology.Revival;
import fossilsarcheology.server.recipe.FARecipeRegistry;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementRequirements;
import net.minecraft.advancements.AdvancementRewards;
import net.minecraft.advancements.critereon.RecipeUnlockedTrigger;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.world.item.crafting.*;

import java.util.Arrays;
import java.util.concurrent.CompletableFuture;

public class FARecipeProvider extends FabricRecipeProvider {
    public FARecipeProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    public void buildRecipes(RecipeOutput exporter) {
        for (FARecipeRegistry.SmeltingRecipe recipe : FARecipeRegistry.SMELTING_RECIPES) {
            var id = Revival.id("smelt_" + BuiltInRegistries.ITEM.getKey(recipe.output().getItem()) + "_from_" + BuiltInRegistries.ITEM.getKey(recipe.input().asItem()));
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
