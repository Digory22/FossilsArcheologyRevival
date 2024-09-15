package fossilsarcheology.server.block;

import fossilsarcheology.Revival;
import fossilsarcheology.server.api.DefaultRenderedItem;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Portal;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.portal.DimensionTransition;
import net.minecraft.world.phys.AABB;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class AnuPortalBlock extends Block implements DefaultRenderedItem, Portal {
    public AnuPortalBlock() {
        super(BlockBehaviour.Properties.ofFullCopy(Blocks.NETHER_PORTAL)
            .strength(60000000.0F)
            .sound(SoundType.GLASS)
            .lightLevel(value -> 7)
        );
    }

    @Override
    protected boolean isCollisionShapeFullBlock(BlockState state, BlockGetter level, BlockPos pos) {
        return false;
    }

    @Override
    protected boolean isOcclusionShapeFullBlock(BlockState state, BlockGetter level, BlockPos pos) {
        return false;
    }

    @SuppressWarnings("deprecation")
    @Deprecated
    public void addCollisionBoxToList(BlockState state, Level worldIn, BlockPos pos, AABB entityBox, List<AABB> collidingBoxes, @Nullable Entity entityIn, boolean isActualState) {
    }

    @Override
    protected void entityInside(BlockState state, Level world, BlockPos pos, Entity entity) {
        if (entity.canUsePortal(false)) {
            //entity.setAsInsidePortal(this, pos);
            if (entity instanceof Player player) {
                player.displayClientMessage(Component.literal("hey so this is broken rn lmao"), false);
            }
        }
    }

    @Override
    @Environment(EnvType.CLIENT)
    public void animateTick(BlockState stateIn, Level world, BlockPos pos, RandomSource rand) {
        super.animateTick(stateIn, world, pos, rand);
        if (rand.nextInt(100) == 0) {
            world.playLocalSound((double) pos.getX() + 0.5D, (double) pos.getY() + 0.5D, (double) pos.getZ() + 0.5D, SoundEvents.PORTAL_AMBIENT, SoundSource.BLOCKS, 1.5F, rand.nextFloat() * 0.4F + 0.8F, false);
        }
        int x = pos.getX();
        int y = pos.getY();
        int z = pos.getZ();
        for (int l = x - 2; l <= x + 2; ++l) {
            for (int i1 = z - 2; i1 <= z + 2; ++i1) {
                if (l > x - 2 && l < x + 2 && i1 == z - 1) {
                    i1 = z + 2;
                }
                if (rand.nextInt(16) == 0) {
                    for (int j1 = y; j1 <= y + 1; ++j1) {
                        if (!world.isEmptyBlock(new BlockPos((l - x) / 2 + x, j1, (i1 - z) / 2 + z))) {
                            break;
                        }
                        world.addParticle(ParticleTypes.PORTAL, x + 0.5D, y + 0.5D, z + 0.5D, (double) ((float) (l - x) + rand.nextFloat()) - 0.5D, (float) (j1 - y) - rand.nextFloat() - 1.0F, (double) ((float) (i1 - z) + rand.nextFloat()) - 0.5D);
                    }
                }
            }
        }
    }

    @Nullable
    @Override
    public DimensionTransition getPortalDestination(ServerLevel level, Entity e, BlockPos pos) {
        if (level.dimension().equals(Revival.CONFIG_OPTIONS.dimensionIDDarknessLair)) {
            return new DimensionTransition(level.getServer().getLevel(Revival.CONFIG_OPTIONS.homePortalExitDimension), e, entity -> {
                if (entity instanceof ServerPlayer serverPlayer && serverPlayer.getRespawnPosition() != null && serverPlayer.getRespawnDimension().equals(Revival.CONFIG_OPTIONS.homePortalExitDimension)) {
                    BlockPos bedPos = ((ServerPlayer) entity).getRespawnPosition();
                    entity.absMoveTo(bedPos.getX() + 0.5D, bedPos.getY() + 1.5D, bedPos.getZ() + 0.5D, 0.0F, 0.0F);

                } else {
                    BlockPos height = entity.level().getHeightmapPos(Heightmap.Types.WORLD_SURFACE, entity.blockPosition());
                    entity.absMoveTo(height.getX() + 0.5D, Math.max(height.getY(), 64) + 0.5D, height.getZ() + 0.5D, entity.getYRot(), 0.0F);
                }

                entity.setDeltaMovement(0.0, 0.0, 0.0);
            });
        } else {
            return new DimensionTransition(level.getServer().getLevel(Revival.CONFIG_OPTIONS.dimensionIDDarknessLair), e, entity -> {
                e.absMoveTo(-74, 63, -115, entity.getYRot(), 0f);
                int i = Mth.floor(entity.xo);
                int j = Mth.floor(entity.yo);
                int k = Mth.floor(entity.zo);
                byte b0 = 1;
                byte b1 = 0;
                for (int i1 = -2; i1 <= 2; ++i1) {
                    for (int j1 = -2; j1 <= 2; ++j1) {
                        int k1 = i + i1;
                        int i2 = k + j1;
                        e.level().setBlockAndUpdate(new BlockPos(k1, 60, i2), Blocks.OBSIDIAN.defaultBlockState());
                    }
                }

                entity.setDeltaMovement(0.0, 0.0, 0.0);
            });
        }
    }

    @Override
    public int getPortalTransitionTime(ServerLevel level, Entity entity) {
        return 10;
    }
}
