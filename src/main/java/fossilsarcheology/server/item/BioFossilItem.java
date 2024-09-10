package fossilsarcheology.server.item;

import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.entity.prehistoric.EntityPrehistoric;
import fossilsarcheology.server.entity.prehistoric.PrehistoricEntityType;
import fossilsarcheology.server.tab.FATabRegistry;
import fossilsarcheology.server.util.BlockStateUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

import java.util.Random;

public class BioFossilItem extends Item implements DefaultRenderedItem {
    private final boolean isTarFossil;

    public BioFossilItem(boolean isTarFossil) {
        super(new Properties()
            .component(DataComponents.MAX_STACK_SIZE, 64)
            .component(DataComponents.MAX_DAMAGE, 0)
        );
        this.isTarFossil = isTarFossil;
        FAItemRegistry.setItemId(this, isTarFossil ? "tar_fossil" : "biofossil");
        FAItemRegistry.addItemToCreativeTab(this, FATabRegistry.ITEMS);
    }

    public void tryPlaceIntoWorld(ItemStack stack, Player player, Level world, BlockPos pos) {
        EntityPrehistoric entity = (EntityPrehistoric) PrehistoricEntityType.getRandomBioFossil(new Random(), this.isTarFossil).invokeClass(world);
        while (entity == null) {
            entity = (EntityPrehistoric) PrehistoricEntityType.getRandomBioFossil(new Random(), this.isTarFossil).invokeClass(world);
        }
        if (entity != null) {
            entity.absMoveTo((double) pos.getX() + 0.5, pos.getY(), (double) pos.getZ() + 0.5D, -player.getYRot(), player.getXRot());
            entity.setYHeadRot(-player.getYRot());
            entity.yBodyRot = -player.getYRot();
            entity.setSkeleton(true);
            if (!world.isClientSide) {
                world.addFreshEntity(entity);
            }
            if (!player.isCreative()) {
                stack.shrink(1);
            }
        }
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level world, Player player, InteractionHand hand) {
        BlockHitResult result = this.rayTrace(world, player, true);
        ItemStack stack = player.getItemInHand(hand);
        if (result != null && result.getType() == HitResult.Type.BLOCK) {
            BlockPos pos = result.getBlockPos();
            if (BlockStateUtils.isSideSolid(world, pos, result.getDirection())) {
                this.tryPlaceIntoWorld(stack, player, world, pos.relative(result.getDirection()));
            }
        }
        return InteractionResultHolder.pass(stack);
    }

    private BlockHitResult rayTrace(Level worldIn, Player playerIn, boolean useLiquids) {
        float f = playerIn.getXRot();
        float f1 = playerIn.getYRot();
        double d0 = playerIn.xo;
        double d1 = playerIn.yo + (double)playerIn.getEyeHeight();
        double d2 = playerIn.zo;
        Vec3 vec3d = new Vec3(d0, d1, d2);
        float f2 = Mth.cos(-f1 * 0.017453292F - (float)Math.PI);
        float f3 = Mth.sin(-f1 * 0.017453292F - (float)Math.PI);
        float f4 = -Mth.cos(-f * 0.017453292F);
        float f5 = Mth.sin(-f * 0.017453292F);
        float f6 = f3 * f4;
        float f7 = f2 * f4;
        double d3 = playerIn.getAttributeValue(Attributes.BLOCK_INTERACTION_RANGE);
        Vec3 vec3d1 = vec3d.add((double)f6 * d3, (double)f5 * d3, (double)f7 * d3);
        return worldIn.clip(new ClipContext(vec3d, vec3d1, ClipContext.Block.COLLIDER, useLiquids ? ClipContext.Fluid.ANY : ClipContext.Fluid.NONE, playerIn));
    }
}
