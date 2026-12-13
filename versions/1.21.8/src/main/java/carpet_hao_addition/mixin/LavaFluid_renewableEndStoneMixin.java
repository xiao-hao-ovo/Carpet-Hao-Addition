package carpet_hao_addition.mixin;

import carpet_hao_addition.RenewableEndStoneHooks;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;

import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.util.math.Direction;
import net.minecraft.world.WorldAccess;
import net.minecraft.fluid.FluidState;
import net.minecraft.fluid.LavaFluid;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/** Replace only the resulting state; vanilla placement, events and return values are retained. */
@Mixin(LavaFluid.class)
public abstract class LavaFluid_renewableEndStoneMixin {
    @ModifyExpressionValue(method = "flow", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/block/Block;getDefaultState()Lnet/minecraft/block/BlockState;"))
    private BlockState hao$renewableEndStone(BlockState original, WorldAccess worldAccess, BlockPos pos,
            BlockState state, Direction direction, FluidState fluidState) {
        if (worldAccess instanceof World world) {
            return RenewableEndStoneHooks.replace(world, pos, original);
        }
        return original;
    }
}
