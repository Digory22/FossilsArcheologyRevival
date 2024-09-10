package fossilsarcheology.server.item;

import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.entity.projectile.AncientJavelinEntity;
import fossilsarcheology.server.entity.projectile.JavelinEntity;
import fossilsarcheology.server.tab.FATabRegistry;
import net.minecraft.core.registries.Registries;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;

public class JavelinItem extends Item implements DefaultRenderedItem {
    public final Tiers material;
    private final boolean ancient;

    public JavelinItem(Tiers material, String name, boolean ancient) {
        super(new Item.Properties()
            .stacksTo(16)
            .durability(30)
        );
        this.material = material;
        this.ancient = ancient;
        FAItemRegistry.setItemId(this, name);
        FAItemRegistry.addItemToCreativeTab(this, FATabRegistry.ITEMS);
    }

    @Override
    public void releaseUsing(ItemStack stack, Level world, LivingEntity entity, int timeLeft) {
        if (entity instanceof Player) {
            Player player = (Player) entity;
            boolean infinite = player.isCreative() || EnchantmentHelper.getItemEnchantmentLevel(
                world.registryAccess().registryOrThrow(Registries.ENCHANTMENT).getHolderOrThrow(Enchantments.INFINITY),
                stack
            ) > 0;
            int time = this.getUseDuration(stack, entity) - timeLeft;
            float speed = (float) time / 20.0F;
            speed = (speed * speed + speed * 2.0F) / 3.0F;
            if (speed < 0.1) {
                return;
            }
            if (speed > 1.0F) {
                speed = 1.0F;
            }
            int damage = stack.getMaxDamage() - (stack.getDamageValue() + (player.isCreative() ? 0 : 1));
            JavelinEntity javelin;
            if (!this.ancient) {
                javelin = new JavelinEntity(world, this.material, damage, player);
            } else {
                javelin = new AncientJavelinEntity(world, damage, player);
            }
            javelin.shoot(player.getXRot(), player.getYRot(), 0.0F, speed * 2.0F, 1.0F);
            if (speed >= 1.0F) {
                javelin.setCritArrow(true);
            }
            int power = EnchantmentHelper.getItemEnchantmentLevel(world.registryAccess().registryOrThrow(Registries.ENCHANTMENT).getHolderOrThrow(Enchantments.POWER), stack);
            if (power > 0) {
                javelin.setBaseDamage(javelin.getBaseDamage() + power * 0.5 + 0.5D);
            }
            int punch = EnchantmentHelper.getItemEnchantmentLevel(world.registryAccess().registryOrThrow(Registries.ENCHANTMENT).getHolderOrThrow(Enchantments.PUNCH), stack);
            if (punch > 0) {
                javelin.setKnockbackStrength(punch);
            }
            if (EnchantmentHelper.getItemEnchantmentLevel(world.registryAccess().registryOrThrow(Registries.ENCHANTMENT).getHolderOrThrow(Enchantments.FLAME), stack) > 0) {
                javelin.setRemainingFireTicks(100);
            }
            world.playLocalSound(player.xo, player.yo, player.zo, SoundEvents.ARROW_SHOOT, SoundSource.NEUTRAL, 1.0F, 1.0F / (world.random.nextFloat() * 0.4F + 1.2F) + speed * 0.5F, false);
            if (!infinite) {
                stack.shrink(1);
            } else {
                javelin.pickup = AbstractArrow.Pickup.ALLOWED;
            }
            if (!world.isClientSide) {
                world.addFreshEntity(javelin);
            }
        }
    }

    @Override
    public int getUseDuration(ItemStack stack, LivingEntity entity) {
        return 720000;
    }

    @Override
    public UseAnim getUseAnimation(ItemStack stack) {
        return UseAnim.BOW;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level world, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (player.isCreative() || player.getInventory().contains(stack)) {
            player.swing(hand);
            return InteractionResultHolder.success(stack);
        }
        return InteractionResultHolder.pass(stack);
    }

    @Override
    public int getEnchantmentValue() {
        return 1;
    }
}
