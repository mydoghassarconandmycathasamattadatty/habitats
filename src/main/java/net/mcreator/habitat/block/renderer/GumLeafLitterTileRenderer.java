package net.mcreator.habitat.block.renderer;

import software.bernie.geckolib.renderer.GeoBlockRenderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.MultiBufferSource;

import net.mcreator.habitat.block.model.GumLeafLitterBlockModel;
import net.mcreator.habitat.block.entity.GumLeafLitterTileEntity;

public class GumLeafLitterTileRenderer extends GeoBlockRenderer<GumLeafLitterTileEntity> {
	public GumLeafLitterTileRenderer() {
		super(new GumLeafLitterBlockModel());
	}

	@Override
	public RenderType getRenderType(GumLeafLitterTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
		return RenderType.entityTranslucent(getTextureLocation(animatable));
	}
}
