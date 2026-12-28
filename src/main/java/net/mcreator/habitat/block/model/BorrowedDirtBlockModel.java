package net.mcreator.habitat.block.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import net.mcreator.habitat.block.entity.BorrowedDirtTileEntity;

public class BorrowedDirtBlockModel extends GeoModel<BorrowedDirtTileEntity> {
	@Override
	public ResourceLocation getAnimationResource(BorrowedDirtTileEntity animatable) {
		return ResourceLocation.parse("habitat:animations/borrowed_dirt.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(BorrowedDirtTileEntity animatable) {
		return ResourceLocation.parse("habitat:geo/borrowed_dirt.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(BorrowedDirtTileEntity animatable) {
		return ResourceLocation.parse("habitat:textures/block/borrow.png");
	}
}
