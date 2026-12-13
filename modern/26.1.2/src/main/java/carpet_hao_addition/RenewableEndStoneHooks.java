package carpet_hao_addition;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

/** Tests the generation position, never the water/lava source or the terrain height. */
public final class RenewableEndStoneHooks {
    private RenewableEndStoneHooks() {
    }

    public static BlockState replace(Level world, BlockPos pos, BlockState original) {
        // Explicitly preserve obsidian, basalt and any other vanilla/modded product.
        if ((original.is(Blocks.STONE) || original.is(Blocks.COBBLESTONE))
                && RenewableEndStoneSettings.isEnabled()
                && world.dimension().equals(Level.END)
                && world.getBiome(pos).is(Biomes.END_HIGHLANDS)) {
            return Blocks.END_STONE.defaultBlockState();
        }
        return original;
    }
}
