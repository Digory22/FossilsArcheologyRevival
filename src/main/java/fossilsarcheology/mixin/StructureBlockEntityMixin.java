package fossilsarcheology.mixin;

import net.minecraft.world.level.block.entity.StructureBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(StructureBlockEntity.class)
public class StructureBlockEntityMixin {
    @ModifyConstant(method = "loadAdditional", constant = @Constant(intValue = 48), require = 6, allow = 6)
    public int onReadNBT(int constant) {
        return 4096;
    }

    @ModifyConstant(method = "loadAdditional", constant = @Constant(intValue = -48), require = 3, allow = 3)
    public int onReadNBT2(int constant) {
        return -4096;
    }
}
