package fossilsarcheology.server.item;

import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.entity.FAEntityRegistry;
import fossilsarcheology.server.entity.monster.EntityFriendlyPigZombie;
import fossilsarcheology.server.tab.FATabRegistry;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.animal.Pig;
import net.minecraft.world.entity.monster.ZombifiedPiglin;
import net.minecraft.world.entity.monster.piglin.Piglin;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tiers;

import java.util.Random;

public class AncientSwordItem extends SwordItem implements DefaultRenderedItem {

    public AncientSwordItem() {
        super(Tiers.IRON, new Properties()
            .stacksTo(1)
            .durability(250)
        );
        FAItemRegistry.addItemToCreativeTab(this, FATabRegistry.ITEMS);
        FAItemRegistry.setItemId(this, "ancient_sword");
    }

    @Override
    public boolean hurtEnemy(ItemStack heldItem, LivingEntity targetEntity, LivingEntity player) {
        if (player instanceof Player) {
            if (this.checkHelmet((Player) player)) {
                if (targetEntity instanceof Pig || targetEntity instanceof ZombifiedPiglin || targetEntity instanceof Piglin) {
                    EntityFriendlyPigZombie fpz = new EntityFriendlyPigZombie(targetEntity.level());
                    fpz.absMoveTo(targetEntity.xo, targetEntity.yo, targetEntity.zo, targetEntity.getYRot(), targetEntity.getXRot());
                    fpz.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(Items.GOLDEN_SWORD));
                    if (!targetEntity.level().isClientSide) {
                        targetEntity.level().addFreshEntity(fpz);
                    }
                    fpz.tame((Player) player);
                    if(targetEntity instanceof AgeableMob){
                        fpz.setAge(((AgeableMob) targetEntity).getAge());
                    }
                    fpz.sendMessageToOwner("pigman.summon");
                    targetEntity.discard();
                    targetEntity.level().addFreshEntity(EntityType.LIGHTNING_BOLT.spawn((ServerLevel) targetEntity.level(), targetEntity.blockPosition(), MobSpawnType.EVENT));
                } else if (targetEntity != null && (new Random()).nextInt(5) == 0) {
                    targetEntity.level().addFreshEntity(FAEntityRegistry.ANCIENT_LIGHTNING.spawn((ServerLevel) targetEntity.level(), targetEntity.blockPosition(), MobSpawnType.EVENT));
                }
            }
            heldItem.hurtAndBreak(1, player, player.getUsedItemHand() == InteractionHand.MAIN_HAND ? EquipmentSlot.MAINHAND : EquipmentSlot.OFFHAND);
        }
        return true;
    }

    private boolean checkHelmet(Player player) {
        return player.getItemBySlot(EquipmentSlot.HEAD).getItem() == FAItemRegistry.ANCIENT_HELMET;
    }
}
