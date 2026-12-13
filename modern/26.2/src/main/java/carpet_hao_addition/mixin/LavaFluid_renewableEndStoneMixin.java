package carpet_hao_addition.mixin;

import carpet_hao_addition.RenewableEndStoneHooks;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.Direction;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.LavaFluid;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/** Replace only the resulting state; vanilla placement, events and return values are retained. */
@Mixin(LavaFluid.class)
public abstract class LavaFluid_renewableEndStoneMixin {
    @ModifyExpressionValue(method = "spreadTo", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/level/block/Block;defaultBlockState()Lnet/minecraft/world/level/block/state/BlockState;"))
    private BlockState hao$renewableEndStone(BlockState original, LevelAccessor worldAccess, BlockPos pos,
            BlockState state, Direction direction, FluidState fluidState) {
        if (worldAccess instanceof Level world) {
            return RenewableEndStoneHooks.replace(world, pos, original);
        }
        return original;
    }
}
