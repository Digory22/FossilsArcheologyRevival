package fossilsarcheology.server.loot;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import fossilsarcheology.server.entity.prehistoric.EntityPrehistoric;
import fossilsarcheology.server.entity.prehistoric.PrehistoricEntityType;
import fossilsarcheology.server.item.DinosaurBoneItem;
import fossilsarcheology.server.item.ItemDinoMeat;
import fossilsarcheology.server.item.components.FAComponents;
import fossilsarcheology.server.item.variant.DinosaurBoneType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.functions.LootItemConditionalFunction;
import net.minecraft.world.level.storage.loot.functions.LootItemFunctionType;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;

import java.util.List;
import java.util.Optional;

public class CustomizeToDinosaur extends LootItemConditionalFunction {

    public CustomizeToDinosaur(List<LootItemCondition> conditionsIn) {
        super(conditionsIn);
    }

    public static int getMetaForDino(PrehistoricEntityType type) {
        if (DinosaurBoneType.get(type) != null) {
            return DinosaurBoneType.get(type).ordinal();
        } else {
            return 0;
        }
    }

    @Override
    protected ItemStack run(ItemStack stack, LootContext context) {
        if (!stack.isEmpty() && context.getParamOrNull(LootContextParams.THIS_ENTITY) instanceof EntityPrehistoric) {
            EntityPrehistoric dino = (EntityPrehistoric) context.getParam(LootContextParams.THIS_ENTITY);
            PrehistoricEntityType type = dino.type;
            if (stack.getItem() instanceof ItemDinoMeat) {
                stack.setCount(Math.min(dino.getAgeInDays(), dino.getAdultAge()));
                var newStack = new ItemStack(dino.isOnFire() ? type.cookedFoodItem : type.foodItem, stack.getCount());
                newStack.applyComponents(stack.getComponentsPatch());
                return newStack;
            }
            if (stack.getItem() instanceof DinosaurBoneItem) {
                var newStack = new ItemStack(stack.getItem(), stack.getCount());

                var boneType = DinosaurBoneType.get(type);
                if (boneType != null) {
                    newStack.set(FAComponents.BONE_TYPE, boneType);
                }
                return newStack;
            }

        }
        return stack;
    }

    private static final MapCodec<CustomizeToDinosaur> CODEC = RecordCodecBuilder
        .mapCodec(instance ->
            instance.group(
                LootItemCondition.DIRECT_CODEC
                    .listOf()
                    .optionalFieldOf("conditions")
                    .forGetter(d -> Optional.of(d.predicates))
            )
                .apply(instance, p -> new CustomizeToDinosaur(p.orElse(List.of())))
        );

    public static final LootItemFunctionType<CustomizeToDinosaur> TYPE = new LootItemFunctionType<>(CODEC);

    @Override
    public LootItemFunctionType<? extends LootItemConditionalFunction> getType() {
        return TYPE;
    }
}