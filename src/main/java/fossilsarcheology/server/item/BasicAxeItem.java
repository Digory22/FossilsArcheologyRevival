package fossilsarcheology.server.item;

import fossilsarcheology.Revival;
import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.block.RevivalBlockTags;
import fossilsarcheology.server.fabric.ShieldBlockItem;
import fossilsarcheology.server.tab.FATabRegistry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.Tool;

import java.util.List;

public class BasicAxeItem extends AxeItem implements DefaultRenderedItem, ShieldBlockItem {
    //private static final Set<Block> EFFECTIVE_ON = Sets.newHashSet(Blocks.PLANKS, Blocks.BOOKSHELF, Blocks.LOG, Blocks.LOG2, Blocks.CHEST, Blocks.PUMPKIN, Blocks.LIT_PUMPKIN, Blocks.MELON_BLOCK, Blocks.LADDER, Blocks.OAK_DOOR, Blocks.WOODEN_PRESSURE_PLATE);

    public BasicAxeItem(Tier toolmaterial, String name) {
        super(toolmaterial,
            new Item.Properties()
                .stacksTo(1)
                .attributes(ItemAttributeModifiers.builder()
                    .add(Attributes.ATTACK_SPEED, new AttributeModifier(Revival.id("basic_axe_speed"), -3, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.HAND)
                    .build()
                )
                .component(DataComponents.TOOL, new Tool(
                    List.of(Tool.Rule.minesAndDrops(RevivalBlockTags.BASIC_AXE_BREAKABLE, toolmaterial.getSpeed())), toolmaterial.getSpeed(), 1
                ))
        );
        FAItemRegistry.setItemId(this, name);
        FAItemRegistry.addItemToCreativeTab(this, FATabRegistry.ITEMS);
    }

    @Override
    public float getAttackDamageBonus(Entity target, float damage, DamageSource damageSource) {
        return this.getTier().getAttackDamageBonus() + 4;
    }

    /*@Override
    public float getDestroySpeed(ItemStack stack, BlockState state) {
        Material material = state.getMaterial();
        return material != Material.WOOD && material != Material.PLANTS && material != Material.VINE ? super.getDestroySpeed(stack, state) : this.efficiency;
    }*/

    public boolean canDisableShield(ItemStack stack, ItemStack shield, LivingEntity entity, LivingEntity attacker) {
        return true;
    }
}
