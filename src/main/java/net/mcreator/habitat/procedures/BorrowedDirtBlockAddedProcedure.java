package net.mcreator.habitat.procedures;

import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.core.BlockPos;

import net.mcreator.habitat.init.HabitatModBlocks;
import net.mcreator.habitat.HabitatMod;

public class BorrowedDirtBlockAddedProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		HabitatMod.queueServerWork(1, () -> {
			if ((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == HabitatModBlocks.BORROWED_DIRT.get()) {
				{
					int _value = 1;
					BlockPos _pos = BlockPos.containing(x, y, z);
					BlockState _bs = world.getBlockState(_pos);
					if (_bs.getBlock().getStateDefinition().getProperty("animation") instanceof IntegerProperty _integerProp && _integerProp.getPossibleValues().contains(_value))
						world.setBlock(_pos, _bs.setValue(_integerProp, _value), 3);
				}
			}
		});
	}
}
