package fossilsarcheology.server.block;

import fossilsarcheology.Revival;
import fossilsarcheology.client.sound.FASoundRegistry;
import fossilsarcheology.server.entity.monster.EntityTarSlime;
import fossilsarcheology.server.item.FAItemRegistry;
import io.github.fabricators_of_create.porting_lib.fluids.FluidType;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.core.Direction;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.phys.AABB;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.level.Level;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;
import java.util.Random;

public class TarBlock extends LiquidBlock {
    public TarBlock() {
        super(FAFluidRegistry.TAR_FLUID, Properties.of()
            .liquid()
            .mapColor(MapColor.COLOR_BLACK)
            .pushReaction(PushReaction.DESTROY)
            .replaceable()
            .forceSolidOff()
            .randomTicks()
            .isSuffocating(($, $$, $$$) -> true)
        );
        //this.setLightOpacity(1);
        FAItemRegistry.setItemId(this, "tar");
    }

    @Override
    protected boolean skipRendering(BlockState blockState, BlockState neighbor, Direction side) {
        return neighbor.getBlock() != blockState.getBlock() || !(neighbor.getBlock() == blockState.getBlock() || (!Block.isExceptionForConnection(neighbor) && !neighbor.isAir())) && (side == Direction.UP || neighbor.getBlock() instanceof ChestBlock || super.skipRendering(blockState, neighbor, side));
    }

    /*public int getFlammability(IBlockAccess world, BlockPos pos, Direction face) {
        return 30;
    }*/

    @Override
    protected VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return Shapes.empty();
    }

    @Override
    protected void tick(BlockState state, ServerLevel world, BlockPos pos, RandomSource rand) {
        super.tick(state, world, pos, rand);
        if (world.getDifficulty() != Difficulty.PEACEFUL && Revival.CONFIG_OPTIONS.spawnTarSlimes && Revival.CONFIG_OPTIONS.tarSlimeSpawnRate > 0 && rand.nextInt(this.getFluidState(state).isSource() ? Revival.CONFIG_OPTIONS.tarSlimeSpawnRate : Revival.CONFIG_OPTIONS.tarSlimeSpawnRate * 15) == 0) {
            double spawnRange = 16;
            int k = world.getEntitiesOfClass(EntityTarSlime.class, (new AABB((double)pos.getX(), (double)pos.getY(), (double)pos.getZ(), (double)(pos.getX() + 1), (double)(pos.getY() + 1), (double)(pos.getZ() + 1))).inflate((double)spawnRange)).size();
            if(k < 6){
                EntityTarSlime tarSlime = new EntityTarSlime(world);
                tarSlime.finalizeSpawn(world, world.getCurrentDifficultyAt(pos), MobSpawnType.NATURAL, null);
                tarSlime.absMoveTo(pos.getX() + 0.5D, pos.getY() + 0.5D, pos.getZ() + 0.5D, 0, 0);
                if (!world.isClientSide) {
                    world.addFreshEntity(tarSlime);
                }
            }
        }
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel worldIn, BlockPos pos, RandomSource rand) {
        if (rand.nextInt(200) == 0) {
            worldIn.playLocalSound((double) pos.getX() + 0.5D, (double) pos.getY() + 0.5D, (double) pos.getZ() + 0.5D, FASoundRegistry.TAR, SoundSource.BLOCKS, 0.5F, rand.nextFloat() * 0.4F + 0.8F, false);
        }
        if (rand.nextInt(3) == 0) {
            float posX = pos.getX() + rand.nextFloat();
            int level = state.getValue(LEVEL);
            float percentage = level >= 8 ? 0 : (level + 1) / 9.0F;
            float posY = pos.getY() + Math.max(1 - percentage, 0.25F);
            float posZ = pos.getZ() + rand.nextFloat();
            double motX = (rand.nextDouble() - 0.5D) * 0.3;
            double motY = 0.3 * rand.nextDouble() + 0.2D;
            double motZ = (rand.nextDouble() - 0.5D) * 0.3;
            Revival.PROXY.spawnFAParticle("tar_bubble", posX, posY, posZ, motX, motY, motZ);
        }
    }

    // TODO: is this even correct
    @Override
    public boolean shouldSpreadLiquid(Level world, BlockPos pos, BlockState state) {
        if (world.isEmptyBlock(pos)) {
            return true;
        }
        Block block = state.getBlock();
        if (block == this) {
            return false;
        }
        if (state.blocksMotion() || state.getFluidState().is(Fluids.WATER) || state.is(BlockTags.PORTALS)) {
            return false;
        }
        int density = Optional.ofNullable(this.getFluidState(state).getFluidType()).map(FluidType::getDensity).orElse(0);
        if (density == Integer.MAX_VALUE) {
            //block.dropBlockAsItem(world, pos, state, 0);
            return true;
        }
        return Optional.ofNullable(this.getFluidState(state).getFluidType()).map(FluidType::getDensity).orElse(0) > density;
    }

    @Override
    protected void entityInside(BlockState state, Level world, BlockPos pos, Entity entity) {
        if (entity instanceof EntityTarSlime) {
            LivingEntity living = (LivingEntity) entity;
            living.setDeltaMovement(living.getDeltaMovement().add(0.0, 0.1, 0.0));
            living.fallDistance = 0;
        } else if (entity instanceof LivingEntity) {
            LivingEntity living = (LivingEntity) entity;
            living.setDeltaMovement(living.getDeltaMovement().multiply(0.1, 1.0, 0.1));
            living.fallDistance = 0.0f;
        } else if (entity instanceof ItemEntity) {
            entity.setDeltaMovement(entity.getDeltaMovement().multiply(0.1, 0.1, 0.1));
            if ((int) Math.floor(entity.yo + 0.875D) == pos.getY()) {
                entity.playSound(SoundEvents.GENERIC_SWIM, 0.4F, 0.6F + world.random.nextFloat() * 0.4F);
                entity.remove(Entity.RemovalReason.KILLED);
            }
        }
    }

}
