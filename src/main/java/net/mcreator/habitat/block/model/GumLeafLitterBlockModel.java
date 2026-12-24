package net.mcreator.habitat.block.model;

public class GumLeafLitterBlockModel extends GeoModel<GumLeafLitterTileEntity> {
	@Override
	public ResourceLocation getAnimationResource(GumLeafLitterTileEntity animatable) {
		return ResourceLocation.parse("habitat:animations/new_new_gum_leaves.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(GumLeafLitterTileEntity animatable) {
		return ResourceLocation.parse("habitat:geo/new_new_gum_leaves.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(GumLeafLitterTileEntity animatable) {
		return ResourceLocation.parse("habitat:textures/block/recent.png");
	}
}