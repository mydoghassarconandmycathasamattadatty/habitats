package net.mcreator.habitat.block.listener;

import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.world.level.block.entity.BlockEntityType;

import net.mcreator.habitat.init.HabitatModBlockEntities;
import net.mcreator.habitat.block.renderer.GumLeafLitterTileRenderer;
import net.mcreator.habitat.block.entity.GumLeafLitterTileEntity;
import net.mcreator.habitat.HabitatMod;

@EventBusSubscriber(modid = HabitatMod.MODID, value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
public class ClientListener {
	@OnlyIn(Dist.CLIENT)
	@SubscribeEvent
	public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
		event.registerBlockEntityRenderer((BlockEntityType<GumLeafLitterTileEntity>) HabitatModBlockEntities.GUM_LEAF_LITTER.get(), context -> new GumLeafLitterTileRenderer());
	}
}
