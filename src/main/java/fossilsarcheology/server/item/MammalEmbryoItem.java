package fossilsarcheology.server.item;

import fossilsarcheology.server.advancement.EmbryoTrigger;
import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.entity.prehistoric.PrehistoricEntityType;
import fossilsarcheology.server.entity.utility.FossilsMammalProperties;
import fossilsarcheology.server.fabric.EntityProperties;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class MammalEmbryoItem extends PrehistoricItemEntity implements DefaultRenderedItem {
    public static final EmbryoTrigger EMBRYO_TRIGGER = CriteriaTriggers.register("fossil:embryo", new EmbryoTrigger());

    public MammalEmbryoItem(PrehistoricEntityType type) {
        super("syringe", type, new Properties());
        this.type = type;
    }

    public void baseTick(ItemStack stack, Level worldIn, Entity entityIn, int itemSlot, boolean isSelected) {
        if (!worldIn.isClientSide && entityIn instanceof ServerPlayer) {
            EMBRYO_TRIGGER.trigger((ServerPlayer) entityIn);
        }
    }

    @Override
    public InteractionResult interactLivingEntity(ItemStack stack, Player player, LivingEntity entity, InteractionHand hand) {
        if (PrehistoricEntityType.isMammal(entity) && !entity.isBaby() && entity instanceof Animal) {
            FossilsMammalProperties properties = EntityProperties.getProperties((Animal) entity, FossilsMammalProperties.class);
            if (properties != null) {
                if (properties.isPregnant()) {
                    return InteractionResult.PASS;
                } else {
                    properties.embryoProgress = 1;
                    properties.embryo = this.type;
                    if (!player.isCreative()) {
                        stack.shrink(1);
                    }
                    for (int i = 0; i < 7; i++) {
                        entity.level().addParticle(ParticleTypes.SMOKE, entity.xo + entity.getRandom().nextFloat() * entity.getBbWidth() * 2.0F - entity.getBbWidth(), entity.yo + 0.5D + (entity.getRandom().nextFloat() * entity.getBbHeight()), entity.zo + (entity.getRandom().nextFloat() * entity.getBbWidth() * 2.0F) - entity.getBbWidth(), entity.getRandom().nextGaussian() * 0.02D, entity.getRandom().nextGaussian() * 0.02D, entity.getRandom().nextGaussian() * 0.02D);
                    }
                    return InteractionResult.SUCCESS;
                }

            }
        }
        return InteractionResult.PASS;
    }
}
