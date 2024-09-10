package fossilsarcheology.server.compat.jei.analyzer;

import fossilsarcheology.server.compat.jei.FAJEIPlugin;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.minecraft.network.chat.Component;

public class AnalyzerRecipeCatagory implements IRecipeCategory<AnalyzerRecipeWrapper> {

    private int chance;

    @Override
    public String getUid() {
        return FAJEIPlugin.ANALYZER_UID;
    }

    @SuppressWarnings("deprecation")
    @Override
    public Component getTitle() {
        return Component.translatable("tile.analyzer.name");
    }

    @Override
    public String getModName() {
        return "Fossils and Archeology Revival";
    }

    @Override
    public IDrawable getBackground() {
        return new AnalyzerDrawable(chance);
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder recipeLayout, AnalyzerRecipeWrapper recipeWrapper, IFocusGroup ingredients) {
        //IGuiItemStackGroup guiItemStacks = recipeLayout.getItemStacks();
        for (int column = 0; column < 3; ++column) {
            for (int row = 0; row < 3; ++row) {
                recipeLayout.addSlot(RecipeIngredientRole.INPUT, 16 + row * 18, 12 + column * 18);
                //guiItemStacks.init(row + column * 3, true, 16 + row * 18, 12 + column * 18);
            }
        }
        this.chance = recipeWrapper.getRecipeAnalyzer().getOutputChance();
        recipeLayout.addSlot(RecipeIngredientRole.OUTPUT, 112, 16);
        //guiItemStacks.set(ingredients);
    }

    @Override
    public RecipeType<AnalyzerRecipeWrapper> getRecipeType() {
        return null;
    }
}
