
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.habitat.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.DoubleHighBlockItem;
import net.minecraft.world.item.BlockItem;

import net.mcreator.habitat.item.GrubItem;
import net.mcreator.habitat.block.display.BorrowedDirtDisplayItem;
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
	public static final DeferredItem<Item> FALLEN_GUM_LEAVES = block(HabitatModBlocks.FALLEN_GUM_LEAVES);
	public static final DeferredItem<Item> MOSS = block(HabitatModBlocks.MOSS);
	public static final DeferredItem<Item> GUM_DOOR = doubleBlock(HabitatModBlocks.GUM_DOOR);
	public static final DeferredItem<Item> GUM_TRAP_DOOR = block(HabitatModBlocks.GUM_TRAP_DOOR);
	public static final DeferredItem<Item> CATTAIL = doubleBlock(HabitatModBlocks.CATTAIL);
	public static final DeferredItem<Item> TWIG = block(HabitatModBlocks.TWIG);
	public static final DeferredItem<Item> TWIGVER_3 = block(HabitatModBlocks.TWIGVER_3);
	public static final DeferredItem<Item> TWIGV_4 = block(HabitatModBlocks.TWIGV_4);
	public static final DeferredItem<Item> TWIGVAR_2 = block(HabitatModBlocks.TWIGVAR_2);
	public static final DeferredItem<Item> GRUB = REGISTRY.register("grub", GrubItem::new);
	public static final DeferredItem<Item> GUM_SAPLING = block(HabitatModBlocks.GUM_SAPLING);
	public static final DeferredItem<Item> TREE_FERN_LOG = block(HabitatModBlocks.TREE_FERN_LOG);
	public static final DeferredItem<Item> BUSHY_TREE_FERN_LOG = block(HabitatModBlocks.BUSHY_TREE_FERN_LOG);
	public static final DeferredItem<Item> TREE_FERN_PLANKS = block(HabitatModBlocks.TREE_FERN_PLANKS);
	public static final DeferredItem<Item> TREE_FERN_STAIRS = block(HabitatModBlocks.TREE_FERN_STAIRS);
	public static final DeferredItem<Item> TREE_FERN_SLAB = block(HabitatModBlocks.TREE_FERN_SLAB);
	public static final DeferredItem<Item> TREE_FERN_FENCE = block(HabitatModBlocks.TREE_FERN_FENCE);
	public static final DeferredItem<Item> TREE_FERN_FENCE_GATE = block(HabitatModBlocks.TREE_FERN_FENCE_GATE);
	public static final DeferredItem<Item> TREE_FERN_PRESSURE_PLATE = block(HabitatModBlocks.TREE_FERN_PRESSURE_PLATE);
	public static final DeferredItem<Item> TREE_FERN_BUTTON = block(HabitatModBlocks.TREE_FERN_BUTTON);
	public static final DeferredItem<Item> TREE_FERN_LOG_BUNDLE_BLOCK = block(HabitatModBlocks.TREE_FERN_LOG_BUNDLE_BLOCK);
	public static final DeferredItem<Item> STRIPPED_TREE_FERN_LOG_BUNDLE = block(HabitatModBlocks.STRIPPED_TREE_FERN_LOG_BUNDLE);
	public static final DeferredItem<Item> STRIPPED_TREE_FERN_LOG = block(HabitatModBlocks.STRIPPED_TREE_FERN_LOG);
	public static final DeferredItem<Item> FERN_DOOR = doubleBlock(HabitatModBlocks.FERN_DOOR);
	public static final DeferredItem<Item> FERN_TRAPDOOR = block(HabitatModBlocks.FERN_TRAPDOOR);
	public static final DeferredItem<Item> BORROWED_DIRT = REGISTRY.register(HabitatModBlocks.BORROWED_DIRT.getId().getPath(), () -> new BorrowedDirtDisplayItem(HabitatModBlocks.BORROWED_DIRT.get(), new Item.Properties()));

	// Start of user code block custom items
	// End of user code block custom items
	private static DeferredItem<Item> block(DeferredHolder<Block, Block> block) {
		return REGISTRY.register(block.getId().getPath(), () -> new BlockItem(block.get(), new Item.Properties()));
	}

	private static DeferredItem<Item> doubleBlock(DeferredHolder<Block, Block> block) {
		return REGISTRY.register(block.getId().getPath(), () -> new DoubleHighBlockItem(block.get(), new Item.Properties()));
	}
}
