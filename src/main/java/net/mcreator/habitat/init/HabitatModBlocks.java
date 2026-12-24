
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.habitat.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredBlock;

import net.minecraft.world.level.block.Block;

import net.mcreator.habitat.block.PoopBlock;
import net.mcreator.habitat.HabitatMod;

public class HabitatModBlocks {
	public static final DeferredRegister.Blocks REGISTRY = DeferredRegister.createBlocks(HabitatMod.MODID);
	public static final DeferredBlock<Block> POOP = REGISTRY.register("poop", PoopBlock::new);
	// Start of user code block custom blocks
	// End of user code block custom blocks
}
