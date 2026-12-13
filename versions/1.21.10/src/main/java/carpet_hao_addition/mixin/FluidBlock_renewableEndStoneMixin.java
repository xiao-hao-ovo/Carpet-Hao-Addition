package carpet_hao_addition.mixin;

import carpet_hao_addition.RenewableEndStoneHooks;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;

import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.FluidBlock;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/** Replace only the resulting state; vanilla placement, events and return values are retained. */
@Mixin(FluidBlock.class)
public abstract class FluidBlock_renewableEndStoneMixin {
    @ModifyExpressionValue(method = "receiveNeighborFluids", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/block/Block;getDefaultState()Lnet/minecraft/block/BlockState;"))
    private BlockState hao$renewableEndStone(BlockState original, World world, BlockPos pos, BlockState state) {
        return RenewableEndStoneHooks.replace(world, pos, original);
    }
}
