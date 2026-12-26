package net.mcreator.habitat.procedures;

import net.neoforged.bus.api.Event;

public class TwigPlantAddedProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		double varient = 0;
		if (!world.isClientSide()) {
			varient = Math.random();
			if (varient > 0.75) {
				{
					BlockPos _bp = BlockPos.containing(x, y, z);
					BlockState _bs = HabitatModItems.DELETED_MOD_ELEMENT.get().defaultBlockState();
					BlockState _bso = world.getBlockState(_bp);
					for (Property<?> _propertyOld : _bso.getProperties()) {
						Property _propertyNew = _bs.getBlock().getStateDefinition().getProperty(_propertyOld.getName());
						if (_propertyNew != null && _bs.getValue(_propertyNew) != null)
							try {
								_bs = _bs.setValue(_propertyNew, _bso.getValue(_propertyOld));
							} catch (Exception e) {
							}
					}
					world.setBlock(_bp, _bs, 3);
				}
			} else if (varient > 0.5) {
				{
					BlockPos _bp = BlockPos.containing(x, y, z);
					BlockState _bs = HabitatModItems.DELETED_MOD_ELEMENT.get().defaultBlockState();
					BlockState _bso = world.getBlockState(_bp);
					for (Property<?> _propertyOld : _bso.getProperties()) {
						Property _propertyNew = _bs.getBlock().getStateDefinition().getProperty(_propertyOld.getName());
						if (_propertyNew != null && _bs.getValue(_propertyNew) != null)
							try {
								_bs = _bs.setValue(_propertyNew, _bso.getValue(_propertyOld));
							} catch (Exception e) {
							}
					}
					world.setBlock(_bp, _bs, 3);
				}
			} else if (varient > 0.25) {
				{
					BlockPos _bp = BlockPos.containing(x, y, z);
					BlockState _bs = HabitatModItems.DELETED_MOD_ELEMENT.get().defaultBlockState();
					BlockState _bso = world.getBlockState(_bp);
					for (Property<?> _propertyOld : _bso.getProperties()) {
						Property _propertyNew = _bs.getBlock().getStateDefinition().getProperty(_propertyOld.getName());
						if (_propertyNew != null && _bs.getValue(_propertyNew) != null)
							try {
								_bs = _bs.setValue(_propertyNew, _bso.getValue(_propertyOld));
							} catch (Exception e) {
							}
					}
					world.setBlock(_bp, _bs, 3);
				}
			}
		}
	}
}
