package fossilsarcheology.server.item;

import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;

public class CustomTier implements Tier {
    private TagKey<Block> incorrectTag;
    private int maxUses;
    private int harvestLevel;
    private float efficiency;
    private float damageBonus;
    private int enchantability;
    private Item repairItem;

    public CustomTier(TagKey<Block> incorrectTag, int harvestLevel, int maxUses, float efficiency, float damageVsEntity, int enchantability) {
        this(incorrectTag, harvestLevel, maxUses, efficiency, damageVsEntity, enchantability, null);
    }

    public CustomTier(TagKey<Block> incorrectTag, int harvestLevel, int maxUses, float efficiency, float damageVsEntity, int enchantability, Item repairItem) {
        this.incorrectTag = incorrectTag;
        this.maxUses = maxUses;
        this.harvestLevel = harvestLevel;
        this.efficiency = efficiency;
        this.damageBonus = damageVsEntity;
        this.enchantability = enchantability;
        this.repairItem = repairItem;
    }

    @Override
    public int getUses() {
        return maxUses;
    }

    @Override
    public float getSpeed() {
        return efficiency;
    }

    @Override
    public float getAttackDamageBonus() {
        return damageBonus;
    }

    @Override
    public TagKey<Block> getIncorrectBlocksForDrops() {
        return this.incorrectTag;
    }

    @Override
    public int getEnchantmentValue() {
        return enchantability;
    }

    @Override
    public Ingredient getRepairIngredient() {
        if (repairItem == null)
            return Ingredient.EMPTY;

        return Ingredient.of(repairItem);
    }
}
