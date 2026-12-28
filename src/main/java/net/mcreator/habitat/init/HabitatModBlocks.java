
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.habitat.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.world.level.block.Block;

import net.mcreator.habitat.block.Twigver3Block;
import net.mcreator.habitat.block.Twigvar2Block;
import net.mcreator.habitat.block.Twigv4Block;
import net.mcreator.habitat.block.TwigBlock;
import net.mcreator.habitat.block.Tree_FernStairsBlock;
import net.mcreator.habitat.block.Tree_FernSlabBlock;
import net.mcreator.habitat.block.Tree_FernPressurePlateBlock;
import net.mcreator.habitat.block.Tree_FernPlanksBlock;
import net.mcreator.habitat.block.Tree_FernFenceGateBlock;
import net.mcreator.habitat.block.Tree_FernFenceBlock;
import net.mcreator.habitat.block.Tree_FernButtonBlock;
import net.mcreator.habitat.block.TreeFernLogBundleBlockBlock;
import net.mcreator.habitat.block.TreeFernLogBlock;
import net.mcreator.habitat.block.StrippedTreeFernLogBundleBlock;
import net.mcreator.habitat.block.StrippedTreeFernLogBlock;
import net.mcreator.habitat.block.StrippedGumWoodBlock;
import net.mcreator.habitat.block.StrippedGumLogBlock;
import net.mcreator.habitat.block.MossBlock;
import net.mcreator.habitat.block.GumWoodBlock;
import net.mcreator.habitat.block.GumTrapDoorBlock;
import net.mcreator.habitat.block.GumStairsBlock;
import net.mcreator.habitat.block.GumSlabBlock;
import net.mcreator.habitat.block.GumSaplingBlock;
import net.mcreator.habitat.block.GumPressurePlateBlock;
import net.mcreator.habitat.block.GumPlanksBlock;
import net.mcreator.habitat.block.GumLogBlock;
import net.mcreator.habitat.block.GumLeavesBlock;
import net.mcreator.habitat.block.GumFenceGateBlock;
import net.mcreator.habitat.block.GumFenceBlock;
import net.mcreator.habitat.block.GumDoorBlock;
import net.mcreator.habitat.block.GumButtonBlock;
import net.mcreator.habitat.block.FernTrapdoorBlock;
import net.mcreator.habitat.block.FernDoorBlock;
import net.mcreator.habitat.block.FallenGumLeavesBlock;
import net.mcreator.habitat.block.CattailBlock;
import net.mcreator.habitat.block.BushyTreeFernLogBlock;
import net.mcreator.habitat.block.BorrowedDirtBlock;
import net.mcreator.habitat.HabitatMod;

public class HabitatModBlocks {
	public static final DeferredRegister.Blocks REGISTRY = DeferredRegister.createBlocks(HabitatMod.MODID);
	public static final DeferredBlock<Block> GUM_WOOD = REGISTRY.register("gum_wood", GumWoodBlock::new);
	public static final DeferredBlock<Block> GUM_LOG = REGISTRY.register("gum_log", GumLogBlock::new);
	public static final DeferredBlock<Block> GUM_PLANKS = REGISTRY.register("gum_planks", GumPlanksBlock::new);
	public static final DeferredBlock<Block> GUM_STAIRS = REGISTRY.register("gum_stairs", GumStairsBlock::new);
	public static final DeferredBlock<Block> GUM_SLAB = REGISTRY.register("gum_slab", GumSlabBlock::new);
	public static final DeferredBlock<Block> GUM_FENCE = REGISTRY.register("gum_fence", GumFenceBlock::new);
	public static final DeferredBlock<Block> GUM_FENCE_GATE = REGISTRY.register("gum_fence_gate", GumFenceGateBlock::new);
	public static final DeferredBlock<Block> GUM_PRESSURE_PLATE = REGISTRY.register("gum_pressure_plate", GumPressurePlateBlock::new);
	public static final DeferredBlock<Block> GUM_BUTTON = REGISTRY.register("gum_button", GumButtonBlock::new);
	public static final DeferredBlock<Block> STRIPPED_GUM_LOG = REGISTRY.register("stripped_gum_log", StrippedGumLogBlock::new);
	public static final DeferredBlock<Block> STRIPPED_GUM_WOOD = REGISTRY.register("stripped_gum_wood", StrippedGumWoodBlock::new);
	public static final DeferredBlock<Block> GUM_LEAVES = REGISTRY.register("gum_leaves", GumLeavesBlock::new);
	public static final DeferredBlock<Block> FALLEN_GUM_LEAVES = REGISTRY.register("fallen_gum_leaves", FallenGumLeavesBlock::new);
	public static final DeferredBlock<Block> MOSS = REGISTRY.register("moss", MossBlock::new);
	public static final DeferredBlock<Block> GUM_DOOR = REGISTRY.register("gum_door", GumDoorBlock::new);
	public static final DeferredBlock<Block> GUM_TRAP_DOOR = REGISTRY.register("gum_trap_door", GumTrapDoorBlock::new);
	public static final DeferredBlock<Block> CATTAIL = REGISTRY.register("cattail", CattailBlock::new);
	public static final DeferredBlock<Block> TWIG = REGISTRY.register("twig", TwigBlock::new);
	public static final DeferredBlock<Block> TWIGVER_3 = REGISTRY.register("twigver_3", Twigver3Block::new);
	public static final DeferredBlock<Block> TWIGV_4 = REGISTRY.register("twigv_4", Twigv4Block::new);
	public static final DeferredBlock<Block> TWIGVAR_2 = REGISTRY.register("twigvar_2", Twigvar2Block::new);
	public static final DeferredBlock<Block> GUM_SAPLING = REGISTRY.register("gum_sapling", GumSaplingBlock::new);
	public static final DeferredBlock<Block> TREE_FERN_LOG = REGISTRY.register("tree_fern_log", TreeFernLogBlock::new);
	public static final DeferredBlock<Block> BUSHY_TREE_FERN_LOG = REGISTRY.register("bushy_tree_fern_log", BushyTreeFernLogBlock::new);
	public static final DeferredBlock<Block> TREE_FERN_PLANKS = REGISTRY.register("tree_fern_planks", Tree_FernPlanksBlock::new);
	public static final DeferredBlock<Block> TREE_FERN_STAIRS = REGISTRY.register("tree_fern_stairs", Tree_FernStairsBlock::new);
	public static final DeferredBlock<Block> TREE_FERN_SLAB = REGISTRY.register("tree_fern_slab", Tree_FernSlabBlock::new);
	public static final DeferredBlock<Block> TREE_FERN_FENCE = REGISTRY.register("tree_fern_fence", Tree_FernFenceBlock::new);
	public static final DeferredBlock<Block> TREE_FERN_FENCE_GATE = REGISTRY.register("tree_fern_fence_gate", Tree_FernFenceGateBlock::new);
	public static final DeferredBlock<Block> TREE_FERN_PRESSURE_PLATE = REGISTRY.register("tree_fern_pressure_plate", Tree_FernPressurePlateBlock::new);
	public static final DeferredBlock<Block> TREE_FERN_BUTTON = REGISTRY.register("tree_fern_button", Tree_FernButtonBlock::new);
	public static final DeferredBlock<Block> TREE_FERN_LOG_BUNDLE_BLOCK = REGISTRY.register("tree_fern_log_bundle_block", TreeFernLogBundleBlockBlock::new);
	public static final DeferredBlock<Block> STRIPPED_TREE_FERN_LOG_BUNDLE = REGISTRY.register("stripped_tree_fern_log_bundle", StrippedTreeFernLogBundleBlock::new);
	public static final DeferredBlock<Block> STRIPPED_TREE_FERN_LOG = REGISTRY.register("stripped_tree_fern_log", StrippedTreeFernLogBlock::new);
	public static final DeferredBlock<Block> FERN_DOOR = REGISTRY.register("fern_door", FernDoorBlock::new);
	public static final DeferredBlock<Block> FERN_TRAPDOOR = REGISTRY.register("fern_trapdoor", FernTrapdoorBlock::new);
	public static final DeferredBlock<Block> BORROWED_DIRT = REGISTRY.register("borrowed_dirt", BorrowedDirtBlock::new);

	// Start of user code block custom blocks
	// End of user code block custom blocks
	@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
	public static class BlocksClientSideHandler {
		@SubscribeEvent
		public static void blockColorLoad(RegisterColorHandlersEvent.Block event) {
			GumLeavesBlock.blockColorLoad(event);
		}

		@SubscribeEvent
		public static void itemColorLoad(RegisterColorHandlersEvent.Item event) {
			GumLeavesBlock.itemColorLoad(event);
		}
	}
}
