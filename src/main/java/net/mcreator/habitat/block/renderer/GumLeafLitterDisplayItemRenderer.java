package net.mcreator.habitat.block.renderer;

import software.bernie.geckolib.renderer.GeoItemRenderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.MultiBufferSource;

import net.mcreator.habitat.block.model.GumLeafLitterDisplayModel;
import net.mcreator.habitat.block.display.GumLeafLitterDisplayItem;

public class GumLeafLitterDisplayItemRenderer extends GeoItemRenderer<GumLeafLitterDisplayItem> {
	public GumLeafLitterDisplayItemRenderer() {
		super(new GumLeafLitterDisplayModel());
	}

	@Override
	public RenderType getRenderType(GumLeafLitterDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
		return RenderType.entityTranslucent(getTextureLocation(animatable));
	}
}
