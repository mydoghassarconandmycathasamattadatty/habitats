package net.mcreator.habitat.block.renderer;

import software.bernie.geckolib.renderer.GeoItemRenderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.MultiBufferSource;

import net.mcreator.habitat.block.model.BorrowedDirtDisplayModel;
import net.mcreator.habitat.block.display.BorrowedDirtDisplayItem;

public class BorrowedDirtDisplayItemRenderer extends GeoItemRenderer<BorrowedDirtDisplayItem> {
	public BorrowedDirtDisplayItemRenderer() {
		super(new BorrowedDirtDisplayModel());
	}

	@Override
	public RenderType getRenderType(BorrowedDirtDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
		return RenderType.entityTranslucent(getTextureLocation(animatable));
	}
}
