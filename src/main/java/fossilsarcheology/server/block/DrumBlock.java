package fossilsarcheology.server.block;

import fossilsarcheology.client.sound.FASoundRegistry;
import fossilsarcheology.server.api.DefaultRenderedItem;
import fossilsarcheology.server.item.FAItemRegistry;
import fossilsarcheology.server.tab.FATabRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;

public class DrumBlock extends Block implements DefaultRenderedItem {
    private static final int DRUM_COUNT = 2;

    public static final IntegerProperty DRUMS = IntegerProperty.create("drums", 0, DRUM_COUNT);

    public DrumBlock() {
        super(Properties.ofFullCopy(Blocks.OAK_PLANKS)
            .randomTicks()
            .sound(SoundType.WOOD)
        );
        this.registerDefaultState(this.defaultBlockState().setValue(DRUMS, 0));
        FAItemRegistry.setItemId(this, "drum");
        FAItemRegistry.addItemToCreativeTab(this, FATabRegistry.BLOCKS);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        int count = state.getValue(DRUMS);
        if (count < DRUM_COUNT) {
            level.setBlock(pos, state.setValue(DRUMS, count + 1), 3);
        } else {
            level.setBlock(pos, state.setValue(DRUMS, 0), 3);
        }
        level.playSound(player, pos, FASoundRegistry.DRUM_SINGLE, SoundSource.BLOCKS, 1, 1);
        return InteractionResult.SUCCESS;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(DRUMS);
    }
}
