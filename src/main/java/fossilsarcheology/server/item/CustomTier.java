package fossilsarcheology.server.item;

import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;

public class CustomTier implements Tier {
    private int maxUses;
    private int harvestLevel;
    private float efficiency;
    private float damageBonus;
    private int enchantability;
    private Item repairItem;

    public CustomTier(int harvestLevel, int maxUses, float efficiency, float damageVsEntity, int enchantability) {
        this(harvestLevel, maxUses, efficiency, damageVsEntity, enchantability, null);
    }

    public CustomTier(int harvestLevel, int maxUses, float efficiency, float damageVsEntity, int enchantability, Item repairItem) {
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
        return null;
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
