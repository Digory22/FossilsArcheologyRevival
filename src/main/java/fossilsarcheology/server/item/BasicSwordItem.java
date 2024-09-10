package fossilsarcheology.server.item;

import fossilsarcheology.Revival;
import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.tab.FATabRegistry;
import net.minecraft.Util;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.component.ItemAttributeModifiers;

import java.util.List;

public class BasicSwordItem extends SwordItem implements DefaultRenderedItem {
    public BasicSwordItem(Tier toolmaterial, String name) {
        this(toolmaterial, name, new Properties());
    }

    public BasicSwordItem(Tier toolmaterial, String name, Properties properties) {
        super(toolmaterial, Util.make(() -> {
                if (toolmaterial == FAItemRegistry.ICED_MEAT_MATERIAL) {
                    properties.component(DataComponents.MAX_DAMAGE, 4);
                }

                if (name.equals("tooth_dagger")) {
                    properties.attributes(new ItemAttributeModifiers(List.of(
                        new ItemAttributeModifiers.Entry(
                            Attributes.ATTACK_DAMAGE,
                            new AttributeModifier(Revival.id("weapon_modifier"), 5D, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.MAINHAND
                        ),
                        new ItemAttributeModifiers.Entry(
                            Attributes.ATTACK_SPEED,
                            new AttributeModifier(Revival.id("weapon_modifier"), 4D, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.MAINHAND
                        )
                    ), true));
                }

                return properties;
            })
        );
        FAItemRegistry.setItemId(this, name);
        FAItemRegistry.addItemToCreativeTab(this, FATabRegistry.ITEMS);
    }

}
