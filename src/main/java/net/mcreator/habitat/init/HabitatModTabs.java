
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.habitat.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;

import net.mcreator.habitat.HabitatMod;

@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD)
public class HabitatModTabs {
	public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, HabitatMod.MODID);
	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> HABITAT = REGISTRY.register("habitat",
			() -> CreativeModeTab.builder().title(Component.translatable("item_group.habitat.habitat")).icon(() -> new ItemStack(HabitatModItems.GRUB.get())).displayItems((parameters, tabData) -> {
				tabData.accept(HabitatModBlocks.GUM_WOOD.get().asItem());
				tabData.accept(HabitatModBlocks.GUM_LOG.get().asItem());
				tabData.accept(HabitatModBlocks.STRIPPED_GUM_LOG.get().asItem());
				tabData.accept(HabitatModBlocks.STRIPPED_GUM_WOOD.get().asItem());
				tabData.accept(HabitatModBlocks.GUM_PLANKS.get().asItem());
				tabData.accept(HabitatModBlocks.GUM_DOOR.get().asItem());
				tabData.accept(HabitatModBlocks.GUM_TRAP_DOOR.get().asItem());
				tabData.accept(HabitatModBlocks.GUM_STAIRS.get().asItem());
				tabData.accept(HabitatModBlocks.GUM_SLAB.get().asItem());
				tabData.accept(HabitatModBlocks.GUM_FENCE.get().asItem());
				tabData.accept(HabitatModBlocks.GUM_FENCE_GATE.get().asItem());
				tabData.accept(HabitatModBlocks.GUM_PRESSURE_PLATE.get().asItem());
				tabData.accept(HabitatModBlocks.GUM_BUTTON.get().asItem());
				tabData.accept(HabitatModBlocks.GUM_LEAVES.get().asItem());
				tabData.accept(HabitatModBlocks.BUSHY_TREE_FERN_LOG.get().asItem());
				tabData.accept(HabitatModBlocks.TREE_FERN_LOG.get().asItem());
				tabData.accept(HabitatModBlocks.TREE_FERN_LOG_BUNDLE_BLOCK.get().asItem());
				tabData.accept(HabitatModBlocks.STRIPPED_TREE_FERN_LOG.get().asItem());
				tabData.accept(HabitatModBlocks.STRIPPED_TREE_FERN_LOG_BUNDLE.get().asItem());
				tabData.accept(HabitatModBlocks.TREE_FERN_PLANKS.get().asItem());
				tabData.accept(HabitatModBlocks.FERN_DOOR.get().asItem());
				tabData.accept(HabitatModBlocks.FERN_TRAPDOOR.get().asItem());
				tabData.accept(HabitatModBlocks.TREE_FERN_STAIRS.get().asItem());
				tabData.accept(HabitatModBlocks.TREE_FERN_SLAB.get().asItem());
				tabData.accept(HabitatModBlocks.TREE_FERN_FENCE.get().asItem());
				tabData.accept(HabitatModBlocks.TREE_FERN_FENCE_GATE.get().asItem());
				tabData.accept(HabitatModBlocks.TREE_FERN_PRESSURE_PLATE.get().asItem());
				tabData.accept(HabitatModBlocks.TREE_FERN_BUTTON.get().asItem());
				tabData.accept(HabitatModBlocks.MOSS.get().asItem());
				tabData.accept(HabitatModBlocks.FALLEN_GUM_LEAVES.get().asItem());
				tabData.accept(HabitatModBlocks.CATTAIL.get().asItem());
				tabData.accept(HabitatModBlocks.TWIG.get().asItem());
				tabData.accept(HabitatModBlocks.GUM_SAPLING.get().asItem());
				tabData.accept(HabitatModItems.GRUB.get());
				tabData.accept(HabitatModBlocks.BORROWED_DIRT.get().asItem());
			}).build());

	@SubscribeEvent
	public static void buildTabContentsVanilla(BuildCreativeModeTabContentsEvent tabData) {
		if (tabData.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {
			tabData.accept(HabitatModBlocks.GUM_WOOD.get().asItem());
			tabData.accept(HabitatModBlocks.GUM_LOG.get().asItem());
			tabData.accept(HabitatModBlocks.GUM_PLANKS.get().asItem());
			tabData.accept(HabitatModBlocks.GUM_STAIRS.get().asItem());
			tabData.accept(HabitatModBlocks.GUM_SLAB.get().asItem());
			tabData.accept(HabitatModBlocks.GUM_FENCE.get().asItem());
			tabData.accept(HabitatModBlocks.GUM_FENCE_GATE.get().asItem());
			tabData.accept(HabitatModBlocks.GUM_PRESSURE_PLATE.get().asItem());
			tabData.accept(HabitatModBlocks.GUM_BUTTON.get().asItem());
			tabData.accept(HabitatModBlocks.STRIPPED_GUM_LOG.get().asItem());
			tabData.accept(HabitatModBlocks.STRIPPED_GUM_WOOD.get().asItem());
			tabData.accept(HabitatModBlocks.TREE_FERN_PLANKS.get().asItem());
			tabData.accept(HabitatModBlocks.TREE_FERN_STAIRS.get().asItem());
			tabData.accept(HabitatModBlocks.TREE_FERN_SLAB.get().asItem());
			tabData.accept(HabitatModBlocks.TREE_FERN_FENCE.get().asItem());
			tabData.accept(HabitatModBlocks.TREE_FERN_FENCE_GATE.get().asItem());
			tabData.accept(HabitatModBlocks.TREE_FERN_PRESSURE_PLATE.get().asItem());
			tabData.accept(HabitatModBlocks.TREE_FERN_BUTTON.get().asItem());
		} else if (tabData.getTabKey() == CreativeModeTabs.NATURAL_BLOCKS) {
			tabData.accept(HabitatModBlocks.FALLEN_GUM_LEAVES.get().asItem());
			tabData.accept(HabitatModBlocks.MOSS.get().asItem());
			tabData.accept(HabitatModBlocks.CATTAIL.get().asItem());
			tabData.accept(HabitatModBlocks.TWIG.get().asItem());
			tabData.accept(HabitatModBlocks.GUM_SAPLING.get().asItem());
		} else if (tabData.getTabKey() == CreativeModeTabs.FOOD_AND_DRINKS) {
			tabData.accept(HabitatModItems.GRUB.get());
		}
	}
}
