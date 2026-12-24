
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.habitat.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;

import net.mcreator.habitat.block.display.GumLeafLitterDisplayItem;
import net.mcreator.habitat.HabitatMod;

public class HabitatModItems {
	public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems(HabitatMod.MODID);
	public static final DeferredItem<Item> GUM_WOOD = block(HabitatModBlocks.GUM_WOOD);
	public static final DeferredItem<Item> GUM_LOG = block(HabitatModBlocks.GUM_LOG);
	public static final DeferredItem<Item> GUM_PLANKS = block(HabitatModBlocks.GUM_PLANKS);
	public static final DeferredItem<Item> GUM_STAIRS = block(HabitatModBlocks.GUM_STAIRS);
	public static final DeferredItem<Item> GUM_SLAB = block(HabitatModBlocks.GUM_SLAB);
	public static final DeferredItem<Item> GUM_FENCE = block(HabitatModBlocks.GUM_FENCE);
	public static final DeferredItem<Item> GUM_FENCE_GATE = block(HabitatModBlocks.GUM_FENCE_GATE);
	public static final DeferredItem<Item> GUM_PRESSURE_PLATE = block(HabitatModBlocks.GUM_PRESSURE_PLATE);
	public static final DeferredItem<Item> GUM_BUTTON = block(HabitatModBlocks.GUM_BUTTON);
	public static final DeferredItem<Item> STRIPPED_GUM_LOG = block(HabitatModBlocks.STRIPPED_GUM_LOG);
	public static final DeferredItem<Item> STRIPPED_GUM_WOOD = block(HabitatModBlocks.STRIPPED_GUM_WOOD);
	public static final DeferredItem<Item> GUM_LEAVES = block(HabitatModBlocks.GUM_LEAVES);
	public static final DeferredItem<Item> GUM_LEAF_LITTER = REGISTRY.register(HabitatModBlocks.GUM_LEAF_LITTER.getId().getPath(), () -> new GumLeafLitterDisplayItem(HabitatModBlocks.GUM_LEAF_LITTER.get(), new Item.Properties()));
	public static final DeferredItem<Item> FALLEN_GUM_LEAVES = block(HabitatModBlocks.FALLEN_GUM_LEAVES);

	// Start of user code block custom items
	// End of user code block custom items
	private static DeferredItem<Item> block(DeferredHolder<Block, Block> block) {
		return REGISTRY.register(block.getId().getPath(), () -> new BlockItem(block.get(), new Item.Properties()));
	}
}
