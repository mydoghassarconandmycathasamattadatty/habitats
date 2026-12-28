package net.mcreator.habitat.block.renderer;

import software.bernie.geckolib.renderer.GeoBlockRenderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.MultiBufferSource;

import net.mcreator.habitat.block.model.BorrowedDirtBlockModel;
import net.mcreator.habitat.block.entity.BorrowedDirtTileEntity;

public class BorrowedDirtTileRenderer extends GeoBlockRenderer<BorrowedDirtTileEntity> {
	public BorrowedDirtTileRenderer() {
		super(new BorrowedDirtBlockModel());
	}

	@Override
	public RenderType getRenderType(BorrowedDirtTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
		return RenderType.entityTranslucent(getTextureLocation(animatable));
	}
}
