package net.mcreator.habitat.block.renderer;

public class GumLeafLitterDisplayItemRenderer extends GeoItemRenderer<GumLeafLitterDisplayItem> {
	public GumLeafLitterDisplayItemRenderer() {
		super(new GumLeafLitterDisplayModel());
	}

	@Override
	public RenderType getRenderType(GumLeafLitterDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
		return RenderType.entityTranslucent(getTextureLocation(animatable));
	}
}