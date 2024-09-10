package fossilsarcheology.server.entity.prehistoric;


import fossilsarcheology.Revival;
import fossilsarcheology.client.sound.FASoundRegistry;
import fossilsarcheology.server.entity.FAEntityRegistry;
import fossilsarcheology.server.item.FAItemRegistry;
import fossilsarcheology.server.util.LootTableList;
import io.github.fabricators_of_create.porting_lib.tags.Tags;
import net.fabricmc.api.EnvType;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.horse.AbstractChestedHorse;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.storage.loot.LootTable;
import org.jetbrains.annotations.Nullable;

public class EntityQuagga extends AbstractChestedHorse {

    public static final ResourceLocation LOOT = LootTableList.register(ResourceLocation.fromNamespaceAndPath("fossil", "prehistoric/quagga"));

    public EntityQuagga(Level par1World) {
        super(FAEntityRegistry.getSingleTypeFromClass(EntityQuagga.class), par1World);
    }

    public static AttributeSupplier.Builder createQuaggaAttributes() {
        return AbstractChestedHorse.createBaseChestedHorseAttributes();
    }

    @Override
    public boolean requiresCustomPersistence() {
        return true;
    }

    @Nullable
    protected ResourceKey<LootTable> getDefaultLootTable() {
        return ResourceKey.create(Registries.LOOT_TABLE, LOOT);
    }

    protected SoundEvent getAmbientSound() {
        super.getAmbientSound();
        return FASoundRegistry.QUAGGA_LIVING;
    }

    protected SoundEvent getDeathSound() {
        super.getDeathSound();
        return FASoundRegistry.QUAGGA_DEATH;
    }

    protected SoundEvent getHurtSound(DamageSource damageSourceIn) {
        super.getHurtSound(damageSourceIn);
        return FASoundRegistry.QUAGGA_HURT;
    }

    public boolean canMate(Animal otherAnimal) {
        if (otherAnimal == this) {
            return false;
        } else if (!(otherAnimal instanceof EntityQuagga)) {
            return false;
        } else {
            return this.canBreed() && ((EntityQuagga) otherAnimal).canBreed();
        }
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack itemstack = player.getItemInHand(hand);
        boolean flag = !itemstack.isEmpty();
        if (itemstack != null && FabricLoader.getInstance().getEnvironmentType() == EnvType.CLIENT && itemstack.getItem() == FAItemRegistry.DINOPEDIA) {
            Revival.PEDIA_OBJECT = this;
            Revival.PROXY.openPedia();
            return InteractionResult.SUCCESS;
        }
        if (flag && (itemstack.getItem() instanceof SpawnEggItem || itemstack.getItem() == Item.byBlock(Blocks.CHEST))) {
            return super.mobInteract(player, hand);
        } else {
            if (!this.isBaby()) {
                if (this.isTamed() && player.isShiftKeyDown()) {
                    this.openCustomInventoryScreen(player);
                    return InteractionResult.SUCCESS;
                }

                if (this.hasControllingPassenger()) {
                    return super.mobInteract(player, hand);
                }
            }

            if (flag) {
                if (this.handleEating(player, itemstack)) {
                    if (!player.isCreative()) {
                        itemstack.shrink(1);
                    }

                    return InteractionResult.SUCCESS;
                }

                if (itemstack.interactLivingEntity(player, this, hand).consumesAction()) {
                    return InteractionResult.SUCCESS;
                }

                if (!this.isTamed()) {
                    this.makeMad();
                    return InteractionResult.SUCCESS;
                }

                boolean flag1 = !itemstack.isEmpty() && itemstack.getItem() instanceof AnimalArmorItem;
                boolean flag2 = !this.isBaby() && !this.isSaddled() && itemstack.getItem() == Items.SADDLE;

                if (flag1 || flag2) {
                    this.openCustomInventoryScreen(player);
                    return InteractionResult.SUCCESS;
                }
            }

            if (this.isBaby()) {
                return super.mobInteract(player, hand);
            } else {
                this.addPassenger(player);
                return super.mobInteract(player, hand);
            }
        }
    }

    @Nullable
    @Override
    public AgeableMob getBreedOffspring(ServerLevel level, AgeableMob ageable) {
        EntityQuagga abstracthorse = new EntityQuagga(this.level());
        this.setOffspringAttributes(ageable, abstracthorse);
        return abstracthorse;
    }

}