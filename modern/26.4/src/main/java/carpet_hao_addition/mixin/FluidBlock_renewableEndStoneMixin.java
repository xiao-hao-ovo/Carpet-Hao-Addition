package carpet_hao_addition.mixin;

import carpet_hao_addition.RenewableEndStoneHooks;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.LiquidBlock;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/** Replace only the resulting state; vanilla placement, events and return values are retained. */
@Mixin(LiquidBlock.class)
public abstract class FluidBlock_renewableEndStoneMixin {
    @ModifyExpressionValue(method = "shouldSpreadLiquid", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/level/block/Block;defaultBlockState()Lnet/minecraft/world/level/block/state/BlockState;"))
    private BlockState hao$renewableEndStone(BlockState original, Level world, BlockPos pos, BlockState state) {
        return RenewableEndStoneHooks.replace(world, pos, original);
    }
}
