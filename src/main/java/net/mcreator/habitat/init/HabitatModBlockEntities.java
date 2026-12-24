
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.habitat.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.registries.BuiltInRegistries;

import net.mcreator.habitat.block.entity.GumLeafLitterTileEntity;
import net.mcreator.habitat.HabitatMod;

public class HabitatModBlockEntities {
	public static final DeferredRegister<BlockEntityType<?>> REGISTRY = DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, HabitatMod.MODID);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<?>> GUM_LEAF_LITTER = register("gum_leaf_litter", HabitatModBlocks.GUM_LEAF_LITTER, GumLeafLitterTileEntity::new);

	// Start of user code block custom block entities
	// End of user code block custom block entities
	private static DeferredHolder<BlockEntityType<?>, BlockEntityType<?>> register(String registryname, DeferredHolder<Block, Block> block, BlockEntityType.BlockEntitySupplier<?> supplier) {
		return REGISTRY.register(registryname, () -> BlockEntityType.Builder.of(supplier, block.get()).build(null));
	}
}
