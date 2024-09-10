package fossilsarcheology.server.item;

import fossilsarcheology.server.api.SubtypeRenderedItem;
import fossilsarcheology.server.item.components.FAComponents;
import fossilsarcheology.server.item.variant.DinosaurBoneType;
import fossilsarcheology.server.tab.FATabRegistry;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class DinosaurBoneItem extends Item implements SubtypeRenderedItem {
    private final String type;

    public DinosaurBoneItem(String type) {
        super(new Properties()
            .component(FAComponents.BONE_TYPE, DinosaurBoneType.TRICERATOPS)
        );

        for (DinosaurBoneType boneType : DinosaurBoneType.values()) {
            var stack = new ItemStack(this, 1);
            stack.set(FAComponents.BONE_TYPE, boneType);
            FAItemRegistry.addItemToCreativeTab(stack, FATabRegistry.ITEMS);
        }

        FAItemRegistry.setItemId(this, "bone_" + type);
        this.type = type;
    }

    public ItemStack createFromBone(int count, DinosaurBoneType boneType) {
        var stack = new ItemStack(this, count);
        stack.set(FAComponents.BONE_TYPE, boneType);
        return stack;
    }

    @Override
    public Component getName(ItemStack stack) {
        if (stack.has(FAComponents.BONE_TYPE)) {
            DinosaurBoneType type = stack.get(FAComponents.BONE_TYPE);
            if (this == FAItemRegistry.UNIQUE_ITEM) {
                return Component.translatable("item.bone_unique_item." + type.getResourceName() + ".name");
            } else {
                return Component.translatable(super.getDescriptionId(stack) + ".name", Component.translatable(("entity.fossil." + type.getResourceName() + ".name")));
            }
        }

        return super.getName(stack);
    }

    @Override
    public int[] getUsedSubtypes() {
        int[] usedSubtypes = new int[DinosaurBoneType.values().length];
        for (int i = 0; i < usedSubtypes.length; i++) {
            usedSubtypes[i] = i;
        }
        return usedSubtypes;
    }

    @Override
    public String getResource(ResourceLocation name, int metadata) {
        DinosaurBoneType type = DinosaurBoneType.values()[metadata];
        return "bones/" + type.getResourceName() + "/" + this.type;
    }
}
