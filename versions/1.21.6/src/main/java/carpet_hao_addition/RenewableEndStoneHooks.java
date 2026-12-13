package carpet_hao_addition;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeKeys;

/** Tests the generation position, never the water/lava source or the terrain height. */
public final class RenewableEndStoneHooks {
    private RenewableEndStoneHooks() {
    }

    public static BlockState replace(World world, BlockPos pos, BlockState original) {
        // Explicitly preserve obsidian, basalt and any other vanilla/modded product.
        if ((original.isOf(Blocks.STONE) || original.isOf(Blocks.COBBLESTONE))
                && RenewableEndStoneSettings.isEnabled()
                && world.getRegistryKey().equals(World.END)
                && world.getBiome(pos).matchesKey(BiomeKeys.END_HIGHLANDS)) {
            return Blocks.END_STONE.getDefaultState();
        }
        return original;
    }
}
