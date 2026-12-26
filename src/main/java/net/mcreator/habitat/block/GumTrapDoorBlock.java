
package net.mcreator.habitat.block;

import net.minecraft.world.level.block.state.BlockBehaviour.Properties;

public class GumTrapDoorBlock extends TrapDoorBlock {
	public GumTrapDoorBlock() {
		super(BlockSetType.OAK, BlockBehaviour.Properties.of().ignitedByLava().instrument(NoteBlockInstrument.BASS).sound(SoundType.WOOD).strength(1f).noOcclusion().isRedstoneConductor((bs, br, bp) -> false).dynamicShape());
	}

	@Override
	public int getLightBlock(BlockState state, BlockGetter worldIn, BlockPos pos) {
		return 0;
	}
}