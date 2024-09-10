package fossilsarcheology.server.entity.projectile;

import fossilsarcheology.server.entity.FAEntityRegistry;
import fossilsarcheology.server.item.FAItemRegistry;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.level.Level;

public class AncientJavelinEntity extends JavelinEntity {
    private boolean lightning = false;

    public AncientJavelinEntity(Level world) {
        super((EntityType<? extends JavelinEntity>) FAEntityRegistry.getTypeFromClass(AncientJavelinEntity.class).getFirst(), world);
    }

    public AncientJavelinEntity(Level world, int damage, double x, double y, double z) {
        super(world, Tiers.WOOD, damage, x, y, z);
        this.setBaseDamage(10D);
    }

    public AncientJavelinEntity(Level world, int damage, LivingEntity shooter) {
        super(world, Tiers.WOOD, damage, shooter);
        this.setBaseDamage(10D);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        compound.putBoolean("LightningShot", this.lightning);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        this.lightning = compound.getBoolean("LightningShot");
    }

    @Override
    public void tick() {
        if (this.inGround && !this.lightning) {
            if (this.random.nextInt(100) < 30) {
                var entity = EntityType.LIGHTNING_BOLT.create(this.level());
                entity.absMoveTo(this.xo, this.yo, this.zo);
                this.level().addFreshEntity(entity);
            }
            this.lightning = true;
        }
        super.tick();
    }

    @SuppressWarnings("deprecation")
    @Override
    protected ItemStack getPickupItem() {
        var stack = new ItemStack(FAItemRegistry.ANCIENT_JAVELIN, 1);
        stack.setDamageValue(stack.getMaxDamage() - this.itemDamage);
        return stack;
    }
}
