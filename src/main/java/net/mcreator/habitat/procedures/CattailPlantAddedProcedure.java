package net.mcreator.habitat.procedures;

import net.neoforged.bus.api.Event;

public class CattailPlantAddedProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		if ((world.getBlockState(BlockPos.containing(x, y + 1, z))).getBlock() == Blocks.WATER) {
			world.destroyBlock(BlockPos.containing(x, y, z), false);
		}
	}
}
