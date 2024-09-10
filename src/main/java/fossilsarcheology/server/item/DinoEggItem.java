package fossilsarcheology.server.item;

import fossilsarcheology.Revival;
import fossilsarcheology.client.sound.FASoundRegistry;
import fossilsarcheology.server.advancement.EggTrigger;
import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.entity.EntityDinosaurEgg;
import fossilsarcheology.server.entity.prehistoric.EntityPrehistoric;
import fossilsarcheology.server.entity.prehistoric.OrderType;
import fossilsarcheology.server.entity.prehistoric.PrehistoricEntityType;
import fossilsarcheology.server.entity.prehistoric.PrehistoricEntityTypeAI;
import fossilsarcheology.server.entity.utility.FossilsPlayerProperties;
import fossilsarcheology.server.fabric.EntityProperties;
import fossilsarcheology.server.message.MessageUpdateEgg;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;

public class DinoEggItem extends PrehistoricItemEntity implements DefaultRenderedItem {
    public static final EggTrigger EGG_TRIGGER = CriteriaTriggers.register("fossil:egg", new EggTrigger());

    public DinoEggItem(PrehistoricEntityType type) {
        super("egg", type, new Properties()
            .component(DataComponents.MAX_STACK_SIZE, 1)
        );
    }

    public void baseTick(ItemStack stack, Level worldIn, Entity entityIn, int itemSlot, boolean isSelected) {
        if (!worldIn.isClientSide && entityIn instanceof ServerPlayer) {
            EGG_TRIGGER.trigger((ServerPlayer) entityIn);
        }
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        BlockPos pos = context.getClickedPos();
        Level world = context.getLevel();
        Direction facing = context.getClickedFace();
        Player player = context.getPlayer();
        InteractionHand hand = context.getHand();
        BlockPos blockpos1 = pos.above();
        boolean flag1 = !world.isEmptyBlock(blockpos1) && !world.getBlockState(blockpos1).canBeReplaced(new BlockPlaceContext(player, hand, context.getItemInHand(), new BlockHitResult(blockpos1.getCenter(), context.getClickedFace(), blockpos1, false)));
        if (flag1) {
            return InteractionResult.FAIL;
        }
        BlockPos offset = pos.relative(facing);
        boolean success = this.spawnEgg(world, player, this.type, offset.getX() + 0.5F, offset.getY() + 0.5F, offset.getZ() + 0.5F);
        if (success && !player.isCreative()) {
            player.getItemInHand(hand).shrink(1);
        }
        return success ? InteractionResult.SUCCESS : InteractionResult.FAIL;
    }

    private boolean spawnEgg(Level world, Player player, PrehistoricEntityType type, double x, double y, double z) {
        Entity egg;
        if (!type.isVivariousAquatic()) {
            egg = new EntityDinosaurEgg(world, type);
            egg.absMoveTo(x, y, z, world.random.nextFloat() * 360.0F, 0.0F);
            if (!world.isClientSide) {
                world.addFreshEntity(egg);
            }
            ((EntityDinosaurEgg) egg).selfType = type;
            if (!world.isClientSide) {
                Revival.NETWORK_WRAPPER.sendToAll(new MessageUpdateEgg(egg.getId(), type.ordinal()));
            }
            return true;
        } else {
            egg = type.invokeClass(world);
            if (egg != null) {
                egg.absMoveTo(x, y, z, world.random.nextFloat() * 360.0F, 0.0F);

                if (egg instanceof EntityPrehistoric) {
                    EntityPrehistoric prehistoric = (EntityPrehistoric) egg;
                    prehistoric.finalizeSpawn((ServerLevel) world, world.getCurrentDifficultyAt(prehistoric.blockPosition()), MobSpawnType.NATURAL, null);
                    prehistoric.setAgeInDays(0);
                    prehistoric.grow(0);
                    prehistoric.updateAbilities();
                    prehistoric.setNoAi(false);
                    if (prehistoric.aiTameType() == PrehistoricEntityTypeAI.Taming.IMPRINTING) {
                        prehistoric.setTame(true, true);
                        prehistoric.setOwnerUUID(player.getUUID());
                        FossilsPlayerProperties properties = EntityProperties.getProperties(player, FossilsPlayerProperties.class);
                        if (properties != null && !properties.hasHatchedDinosaur) {
                            properties.hasHatchedDinosaur = true;
                            Revival.PROXY.playSound(FASoundRegistry.MUSIC_FIRST_DINOSAUR);
                        }
                        prehistoric.setOwnerDisplayName(player.getScoreboardName());
                        prehistoric.currentOrder = OrderType.WANDER;
                        prehistoric.setHealth((float) prehistoric.baseHealth);
                    }
                }
                if (!world.isClientSide) {
                    world.addFreshEntity(egg);
                }
            }
        }
        return egg != null;
    }
}
