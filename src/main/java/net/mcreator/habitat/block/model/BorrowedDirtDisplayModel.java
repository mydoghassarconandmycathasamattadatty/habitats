package net.mcreator.habitat.block.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import net.mcreator.habitat.block.display.BorrowedDirtDisplayItem;

public class BorrowedDirtDisplayModel extends GeoModel<BorrowedDirtDisplayItem> {
	@Override
	public ResourceLocation getAnimationResource(BorrowedDirtDisplayItem animatable) {
		return ResourceLocation.parse("habitat:animations/borrowed_dirt.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(BorrowedDirtDisplayItem animatable) {
		return ResourceLocation.parse("habitat:geo/borrowed_dirt.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(BorrowedDirtDisplayItem entity) {
		return ResourceLocation.parse("habitat:textures/block/borrow.png");
	}
}
