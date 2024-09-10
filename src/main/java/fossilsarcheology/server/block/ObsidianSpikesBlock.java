package fossilsarcheology.server.block;

import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.entity.monster.EntityAnu;
import fossilsarcheology.server.fabric.CustomRenderLayerBlock;
import fossilsarcheology.server.item.FAItemRegistry;
import fossilsarcheology.server.tab.FATabRegistry;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.Containers;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.AnvilBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.AABB;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class ObsidianSpikesBlock extends Block implements DefaultRenderedItem, CustomRenderLayerBlock {
    protected static final AABB SPIKES_AABB = new AABB(0.0F, 0.0F, 0.0F, 1.0F, 0.5F, 1.0F);

    public ObsidianSpikesBlock() {
        super(Properties.ofFullCopy(Blocks.STONE)
            .strength(50f, 2000f)
            .sound(SoundType.STONE)
        );

        FAItemRegistry.addItemToCreativeTab(this, FATabRegistry.BLOCKS);
        FAItemRegistry.setItemId(this, "obsidian_spikes");
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return Shapes.create(SPIKES_AABB);
    }

    @Override
    protected VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return Shapes.empty();
    }

    @Override
    @Environment(EnvType.CLIENT)
    public RenderType getRenderLayer() {
        return RenderType.cutout();
    }

    @Override
    protected boolean isOcclusionShapeFullBlock(BlockState state, BlockGetter level, BlockPos pos) {
        return false;
    }

    @Override
    protected boolean isCollisionShapeFullBlock(BlockState state, BlockGetter level, BlockPos pos) {
        return false;
    }

    @Override
    protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        return super.canSurvive(state, level, pos) && this.canBlockStay(level, pos);
    }

    public boolean canBlockStay(LevelReader worldIn, BlockPos pos) {
        return worldIn.getBlockState(pos.below()).isSolid();
    }

    @Override
    protected void neighborChanged(BlockState state, Level worldIn, BlockPos pos, Block neighborBlock, BlockPos neighborPos, boolean movedByPiston) {
        if (!this.canBlockStay(worldIn, pos)) {
            Containers.dropItemStack(worldIn, pos.getX(), pos.getY(), pos.getZ(), new ItemStack(this));
            worldIn.removeBlock(pos, false);
        }
    }

    @Override
    protected void entityInside(BlockState state, Level level, BlockPos pos, Entity entity) {
        if (!(entity instanceof EntityAnu)) {
            entity.hurt(entity.damageSources().cactus(), 4.0F);
            if (entity instanceof LivingEntity && entity.getDeltaMovement().x != 0 && entity.getDeltaMovement().z != 0) {
                ((LivingEntity) entity).knockback(0.5F, entity.getDeltaMovement().x, entity.getDeltaMovement().z);
            }
        }
    }
}
