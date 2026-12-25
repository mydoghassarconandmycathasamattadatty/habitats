
package net.mcreator.habitat.block;

import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.FlowerBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;

import net.mcreator.habitat.procedures.MossBlockAddedProcedure;
import net.mcreator.habitat.init.HabitatModBlocks;

public class MossBlock extends FlowerBlock {
	public MossBlock() {
		super(MobEffects.MOVEMENT_SPEED, 100, BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).sound(SoundType.PINK_PETALS).instabreak().noCollission().offsetType(BlockBehaviour.OffsetType.NONE).pushReaction(PushReaction.DESTROY));
	}

	@Override
	public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
		Vec3 offset = state.getOffset(world, pos);
		return box(0, 0.05, 0, 16, 1.05, 16).move(offset.x, offset.y, offset.z);
	}

	@Override
	public int getFlammability(BlockState state, BlockGetter world, BlockPos pos, Direction face) {
		return 100;
	}

	@Override
	public int getFireSpreadSpeed(BlockState state, BlockGetter world, BlockPos pos, Direction face) {
		return 60;
	}

	@Override
	public boolean mayPlaceOn(BlockState groundState, BlockGetter worldIn, BlockPos pos) {
		return groundState.is(Blocks.TUFF) || groundState.is(Blocks.STONE) || groundState.is(Blocks.COBBLED_DEEPSLATE) || groundState.is(Blocks.COBBLESTONE) || groundState.is(Blocks.MOSSY_COBBLESTONE) || groundState.is(Blocks.DEEPSLATE)
				|| groundState.is(Blocks.GRANITE) || groundState.is(Blocks.ANDESITE) || groundState.is(Blocks.DIORITE) || groundState.is(Blocks.WATER) || groundState.is(Blocks.GRASS_BLOCK) || groundState.is(Blocks.PODZOL)
				|| groundState.is(Blocks.MOSS_BLOCK) || groundState.is(Blocks.COARSE_DIRT) || groundState.is(Blocks.ROOTED_DIRT) || groundState.is(Blocks.MUD) || groundState.is(Blocks.PACKED_MUD) || groundState.is(HabitatModBlocks.GUM_LOG.get())
				|| groundState.is(HabitatModBlocks.STRIPPED_GUM_LOG.get()) || groundState.is(Blocks.OAK_LOG) || groundState.is(Blocks.SPRUCE_LOG) || groundState.is(Blocks.BIRCH_LOG) || groundState.is(Blocks.JUNGLE_LOG)
				|| groundState.is(Blocks.ACACIA_LOG) || groundState.is(Blocks.DARK_OAK_LOG) || groundState.is(Blocks.MANGROVE_LOG) || groundState.is(Blocks.CHERRY_LOG) || groundState.is(Blocks.STRIPPED_OAK_LOG)
				|| groundState.is(Blocks.STRIPPED_SPRUCE_LOG) || groundState.is(Blocks.STRIPPED_BIRCH_LOG) || groundState.is(Blocks.STRIPPED_JUNGLE_LOG) || groundState.is(Blocks.STRIPPED_ACACIA_LOG) || groundState.is(Blocks.STRIPPED_DARK_OAK_LOG)
				|| groundState.is(Blocks.STRIPPED_MANGROVE_LOG) || groundState.is(Blocks.STRIPPED_CHERRY_LOG) || groundState.is(Blocks.GRAVEL);
	}

	@Override
	public boolean canSurvive(BlockState blockstate, LevelReader worldIn, BlockPos pos) {
		BlockPos blockpos = pos.below();
		BlockState groundState = worldIn.getBlockState(blockpos);
		return this.mayPlaceOn(groundState, worldIn, blockpos);
	}

	@Override
	public void onPlace(BlockState blockstate, Level world, BlockPos pos, BlockState oldState, boolean moving) {
		super.onPlace(blockstate, world, pos, oldState, moving);
		MossBlockAddedProcedure.execute(world, pos.getX(), pos.getY(), pos.getZ());
	}

	@Override
	public void neighborChanged(BlockState blockstate, Level world, BlockPos pos, Block neighborBlock, BlockPos fromPos, boolean moving) {
		super.neighborChanged(blockstate, world, pos, neighborBlock, fromPos, moving);
		MossBlockAddedProcedure.execute(world, pos.getX(), pos.getY(), pos.getZ());
	}
}
