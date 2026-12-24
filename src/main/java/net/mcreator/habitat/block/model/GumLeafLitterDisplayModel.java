package net.mcreator.habitat.block.model;

public class GumLeafLitterDisplayModel extends GeoModel<GumLeafLitterDisplayItem> {
	@Override
	public ResourceLocation getAnimationResource(GumLeafLitterDisplayItem animatable) {
		return ResourceLocation.parse("habitat:animations/new_new_gum_leaves.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(GumLeafLitterDisplayItem animatable) {
		return ResourceLocation.parse("habitat:geo/new_new_gum_leaves.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(GumLeafLitterDisplayItem entity) {
		return ResourceLocation.parse("habitat:textures/block/recent.png");
	}
}