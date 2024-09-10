package fossilsarcheology.server.recipe;

import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.NavigableMap;
import java.util.Random;
import java.util.TreeMap;

public class RecipeAnalyzer {

    private ItemStack stack;
    private TagKey<Item> itemTag;
    private NavigableMap<Float, ItemStack> outputMap = new TreeMap<Float, ItemStack>();
    private float totalWeight;

    public RecipeAnalyzer(ItemStack input) {
        this.stack = input;
    }

    public RecipeAnalyzer(Item input) {
        this.stack = new ItemStack(input);
    }

    public RecipeAnalyzer(Block input) {
        this(Item.byBlock(input));
    }

    public RecipeAnalyzer(TagKey<Item> itemTags) {
        this.itemTag = itemTags;
    }

    public RecipeAnalyzer addOutput(ItemStack stack, float weight) {
        totalWeight += weight;
        outputMap.put(totalWeight, stack);
        return this;
    }

    public ItemStack getInput() {
        return stack;
    }

    public boolean matchesInput(ItemStack stack) {
        if (this.itemTag != null) {
            return stack.is(this.itemTag);
        } else if (this.stack != null) {
            return ItemStack.isSameItem(this.stack, stack);
        } else {
            return false;
        }
    }

    public ItemStack generateOutput(Random random) {
        if(totalWeight < 100){
            if(random.nextFloat() >= totalWeight * 0.01F){
                return ItemStack.EMPTY;
            }
        }
        float entry = random.nextFloat() * totalWeight;
        return outputMap.higherEntry(entry).getValue().copy();
    }

    public NavigableMap<Float, ItemStack> getDisplayMap() {
        return outputMap;
    }

    public float getTotalWeight() {
        return totalWeight;
    }

}
